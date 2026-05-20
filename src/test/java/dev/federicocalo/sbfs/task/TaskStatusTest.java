package dev.federicocalo.sbfs.task;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;

class TaskStatusTest {

    @ParameterizedTest
    @CsvSource({
            "TODO, IN_PROGRESS, true",
            "TODO, DONE, true",
            "IN_PROGRESS, TODO, true",
            "IN_PROGRESS, DONE, true",
            "DONE, TODO, true",
            "DONE, IN_PROGRESS, false"
    })
    void transitionsRespectStateMachine(TaskStatus from, TaskStatus to, boolean allowed) {
        assertThat(from.canTransitionTo(to)).isEqualTo(allowed);
    }

    @Test
    void cannotTransitionToSameState() {
        for (TaskStatus s : TaskStatus.values()) {
            assertThat(s.canTransitionTo(s)).isFalse();
        }
    }

    @Test
    void cannotTransitionToNull() {
        assertThat(TaskStatus.TODO.canTransitionTo(null)).isFalse();
    }
}
