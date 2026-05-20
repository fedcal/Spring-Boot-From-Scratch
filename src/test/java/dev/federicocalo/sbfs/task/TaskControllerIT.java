package dev.federicocalo.sbfs.task;

import com.fasterxml.jackson.databind.ObjectMapper;
import dev.federicocalo.sbfs.AbstractIntegrationTest;
import dev.federicocalo.sbfs.project.Project;
import dev.federicocalo.sbfs.project.ProjectRepository;
import dev.federicocalo.sbfs.task.dto.TaskRequest;
import dev.federicocalo.sbfs.task.dto.TaskStatusUpdateRequest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.UUID;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@AutoConfigureMockMvc
class TaskControllerIT extends AbstractIntegrationTest {

    @Autowired
    MockMvc mockMvc;
    @Autowired
    ObjectMapper objectMapper;
    @Autowired
    ProjectRepository projectRepository;
    @Autowired
    TaskRepository taskRepository;

    UUID projectId;

    @BeforeEach
    void seed() {
        taskRepository.deleteAll();
        projectRepository.deleteAll();
        Project p = projectRepository.save(new Project("Demo", null));
        this.projectId = p.getId();
    }

    @Test
    void createListAndStateTransitions() throws Exception {
        // create
        String body = objectMapper.writeValueAsString(
                new TaskRequest("Wire CI", "Add GitHub Actions", TaskPriority.HIGH, null));

        String location = mockMvc.perform(post("/api/v1/projects/" + projectId + "/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.title").value("Wire CI"))
                .andExpect(jsonPath("$.status").value("TODO"))
                .andExpect(jsonPath("$.priority").value("HIGH"))
                .andReturn().getResponse().getHeader("Location");
        String taskId = location.substring(location.lastIndexOf('/') + 1);

        // list filtered
        mockMvc.perform(get("/api/v1/projects/" + projectId + "/tasks?status=TODO"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalElements").value(1));

        // valid transition TODO -> IN_PROGRESS
        mockMvc.perform(patch("/api/v1/tasks/" + taskId + "/status")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(
                                new TaskStatusUpdateRequest(TaskStatus.IN_PROGRESS))))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("IN_PROGRESS"));

        // invalid transition IN_PROGRESS -> IN_PROGRESS (same state) -> 409
        mockMvc.perform(patch("/api/v1/tasks/" + taskId + "/status")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(
                                new TaskStatusUpdateRequest(TaskStatus.IN_PROGRESS))))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.title").value("Domain rule violation"));
    }

    @Test
    void cannotCreateTaskOnArchivedProject() throws Exception {
        Project p = projectRepository.findById(projectId).orElseThrow();
        p.archive();
        projectRepository.save(p);

        String body = objectMapper.writeValueAsString(
                new TaskRequest("nope", null, null, null));

        mockMvc.perform(post("/api/v1/projects/" + projectId + "/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.detail").value(org.hamcrest.Matchers.containsString("archived")));
    }

    @Test
    void taskOnMissingProjectReturns404() throws Exception {
        UUID missing = UUID.randomUUID();
        String body = objectMapper.writeValueAsString(
                new TaskRequest("x", null, null, null));

        mockMvc.perform(post("/api/v1/projects/" + missing + "/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isNotFound());
    }
}
