/*
package RestAssured_non_bdd;

import io.restassured.RestAssured;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.requestSpecification;

public class PutEmployees {
    @Test
    public void putMethods(){
        RestAssured.baseURI="https://dummy.restapiexample.com/api/v1/";
        RequestSpecification requestSpevcification = RestAssured.given().header("Content-Type","application/json")
                .body("{
                "status": "success",
                "data": {
                     "name": "test",
                    "salary": "123",
                    "age": "23",
                    "id": 25
                }
                    }")
            Response response = requestSpecification.request(Method.PUT,"update/21");
            System.out.println(response.asPrettyString());
            System.out.println(response.getStatusLine());

}
*/
