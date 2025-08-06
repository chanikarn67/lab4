package com.example.lab3;
import java.time.LocalDate;
public abstract class Note {
    //Attribute
    protected String title;
    String createdDate;
    //  String context;

    //getter method
    public String getTexContent(){
        return title;
    }

    //setter method
    void setTexContent(String inputText){
        this.title = inputText;
    }

    abstract void display();

    // System.out.println(title);
    // System.out.println(context);
    //  System.out.println(createdDate);


}