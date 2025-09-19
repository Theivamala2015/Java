package RestAssured_bdd;

import static io.restassured.RestAssured.*;

import io.restassured.RestAssured;
import org.testng.annotations.Test;

import java.io.File;

public class PostData_Bdd {
    @Test
    public void postDataBdd() {
       // as we import RestAssured as static with * so we no need to call inside the method again and again
        File jsonfile = new File("PostData.json");
        given()
                        .baseUri("https://dummy.restapiexample.com/api/v1/")
                        .header("Content-Type","application/json")
                        .body(jsonfile)
                        .when()
                        .post("employees/12")
                .prettyPrint();
    }
}
