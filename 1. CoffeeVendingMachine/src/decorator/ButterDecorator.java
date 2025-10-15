package decorator;

import interfaces.Coffee;

public class ButterDecorator extends CoffeeDecorator {

    ButterDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public String getDescription() {
        return baseCoffee.getDescription() + ", butter";
    }

    @Override
    public Double getCost() {
        return baseCoffee.getCost() + 0.5;
    }
}
