package kz.iitu.university.dto;

public class CourseRequest {
    private String title;
    private Integer credits;

    public String getTitle()          { return title; }
    public void setTitle(String t)    { this.title = t; }

    public Integer getCredits()       { return credits; }
    public void setCredits(Integer c) { this.credits = c; }
}