package base;

import org.testng.annotations.BeforeClass;

import com.github.javafaker.Faker;

import config.ConfigManager;
import io.restassured.RestAssured;
import payload.EmployeePayload;
import utils.Loggers;

public class Base {

	public EmployeePayload employeePayload;
	Faker faker;
	
	@BeforeClass
	public void setup() {
		RestAssured.baseURI = "https://dummy.restapiexample.com";

		RestAssured.requestSpecification = RestAssured.given()
															.header("Content-Type", "application/json")
															.header("x-api-key", ConfigManager.getApiKey());
		
		
		faker = new Faker();
		employeePayload = new EmployeePayload();
		employeePayload.setId(faker.idNumber().hashCode());
		employeePayload.setEmployee_name(faker.name().name());
		employeePayload.setEmployee_salary(faker.number().digits(6));
		employeePayload.setEmployee_age(faker.number().digits(2));

		Loggers.info("Base setup completed");
	}

}
