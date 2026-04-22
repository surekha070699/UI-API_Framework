package org.example.base;

import io.restassured.RestAssured;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.testng.AbstractTestNGSpringContextTests;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;

@Listeners
@ContextConfiguration(classes = {TestConfig.class})
public class ApiBase extends AbstractTestNGSpringContextTests {
}

