package testscripts;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class Swagger_PetStoreTagsAPI 
{
	@Test
  void validatePetByTagsAPI()
  {
	  RequestSpecification reqSpec=new RequestSpecBuilder().setBaseUri("https://petstore3.swagger.io")
	  .addQueryParam("tags", "tag1")
	  .addHeader("accept", "application/json")
	  .build();
	  
	  ResponseSpecification resSpec=new ResponseSpecBuilder()
			  .expectStatusCode(200)
			  .expectBody("status", Matchers.hasItem("available"))
			  .build();
	  
	  RestAssured.given().filters(new RequestLoggingFilter(), new ResponseLoggingFilter()).spec(reqSpec)
	  .when().get("/api/v3/pet/findByTags")
	  .then().assertThat().spec(resSpec);
  }
}
