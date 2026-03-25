package car.ex.dependency.injection;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class AppDriver{

    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationConstructorInjection.xml");
        Car djConstructor = (Car) context.getBean("myCar");
        djConstructor.displayCar();

        ApplicationContext context2 = new ClassPathXmlApplicationContext("applicationSetterInjection.xml");
        Car2 djSetter = (Car2) context2.getBean("myCar");
        djSetter.displayCar();

    }
}
