package com.erp.student.model;

import jakarta.persistence.*;

@Entity
@Table(name="contest_questions")
public class ContestQuestions {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long questionId;

    private Long contestId;

    @Column(columnDefinition="TEXT")
    private String questionText;

    private String difficulty; // Medium, Hard
    @Column(columnDefinition="JSON")
    private String options;
    private String correctAnswer;
	public Long getQuestionId() {
		return questionId;
	}
	public void setQuestionId(Long questionId) {
		this.questionId = questionId;
	}
	public Long getContestId() {
		return contestId;
	}
	public void setContestId(Long contestId) {
		this.contestId = contestId;
	}
	public String getQuestionText() {
		return questionText;
	}
	public void setQuestionText(String questionText) {
		this.questionText = questionText;
	}
	public String getDifficulty() {
		return difficulty;
	}
	public void setDifficulty(String difficulty) {
		this.difficulty = difficulty;
	}
	public String getOptions() {
		return options;
	}
	public void setOptions(String options) {
		this.options = options;
	}
	public String getCorrectAnswer() {
		return correctAnswer;
	}
	public void setCorrectAnswer(String correctAnswer) {
		this.correctAnswer = correctAnswer;
	}

    
}
