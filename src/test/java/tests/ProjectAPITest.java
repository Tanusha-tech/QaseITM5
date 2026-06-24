package tests;

import adapters.ProjectAdapter;
import com.github.javafaker.Faker;
import models.project.ProjectRq;
import models.project.ProjectRs;
import org.testng.annotations.Test;


import static adapters.ProjectAdapter.createProject;
import static adapters.ProjectAdapter.getProject;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class ProjectAPITest {

    Faker faker = new Faker();
    ProjectRq rq = ProjectRq.builder()
            .title("Test")
            .code(faker.pokemon().name())
            .description("test")
            .group("test")
            .access("all")
            .build();

    @Test
    public void checkCRUDProject() {
        ProjectRs rs = createProject(rq);
        assertTrue(rs.status);
        assertEquals(rs.result.code, rq.getCode().toUpperCase());
        getProject(rq.getCode().toUpperCase());
        ProjectAdapter.deleteProject(rq.getCode().toUpperCase());
    }
}
