package classes_exercises.v2.exercise4;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

public class Question {
    private UUID id;
    private LocalDateTime createdAt;
    private String questionText;
    private String answer;

    public Question(String questionText) {
        this.id = UUID.randomUUID();
        this.createdAt = LocalDateTime.now();
        this.questionText = questionText;
    }

    public UUID getId() {
        return id;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public String getQuestionText() {
        return questionText;
    }

    public String getAnswer() {
        return answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }


}
