import enums.CoffeeType;
import enums.ToppingType;
import exceptions.WrongSelectionException;
import interfaces.MachineState;

public class StateCoffeeSelected implements MachineState {

    @Override
    public void selectCoffee(CoffeeType coffeeType) {
        throw new WrongSelectionException("Please select toppings");
    }

    @Override
    public void selectTopping(ToppingType toppingType) {
        MachineVariables.getInstance().setToppingTypeSelected(toppingType);
    }

    @Override
    public void insertMoney(Integer money) {
        throw new WrongSelectionException("Please select toppings");
    }

    @Override
    public void dispense() {
        throw new WrongSelectionException("Please select toppings");
    }
}
