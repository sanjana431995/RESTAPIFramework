package resources;

import java.util.ArrayList;
import java.util.List;

import pojo.AddPlace;
import pojo.location;

public class TestDataBuild {
	
	public AddPlace addPlacePayload(String name, String address, String language) {
		
AddPlace p=new AddPlace();
		
		p.setAccuracy(50);
		p.setName(name);
		p.setPhone_number("(+91) 983 893 3937");
		p.setAddress(address);
		p.setWebsite("http://google.com");
		p.setLanguage(language);
		List<String> myList= new ArrayList<String>();
		myList.add("shoe park");
		myList.add("shoe");
		location loc= new location();
		loc.setLat(-38.383494);
		loc.setLng(33.427362);
		p.setLocation(loc);
		return p;
		
	}
	
	public String deletePlacePayload(String placeid) {
		return "{\r\n"
				+ "\"place_id\": \""+placeid+"\r\n"
				+ "}\r\n"
				+ "";
				
	}

}
