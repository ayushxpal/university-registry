-- day17_queries.sql
-- Reference queries based on the Students table schema:
-- Students(id, name, cgpa, backlogs)

-- 1. READ: Fetch names of students with at least 1 backlog
SELECT name 
FROM Students 
WHERE backlogs >= 1;

-- 2. UPDATE: Change Priya's (id = 2) backlogs to 1
UPDATE Students 
SET backlogs = 1 
WHERE id = 2;

-- 3. DELETE: Remove Alex (id = 1) from the table
DELETE FROM Students 
WHERE id = 1;
