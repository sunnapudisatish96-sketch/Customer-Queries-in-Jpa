
INSERT INTO students (id, name) VALUES (1, 'Satish');
INSERT INTO students (id, name) VALUES (2, 'Suresh');
INSERT INTO students (id, name) VALUES (3, 'Raghu');
INSERT INTO students (id, name) VALUES (4, 'Bittu');

INSERT INTO courses (id, name) VALUES (1, 'Spring Boot');
INSERT INTO courses (id, name) VALUES (2, 'Hibernate');
INSERT INTO courses (id, name) VALUES (3, 'React');
INSERT INTO courses (id, name) VALUES (4, 'HTML');

INSERT INTO students_course (student_id, course_id) VALUES (1, 1);
INSERT INTO students_course (student_id, course_id) VALUES (1, 2);
INSERT INTO students_course (student_id, course_id) VALUES (2, 1);
INSERT INTO students_course (student_id, course_id) VALUES (3, 2);
INSERT INTO students_course (student_id, course_id) VALUES (4, 3);
INSERT INTO students_course (student_id, course_id) VALUES (4, 4);
