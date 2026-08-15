package StepDefination;

import java.io.IOException;

import io.cucumber.java.Before;

public class Hooks {
	@Before("@DeletePlace")
	public void beforeScenario() throws IOException {
		//write code that will give you placeid
		Stepdefination m= new Stepdefination();
		if(Stepdefination.placeid==null) {
		m.add_place_payload("sanjana", "kurla", "marathi");
		m.user_calls_with_http_request("AddPlaceAPI", "post");
		m.verify_place_id_created_maps_to_using("sanjana", "GetPlaceAPI");
		
	}
	}
}
