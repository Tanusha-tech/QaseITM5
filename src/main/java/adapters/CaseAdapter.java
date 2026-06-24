package adapters;

import io.restassured.module.jsv.JsonSchemaValidator;
import models.cases.CaseRq;
import models.cases.CaseRs;

import static io.restassured.RestAssured.given;

public class CaseAdapter extends BaseAdapter {

    public static CaseRs createCase(CaseRq rq, String codeProject) {
        return given()
                .spec(spec)
                .pathParam("code", codeProject)
                .body(gson.toJson(rq))
                .log().all()
                .when()
                .post("/case/{code}")
                .then()
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("schema/caseSchecma.json"))
                .log().all()
                .spec(ok200)
                .extract()
                .as(CaseRs.class);
    }
}
