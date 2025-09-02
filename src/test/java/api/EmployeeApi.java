package api;

import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import model.EmployeeRequest;
import utils.Constants;

import static io.restassured.RestAssured.when;

public class EmployeeApi {
    private final BaseApiTest baseApi = new BaseApiTest();

    public Response createEmployee(EmployeeRequest request) {
        String token = BaseApiTest.getToken("admin", "admin");

        return baseApi.given()
                .body(request)
                .contentType(ContentType.JSON)
                .header("Authorization", "Bearer " + token).
                when().
                post(Constants.EMPLOYEE_PATH);
    }

    public Response getEmployeeById(Integer id) {
        return baseApi.given()
                .pathParam("id", id)
                .get(Constants.EMPLOYEE_BY_ID_PATH);
    }

    public Response getEmployeesByName(String name) {
        return baseApi.given()
                .pathParam("name", name)
                .get(Constants.EMPLOYEE_BY_NAME_PATH);
    }

    public Response deleteEmployee(Integer id) {
        return baseApi.given()
                .pathParam("id", id)
                .delete(Constants.EMPLOYEE_BY_ID_PATH);
    }

    public Response updateEmployee(Integer id, EmployeeRequest request) {
        String token = BaseApiTest.getToken("admin", "admin");
        return baseApi.given()
                .pathParam("id", id)
                .body(request)
                .header("Authorization", "Bearer " + token)
                .put(Constants.EMPLOYEE_BY_ID_PATH);
    }

    public Response getAllEmployees() {
        return baseApi.given()
                .get(Constants.EMPLOYEES_PATH);
    }
}