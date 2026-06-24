package tests;

import com.github.javafaker.Faker;
import models.cases.CaseRq;
import models.cases.CaseRs;
import org.testng.annotations.Test;

import static adapters.CaseAdapter.createCase;
import static org.testng.Assert.assertTrue;

public class CaseAPITest {

    Faker faker = new Faker();
    CaseRq rq = CaseRq.builder()
            .description(faker.lorem().sentence(3))
            .status(faker.number().numberBetween(0, 2))
            .preconditions(faker.lorem().sentence(3))
            .postconditions(faker.lorem().sentence(3))
            .title(faker.lorem().sentence(3))
            .severity(faker.number().numberBetween(0, 6))
            .priority(faker.number().numberBetween(0, 3))
            .behavior(faker.number().numberBetween(1, 4))
            .type(faker.number().numberBetween(1, 11))
            .layer(faker.number().numberBetween(0, 3))
            .isManual(1)
            .createdAt("2026-04-29T15:00:00Z")
            .updatedAt("2026-04-29T15:00:00Z")
            .build();

    @Test
    public void checkCreateCase() {
        String codeProject = "JIGGLYPUFF";
        CaseRs rs = createCase(rq, codeProject);
        assertTrue(rs.status);
    }
}
