package com.example.stepDefinitions;

import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.useRelaxedHTTPSValidation;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import pojo.addPlace;
import pojo.location;
import resources.APIResources;
import resources.TestDataBuild;
import resources.UtilsTest;

public class StepDefinition extends UtilsTest{

	RequestSpecification res;
	ResponseSpecification resspec;
	Response response;
	TestDataBuild tb = new TestDataBuild();
	static String placeID;

	@Given("Add Place payload with {string} {string} {string}")
	public void add_place_payload(String name, String address, String language) throws IOException {
		useRelaxedHTTPSValidation();
		res = given().spec(requestSpecification()).body(tb.addPlacePayload(name,address,language));
	}

	@When("User calls {string} with {string} http request")
	public void user_calls_with_post_http_request(String apiCall, String method) {
		resspec = new ResponseSpecBuilder().expectStatusCode(200).build();
		APIResources resourceAPI= APIResources.valueOf(apiCall);
		if(method.equalsIgnoreCase("POST"))
		{
		response = res.when().post(resourceAPI.getResource());
		}
		else
		{
			response = res.when().get(resourceAPI.getResource());
		}
	}

	@Then("the API call got success code {int}")
	public void the_api_call_got_success_code(Integer code) {
		response.then().spec(resspec);
		assertEquals(response.getStatusCode(), code);
	}

	@Then("{string} is response body is {string}")
	public void is_response_body_is(String key, String value) {
		String resp = response.asString();
		JsonPath js = new JsonPath(resp);
		assertEquals(js.getString(key), value);
	}
	@Then("verify placeID created get maps to {string} and data is equal to {string}")
	public void verify_place_id_created_get_maps_to_and_data_is_equal_to(String resource, String expectedName) throws IOException 
	{
		placeID=retrieveJsonValue(response.asString(), "place_id");
		res = given().spec(requestSpecification()).queryParam("place_id",placeID );
		user_calls_with_post_http_request(resource, "GET");
		assertEquals(retrieveJsonValue(response.asString(), "name"),expectedName);
	}
	@Given("DeletePlace payload")
	public void delete_place_payload() throws IOException {
	  res=given().spec(requestSpecification()).body(tb.deletePlacePayload(placeID));
	  
	}

}
