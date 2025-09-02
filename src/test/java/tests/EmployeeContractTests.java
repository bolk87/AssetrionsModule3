package tests;

import api.BaseApiTest;
import api.EmployeeApi;
import db.EmployeeRepository;
import io.restassured.http.ContentType;
import io.restassured.module.jsv.JsonSchemaValidator;
import model.EmployeeRequest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import utils.TestDataGenerator;

import java.io.File;
import java.sql.SQLException;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class EmployeeContractTests extends BaseApiTest {

    private EmployeeApi employeeApi;
    private EmployeeRepository employeeRepository;

    @BeforeEach
    public void setup() {
        employeeApi = new EmployeeApi();
        employeeRepository = new EmployeeRepository();
    }

    @Test
    @DisplayName("Проверка кода 201 в ответе при создании сотрудника")
    public void createEmployeeCode201(){
        EmployeeRequest request = TestDataGenerator.generateValidEmployeeRequest();
        employeeApi.createEmployee(request).
                then().
                statusCode(201);
    }


    @Test
    @DisplayName("Создание сотрудника")
    public void testCreateEmployeeContract() {
        EmployeeRequest request = TestDataGenerator.generateValidEmployeeRequest();

        employeeApi.createEmployee(request)
                .then()
                .statusCode(201)
                .body("id", notNullValue());
    }

    @Test
    @DisplayName("Проверка get запроса по id сотрудника")
    public void testGetEmployeeByIdContract() throws SQLException {
        // Создание тестового сотрудника
        EmployeeRequest request = TestDataGenerator.generateValidEmployeeRequest();
        Integer createdEmployeeId = employeeRepository.createEmployee(request);

        employeeApi.getEmployeeById(createdEmployeeId)
                .then()
                .statusCode(200)
                .body("id", equalTo(createdEmployeeId));
    }

    @Test
    @DisplayName("Проверка get запроса по имени сотрудника")
    public void testGetEmployeeByName () {
        employeeApi.getEmployeesByName("Olga")
                .then()
                .statusCode(200)
                .body("name", equalTo("Olga"));
    }

    @Test
    @DisplayName("Проверка get запроса для получения списка сотрудников")
    public void testGetEmployees () {
        employeeApi.getAllEmployees()
                .then()
                .statusCode(200)
                .extract()
                .path("id");
    }

    @Test
    @DisplayName("Проверка обновления сотрудника")
    public void testUpdateEmployee () {
        //Создание нового сотрудника через API
        employeeApi = new EmployeeApi();
        EmployeeRequest request = TestDataGenerator.generateValidEmployeeRequest();
        Integer apiEmployeeId = employeeApi.createEmployee(request)
                .then()
                .statusCode(201)
                .extract()
                .path("id");
        //Обновление данных о сотруднике через API
        EmployeeRequest updatedRequest = TestDataGenerator.generateValidEmployeeRequest();
        employeeApi.updateEmployee(apiEmployeeId, updatedRequest)
                .then()
                .statusCode(200)
                .body("id", equalTo(apiEmployeeId));
    }

    @Test
    @DisplayName("Удаление сотрудника")
    public void testDeleteEmployeeById () {
        //Создание нового сотрудника через API
        employeeApi = new EmployeeApi();
        EmployeeRequest request = TestDataGenerator.generateValidEmployeeRequest();
        Integer apiEmployeeId = employeeApi.createEmployee(request)
                .then()
                .statusCode(201)
                .extract()
                .path("id");
        //Удаление нового сотрудника через API
        employeeApi.deleteEmployee(apiEmployeeId)
                .then()
                .statusCode(200)
                .extract()
                .path("id");
    }
}