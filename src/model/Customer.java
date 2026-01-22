package model;

public class Customer {
    private int id;
    private String name;
    private String phoneno;
    private String address;

    // GETTERS
    public int getId(){

        return id;
    }

    public String getName() {

        return name;
    }

    public String getPhoneNo() {

        return phoneno;
    }

    public String getAddress() {

        return address;
    }

    // SETTERS
    public void setId(int id) {

        this.id = id;
    }

    public void setName(String name) {

        this.name = name;
    }

    public void setPhoneNo(String text) {

        this.phoneno = text;
    }

    public void setAddress(String text) {

        this.address = text;
    }
}
