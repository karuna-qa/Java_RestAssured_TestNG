package day6;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import day2.Pojo_postreq;
import io.restassured.module.jsv.JsonSchemaValidator;
import org.testng.annotations.Test;
import io.restassured.response.Response;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.util.HashMap;
import java.util.Map;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import org.testng.annotations.Test;
public class Serialization {
    /** pojo--jsonobject
     */
    //@Test
    void convertPojo() throws JsonProcessingException {
        //created java object using pojo class
        Student data=new Student();
        data.setName("praba");
        data.setGrade("u");
        String subarr[]={"java","java"};
        data.setSubjects(subarr);

        //convert java obj->json object
        ObjectMapper objectMapper = new ObjectMapper();
        String jsondata=objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(data);
        System.out.println(jsondata);
    }
    @Test
    void Deserialization() throws JsonProcessingException {
        String jsondata="{\n" +
                "  \"name\" : \"praba\",\n" +
                "  \"grade\" : \"u\",\n" +
                "  \"subjects\" : [ \"java\", \"java\" ]\n" +
                "}";
        ObjectMapper objectMapper= new ObjectMapper();
        Student st=objectMapper.readValue(jsondata, Student.class);
        System.out.println(st.getName());
        st.getSubjects();
        st.getGrade();
        st.getClass();





        }



    }

