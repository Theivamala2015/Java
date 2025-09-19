package json_Schema_validation;

import io.restassured.RestAssured;
import io.restassured.module.jsv.JsonSchemaValidator;
import org.testng.annotations.Test;

import java.io.File;

public class RestAssuredJsonSchemaValidation {
    @Test
    public void validationUsingJsonSchemaInClassPath() {

        File jsonfile = new File("src/test/resourses/input.json");
        RestAssured
                .given()
                .baseUri("https://dummy.restapiexample.com/api/v1/")
                .header("Content_Type","application/json")
                .body(jsonfile)
                .when()
                .post("employees")
                .then()
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("schema.json"));
    }
}
