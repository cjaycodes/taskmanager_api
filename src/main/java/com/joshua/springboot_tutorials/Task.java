package com.joshua.springboot_tutorials;

public class Task {
    private Long id;
    private  String title;
    private boolean done;

    public Task(){}

    public Long getId(){return id;}
    public Long setId(Long id){return this.id = id;}

    public String getTitle(){return title;}
    public String setTitle(String title){return this.title = title;}

    public boolean getDone(){return done;}
    public boolean isDone(boolean done ){return this.done = done;}
}
