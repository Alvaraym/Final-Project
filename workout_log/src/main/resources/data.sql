INSERT INTO user (first_name, last_name, email, phone) VALUES ('Joe', 'Moss', 'joemoss11@gmail.com', '480-145-1111');
INSERT INTO workout(user_id, workout_name, date, workout_duration) VALUES (1, 'Upper Body', '2026-03-05', 10 );
INSERT INTO exercise (exercise_name, exercise_duration) VALUES ('Bench Press', 2);
INSERT INTO workout_exercise (workout_id, exercise_id) VALUES (1, 1);

INSERT INTO USER (first_name, last_name, email, phone) VALUES ('Tanner', 'Michael', 'tannerm25@yahoo.com', '208-563-9586');
INSERT INTO workout (user_id, workout_name, date, workout_duration) VALUES (2, 'Lower Body', '2026-03-05', 15);
INSERT INTO exercise (exercise_name, exercise_duration) VALUES ('Squats', 5);
INSERT INTO workout_exercise (workout_id, exercise_id) VALUES (2, 2);
