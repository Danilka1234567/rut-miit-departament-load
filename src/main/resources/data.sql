-- Пользователи с ролью ADMIN (5 пользователей)
INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('ADMIN', 'admin.ivanov@university.edu', 'Иванов Иван Иванович', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79001000001', 'APPROVED', NULL)
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('ADMIN', 'admin.petrova@university.edu', 'Петрова Мария Сергеевна', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79001000002', 'APPROVED', NULL)
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('ADMIN', 'admin.sidorov@university.edu', 'Сидоров Алексей Петрович', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79001000003', 'APPROVED', NULL)
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('ADMIN', 'admin.kozlova@university.edu', 'Козлова Елена Владимировна', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79001000004', 'APPROVED', NULL)
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('ADMIN', 'admin.novikov@university.edu', 'Новиков Дмитрий Александрович', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79001000005', 'APPROVED', NULL)
ON CONFLICT (email) DO NOTHING;

-- Пользователи с ролью DEAN (10 пользователей)
INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('DEAN', 'dean.smirnov@university.edu', 'Смирнов Владимир Николаевич', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79002000001', 'APPROVED', NULL)
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('DEAN', 'dean.volkova@university.edu', 'Волкова Анна Игоревна', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79002000002', 'APPROVED', NULL)
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('DEAN', 'dean.lebedev@university.edu', 'Лебедев Сергей Михайлович', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79002000003', 'APPROVED', NULL)
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('DEAN', 'dean.kuznetsova@university.edu', 'Кузнецова Ольга Дмитриевна', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79002000004', 'APPROVED', NULL)
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('DEAN', 'dean.popov@university.edu', 'Попов Андрей Викторович', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79002000005', 'APPROVED', NULL)
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('DEAN', 'dean.sokolova@university.edu', 'Соколова Татьяна Александровна', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79002000006', 'APPROVED', NULL)
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('DEAN', 'dean.mikhailov@university.edu', 'Михайлов Павел Сергеевич', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79002000007', 'APPROVED', NULL)
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('DEAN', 'dean.fedorova@university.edu', 'Федорова Наталья Ивановна', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79002000008', 'APPROVED', NULL)
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('DEAN', 'dean.morozov@university.edu', 'Морозов Игорь Петрович', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79002000009', 'APPROVED', NULL)
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('DEAN', 'dean.vasilieva@university.edu', 'Васильева Светлана Николаевна', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79002000010', 'APPROVED', NULL)
ON CONFLICT (email) DO NOTHING;

-- Пользователи с ролью UMR (10 пользователей)
INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('UMR', 'umr.zaitsev@university.edu', 'Зайцев Максим Андреевич', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79003000001', 'APPROVED', NULL)
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('UMR', 'umr.pavlova@university.edu', 'Павлова Ирина Сергеевна', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79003000002', 'APPROVED', NULL)
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('UMR', 'umr.semenov@university.edu', 'Семенов Артем Владимирович', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79003000003', 'APPROVED', NULL)
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('UMR', 'umr.golubeva@university.edu', 'Голубева Екатерина Александровна', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79003000004', 'APPROVED', NULL)
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('UMR', 'umr.vinogradov@university.edu', 'Виноградов Денис Игоревич', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79003000005', 'APPROVED', NULL)
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('UMR', 'umr.bogdanova@university.edu', 'Богданова Марина Павловна', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79003000006', 'APPROVED', NULL)
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('UMR', 'umr.vorobiev@university.edu', 'Воробьев Константин Олегович', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79003000007', 'APPROVED', NULL)
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('UMR', 'umr.frolova@university.edu', 'Фролова Юлия Дмитриевна', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79003000008', 'APPROVED', NULL)
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('UMR', 'umr.belyaev@university.edu', 'Беляев Роман Сергеевич', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79003000009', 'APPROVED', NULL)
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('UMR', 'umr.tarasova@university.edu', 'Тарасова Оксана Викторовна', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79003000010', 'APPROVED', NULL)
ON CONFLICT (email) DO NOTHING;

-- Пользователи с ролью TEACHER (75 пользователей с позициями)
-- ASSISTANT (15 пользователей)
INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.assistant1@university.edu', 'Комаров Алексей Николаевич', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79004000001', 'APPROVED', 'ASSISTANT')
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.assistant2@university.edu', 'Орлова Дарья Сергеевна', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79004000002', 'APPROVED', 'ASSISTANT')
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.assistant3@university.edu', 'Киселев Михаил Петрович', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79004000003', 'APPROVED', 'ASSISTANT')
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.assistant4@university.edu', 'Макарова Анастасия Ивановна', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79004000004', 'APPROVED', 'ASSISTANT')
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.assistant5@university.edu', 'Ильин Виктор Александрович', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79004000005', 'APPROVED', 'ASSISTANT')
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.assistant6@university.edu', 'Гусева Полина Дмитриевна', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79004000006', 'APPROVED', 'ASSISTANT')
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.assistant7@university.edu', 'Титов Евгений Сергеевич', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79004000007', 'APPROVED', 'ASSISTANT')
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.assistant8@university.edu', 'Кузьмина Валерия Павловна', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79004000008', 'APPROVED', 'ASSISTANT')
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.assistant9@university.edu', 'Юдин Артур Владимирович', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79004000009', 'APPROVED', 'ASSISTANT')
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.assistant10@university.edu', 'Лазарева Ксения Игоревна', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79004000010', 'APPROVED', 'ASSISTANT')
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.assistant11@university.edu', 'Романов Глеб Алексеевич', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79004000011', 'APPROVED', 'ASSISTANT')
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.assistant12@university.edu', 'Ефимова Алиса Михайловна', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79004000012', 'APPROVED', 'ASSISTANT')
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.assistant13@university.edu', 'Данилов Тимур Сергеевич', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79004000013', 'APPROVED', 'ASSISTANT')
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.assistant14@university.edu', 'Андреева София Александровна', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79004000014', 'APPROVED', 'ASSISTANT')
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.assistant15@university.edu', 'Марков Никита Дмитриевич', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79004000015', 'APPROVED', 'ASSISTANT')
ON CONFLICT (email) DO NOTHING;

-- LECTURER (15 пользователей)
INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.lecturer1@university.edu', 'Белов Станислав Игоревич', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79005000001', 'APPROVED', 'LECTURER')
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.lecturer2@university.edu', 'Николаева Вероника Сергеевна', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79005000002', 'APPROVED', 'LECTURER')
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.lecturer3@university.edu', 'Сергеев Владислав Петрович', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79005000003', 'APPROVED', 'LECTURER')
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.lecturer4@university.edu', 'Егорова Диана Александровна', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79005000004', 'APPROVED', 'LECTURER')
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.lecturer5@university.edu', 'Покровский Матвей Владимирович', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79005000005', 'APPROVED', 'LECTURER')
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.lecturer6@university.edu', 'Степанова Арина Игоревна', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79005000006', 'APPROVED', 'LECTURER')
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.lecturer7@university.edu', 'Орехов Кирилл Сергеевич', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79005000007', 'APPROVED', 'LECTURER')
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.lecturer8@university.edu', 'Жукова Елизавета Павловна', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79005000008', 'APPROVED', 'LECTURER')
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.lecturer9@university.edu', 'Баранов Ярослав Алексеевич', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79005000009', 'APPROVED', 'LECTURER')
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.lecturer10@university.edu', 'Суворова Маргарита Дмитриевна', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79005000010', 'APPROVED', 'LECTURER')
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.lecturer11@university.edu', 'Давыдов Всеволод Игоревич', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79005000011', 'APPROVED', 'LECTURER')
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.lecturer12@university.edu', 'Калинина Виктория Сергеевна', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79005000012', 'APPROVED', 'LECTURER')
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.lecturer13@university.edu', 'Громов Антон Петрович', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79005000013', 'APPROVED', 'LECTURER')
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.lecturer14@university.edu', 'Медведева Ульяна Александровна', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79005000014', 'APPROVED', 'LECTURER')
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.lecturer15@university.edu', 'Крылов Филипп Владимирович', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79005000015', 'APPROVED', 'LECTURER')
ON CONFLICT (email) DO NOTHING;

-- SENIOR_LECTURER (15 пользователей)
INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.senior1@university.edu', 'Назаров Борис Николаевич', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79006000001', 'APPROVED', 'SENIOR_LECTURER')
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.senior2@university.edu', 'Захарова Людмила Ивановна', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79006000002', 'APPROVED', 'SENIOR_LECTURER')
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.senior3@university.edu', 'Борисов Геннадий Петрович', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79006000003', 'APPROVED', 'SENIOR_LECTURER')
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.senior4@university.edu', 'Яковлева Раиса Сергеевна', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79006000004', 'APPROVED', 'SENIOR_LECTURER')
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.senior5@university.edu', 'Герасимов Леонид Александрович', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79006000005', 'APPROVED', 'SENIOR_LECTURER')
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.senior6@university.edu', 'Дмитриева Зинаида Павловна', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79006000006', 'APPROVED', 'SENIOR_LECTURER')
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.senior7@university.edu', 'Ермаков Валентин Игоревич', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79006000007', 'APPROVED', 'SENIOR_LECTURER')
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.senior8@university.edu', 'Блинова Тамара Дмитриевна', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79006000008', 'APPROVED', 'SENIOR_LECTURER')
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.senior9@university.edu', 'Дроздов Анатолий Сергеевич', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79006000009', 'APPROVED', 'SENIOR_LECTURER')
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.senior10@university.edu', 'Князева Галина Александровна', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79006000010', 'APPROVED', 'SENIOR_LECTURER')
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.senior11@university.edu', 'Савельев Юрий Петрович', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79006000011', 'APPROVED', 'SENIOR_LECTURER')
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.senior12@university.edu', 'Литвинова Надежда Ивановна', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79006000012', 'APPROVED', 'SENIOR_LECTURER')
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.senior13@university.edu', 'Панов Владимир Сергеевич', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79006000013', 'APPROVED', 'SENIOR_LECTURER')
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.senior14@university.edu', 'Шестакова Алла Петровна', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79006000014', 'APPROVED', 'SENIOR_LECTURER')
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.senior15@university.edu', 'Кондратьев Николай Александрович', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79006000015', 'APPROVED', 'SENIOR_LECTURER')
ON CONFLICT (email) DO NOTHING;

-- ASSOCIATE_PROFESSOR (15 пользователей)
INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.assoc1@university.edu', 'Григорьев Петр Иванович', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79007000001', 'APPROVED', 'ASSOCIATE_PROFESSOR')
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.assoc2@university.edu', 'Матвеева Лариса Сергеевна', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79007000002', 'APPROVED', 'ASSOCIATE_PROFESSOR')
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.assoc3@university.edu', 'Филиппов Александр Петрович', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79007000003', 'APPROVED', 'ASSOCIATE_PROFESSOR')
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.assoc4@university.edu', 'Исаева Вера Николаевна', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79007000004', 'APPROVED', 'ASSOCIATE_PROFESSOR')
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.assoc5@university.edu', 'Щербаков Михаил Сергеевич', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79007000005', 'APPROVED', 'ASSOCIATE_PROFESSOR')
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.assoc6@university.edu', 'Тихонова Жанна Александровна', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79007000006', 'APPROVED', 'ASSOCIATE_PROFESSOR')
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.assoc7@university.edu', 'Прохоров Дмитрий Иванович', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79007000007', 'APPROVED', 'ASSOCIATE_PROFESSOR')
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.assoc8@university.edu', 'Карпова Инна Петровна', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79007000008', 'APPROVED', 'ASSOCIATE_PROFESSOR')
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.assoc9@university.edu', 'Власов Сергей Николаевич', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79007000009', 'APPROVED', 'ASSOCIATE_PROFESSOR')
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.assoc10@university.edu', 'Соловьева Римма Ивановна', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79007000010', 'APPROVED', 'ASSOCIATE_PROFESSOR')
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.assoc11@university.edu', 'Абрамов Павел Сергеевич', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79007000011', 'APPROVED', 'ASSOCIATE_PROFESSOR')
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.assoc12@university.edu', 'Харитонова Елена Дмитриевна', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79007000012', 'APPROVED', 'ASSOCIATE_PROFESSOR')
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.assoc13@university.edu', 'Куликов Андрей Петрович', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79007000013', 'APPROVED', 'ASSOCIATE_PROFESSOR')
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.assoc14@university.edu', 'Максимова Татьяна Сергеевна', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79007000014', 'APPROVED', 'ASSOCIATE_PROFESSOR')
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.assoc15@university.edu', 'Осипов Виктор Иванович', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79007000015', 'APPROVED', 'ASSOCIATE_PROFESSOR')
ON CONFLICT (email) DO NOTHING;

-- FULL_PROFESSOR (15 пользователей)
INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.full1@university.edu', 'Логинов Владимир Петрович', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79008000001', 'APPROVED', 'FULL_PROFESSOR')
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.full2@university.edu', 'Фадеева Нина Александровна', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79008000002', 'APPROVED', 'FULL_PROFESSOR')
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.full3@university.edu', 'Мельников Борис Сергеевич', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79008000003', 'APPROVED', 'FULL_PROFESSOR')
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.full4@university.edu', 'Антонова Любовь Ивановна', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79008000004', 'APPROVED', 'FULL_PROFESSOR')
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.full5@university.edu', 'Савин Алексей Николаевич', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79008000005', 'APPROVED', 'FULL_PROFESSOR')
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.full6@university.edu', 'Ковалева Галина Петровна', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79008000006', 'APPROVED', 'FULL_PROFESSOR')
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.full7@university.edu', 'Терентьев Георгий Сергеевич', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79008000007', 'APPROVED', 'FULL_PROFESSOR')
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.full8@university.edu', 'Белоусова Валентина Ивановна', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79008000008', 'APPROVED', 'FULL_PROFESSOR')
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.full9@university.edu', 'Фомин Николай Петрович', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79008000009', 'APPROVED', 'FULL_PROFESSOR')
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.full10@university.edu', 'Чернова Светлана Александровна', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79008000010', 'APPROVED', 'FULL_PROFESSOR')
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.full11@university.edu', 'Владимиров Игорь Сергеевич', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79008000011', 'APPROVED', 'FULL_PROFESSOR')
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.full12@university.edu', 'Денисова Ирина Петровна', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79008000012', 'APPROVED', 'FULL_PROFESSOR')
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.full13@university.edu', 'Миронов Александр Николаевич', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79008000013', 'APPROVED', 'FULL_PROFESSOR')
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.full14@university.edu', 'Ларионова Мария Сергеевна', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79008000014', 'APPROVED', 'FULL_PROFESSOR')
ON CONFLICT (email) DO NOTHING;

INSERT INTO employees (role, email, full_name, password_hash, phone_number, status, position) VALUES
('TEACHER', 'teacher.full15@university.edu', 'Шульц Петр Иванович', '$2a$10$J7alXoOp3ZLaJphHC5dR2OS9sj.4K3soFfMfvE0l36VTd3/K3n7cC', '+79008000015', 'APPROVED', 'FULL_PROFESSOR')
ON CONFLICT (email) DO NOTHING;


-- 1. Дискретная математика и математическая логика
INSERT INTO disciplines (name, semester, lecture_hours, practice_hours, lab_hours, teacher_id, discipline_id)
SELECT 'Дискретная математика и математическая логика', '2026-1', 34, 34, 0, NULL, NULL
WHERE NOT EXISTS (
    SELECT 1 FROM disciplines WHERE name = 'Дискретная математика и математическая логика' AND semester = '2026-1'
);

-- 2. Проектная деятельность
INSERT INTO disciplines (name, semester, lecture_hours, practice_hours, lab_hours, teacher_id, discipline_id)
SELECT 'Проектная деятельность', '2026-1', 0, 34, 0, NULL, NULL
WHERE NOT EXISTS (
    SELECT 1 FROM disciplines WHERE name = 'Проектная деятельность' AND semester = '2026-1'
);

-- 3. Правовая культура
INSERT INTO disciplines (name, semester, lecture_hours, practice_hours, lab_hours, teacher_id, discipline_id)
SELECT 'Правовая культура', '2026-1', 16, 18, 0, NULL, NULL
WHERE NOT EXISTS (
    SELECT 1 FROM disciplines WHERE name = 'Правовая культура' AND semester = '2026-1'
);

-- 4. Математика
INSERT INTO disciplines (name, semester, lecture_hours, practice_hours, lab_hours, teacher_id, discipline_id)
SELECT 'Математика', '2026-1', 32, 34, 0, NULL, NULL
WHERE NOT EXISTS (
    SELECT 1 FROM disciplines WHERE name = 'Математика' AND semester = '2026-1'
);

-- 5. Физика
INSERT INTO disciplines (name, semester, lecture_hours, practice_hours, lab_hours, teacher_id, discipline_id)
SELECT 'Физика', '2026-1', 32, 16, 34, NULL, NULL
WHERE NOT EXISTS (
    SELECT 1 FROM disciplines WHERE name = 'Физика' AND semester = '2026-1'
);

-- 6. Основы информационной безопасности
INSERT INTO disciplines (name, semester, lecture_hours, practice_hours, lab_hours, teacher_id, discipline_id)
SELECT 'Основы информационной безопасности', '2026-1', 32, 0, 34, NULL, NULL
WHERE NOT EXISTS (
    SELECT 1 FROM disciplines WHERE name = 'Основы информационной безопасности' AND semester = '2026-1'
);

-- 7. Технологии программирования
INSERT INTO disciplines (name, semester, lecture_hours, practice_hours, lab_hours, teacher_id, discipline_id)
SELECT 'Технологии программирования', '2026-1', 32, 0, 34, NULL, NULL
WHERE NOT EXISTS (
    SELECT 1 FROM disciplines WHERE name = 'Технологии программирования' AND semester = '2026-1'
);

-- 8. Единая транспортная система
INSERT INTO disciplines (name, semester, lecture_hours, practice_hours, lab_hours, teacher_id, discipline_id)
SELECT 'Единая транспортная система', '2026-1', 16, 0, 0, NULL, NULL
WHERE NOT EXISTS (
    SELECT 1 FROM disciplines WHERE name = 'Единая транспортная система' AND semester = '2026-1'
);

-- 9. Иностранный язык
INSERT INTO disciplines (name, semester, lecture_hours, practice_hours, lab_hours, teacher_id, discipline_id)
SELECT 'Иностранный язык', '2026-1', 0, 34, 0, NULL, NULL
WHERE NOT EXISTS (
    SELECT 1 FROM disciplines WHERE name = 'Иностранный язык' AND semester = '2026-1'
);