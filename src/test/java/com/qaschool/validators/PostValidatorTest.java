package com.qaschool.validators;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class PostValidatorTest {

    private PostValidator validator;

    @BeforeClass
    public void setup() {
        validator = new PostValidator();
    }

    @DataProvider(name = "postDataProvider")
    public Object[][] postDataProvider() {

        String longText = "a".repeat(260);

        return new Object[][]{
                {null, "ERROR_EMPTY"},
                {"", "ERROR_EMPTY"},
                {"Acest post vorbește despre politică și nu este permis.", "ERROR_FORBIDDEN"},
                {longText, "ERROR_TOO_LONG"},
                {"Acesta este un post valid și scurt.", "POST_VALID"}
        };
    }

    @Test(dataProvider = "postDataProvider")
    public void testPostValidationScenarios(String postBody, String expectedStatus) {
        String actual = validator.getPostStatus(postBody);
        Assert.assertEquals(actual, expectedStatus);
    }
}
