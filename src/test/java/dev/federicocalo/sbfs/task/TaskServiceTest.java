package dev.federicocalo.sbfs.task;

import dev.federicocalo.sbfs.common.exception.ProjectArchivedException;
import dev.federicocalo.sbfs.common.exception.ResourceNotFoundException;
import dev.federicocalo.sbfs.project.Project;
import dev.federicocalo.sbfs.project.ProjectService;
import dev.federicocalo.sbfs.task.dto.TaskRequest;
import dev.federicocalo.sbfs.task.dto.TaskResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TaskServiceTest {

    @Mock
    TaskRepository taskRepository;
    @Mock
    ProjectService projectService;

    TaskMapper mapper = new TaskMapper();

    TaskService service;

    @BeforeEach
    void setUp() {
        service = new TaskService(taskRepository, projectService, mapper);
    }

    @Test
    void createPersistsTaskOnActiveProject() {
        UUID projectId = UUID.randomUUID();
        Project project = new Project("P", null);
        when(projectService.loadOrThrow(projectId)).thenReturn(project);
        when(taskRepository.save(any(Task.class))).thenAnswer(inv -> inv.getArgument(0));

        TaskResponse resp = service.create(projectId, new TaskRequest(
                "Write tests", "with Testcontainers", TaskPriority.HIGH, null
        ));

        assertThat(resp.title()).isEqualTo("Write tests");
        assertThat(resp.status()).isEqualTo(TaskStatus.TODO);
        assertThat(resp.priority()).isEqualTo(TaskPriority.HIGH);
    }

    @Test
    void createFailsOnArchivedProject() {
        UUID projectId = UUID.randomUUID();
        Project archived = new Project("P", null);
        archived.archive();
        when(projectService.loadOrThrow(projectId)).thenReturn(archived);

        assertThatThrownBy(() -> service.create(projectId,
                new TaskRequest("t", null, null, null)))
                .isInstanceOf(ProjectArchivedException.class);
    }

    @Test
    void changeStatusDelegatesToDomain() {
        UUID id = UUID.randomUUID();
        Project p = new Project("P", null);
        Task task = new Task(p, "T", null, null, null);
        when(taskRepository.findById(id)).thenReturn(Optional.of(task));

        TaskResponse resp = service.changeStatus(id, TaskStatus.IN_PROGRESS);
        assertThat(resp.status()).isEqualTo(TaskStatus.IN_PROGRESS);
    }

    @Test
    void deleteMissingThrows() {
        UUID id = UUID.randomUUID();
        when(taskRepository.existsById(id)).thenReturn(false);

        assertThatThrownBy(() -> service.delete(id))
                .isInstanceOf(ResourceNotFoundException.class);
    }
}
