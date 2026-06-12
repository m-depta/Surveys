-- 1. Dodanie Wykładowców
INSERT INTO Lecturers (id, first_name, last_name)
VALUES ('11111111-1111-1111-1111-111111111111', 'Adam', 'Nowak');

INSERT INTO Lecturers (id, first_name, last_name)
VALUES ('22222222-2222-2222-2222-222222222222', 'Jan', 'Kowalski');

-- 2. Dodanie przedmiotów (powiązane z Wykładowcami przez klucz obcy lecturer_id)
INSERT INTO Subjects (id, name, lecturer_id)
VALUES ('33333333-3333-3333-3333-333333333333', 'Matematyka Dyskretna', '11111111-1111-1111-1111-111111111111');

INSERT INTO Subjects (id, name, lecturer_id)
VALUES ('44444444-4444-4444-4444-444444444444', 'Bazy Danych', '22222222-2222-2222-2222-222222222222');

-- 3. Dodanie ankiety (powiązaną z Przedmiotem)
INSERT INTO Surveys (id, name, subject_id)
VALUES ('55555555-5555-5555-5555-555555555555', 'Ocena zajęć z Matematyki', '33333333-3333-3333-3333-333333333333');

-- 4. Dodanie pytania (powiązane z Ankietą)
INSERT INTO Questions (id, text, survey_id)
VALUES ('66666666-6666-6666-6666-666666666661', 'Czy tempo zajęć było odpowiednie?', '55555555-5555-5555-5555-555555555555');

INSERT INTO Questions (id, text, survey_id)
VALUES ('66666666-6666-6666-6666-666666666662', 'Jak oceniasz materiały dydaktyczne?', '55555555-5555-5555-5555-555555555555');

-- 5. Dodanie studentów
INSERT INTO Students (id, first_name, last_name)
VALUES ('77777777-7777-7777-7777-777777777771', 'Anna', 'Nowak');

INSERT INTO Students (id, first_name, last_name)
VALUES ('77777777-7777-7777-7777-777777777772', 'Tomasz', 'Wiśniewski');

-- 6. Dodanie odpowiedzi (powiązane ze Studentem i Pytaniem)
INSERT INTO Responses (id, content, student_id, question_id)
VALUES ('88888888-8888-8888-8888-888888888881', 'Tak, tempo było idealne.', '77777777-7777-7777-7777-777777777771', '66666666-6666-6666-6666-666666666661');

INSERT INTO Responses (id, content, student_id, question_id)
VALUES ('88888888-8888-8888-8888-888888888882', 'Materiały były szczegółowe.', '77777777-7777-7777-7777-777777777772', '66666666-6666-6666-6666-666666666662');