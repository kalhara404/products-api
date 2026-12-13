package uk.ac.westminster.products_api.product;

import uk.ac.westminster.products_api.Discountable;

// physicalproduct is-A product that has to be picked
public class PhysicalProduct extends Product implements Discountable {
    private double weightKg;
    private String dimensions;
    private double discountedPrice;
    private double capped;

    public PhysicalProduct() {
    }

    public PhysicalProduct(Long id, String name, double price, double weightKg, String dimensions) {
        this.weightKg = weightKg;
        this.dimensions = dimensions;
    }

    public String getDimensions() {
        return dimensions;
    }

    public double getWeightKg() {
        return weightKg;
    }

    @Override //If a parent class has an abstract method,
    // the child class must override it if the child class is not abstract.
    public String getsummary() {
        return "physical" + getName() + "weight" + getWeightKg();
    }

    @Override
    public void applyDiscount(double rate) {
        capped = Math.min(rate, 0.20);
        discountedPrice = getPrice() * (1 - capped);

    }

    @Override
    public double getDiscountedPrice() {
        return 0;
    }
}
