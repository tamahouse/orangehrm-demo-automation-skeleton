package api.services;

import api.client.EmployeeClient;
import api.client.GetCSRFClient;
import api.client.ValidateClient;
import api.common.APISpecs;
import api.common.SessionCookiesManager;
import api.model.filter.EmployeeFilter;
import api.model.request.LoginDto;
import api.model.response.GetCSRFResponse;
import data.user.EmployeeSummaryAPI;
import io.qameta.allure.Step;
import io.restassured.http.Cookies;
import io.restassured.response.Response;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Service {

    public static GetCSRFResponse getCSRF() {
    }

    public static Response validate(GetCSRFResponse getCSRFResponse, String username, String password) {
    }

    public static void login(String username, String password) {
    }

    @Step("Get employee data from API with filter: {employeeFilter}")
    public static List<EmployeeSummaryAPI> getEmployees(EmployeeFilter employeeFilter) {
    }

    public static List<EmployeeSummaryAPI> getEmployees() {
    }
}
