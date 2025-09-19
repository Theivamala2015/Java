package json_Schema_validation;

import io.restassured.module.jsv.JsonSchemaValidator;
import org.apache.commons.io.FileUtils;
import org.hamcrest.MatcherAssert;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;

public class HamcrestMatchesSchemaValidation {
@Test
    public void validateSchema() throws IOException {

    File inputfile = new File("src/test/resources/input.json");

    //converting file into string as the assert only accept string

   String inputConvertString =  FileUtils.readFileToString(inputfile,"UTF-8");

    File schemaFile = new File("src/test/resources/schema.json");

    MatcherAssert.assertThat("inputConvertString", JsonSchemaValidator.matchesJsonSchema(schemaFile));


}

}




