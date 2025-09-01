package com.example.stepDefinitions;

import java.io.IOException;

import io.cucumber.java.Before;

public class Hooks {

	@Before("@DeletePlace")
	public void beforedeleteScenario() throws IOException
	{
		StepDefinition m = new StepDefinition();
		if(StepDefinition.placeID==null)
		{
		m.add_place_payload("Shetty", "French", "Asia");
		m.user_calls_with_post_http_request("AddPlaceAPI", "POST");
		m.verify_place_id_created_get_maps_to_and_data_is_equal_to("GetPlaceAPI", "Shetty");
		}
	}
}
