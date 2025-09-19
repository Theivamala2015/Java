package RestAssured_bdd;

import Pojo_Concepts.Employee_Pojo;
import Pojo_Concepts.Employee_set;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.jayway.jsonpath.Configuration;
import com.jayway.jsonpath.JsonPath;
import com.jayway.jsonpath.spi.mapper.JacksonMappingProvider;

public class DeSerialization {
    String jsonString = "{"
            + "\"firstName\":\"Adhav\","
            + "\"lastName\":\"Vignesh\","
            + "\"email\":\"deivamala@gmail.com\","
            + "\"skills\":[\"Reading\",\"Cricket\",\"Dance\"]"
            + "}";


    String jsonString1 = "{"
            + "\"firstName\":\"Dhruv\","
            + "\"lastName\":\"Vignesh\","
            + "\"email\":\"deivamala@gmail.com\","
            + "\"skills\":[\"Singing\",\"Cricket\",\"Painting\"]"
            + "}";


    public void usingObjectMapper() throws JsonProcessingException {
        ObjectMapper mapper = new ObjectMapper();
        Employee_Pojo employee =  mapper.readValue(jsonString, Employee_Pojo.class);
        System.out.println(employee.getFirstName());
        System.out.println(employee.getLastName());
        System.out.println(employee.getEmail());
        System.out.println(employee.getSkills());
    }

    public void usingJayWayJsonPath() {
        JacksonMappingProvider mappingProvider = new JacksonMappingProvider();

        Configuration configuration = Configuration.builder().mappingProvider(mappingProvider).build();
        Employee_Pojo employee1 = JsonPath.using(configuration).parse(jsonString1).read("$",Employee_Pojo.class);
        System.out.println(employee1.getFirstName());
        System.out.println(employee1.getLastName());
        System.out.println(employee1.getEmail());
        System.out.println(employee1.getSkills());

    }

    //already import statement has jsonpath of jayway so here to differentiate the system itself print import
    //statement inside the method as io.restassured.etc if use in another class its in import statement only not in method

public void RestAssJsonPath() {
    io.restassured.path.json.JsonPath jpath = io.restassured.path.json.JsonPath.from(jsonString);
    Employee_Pojo emp = jpath.getObject("$", Employee_Pojo.class);
    System.out.println(emp.getFirstName());
    System.out.println(emp.getLastName());
    System.out.println(emp.getEmail());
    System.out.println(emp.getSkills());


}
    public static void main(String[] args) throws JsonProcessingException {
        DeSerialization deSerialization = new DeSerialization();
        deSerialization.usingObjectMapper();
        deSerialization.usingJayWayJsonPath();
        deSerialization.RestAssJsonPath();
    }
}
