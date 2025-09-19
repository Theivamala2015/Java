package Json_Path_with_java;

import com.jayway.jsonpath.JsonPath;

import java.io.File;
import java.io.IOException;
import java.util.List;

public class InLinePredicate {



    public static void inLinePredicateExpression() throws IOException {
        File jsonFile = new File("src/test/resources/BookStore.json");
        List<Object> result = JsonPath.parse(jsonFile).read("$.store.book[?(@.price<10)].title");
        System.out.println(result);


        //using AND operator
        List<Object> result1 = JsonPath.parse(jsonFile).read("$.store.book[?(@.price<10 && @.category=='fiction')].title");
        System.out.println(result1);

        //using OR operator
        List<Object> result2 = JsonPath.parse(jsonFile).read("$.store.book[?(@.price<10 || @.category=='reference')]");
        System.out.println(result2);

        //using NOT operator
        List<Object> result3 = JsonPath.parse(jsonFile).read("$.store.book[?(!(@.price<10  ||  @.category=='reference'))].title");
        System.out.println(result3);
    }


    public static void main(String[] args) throws IOException {
        inLinePredicateExpression();
    }
}
