package bdd;

import io.cucumber.java.en.*;
import io.restassured.response.Response;

import java.util.List;

import static io.restassured.RestAssured.given;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class ApiSteps {
    private String baseUrl;
    private String reqBody;
    private Response res;

    @Given("base url {string}")
    public void base_url(String url) { baseUrl = url; reqBody = null; }

    @And("body:")
    public void body(String doc) { reqBody = doc; }

    @When("I GET {string}")
    public void i_get(String path) {
        res = given().baseUri(baseUrl).when().get(path);
    }

    @When("I POST {string}")
    public void i_post(String path) {
        res = given().baseUri(baseUrl)
                .header("Content-Type", "application/json")
                .body(reqBody == null ? "{}" : reqBody)
                .when().post(path);
    }

    // === YENİLER ===
    @When("I PUT {string}")
    public void i_put(String path) {
        res = given().baseUri(baseUrl)
                .header("Content-Type", "application/json")
                .body(reqBody == null ? "{}" : reqBody)
                .when().put(path);
    }

    @When("I PATCH {string}")
    public void i_patch(String path) {
        res = given().baseUri(baseUrl)
                .header("Content-Type", "application/json")
                .body(reqBody == null ? "{}" : reqBody)
                .when().patch(path);
    }

    @When("I DELETE {string}")
    public void i_delete(String path) {
        res = given().baseUri(baseUrl).when().delete(path);
    }

    @Then("status code is {int}")
    public void status_code_is(int code) {
        assertThat(res.statusCode(), is(code));
    }

    @Then("json array length is at least {int}")
    public void json_array_length_is_at_least(int min) {
        List<Object> list = res.jsonPath().getList("$");
        assertThat(list.size(), greaterThanOrEqualTo(min));
    }

    @Then("json path {string} is {int}")
    public void json_path_is_int(String jsonPath, int expected) {
        assertThat(res.jsonPath().getInt(jsonPath), is(expected));
    }

    // string değer doğrulama (title vs.)
    @Then("json path {string} is {string}")
    public void json_path_is_string(String jsonPath, String expected) {
        assertThat(res.jsonPath().getString(jsonPath), is(expected));
    }

    @Then("json path {string} exists")
    public void json_path_exists(String jsonPath) {
        assertThat(res.jsonPath().get(jsonPath), notNullValue());
    }
}
