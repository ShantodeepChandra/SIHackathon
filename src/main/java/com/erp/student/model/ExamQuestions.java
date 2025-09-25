package com.erp.student.model;

import jakarta.persistence.*;

@Entity
@Table(name="exam_questions")
public class ExamQuestions {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long questionId;

    private Long examId;

    @Column(columnDefinition="TEXT")
    private String questionText;

    @Enumerated(EnumType.STRING)
    private Type questionType;

    private Integer maxMarks;

    public enum Type { MCQ, Subjective }

	public Long getQuestionId() {
		return questionId;
	}

	public void setQuestionId(Long questionId) {
		this.questionId = questionId;
	}

	public Long getExamId() {
		return examId;
	}

	public void setExamId(Long examId) {
		this.examId = examId;
	}

	public String getQuestionText() {
		return questionText;
	}

	public void setQuestionText(String questionText) {
		this.questionText = questionText;
	}

	public Type getQuestionType() {
		return questionType;
	}

	public void setQuestionType(Type questionType) {
		this.questionType = questionType;
	}

	public Integer getMaxMarks() {
		return maxMarks;
	}

	public void setMaxMarks(Integer maxMarks) {
		this.maxMarks = maxMarks;
	}

}
