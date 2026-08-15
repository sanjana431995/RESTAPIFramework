package StepDefination;

//import java.util.ArrayList;
//import java.util.List;
import static io.restassured.RestAssured.*;
import static org.junit.Assert.assertEquals;

import java.io.IOException;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
//import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import resources.APIResource;
//import pojo.AddPlace;
//import pojo.location;
import resources.TestDataBuild;
import resources.Utils;
//import io.restassured.path.json.JsonPath;

public class Stepdefination extends  Utils {
	ResponseSpecification res;
	RequestSpecification ress;
	 Response response;
	static String placeid;
	TestDataBuild data = new TestDataBuild();
	@Given("Add place payload {string} {string} {string}")
	public void add_place_payload(String name, String address, String language) throws IOException {
	    // Write code here that turns the phrase above into concrete actions

		ress = given().spec(requestSpecificationMethod()).body(data.addPlacePayload(name,address,language));

	}
	@When("user calls {string} with {string} http request")
	public void user_calls_with_http_request(String resource, String method) {
	    // Write code here that turns the phrase above into concrete actions
		APIResource resourceAPI=APIResource.valueOf(resource);
		System.out.println(resourceAPI.getResource());
		
		res = new ResponseSpecBuilder().expectStatusCode(200).expectContentType(ContentType.JSON).build();
		if(method.equalsIgnoreCase("post"))
		response = ress.when().post(resourceAPI.getResource());
		else if(method.equalsIgnoreCase("get"))
			response = ress.when().get(resourceAPI.getResource());
		else if(method.equalsIgnoreCase("delete")) {
		    response = ress.when().delete(resourceAPI.getResource());

		    System.out.println("DELETE STATUS = " + response.getStatusCode());
		    System.out.println("DELETE CONTENT TYPE = " + response.getContentType());
		    System.out.println("DELETE BODY = [" + response.asString() + "]");
		}

	}
	@Then("the API call got success with status code {int}")
	public void the_api_call_got_success_with_status_code(Integer int1) {
	    // Write code here that turns the phrase above into concrete actions
		assertEquals(response.getStatusCode(), 200);
	}
	@Then("{string} in response body is {string}")
	public void in_response_body_is(String keyValue, String expectedValue) {
	    // Write code here that turns the phrase above into concrete actions
//		String str = response.asString();
//		JsonPath js = new JsonPath(str);
		assertEquals(getjsonPath(response,keyValue), expectedValue);

	}
	
//	@Then("{string} in response body is {string}")
//	public void in_response_body_is(String keyValue, String expectedValue) {
//	    System.out.println("RESPONSE = " + response.asString());
//	    System.out.println("KEY = " + keyValue);
//	    System.out.println("EXPECTED = " + expectedValue);
//
//	    assertEquals(getjsonPath(response, keyValue), expectedValue);
//	}
	@Then("verify place_id created maps to {string} using {string}")
	public void verify_place_id_created_maps_to_using(String expectedName, String getMeResource) throws IOException {
	 placeid=	getjsonPath(response,"place_id");
		ress = given().spec(requestSpecificationMethod()).queryParam("place_id", placeid);
		user_calls_with_http_request(getMeResource,"get");
		String actualName=	getjsonPath(response,"name");
		assertEquals(actualName,expectedName);
	    
	}
	
	@Given("DeletePlace payload")
	public void delete_place_payload() throws IOException {
		ress=given().spec(requestSpecificationMethod()).body(data.deletePlacePayload(placeid));
	    
	}


}