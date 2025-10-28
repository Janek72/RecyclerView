package com.example.listaaa;

public class User {
    private String firstName;
    private String lastName;
    private int avatarResId;

    public User(String firstName, String lastName, int avatarResId) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.avatarResId = avatarResId;
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }

    public int getAvatarResId() {
        return avatarResId;
    }
}
