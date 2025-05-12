package com.interlink.model;

public class User {
    private Long id;
    private String firstName;
    private String surname;
    private String email;
    private String password;
    private NamibiaRegion region;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public NamibiaRegion getRegion() { return region; }
    public void setRegion(NamibiaRegion region) { this.region = region; }
}
