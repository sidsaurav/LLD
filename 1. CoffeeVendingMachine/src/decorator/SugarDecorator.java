package decorator;

import interfaces.Coffee;

public class SugarDecorator extends CoffeeDecorator {
    SugarDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public String getDescription() {
        return baseCoffee.getDescription() + ", sugar";
    }

    @Override
    public Double getCost() {
        return baseCoffee.getCost() + 2;
    }
}
