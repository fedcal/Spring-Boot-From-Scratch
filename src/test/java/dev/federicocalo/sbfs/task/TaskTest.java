package dev.federicocalo.sbfs.task;

import dev.federicocalo.sbfs.common.exception.InvalidStateTransitionException;
import dev.federicocalo.sbfs.project.Project;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class TaskTest {

    private final Project project = new Project("p", null);

    @Test
    void newTaskDefaultsToTodoAndMedium() {
        Task t = new Task(project, "Write docs", null, null, null);
        assertThat(t.getStatus()).isEqualTo(TaskStatus.TODO);
        assertThat(t.getPriority()).isEqualTo(TaskPriority.MEDIUM);
    }

    @Test
    void changeStatusFollowsStateMachine() {
        Task t = new Task(project, "T", null, TaskPriority.HIGH, null);
        t.changeStatus(TaskStatus.IN_PROGRESS);
        assertThat(t.getStatus()).isEqualTo(TaskStatus.IN_PROGRESS);
        t.changeStatus(TaskStatus.DONE);
        assertThat(t.getStatus()).isEqualTo(TaskStatus.DONE);
    }

    @Test
    void invalidTransitionThrows() {
        Task t = new Task(project, "T", null, null, null);
        t.changeStatus(TaskStatus.DONE);
        assertThatThrownBy(() -> t.changeStatus(TaskStatus.IN_PROGRESS))
                .isInstanceOf(InvalidStateTransitionException.class)
                .hasMessageContaining("DONE")
                .hasMessageContaining("IN_PROGRESS");
    }
}
