package com.doyoyknow.androidPRO.models;

public class ResultModel {
    public int num;
    public boolean skip;
    public boolean result;
    public String q;
    public String falseOption;
    public String trueOption;

    public ResultModel(int num, boolean skip, boolean result, String q, String falseOption, String trueOption) {
        this.num = num;
        this.skip = skip;
        this.result = result;
        this.q = q;
        this.falseOption = falseOption;
        this.trueOption = trueOption;
    }

    public void setNum(int num) {
        this.num = num;
    }

    public void setSkip(boolean skip) {
        this.skip = skip;
    }

    public void setResult(boolean result) {
        this.result = result;
    }

    public void setQ(String q) {
        this.q = q;
    }

    public void setFalseOption(String falseOption) {
        this.falseOption = falseOption;
    }

    public void setTrueOption(String trueOption) {
        this.trueOption = trueOption;
    }
}
