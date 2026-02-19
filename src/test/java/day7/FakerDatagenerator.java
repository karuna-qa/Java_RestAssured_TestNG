package day7;

import com.github.javafaker.Faker;
import org.testng.annotations.Test;

public class FakerDatagenerator
{
    @Test
    void testGenerate(){
        Faker faker=new Faker();
        String fullname=faker.name().fullName();
        String firstname=faker.name().firstName();
        System.out.println(fullname);
        System.out.println(firstname);
    }

}
