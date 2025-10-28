package com.example.listaaa;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView usersRecyclerView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        usersRecyclerView = findViewById(R.id.usersRecyclerView);

        usersRecyclerView.setLayoutManager(new GridLayoutManager(this, 2));

        List<User> users = new ArrayList<>();
        users.add(new User("Jan", "Kowalski", R.drawable.ic_user1));
        users.add(new User("Anna", "Nowak", R.drawable.ic_user2));
        users.add(new User("Piotr", "Wiśniewski", R.drawable.ic_user3));
        users.add(new User("Kasia", "Zielińska", R.drawable.ic_user4));
        users.add(new User("Marek", "Lewandowski", R.drawable.ic_user1));
        users.add(new User("Ola", "Wójcik", R.drawable.ic_user2));
        users.add(new User("Tomasz", "Kaczmarek", R.drawable.ic_user3));
        users.add(new User("Magda", "Mazur", R.drawable.ic_user4));
        users.add(new User("Adam", "Duda", R.drawable.ic_user1));
        users.add(new User("Ewa", "Lis", R.drawable.ic_user2));

        UserAdapter adapter = new UserAdapter(this, users);
        usersRecyclerView.setAdapter(adapter);
    }
}
