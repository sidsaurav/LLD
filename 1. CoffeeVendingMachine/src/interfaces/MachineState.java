package interfaces;

import enums.CoffeeType;
import enums.ToppingType;

public interface MachineState {

    public void selectCoffee(CoffeeType coffeeType);

    public void selectTopping(ToppingType toppingType);

    public void insertMoney(Integer money);

    public void dispense();

}
