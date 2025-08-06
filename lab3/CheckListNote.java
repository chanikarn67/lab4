package com.example.lab3;

import java.util.List;

class ChecklistNote extends Note{
    //Attribute
    List<String> itemList;
    private String CheckListNote;

    //getter method
    public String getTexContent(){
        return CheckListNote;
    }

    //setter method
    void setTexContent(String inputText){
        this.CheckListNote = inputText;
    }

    //method
    @Override
    void display() {
        System.out.println(title);
        System.out.println(itemList);
        System.out.println("Date:"+ createdDate);
    }
}