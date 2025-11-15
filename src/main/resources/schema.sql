DROP TABLE IF EXISTS work_records;
DROP TABLE IF EXISTS consultants;

CREATE TABLE consultants (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL
);

CREATE TABLE work_records (
    id SERIAL PRIMARY KEY,
    consultant_id INTEGER NOT NULL REFERENCES consultants(id),
    work_date DATE NOT NULL,
    project_name VARCHAR(200) NOT NULL,
    hours NUMERIC(5,2) NOT NULL,
    billable BOOLEAN NOT NULL
);
