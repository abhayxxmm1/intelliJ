package com.ioc.coupling;

public class NewDataBaseProvider implements UserDataProvider {
    @Override
    public String getUserDetails() {
        return "Details from the new DataBase";
    }
}
