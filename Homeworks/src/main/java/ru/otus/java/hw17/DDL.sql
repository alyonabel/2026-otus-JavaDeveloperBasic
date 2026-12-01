CREATE TABLE question (
             id INT PRIMARY KEY,  text_question VARCHAR(255) NOT NULL,  answer1 VARCHAR(100) NOT NULL, answer2 VARCHAR(100) NOT NULL, answer3 VARCHAR(100), answer4 VARCHAR(100), answer5 VARCHAR(100),

             right_answer INT NOT NULL CHECK (right_answer BETWEEN 1 AND 5),
                   CHECK (
                       CASE right_answer
                       WHEN 1 THEN answer1 IS NOT NULL
                       WHEN 2 THEN answer1 IS NOT NULL
                       WHEN 3 THEN answer1 IS NOT NULL
                       WHEN 4 THEN answer1 IS NOT NULL
                       WHEN 5 THEN answer1 IS NOT NULL
                       ELSE FALSE
                   END
                         )
                       );