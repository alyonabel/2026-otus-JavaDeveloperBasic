CREATE TABLE test (
    test_id INT PRIMARY KEY,
    title_test VARCHAR(255) NOT NULL
);

CREATE TABLE question (
    id INT PRIMARY KEY,
    text_question VARCHAR(255) NOT NULL
);

CREATE TABLE test_questions (
    test_id INT REFERENCES test(test_id),
    question_id INT REFERENCES question(id),
    PRIMARY KEY (test_id, question_id)
);

CREATE TABLE answer (
    id INT PRIMARY KEY,
    question_id INT NOT NULL REFERENCES question(id),
    text_answer VARCHAR(100) NOT NULL,
    is_correct BOOLEAN NOT NULL DEFAULT FALSE,
    position INT NOT NULL CHECK (position BETWEEN 1 AND 5),
    UNIQUE (question_id, position)
);

CREATE UNIQUE INDEX uq_correct_answer
ON answer (question_id)
WHERE is_correct = TRUE;