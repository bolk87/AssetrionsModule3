package tests;

import api.BaseApiTest;
import api.EmployeeApi;
import db.EmployeeRepository;
import model.EmployeeRequest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import utils.TestDataGenerator;

import java.sql.SQLException;

import static org.hamcrest.Matchers.*;

public class EmployeeNegativeTests extends BaseApiTest {

    private EmployeeApi employeeApi;

    @Test
    @DisplayName("Проверка get запроса с несуществующим id сотрудника")
    public void testGetNonExistentEmployee() {
        employeeApi = new EmployeeApi();

        employeeApi.getEmployeeById(999999)
                .then()
                .statusCode(404);
    }

    @Test
    @DisplayName("Создание сотрудника с невалидными данными")
    public void testCreateEmployeeWithInvalidData() {
        employeeApi = new EmployeeApi();

        EmployeeRequest invalidRequest = TestDataGenerator.generateInvalidEmployeeRequest();

        employeeApi.createEmployee(invalidRequest)
                .then()
                .statusCode(400);
    }

    @Test
    @DisplayName("Проверка удаление сотрудника, который уже был удален")
    public void testDeleteAlreadyDeletedEmployee() throws SQLException {
        employeeApi = new EmployeeApi();
        EmployeeRepository repository = new EmployeeRepository();

        // Создание и удаление сотрудника
        EmployeeRequest request = TestDataGenerator.generateValidEmployeeRequest();
        Integer employeeId = repository.createEmployee(request);
        repository.deleteEmployee(employeeId);

        // Попытка удалить еще раз
        employeeApi.deleteEmployee(employeeId)
                .then()
                .statusCode(404);
    }

    @Test
    @DisplayName("Обновление сотрудника с несуществующим id сотрудника")
    public void testUpdateNonExistentEmployee() {
        employeeApi = new EmployeeApi();

        EmployeeRequest updatedRequest = TestDataGenerator.generateValidEmployeeRequest();
        employeeApi.updateEmployee(999999, updatedRequest)
                .then()
                .statusCode(404);
    }
}