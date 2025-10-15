import enums.CoffeeType;
import enums.ToppingType;
import exceptions.WrongSelectionException;
import interfaces.MachineState;

public class StateIdle implements MachineState {

    @Override
    public void selectCoffee(CoffeeType coffeeType) {
        MachineVariables.getInstance().setCoffeeTypeSelected(coffeeType);
    }

    @Override
    public void selectTopping(ToppingType toppingType) {
        throw new WrongSelectionException("Please select coffee first");
    }

    @Override
    public void insertMoney(Integer money) {
        throw new WrongSelectionException("Please select coffee first");
    }

    @Override
    public void dispense() {
        throw new WrongSelectionException("Please select coffee first");
    }
}
