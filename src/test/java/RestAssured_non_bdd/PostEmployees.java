/*
package RestAssured_non_bdd;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.requestSpecification;

public class PostEmployees {
    @Test
     public void postEmployees() {
         RestAssured.baseURI="https://dummy.restapiexample.com/api/v1/";
         RequestSpecification requestSpecification = RestAssured.given().header("ContentType","application/json").body(
                "{  "name": "test",
                "salary": "123",
                "age": "23",
                "id": "25"}"" +
            ");



    Response response = requestSpecification.request(Method.POST,"create");
     System.out.println(response.asPrettyString());
        System.out.println(response.getStatusLine());

     }

}*/
