package apiTests;

import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

public class GetUsersTest extends BaseTest {

    @Test
    public void getUsers() {
        Response res = 
                given()
                .when()
                    .get("/users")
                .then()
                    .statusCode(200)
                    .extract().response();

        // response time
        Assert.assertTrue(res.getTime() < 2000, "Response took more than 2 seconds");

        // response size (root JSON array count)
        int size = res.jsonPath().getList("$").size();
        Assert.assertTrue(size > 0, "User list is empty");

        // response header
        String contentType = res.getHeader("Content-Type");
        Assert.assertEquals(contentType, "application/json; charset=utf-8");

        // specific content in the response body
        String firstUserName = res.jsonPath().getString("[0].name");
        Assert.assertNotNull(firstUserName, "User name is missing");

        // Validate email contains '@'
        String firstUserEmail = res.jsonPath().getString("[0].email");
        Assert.assertTrue(firstUserEmail.contains("@"), "Email does not contain '@'");
    }
}
