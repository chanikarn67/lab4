package com.example.lab3;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    public static void main(String[] args) {
        /*Note note1 = new Note();
        User user1 = new User();

        note1.title="Last day";
        note1.createdDate =180768;
        note1.context="CodingOOPclass";
        user1.name = "chanikarnpongkun";
        user1.Birthday=27052548;

         */
        TextNote textNote1 = new TextNote();
        textNote1.title = "OOP homework ";
        //textNote1.texContent = "Do Lab4 and sent in the Google classroom";
        textNote1.setTexContent("Do Lab4 and sent in the Google classroom");
        textNote1.createdDate = "16 June 2025";
        textNote1.display();

        // note1.getSmmary();
        //  user1.take_note();
    }

}