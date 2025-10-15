package decorator;

import interfaces.Coffee;

public abstract class CoffeeDecorator implements Coffee {

    Coffee baseCoffee;

    CoffeeDecorator(Coffee coffee) {
        this.baseCoffee = coffee;
    }

    // rest method will be implemented later in concrete classes.
}
