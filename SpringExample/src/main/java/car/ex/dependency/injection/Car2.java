package car.ex.dependency.injection;

public class Car2 {

    private Specification specification;


    public void setSpecification(Specification specification) {
        this.specification = specification;
    }

    public void displayCar(){
        System.out.println("Car Details -> " + specification.toString());
    }
}
