package Pojo_Concepts;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.mapper.ObjectMapperDeserializationContext;
import io.restassured.mapper.ObjectMapperSerializationContext;

import java.util.Arrays;

public class Employee_set {
    public static void main(String[] args) throws JsonProcessingException {
        Employee_Pojo employee1 = new Employee_Pojo();
        employee1.setFirstName("Deiva");
        employee1.setLastName("Mala");
        employee1.setEmail("deivamala@gmail.com");
        employee1.setSkills(Arrays.asList("Java","Selenium","Cucumber"));

        System.out.println(employee1.getFirstName());
        System.out.println(employee1.getLastName());
        System.out.println(employee1.getEmail());
        System.out.println(employee1.getSkills());

        ObjectMapper mapper = new ObjectMapper();
        String jsonfile = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(employee1);
        System.out.println(jsonfile);
    }
}
