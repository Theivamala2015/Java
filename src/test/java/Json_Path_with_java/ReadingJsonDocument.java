package Json_Path_with_java;

import com.jayway.jsonpath.Configuration;
import com.jayway.jsonpath.DocumentContext;
import com.jayway.jsonpath.JsonPath;

import java.io.*;
import java.util.List;


public class ReadingJsonDocument {


// Here Each time when we use read function it will read the file again and again

    public static void ParseEveryTime () throws IOException {
        File jsonFile = new File("src/test/resources/BookStore.json");
        List<Object> PriceList = JsonPath.read(jsonFile,"$..price");

        for(Object price : PriceList){
            System.out.println(price);

        }
        System.out.println("___________________________________________");
    }

 // Here it will parse(that is read) the file once even for multiple call

    public static void ParseOneTime () throws IOException {
        InputStream jsonFile = new FileInputStream ("src/test/resources/BookStore.json");
        Object ParsedJson = Configuration.defaultConfiguration().jsonProvider().parse(jsonFile.readAllBytes());
        List<Object> TitleList = JsonPath.read(ParsedJson,"$..title");

        for (Object Title : TitleList){
            System.out.println(Title);

        }
        System.out.println("___________________________________________");
    }

    //Most economical way

    public static void FluentAPI() throws IOException {
        File jsonFile = new File("src/test/resources/BookStore.json");

        DocumentContext context = JsonPath.parse(jsonFile);
        List<Object> CategoryList = context.read("$..category");

        for (Object Category : CategoryList) {
            System.out.println(Category);
        }
        System.out.println("___________________________________________");
    }


    public static void FluentAPI_Method2() throws IOException {
        File jsonFile = new File("src/test/resources/BookStore.json");
        Configuration configuration = Configuration.defaultConfiguration();
        List<Object> AuthorList = JsonPath.using(configuration).parse(jsonFile).read("$..author");

        for (Object Author : AuthorList){
            System.out.println(Author);
        }
        System.out.println("___________________________________________");
    }


    public static void main(String[] args) throws IOException {
        ParseEveryTime();
        ParseOneTime();
        FluentAPI();
        FluentAPI_Method2();

    }
}
