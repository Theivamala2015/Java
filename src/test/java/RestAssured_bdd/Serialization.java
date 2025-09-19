package RestAssured_bdd;

import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.when;

public class Serialization {
    @Test
    public void serialization() {
        List<String> skillsList= new ArrayList<String>();
        skillsList.add("Java");
        skillsList.add("Selenium");
        skillsList.add("Testng");
        // beforeadding jackson databind output is not json its not serialized
        // once we add jackson dependency its automatically convert map as json

        // object is used to store all the data where as skillsList is not a string its a List type

        Map<String,Object> jsonBody = new  HashMap <String,Object> ();
        jsonBody.put("First_Name", "Deiva");
        jsonBody.put("Last_name","Mala");
        jsonBody.put("Email","deivamala@gmail.com");

        jsonBody.put("Skills",skillsList);
        System.out.println(jsonBody);

        given()
                .baseUri("https://dummy.restapiexample.com/api/v1/")
                .header("Content-Type","application/json")
                .body(jsonBody)
                .log()
                .all()
                .when()
                .put("employee")
                .then()
                .log()
                .all();



    }
}
