package RestAssured_bdd;

import io.restassured.RestAssured;
import org.testng.annotations.Test;

public class GetAllEmployees {
    @Test
    public void getAllEmployees() {
        RestAssured
                .given()
                .baseUri("https://dummy.restapiexample.com/api/v1/")
                .when()
                .get("employees")
                .prettyPrint();
    }
}
