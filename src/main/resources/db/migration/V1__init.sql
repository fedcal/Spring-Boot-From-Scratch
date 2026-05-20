-- V1__init.sql
-- Schema iniziale: progetti e task con relazione 1:N.

create table projects (
    id           uuid           primary key,
    name         varchar(120)   not null,
    description  varchar(2000),
    status       varchar(20)    not null,
    created_at   timestamptz    not null default now(),
    updated_at   timestamptz    not null default now(),
    version      bigint         not null default 0,
    constraint chk_project_status check (status in ('ACTIVE', 'ARCHIVED'))
);

create index idx_projects_status on projects (status);

create table tasks (
    id           uuid           primary key,
    project_id   uuid           not null references projects (id) on delete cascade,
    title        varchar(200)   not null,
    description  varchar(2000),
    status       varchar(20)    not null,
    priority     varchar(20)    not null,
    due_date     date,
    created_at   timestamptz    not null default now(),
    updated_at   timestamptz    not null default now(),
    version      bigint         not null default 0,
    constraint chk_task_status check (status in ('TODO', 'IN_PROGRESS', 'DONE')),
    constraint chk_task_priority check (priority in ('LOW', 'MEDIUM', 'HIGH'))
);

create index idx_tasks_project_id    on tasks (project_id);
create index idx_tasks_status        on tasks (status);
create index idx_tasks_priority      on tasks (priority);
create index idx_tasks_due_date      on tasks (due_date);
