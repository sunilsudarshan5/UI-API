package test;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.Base;
import endpoints.Routes;
import io.restassured.response.Response;
import utils.ApiUtils;
import utils.Loggers;

public class EmployeeTest extends Base {

	@Test
	public void getAllEmployees() {
		Response response = ApiUtils.get(Routes.GET_EMPLOYEES);
		Loggers.info("GET Employees Response: " + response.asString());

		Assert.assertEquals(response.getStatusCode(), 200);
		Assert.assertTrue(response.jsonPath().getList("data").size() > 0);
	}
	
	@Test
	public void createEmployee() {
	    Response response = ApiUtils.post(Routes.CREATE_EMPLOYEE, employeePayload);
	    Loggers.info("GET Employees Response: " + response.asString());
	    
	    Assert.assertEquals(response.getStatusCode(), 200);
	    Assert.assertEquals(response.jsonPath().getString("status"), "success");
	}
	
//	@Test
	public void updateEmployee() {
	    Response response = ApiUtils.put(Routes.UPDATE_EMPLOYEE.replace("{id}", "2155"), employeePayload);
	    Loggers.info("GET Employees Response: " + response.asString());
	    
	    Assert.assertEquals(response.getStatusCode(), 200);
	}
	
//	@Test
	public void deleteEmployee() {
	    Response response = ApiUtils.delete(Routes.DELETE_EMPLOYEE.replace("{id}", "6473"));
	    Loggers.info("GET Employees Response: " + response.asString());
	    
	    Assert.assertEquals(response.getStatusCode(), 200);
	}

}
