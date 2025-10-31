package org.example;

public class Lifecycle
{
      private double price;

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
    public Lifecycle(){
        super();
    }

    @Override
    public String toString() {
        return "Lifecycle{" + "price=" + price + '}';
    }
}
