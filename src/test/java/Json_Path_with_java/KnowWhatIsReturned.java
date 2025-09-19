package Json_Path_with_java;

import com.jayway.jsonpath.JsonPath;

import java.io.File;
import java.io.IOException;
import java.util.List;

public class KnowWhatIsReturned {

    public static void main(String[] args) throws IOException {
        File jsonFile = new File("src/test/resources/BookStore.json");


        /*If we use list for definite path that is concrete value that is book[1] it will return one value
        so use corresponding datatype the answer will be*/


        List<Object> authotList = JsonPath.read(jsonFile,"$.store.book[1].author");
        for(Object author : authotList) {
            System.out.println(author);
        }
            // use the following for definite path

            String author1 = JsonPath.read(jsonFile,"$.store.book[1].author");
            System.out.println(author1);
        }
    }


