package com.portugues.app.model;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Message {

    public enum From { ME, OTHER, SYSTEM }

    private long   id;
    private From   from;
    private String text;
    private String time;

    public Message() {}

    public Message(long id, From from, String text) {
        this.id   = id;
        this.from = from;
        this.text = text;
        this.time = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm"));
    }

    // ── Getters & Setters ─────────────────────────────────────────────────────

    public long   getId()   { return id; }
    public void   setId(long id) { this.id = id; }

    public From   getFrom() { return from; }
    public void   setFrom(From from) { this.from = from; }

    public String getText() { return text; }
    public void   setText(String text) { this.text = text; }

    public String getTime() { return time; }
    public void   setTime(String time) { this.time = time; }
}
