USE university_db;

CREATE TABLE IF NOT EXISTS registration_flat (
    student_code VARCHAR(10),
    full_name VARCHAR(100),
    email VARCHAR(100),
    course_code VARCHAR(10),
    title VARCHAR(100),
    credits INT,
    lecturer VARCHAR(100),
    lecturer_email VARCHAR(100),
    dept_code VARCHAR(10),
    dept_name VARCHAR(100),
    grade VARCHAR(2)
);

TRUNCATE TABLE registration_flat;

INSERT INTO registration_flat VALUES
('S001', 'Kamal Silva', 'kamal@example.com', 'CS101', 'Intro to Programming', 3, 'Dr. Perera', 'perera@uni.lk', 'D01', 'Computer Science', 'A'),
('S001', 'Kamal Silva', 'kamal@example.com', 'CS102', 'Database Systems', 3, 'Dr. Fernando', 'fernando@uni.lk', 'D01', 'Computer Science', 'B+'),
('S002', 'Nimali Perera', 'nimali@example.com', 'CS101', 'Intro to Programming', 3, 'Dr. Perera', 'perera@uni.lk', 'D01', 'Computer Science', 'B'),
('S002', 'Nimali Perera', 'nimali@example.com', 'ST201', 'Probability Theory', 3, 'Dr. Jayasinghe', 'jayasinghe@uni.lk', 'D02', 'Statistics', 'A-'),
('S003', 'Saman Fernando', 'saman@example.com', 'CS102', 'Database Systems', 3, 'Dr. Fernando', 'fernando@uni.lk', 'D01', 'Computer Science', 'C+'),
('S003', 'Saman Fernando', 'saman@example.com', 'ST201', 'Probability Theory', 3, 'Dr. Jayasinghe', 'jayasinghe@uni.lk', 'D02', 'Statistics', 'B'),
('S004', 'Dilini Jayawardena', 'dilini@example.com', 'CS201', 'Web Development', 4, 'Dr. Perera', 'perera@uni.lk', 'D01', 'Computer Science', 'A');

UPDATE registration_flat
SET lecturer_email = 'perera.new@uni.lk'
WHERE student_code = 'S001' AND course_code = 'CS101';

INSERT INTO registration_flat
(student_code, full_name, email, course_code, title, credits, lecturer, lecturer_email, dept_code, dept_name, grade)
VALUES
(NULL, NULL, NULL, 'CS301', 'Software Engineering', 3, 'Dr. Fernando', 'fernando@uni.lk', 'D01', 'Computer Science', NULL);

DELETE FROM registration_flat
WHERE student_code = 'S004' AND course_code = 'CS201';