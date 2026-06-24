package adapters;

import io.restassured.module.jsv.JsonSchemaValidator;
import models.project.ProjectRq;
import models.project.ProjectRs;

import static io.restassured.RestAssured.given;

public class ProjectAdapter extends BaseAdapter {

    public static ProjectRs createProject(ProjectRq projectRq) {
        return given()
                .spec(spec)
                .body(gson.toJson(projectRq))
                .log().all()
                .when()
                .post("/project")
                .then()
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("schema/projectSchema.json"))
                .log().all()
                .spec(ok200)
                .extract()
                .as(ProjectRs.class);
    }

    public static void getProject(String code) {
        given()
                .spec(spec)
                .pathParam("code", code)
                .log().all()
                .when()
                .get("/project/{code}")
                .then()
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("schema/projectSchema.json"))
                .log().all()
                .spec(ok200);
    }

    public static void deleteProject(String code) {
        given()
                .spec(spec)
                .pathParam("code", code)
                .log().all()
                .when()
                .delete("/project/{code}")
                .then()
                .log().all()
                .spec(ok200);
    }
}
