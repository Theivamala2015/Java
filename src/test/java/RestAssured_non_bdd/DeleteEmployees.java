package RestAssured_non_bdd;

import io.restassured.RestAssured;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;

public class DeleteEmployees {
    @Test
    public void deleteMethod() {
        RestAssured.baseURI="https://dummy.restapiexample.com/api/v1/";
        RequestSpecification reqSpec = RestAssured.given();
        Response response  = reqSpec.request(Method.DELETE,"employees/2");
        System.out.println(response.asPrettyString());
        System.out.println(response.getStatusLine());
    }
}
