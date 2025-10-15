package decorator;

import interfaces.Coffee;

public class CreamDecorator extends CoffeeDecorator {

    CreamDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public String getDescription() {
        return baseCoffee.getDescription() + ", cream";
    }

    @Override
    public Double getCost() {
        return baseCoffee.getCost() + 3;
    }
}
