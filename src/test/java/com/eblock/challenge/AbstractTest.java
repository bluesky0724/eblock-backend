package com.eblock.challenge;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.graphql.test.autoconfigure.tester.AutoConfigureHttpGraphQlTester;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.graphql.GraphQlResponse;
import org.springframework.graphql.test.tester.HttpGraphQlTester;

import java.util.Map;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureHttpGraphQlTester
public abstract class AbstractTest {

    @Autowired
    private HttpGraphQlTester httpGraphQlTester;

    public GraphQlResponse graphql(String query, Map<String, Object> variables) {
        var request = httpGraphQlTester.document(query);
        if (variables != null) {
            request = request.variables(variables);
        }
        return request.execute().returnResponse();
    }
}