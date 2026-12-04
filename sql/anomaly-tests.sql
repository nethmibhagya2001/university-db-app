USE university_db;

UPDATE lecturer
SET email = 'perera.updated@uni.lk'
WHERE id = 1;

UPDATE lecturer
SET email = 'perera@uni.lk'
WHERE id = 1;

INSERT INTO course (code, title, credits, lecturer_id)
VALUES ('CS301', 'Software Engineering', 3, 2);

DELETE FROM enrollment
WHERE student_id = 4 AND course_id = 4;

SELECT * FROM course WHERE code = 'CS201';

INSERT INTO enrollment (student_id, course_id, grade)
VALUES (4, 4, 'A');