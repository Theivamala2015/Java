package Json_Path_with_java;

import com.jayway.jsonpath.Criteria;
import com.jayway.jsonpath.Filter;
import com.jayway.jsonpath.JsonPath;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Map;

import static com.jayway.jsonpath.Criteria.where;

public class FilterAPIPredicates {

    File jsonFile = new File("src/test/resources/BookStore.json");

    public void FirstCriteria () throws IOException {
       Filter criteria1 =  Filter.filter(
                        Criteria
                       .where("price")
                        .lt(10)
        );
        List<Object> result1 = JsonPath.parse(jsonFile).read("$.store.book[?]", criteria1);
        System.out.println(result1);

    }

// AND operator in this we import criteria class as static that is fully so we can directly use where
    public void SecondCriteria() throws IOException {
        Filter criteria2 = Filter.filter(
                where("price")
                        .lt(10)
                        .and("category")
                        .is("fiction")

        );
        List<Object> result2 = JsonPath.parse(jsonFile).read("$.store.book[?]", criteria2);
        System.out.println(result2);
    }


// OR operator here we cant access .or in where method so use nested methods
    public void ThirdCriteria() throws IOException {
        Filter price = Filter.filter(where("price").lt(10));
        Filter category = Filter.filter(where("category").is("reference"));

 // combine using OR operator
    Filter orFilter = price.or(category);
        List<Object> criteria3 = JsonPath.parse(jsonFile).read("$.store.book[?].title", orFilter);
        System.out.println(criteria3);
    }

    // some use instead of list use list with  map which helps take output what ever we need using key value pairs
    public void fourthCriteria() throws IOException {
        Filter price = Filter.filter(where("price").lt(10));
        Filter category = Filter.filter(where("category").is("reference"));

        // combine using OR operator
        Filter orFilter = price.or(category);
        List<Map<String,Object>> criteria3 = JsonPath.parse(jsonFile).read("$.store.book[?]", orFilter);
        System.out.println(criteria3);
        System.out.println(criteria3.get(0).get("author"));
    }

    public static void main(String[] args) throws IOException {
        FilterAPIPredicates filter = new FilterAPIPredicates();
        filter.FirstCriteria();
        filter.SecondCriteria();
        filter.ThirdCriteria();
    }
}
