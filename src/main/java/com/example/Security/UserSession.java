package com.example.Security;

public class UserSession {

    private boolean authenticated;
    private String username;
    private String role;

    public UserSession() {
        this.authenticated = false;
    }

    public boolean isAuthenticated() {
        return authenticated;
    }

    public void setAuthenticated(boolean authenticated) {
        this.authenticated = authenticated;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    @Override
    public String toString() {
        return "UserSession{" +
                "authenticated=" + authenticated +
                ", username='" + username + '\'' +
                ", role='" + role + '\'' +
                '}';
    }
}