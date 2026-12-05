package com.doyoyknow.androidPRO.models;

public class QuestionModel {
    public String question;
    public String option1;
    public String option2;
    public String option3;
    public String option4;
    public String trueAnswer;

    public QuestionModel(String question, String option1, String option2, String option3, String option4, String trueAnswer) {
        this.question = question;
        this.option1 = option1;
        this.option2 = option2;
        this.option3 = option3;
        this.option4 = option4;
        this.trueAnswer = trueAnswer;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public void setOption1(String option1) {
        this.option1 = option1;
    }

    public void setOption2(String option2) {
        this.option2 = option2;
    }

    public void setOption3(String option3) {
        this.option3 = option3;
    }

    public void setOption4(String option4) {
        this.option4 = option4;
    }

    public void setTrueAnswer(String trueAnswer) {
        this.trueAnswer = trueAnswer;
    }
}
