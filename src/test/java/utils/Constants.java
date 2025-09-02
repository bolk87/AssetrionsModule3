package utils;

public class Constants {
    public static final String BASE_URL = "https://innopolispython.onrender.com";
    public static final String DB_URL = "jdbc:postgresql://dpg-d2o8fqjipnbc73begg4g-a.oregon-postgres.render.com/employee_postgres_2";
    public static final String DB_USER = "admin";
    public static final String DB_PASSWORD = "azaHlBwfeeGxwEUt07mK6xtGrwBC1DCK";

    public static final String EMPLOYEE_PATH = BASE_URL+"/employee";
    public static final String EMPLOYEE_BY_ID_PATH = EMPLOYEE_PATH + "/{id}";
    public static final String EMPLOYEE_BY_NAME_PATH = EMPLOYEE_PATH + "/name/{name}";
    public static final String EMPLOYEES_PATH = BASE_URL+"/employees";
}