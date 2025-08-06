package com.example.lab3;

import java.util.List;

class ChecklistUser extends User{
    List<String> stuDentID;
    //getter method
    public List<String> getstuDentID(){
        return stuDentID;

    }



    //setter method
    public void setstuDentID(List<String> inputID){
        this.stuDentID =stuDentID ;

    }

    //mrthod
    public String getSummary(){
        return name+":("+stuDentID+")";



    }




}
