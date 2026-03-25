package car.ex.dependency.injection;

public class Car {

    private Specification specification;

    public Car(Specification specification) {
        this.specification = specification;
    }

    public void displayCar(){
        System.out.println("Car Details -> " + specification.toString());
    }
}
