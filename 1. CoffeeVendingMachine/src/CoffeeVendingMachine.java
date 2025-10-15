import enums.CoffeeType;
import enums.ToppingType;
import interfaces.MachineState;

public class CoffeeVendingMachine {
    private MachineState machineState;

    public void selectCoffee(CoffeeType coffeeType) {
        machineState.selectCoffee(coffeeType);
    }

    public void selectTopping(ToppingType toppingType) {
        machineState.selectTopping(toppingType);
    }

    public void insertMoney(Integer money) {
        machineState.insertMoney(money);
    }

    public void dispense() {
        machineState.dispense();
    }


}

/*
    STATES
* 1. Select Coffee
* 2. Select Topping
* 3. Pay
* 4. Dispense



* */

/*
* This is a typical STATE MACHINE variant of problem where we have me maintaim state.
* 1. First decide states of vending machine
* 2. Write down key methods structure -> selectCoffee, selectTopping, insertMoney, dispense
* 3. Create ENUMS for coffeeType and toppings
* 4. Now define MachineVariables class (singleton) which will store inputs of user like coffeeSelected and amount of money inserted.
* 5. Define MachineState interface with key methods implement it to create concrete state class like IdleState, CoffeeSelectedState, MoneyInsertedState etc.
* 6. Now create custom exceptions which will raise when eg - insertMoney will be called without selecting coffee.
* 7. Now in respective state define methods. throw expection when that method is not allowed in order of operations else set the MachineVariables fields.
* 8. In last state when dispensing create coffe of selected coffee type and if any topping selected then use decorator pattern to generate new decorated coffee.
* 8. Now if you need any new feature like Reciept Generations etc then in main class create Map<Integer, Reciept> which will be DB of reciept agains its id. then write generateReciept method
*    which will generate reciept(create a Reciept class in entities) and store it in DB. Further you can move this revciept generation and storage in RecieptManager class and call
*    that class's generateReciept method with reciept data from CoffeeVendingMachine's generateReciept method.
* */


/*
* DECORATOR PATTERN:-
* Better explained in UDEMY Coding Minutes ->  LLD Course -> Decorator leture.
*
* Create a coffee interface which will have the getCost and getDescription methods;
* Now we can create SimpleCoffee, CreamCoffee, SugarCoffee, CreamSugarCOffe, ButterCoffee etc. just by implementing base coffee intrface but
* this approach has downside that if we have 1000 of toppings then we will have 100000 types of coffee with combination of topping.
* To handle this we will just create a simple coffee.
* Now to create more variant we will have a Decorator class like CaramelDecorator, SugarDecorator which will take a Coffee instance in constructor and represent coffee topped with those toppings.
* These decorator class will store the instance of coffee which they took in constructor in a field and upon calling methods they will call stored instance method + extra things they want to add.
*
* Create a base coffee interface with two method getDescription and getCost which will be implemented by SimpleCoffee and AbstractCoffeeDecorator.
* Create abstract decorator with feild as "Coffee baseCoffee" and methods of Coffee interface.
* */


/*
* Here for Toppings Type we have created ENUMS. But there are two problems
* a. If we need to add more topping type we have to go to enum file and edit it. XXX
* b. We have several topping defined in Enum file but what about their cost. where are they defined?
*
* To Address this create a base ToppingType class with name and cost as their fields. For creating caramel just extend the base class and
* create new class called CaramelTopping extends ToppingType and define the name and cost.
* In this way we can create as many file as we want without touchin the existing toppingtype files
* and also store info in them.
* */