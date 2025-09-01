package resources;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.util.Properties;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class UtilsTest {
	public static RequestSpecification req;

	public RequestSpecification requestSpecification() throws IOException {
		if (req == null) {
			PrintStream log = new PrintStream("logging.text");
			req = new RequestSpecBuilder().setBaseUri(getGlobalProperty("baseUrl")).addQueryParam("key", "qaclick123")
					.addFilter(RequestLoggingFilter.logRequestTo(log))
					.addFilter(ResponseLoggingFilter.logResponseTo(log)).build();
			return req;
		}
		return req;
	}
	
	public String retrieveJsonValue(String response,String key)
	{
		JsonPath js = new JsonPath(response);
		return js.getString(key);
		
	}

	public static String getGlobalProperty(String key) throws IOException {

		Properties prop = new Properties();
		FileInputStream fis = new FileInputStream(
				"C:\\Users\\Ritika.Jain5\\eclipse-workspace\\ApiFramework\\src\\test\\java\\resources\\global.properties");
		prop.load(fis);
		return (String) prop.get(key);

	}
}
