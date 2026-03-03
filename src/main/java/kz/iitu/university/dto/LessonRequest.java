package kz.iitu.university.dto;

public class LessonRequest {
    private String topic;
    private Integer duration;

    public String getTopic()           { return topic; }
    public void setTopic(String t)     { this.topic = t; }

    public Integer getDuration()       { return duration; }
    public void setDuration(Integer d) { this.duration = d; }
}