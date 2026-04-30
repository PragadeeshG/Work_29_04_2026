create table if not exists scheduler_type_automation(
jobs_code varchar(255) not null,
jobs_type varchar(255) null,
is_manual_process varchar(255) null,
manual_pipelines_owner varchar(255) null,
requirements_allocated char null,
product_owner Integer null,
business_critical char null,
criticality_level varchar(255) null,
creation_date varchar(255) null,
modified_date varchar(255) null,
entity_state varchar(255) null,
constraint scheduler_type_automation_pk primary key(jobs_code));