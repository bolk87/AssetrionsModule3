package utils;

import model.EmployeeRequest;

public class TestDataGenerator {

    public static EmployeeRequest generateValidEmployeeRequest() {
        EmployeeRequest request = new EmployeeRequest();
        request.setName("Test Employee " + System.currentTimeMillis());
        request.setPosition("QA");
        request.setSurname("Bolkunova");
        request.setCity("Forth Worth");
        return request;
    }

    public static EmployeeRequest generateInvalidEmployeeRequest() {
        EmployeeRequest request = new EmployeeRequest();
        // Пустые обязательные поля
        request.setName("");
        request.setPosition("");
        request.setSurname("");
        request.setCity("");
        return request;
    }
}