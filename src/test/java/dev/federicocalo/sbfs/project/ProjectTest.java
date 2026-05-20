package dev.federicocalo.sbfs.project;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class ProjectTest {

    @Test
    void newProjectIsActive() {
        Project p = new Project("Migration to k8s", null);
        assertThat(p.getStatus()).isEqualTo(ProjectStatus.ACTIVE);
        assertThat(p.isArchived()).isFalse();
    }

    @Test
    void archiveIsIdempotent() {
        Project p = new Project("P", null);
        p.archive();
        p.archive();
        assertThat(p.getStatus()).isEqualTo(ProjectStatus.ARCHIVED);
        assertThat(p.isArchived()).isTrue();
    }

    @Test
    void reactivateBringsBackToActive() {
        Project p = new Project("P", null);
        p.archive();
        p.reactivate();
        assertThat(p.getStatus()).isEqualTo(ProjectStatus.ACTIVE);
    }
}
