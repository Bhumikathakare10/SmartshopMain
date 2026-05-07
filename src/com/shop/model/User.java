package com.shop.model;


public class User {

    private int id;
    private String username;
    private String password;

    // NEW FIELDS (added for SMART SHOP)
    private String mobile;
    private String city;
    private String pincode;

    // ================= ID =================
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    // ================= USERNAME =================
    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    // ================= PASSWORD =================
    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    // ================= MOBILE =================
    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    // ================= CITY =================
    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    // ================= PINCODE =================
    public String getPincode() {
        return pincode;
    }

    public void setPincode(String pincode) {
        this.pincode = pincode;
    }
}
