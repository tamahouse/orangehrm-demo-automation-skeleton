package api.client;

import api.model.filter.EmployeeFilter;
import api.model.response.EmployeeResponse;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import data.user.EmployeeSummaryAPI;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import java.util.List;
import java.util.Map;
import static io.restassured.RestAssured.given;

public class EmployeeClient extends BaseClient {

    public static List<EmployeeSummaryAPI> getEmployees(RequestSpecification requestSpecification, EmployeeFilter employeeFilter) {
    }
}
