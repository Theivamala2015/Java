package json_Schema_validation;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.networknt.schema.JsonSchema;
import com.networknt.schema.JsonSchemaFactory;
import com.networknt.schema.SpecVersion;
import com.networknt.schema.ValidationMessage;
import org.testng.annotations.Test;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Set;

public class NetworkNtJsonSchemaValidator {
    @Test
    public void validateJsonSchema() throws IOException {

        ObjectMapper mapper = new ObjectMapper();
       JsonSchemaFactory factory = JsonSchemaFactory.getInstance(SpecVersion.VersionFlag.V4);


       File inputFile = new File("src/test/resourses/input.json");
       InputStream schemaFile = new FileInputStream("src/test/resourses/schema.json");


       JsonNode jsonnode = mapper.readTree(inputFile);
      JsonSchema schema =  factory.getSchema(schemaFile);


      Set<ValidationMessage> result = schema.validate(jsonnode);


      if (result.isEmpty()){
          System.out.println("No validation message because no error");
      }
      else {
          for (ValidationMessage message : result){
              System.out.println(message);
          }
      }



    }
}
