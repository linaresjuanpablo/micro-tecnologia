CREATE SCHEMA IF NOT EXISTS technology;

CREATE TABLE IF NOT EXISTS technology.datosbasicos(
  id SERIAL PRIMARY KEY,
  name VARCHAR(50),
  description VARCHAR(90)
);
