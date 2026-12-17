package com.itheima.bean;

public class User {
    private final String id;
    private final String username;
    private final String password;
    private int attemptsLeft = 3;

    public User(String id, String username, String password) {
        this.id = id;
        this.username = username;
        this.password = password;
    }

    public String getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public int getAttemptsLeft() {
        return attemptsLeft;
    }

    public boolean isLocked() {
        return attemptsLeft == 0;
    }

    public boolean checkPassword(String input) {
        if (isLocked()) {
            return false;
        }
        if (password.equals(input)) {
            attemptsLeft = 3;
            return true;
        }
        attemptsLeft--;
        return false;
    }
}
