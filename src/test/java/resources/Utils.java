package resources;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.util.Properties;

//import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Utils {
	static RequestSpecification req ;
	
	public RequestSpecification requestSpecificationMethod() throws IOException {
		if(req==null) {
		//RestAssured.baseURI="https://rahulshettyacademy.com";-no need if requestspecbuilder is there
		PrintStream log = new PrintStream(new FileOutputStream("logging.txt"));
		 req = new RequestSpecBuilder().setBaseUri(getGlobalValue("baseURI"))
				 .addFilter(RequestLoggingFilter.logRequestTo(log))
				 .addFilter(ResponseLoggingFilter.logResponseTo(log))
				.setContentType(ContentType.JSON).addQueryParam("key", "qaclick123").build();
		 return req;
		}
		return req;
		
	}
	
	public String getGlobalValue(String key) throws IOException {
		Properties prop=new Properties();
		FileInputStream fis= new FileInputStream("C:\\Users\\sanja\\new-eclipse-workspace\\API_Framework\\src\\test\\java\\resources\\global.properties");
		prop.load(fis);
		return prop.getProperty(key);
	}
	
	public String getjsonPath(Response response,String key ) {
		String resp =response.asString();
		JsonPath js= new JsonPath(resp);
		return js.get(key).toString();
		
	}
	

}
