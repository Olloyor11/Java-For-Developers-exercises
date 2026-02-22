package classes_exercises.v2.exercise4;

import java.time.LocalDateTime;
import java.util.UUID;

public class Questionnaire {
    private UUID id;
    private String title;
    private static Question[] questions;
    private LocalDateTime createdAt;
    private int questionCount;
    static {
        questions = new Question[]{
                new Question("What is the difference between a class and an object?"),
                new Question("What does the static keyword mean in Java?"),
                new Question("What is the difference between an array and an ArrayList?"),
                new Question("What is a constructor and why do we use it?"),
                new Question("What is the difference between private and public?"),
                new Question("What does the this keyword mean in Java?"),
                new Question("What is inheritance in Java?"),
                new Question("What is the difference between == and .equals()?"),
                new Question("What is a NullPointerException and when does it occur?"),
                new Question("What is the difference between LocalDate and LocalDateTime?"),
        };
    }


    public Questionnaire(String title) {
        this.id = UUID.randomUUID();
        this.title = title;
        this.questions = new Question[10];
        this.createdAt = LocalDateTime.now();
        this.questionCount = 0;
    }



    public String getTitle() {
        return title;
    }

    public Question[] getQuestions() {
        return questions;
    }

    public int getQuestionCount() {
        return questionCount;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void addQuestion(Question question) {
        if (questionCount == questions.length) {
            Question[] temp = new Question[questions.length * 2];
            for (int i = 0; i < questions.length; i++) {
                temp[i] = questions[i];
            }
            questions = temp;
        }

        questions[questionCount] = question;
        questionCount++;


    }
}

