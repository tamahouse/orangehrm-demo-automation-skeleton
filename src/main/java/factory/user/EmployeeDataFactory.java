package factory.user;

import data.user.EmployeeData;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import net.datafaker.Faker;

public class EmployeeDataFactory {

    public static final Faker faker = new Faker();

    @Step("Generate employee data from factory")
    public static EmployeeData requiredEmployeeData() {
    }
}
