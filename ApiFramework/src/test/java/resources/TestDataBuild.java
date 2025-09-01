package resources;

import static io.restassured.RestAssured.useRelaxedHTTPSValidation;

import java.util.ArrayList;
import java.util.List;

import io.restassured.RestAssured;
import pojo.addPlace;
import pojo.location;

public class TestDataBuild {
public  addPlace addPlacePayload(String name,String address,String language)
{
	
	
	addPlace a = new addPlace();
	location l = new location();
	l.setLat(-38.383494);
	l.setLng(33.427362);
	a.setAccuracy(50);
	a.setLocation(l);
	a.setName(name);
	a.setPhone_number("(+91) 983 893 3937");
	a.setAddress(address);
	a.setWebsite("http://google.com");
	a.setLanguage(language);
	List<String> li = new ArrayList<String>();
	li.add("Shoe park");
	li.add("Shop");
	
	a.setTypes(li);
	return a;
}
public String deletePlacePayload(String placeId)
{
	return "{\"place_id\":\""+placeId+"\"}";
	
}
}
