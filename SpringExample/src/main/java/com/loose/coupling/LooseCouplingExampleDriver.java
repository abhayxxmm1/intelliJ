package com.loose.coupling;

public class LooseCouplingExampleDriver {

    public static void main(String[] args) {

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

