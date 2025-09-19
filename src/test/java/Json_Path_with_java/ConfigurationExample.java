package Json_Path_with_java;

import com.jayway.jsonpath.Configuration;
import com.jayway.jsonpath.JsonPath;
import com.jayway.jsonpath.Option;

public class ConfigurationExample {
    public static void main(String[] args) {
        String json = "["
                + "{"
                + "  \"name\": \"john\","
                + "  \"gender\": \"male\""
                + "},"
                + "{"
                + "  \"name\": \"ben\""
                + "}"
                + "]";


        Configuration configuration = Configuration.defaultConfiguration();
       String result =  JsonPath.using(configuration).parse(json).read("$.[0].gender");
        System.out.println(result);


// here in query we have given index of 1 of gender but there is only one gender
// so gender in 1st index so it will return "PathNotFoundException" .... if we dont want to throw exception
        // we use DEFAULT_PATH_LEAF_TO_NULL option


        Configuration configuration1 = Configuration.defaultConfiguration();
        configuration1= configuration1.addOptions(Option.DEFAULT_PATH_LEAF_TO_NULL);
        String result1 =  JsonPath.using(configuration1).parse(json).read("$.[1].gender");
        System.out.println(result1);



    }
}
