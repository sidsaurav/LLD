package decorator;

import interfaces.Coffee;

public class BaseCoffee implements Coffee {

    @Override
    public String getDescription() {
        return "This is a coffee";
    }

    @Override
    public Double getCost() {
        return 5D;
    }
}