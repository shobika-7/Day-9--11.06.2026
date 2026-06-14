package com.example.coffeeorder;

public class coffeemodel {

    private String customerName;
    private String coffeeType;
    private int  Id;

    // Getter
    public String getCustomerName() {
        return customerName;
    }

    public String getCoffeeType() {
        return coffeeType;
    }

    // Setter
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setCoffeeType(String coffeeType) {
        this.coffeeType = coffeeType;
    }

    public int getId(){
        return Id;
    }
    public void setId(int Id){
        this.Id=Id;
    }

}