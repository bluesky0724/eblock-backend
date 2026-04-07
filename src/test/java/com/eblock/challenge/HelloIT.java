package com.eblock.challenge;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.graphql.GraphQlResponse;

import java.util.Map;

public class HelloIT extends AbstractTest {

    @Test
    public void helloQueryTest() {
        String query = """
            {
              hello
            }
            """;

        GraphQlResponse response = graphql(query, null);

        Assertions.assertTrue(response.getErrors().isEmpty());

        Map<String, Object> data = response.getData();
        Assertions.assertEquals("World!", data.get("hello"));
    }
}