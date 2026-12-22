package testscripts;

import org.hamcrest.Matchers;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class Swagger_CreatePet
{
	@Test
	void valiadteCreatePetAPI()
	{
		String payload="{\r\n"
				+ "  \"id\": 10,\r\n"
				+ "  \"name\": \"doggie\",\r\n"
				+ "  \"category\": {\r\n"
				+ "    \"id\": 1,\r\n"
				+ "    \"name\": \"Dogs\"\r\n"
				+ "  },\r\n"
				+ "  \"photoUrls\": [\r\n"
				+ "    \"string\"\r\n"
				+ "  ],\r\n"
				+ "  \"tags\": [\r\n"
				+ "    {\r\n"
				+ "      \"id\": 0,\r\n"
				+ "      \"name\": \"string\"\r\n"
				+ "    }\r\n"
				+ "  ],\r\n"
				+ "  \"status\": \"available\"\r\n"
				+ "}";
		
		RequestSpecification reqSpec=new RequestSpecBuilder().setBaseUri("https://petstore3.swagger.io")
		.addHeader("Content-Type", "application/json")
		.addHeader("accept", "application/json")
		.setBody(payload).build();
		
		ResponseSpecification resSpec=new ResponseSpecBuilder().expectStatusCode(200)
				.expectBody("name", Matchers.equalTo("doggie"))
				.build();
		
		String name=RestAssured.given().filters(new RequestLoggingFilter(), new ResponseLoggingFilter()).spec(reqSpec)
		.when().post("/api/v3/pet")
		.then().assertThat().spec(resSpec).extract().jsonPath().get("category.name");
		Assert.assertEquals(name, "Dogs");
	}
}
