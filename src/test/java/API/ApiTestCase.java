package API;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class ApiTestCase {

    @Test
    public void test(){
       given()
               .baseUri("https://reqres.in/api/")
               .header("x-api-key","reqres-free-v1")
         .when()
               .get("users/2")
           .then()
               .assertThat().statusCode(200)
                .assertThat().body("data.first_name",equalTo("Janet"));
    }
}
