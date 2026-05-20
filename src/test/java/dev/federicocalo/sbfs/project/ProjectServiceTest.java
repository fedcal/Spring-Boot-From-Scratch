package dev.federicocalo.sbfs.project;

import dev.federicocalo.sbfs.common.exception.ResourceNotFoundException;
import dev.federicocalo.sbfs.project.dto.ProjectRequest;
import dev.federicocalo.sbfs.project.dto.ProjectResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProjectServiceTest {

    @Mock
    ProjectRepository repository;

    ProjectMapper mapper = new ProjectMapper();

    ProjectService service;

    @BeforeEach
    void setUp() {
        service = new ProjectService(repository, mapper);
    }

    @Test
    void createPersistsAndReturnsResponse() {
        when(repository.save(any(Project.class))).thenAnswer(inv -> inv.getArgument(0));

        ProjectResponse resp = service.create(new ProjectRequest("Refactor", "Goal: split monolith"));

        assertThat(resp.name()).isEqualTo("Refactor");
        assertThat(resp.status()).isEqualTo(ProjectStatus.ACTIVE);
        verify(repository).save(any(Project.class));
    }

    @Test
    void getThrowsWhenMissing() {
        UUID id = UUID.randomUUID();
        when(repository.findById(id)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.get(id))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining(id.toString());
    }

    @Test
    void archiveChangesStatus() {
        UUID id = UUID.randomUUID();
        Project existing = new Project("P", null);
        when(repository.findById(id)).thenReturn(Optional.of(existing));

        ProjectResponse resp = service.archive(id);

        assertThat(resp.status()).isEqualTo(ProjectStatus.ARCHIVED);
    }

    @Test
    void deleteThrowsWhenMissing() {
        UUID id = UUID.randomUUID();
        when(repository.existsById(id)).thenReturn(false);

        assertThatThrownBy(() -> service.delete(id))
                .isInstanceOf(ResourceNotFoundException.class);
    }
}
