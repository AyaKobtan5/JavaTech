package org.example.ayajavatec;

public class UserData {
    public static String email;
    public static String password;
    public static String name;
    public static String lName;

    public static String address;
    public static String phone;
    public static int id;

    public UserData(int id, String email, String password, String name,String lName, String address, String phone) {
        this.email = email;
        this.password = password;
        this.name = name;
        this.address = address;
        this.phone = phone;
        this.lName = lName;
        this.id = id;
    }

    public UserData(UserData user) {
        this.email = user.email;
        this.password = user.password;
        this.name = user.name;
        this.address = user.address;
        this.phone = user.phone;
        this.lName = user.lName;
    }


}


