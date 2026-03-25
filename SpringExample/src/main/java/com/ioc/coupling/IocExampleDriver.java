package com.ioc.coupling;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class IocExampleDriver {

    public static void main(String[] args) {

        ApplicationContext context1 = new ClassPathXmlApplicationContext("applicationIocLooseCouplingEx.xml");
        UserManager userManager1 = (UserManager) context1.getBean("userManagerWithNewDBProvider");
        UserManager userManager2 = (UserManager) context1.getBean("userManagerWithUserDataBaseProvider");
        UserManager userManager3 = (UserManager) context1.getBean("userManagerWithWebSerrviceDataProvider");
        System.out.println(userManager1.getUserInfo());
        System.out.println(userManager2.getUserInfo());
        System.out.println(userManager3.getUserInfo());

        System.out.println();
        System.out.println();
        System.out.println();

        UserDataProvider dbProvider = new UserDataBaseProvider();
        UserManager userManagerWithDB = new UserManager(dbProvider);
        System.out.println(userManagerWithDB.getUserInfo());


        UserDataProvider webServiceProvider =  new WebServiceDataProvider();
        UserManager userManagerWithWS = new UserManager(webServiceProvider);
        System.out.println(userManagerWithWS.getUserInfo());

        UserDataProvider newDBProvider = new NewDataBaseProvider();
        UserManager userManagerWithNewDB = new UserManager(newDBProvider);
        System.out.println(userManagerWithNewDB.getUserInfo());
    }
}

