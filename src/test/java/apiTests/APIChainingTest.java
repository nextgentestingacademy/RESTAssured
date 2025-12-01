package apiTests;

import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class APIChainingTest extends BaseTest{

    @Test
    public void productCRUDFlow() {

        // Step 1: Create a new product
        String createBody = "{\n" +
                "  \"title\": \"Automation Product\",\n" +
                "  \"price\": 199,\n" +
                "  \"description\": \"training demo\",\n" +
                "  \"image\": \"https://test.png\",\n" +
                "  \"category\": \"electronics\"\n" +
                "}";

        Response createRes =
                given()
                    .header("Content-Type", "application/json")
                    .body(createBody)
                .when()
                    .post("/products")
                .then()
                    .statusCode(200)
                    .time(lessThan(3000L))
                    .header("Content-Type", containsString("application/json"))
                    .body("title", equalTo("Automation Product"))
                    .body("price", equalTo(199))
                    .extract().response();

        int productId = createRes.jsonPath().getInt("id");
        Assert.assertTrue(productId > 0);

        // Step 2: Get product by ID
        Response getRes =
                given()
                .when()
                    .get("/products/" + productId)
                .then()
                    .statusCode(200)
                    .time(lessThan(3000L))
                    .body("id", equalTo(productId))
                    .extract().response();

        Assert.assertEquals(getRes.jsonPath().getString("title"), "Automation Product");

        // Step 3: Update the product
        String updateBody = "{\n" +
                "  \"title\": \"Updated Product\",\n" +
                "  \"price\": 250,\n" +
                "  \"description\": \"updated description\",\n" +
                "  \"image\": \"https://updated.png\",\n" +
                "  \"category\": \"electronics\"\n" +
                "}";

        Response updateRes =
                given()
                    .header("Content-Type", "application/json")
                    .body(updateBody)
                .when()
                    .put("/products/" + productId)
                .then()
                    .statusCode(200)
                    .time(lessThan(3000L))
                    .body("title", equalTo("Updated Product"))
                    .body("price", equalTo(250))
                    .body("id", equalTo(productId))
                    .extract().response();

        Assert.assertEquals(updateRes.jsonPath().getString("title"), "Updated Product");

        // Step 4: Delete the product
        Response deleteRes =
                given()
                .when()
                    .delete("/products/" + productId)
                .then()
                    .statusCode(anyOf(is(200), is(204), is(201)))
                    .time(lessThan(3000L))
                    .extract().response();

        // Step 5: Verify that product is deleted
        Response verifyDeleteRes =
                given()
                .when()
                    .get("/products/" + productId)
                .then()
                    .statusCode(200) // API returns 200 with empty body after delete
                    .extract().response();

        Assert.assertTrue(verifyDeleteRes.asString().contains("{}")
                        || verifyDeleteRes.asString().contains("null"));
    }
}
