package com.doyoyknow.androidPRO.models;

public class InfoModel {
    public int id;
    public String img;
    public String title;
    public String shortDesc;
    public String desc;
    // optional
    public String date;
    public String url;

    public InfoModel(int id, String img, String title, String shortDesc, String desc, String date, String url) {
        this.id = id;
        this.img = img;
        this.title = title;
        this.shortDesc = shortDesc;
        this.desc = desc;
        this.date = date;
        this.url = url;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setImg(String img) {
        this.img = img;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setShortDesc(String shortDesc) {
        this.shortDesc = shortDesc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public void setUrl(String url) {
        this.url = url;
    }
}
