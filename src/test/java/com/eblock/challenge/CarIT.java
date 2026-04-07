package com.eblock.challenge;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.graphql.GraphQlResponse;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Transactional
public class CarIT extends AbstractTest {
    // DO NOT MODIFY ANY TEST IN THIS CLASS. Feel free to add your own additional tests below

    @Test
    @DirtiesContext
    @Disabled("Must pass after completing task #1")
    @SuppressWarnings("unchecked")
    public void carQueryTest() {
        String query = """
            query($id: ID!) {
              car(id: $id) {
                id
                color
                makeName
                modelName
                year
              }
            }
            """;

        GraphQlResponse response = graphql(query, Map.of("id", "5ed6092b-6924-4d31-92d0-b77d4d777b46"));

        Assertions.assertTrue(response.getErrors().isEmpty());

        Map<String, Object> data = response.getData();
        Map<String, Object> car = (Map<String, Object>) data.get("car");

        Assertions.assertEquals("5ed6092b-6924-4d31-92d0-b77d4d777b46", car.get("id"));
        Assertions.assertEquals("RED", car.get("color"));
        Assertions.assertEquals("Ford", car.get("makeName"));
        Assertions.assertEquals("F150", car.get("modelName"));
        Assertions.assertEquals(2018, car.get("year"));
    }

    @Test
    @DirtiesContext
    @Disabled("Must pass after completing task #1")
    @SuppressWarnings("unchecked")
    public void carMutationTest() {
        String query = """
            mutation($color: Color!, $makeId: ID!, $modelId: ID!, $year: Int!) {
              carCreate(
                color: $color
                makeId: $makeId
                modelId: $modelId
                year: $year
              ) {
                id
                color
                makeName
                modelName
                year
              }
            }
            """;

        GraphQlResponse response = graphql(query, Map.of(
            "color", "WHITE",
            "makeId", "a64c44da-412a-4611-a44e-5b203dcd026f",
            "modelId", "0f157c3f-3125-4594-8f9f-40c1b2f35827",
            "year", 2019
        ));

        Assertions.assertTrue(response.getErrors().isEmpty());

        Map<String, Object> data = response.getData();
        Map<String, Object> car = (Map<String, Object>) data.get("carCreate");

        Assertions.assertFalse(((String) car.get("id")).isEmpty());
        Assertions.assertEquals("WHITE", car.get("color"));
        Assertions.assertEquals("Honda", car.get("makeName"));
        Assertions.assertEquals("Accord", car.get("modelName"));
        Assertions.assertEquals(2019, car.get("year"));
    }

    @Test
    @DirtiesContext
    @Disabled("Must pass after completing task #2")
    public void carMutationYearBelowMinTest() {
        String query = """
            mutation($color: Color!, $makeId: ID!, $modelId: ID!, $year: Int!) {
              carCreate(
                color: $color
                makeId: $makeId
                modelId: $modelId
                year: $year
              ) {
                id
              }
            }
            """;

        GraphQlResponse response = graphql(query, Map.of(
            "color", "BLUE",
            "makeId", "a64c44da-412a-4611-a44e-5b203dcd026f",
            "modelId", "0f157c3f-3125-4594-8f9f-40c1b2f35827",
            "year", 1899
        ));

        Assertions.assertFalse(response.getErrors().isEmpty());

        var errors = response.getErrors();
        Assertions.assertEquals(1, errors.size());
        Assertions.assertEquals("Year out of range", errors.getFirst().getMessage());
    }

    @Test
    @DirtiesContext
    @Disabled("Must pass after completing task #2")
    public void carMutationYearAboveMaxTest() {
        String query = """
            mutation($color: Color!, $makeId: ID!, $modelId: ID!, $year: Int!) {
              carCreate(
                color: $color
                makeId: $makeId
                modelId: $modelId
                year: $year
              ) {
                id
              }
            }
            """;

        GraphQlResponse response = graphql(query, Map.of(
            "color", "BLUE",
            "makeId", "a64c44da-412a-4611-a44e-5b203dcd026f",
            "modelId", "0f157c3f-3125-4594-8f9f-40c1b2f35827",
            "year", 2022
        ));

        Assertions.assertFalse(response.getErrors().isEmpty());

        var errors = response.getErrors();
        Assertions.assertEquals(1, errors.size());
        Assertions.assertEquals("Year out of range", errors.getFirst().getMessage());
    }

    @Test
    @DirtiesContext
    @Disabled("Must pass after completing task #2")
    public void carMutationInvalidModelIdTest() {
        String query = """
            mutation($color: Color!, $makeId: ID!, $modelId: ID!, $year: Int!) {
              carCreate(
                color: $color
                makeId: $makeId
                modelId: $modelId
                year: $year
              ) {
                id
              }
            }
            """;

        GraphQlResponse response = graphql(query, Map.of(
            "color", "BLUE",
            "makeId", "a64c44da-412a-4611-a44e-5b203dcd026f",
            "modelId", "<invalid-model-id>",
            "year", 2019
        ));

        Assertions.assertFalse(response.getErrors().isEmpty());

        var errors = response.getErrors();
        Assertions.assertEquals(1, errors.size());
        Assertions.assertEquals("Invalid model ID", errors.getFirst().getMessage());
    }

    @Test
    @DirtiesContext
    @Disabled("Must pass after completing task #3")
    @SuppressWarnings("unchecked")
    public void carListQueryFilterByColor() {
        String query = """
            query($limit: Int!, $color: Color!, $ascending: Boolean!) {
              carList(
                limit: $limit
                color: $color
                ascending: $ascending
              ) {
                id
                color
              }
            }
            """;

        GraphQlResponse response = graphql(query, Map.of(
            "limit", 10,
            "color", "BLUE",
            "ascending", true
        ));

        Assertions.assertTrue(response.getErrors().isEmpty());

        Map<String, Object> data = response.getData();
        List<Map<String, Object>> carList = (List<Map<String, Object>>) data.get("carList");

        Assertions.assertEquals(1, carList.size());
        Assertions.assertEquals("bcc1da6d-393a-4232-870f-80a759ac4fe1", carList.getFirst().get("id"));
        Assertions.assertEquals("BLUE", carList.getFirst().get("color"));
    }

    @Test
    @DirtiesContext
    @Disabled("Must pass after completing task #3")
    @SuppressWarnings("unchecked")
    public void carListQuerySortByColorAscending() {
        String query = """
            query($limit: Int!, $ascending: Boolean!) {
              carList(
                limit: $limit
                ascending: $ascending
              ) {
                id
                color
              }
            }
            """;

        GraphQlResponse response = graphql(query, Map.of(
            "limit", 2,
            "ascending", true
        ));

        Assertions.assertTrue(response.getErrors().isEmpty());

        Map<String, Object> data = response.getData();
        List<Map<String, Object>> carList = (List<Map<String, Object>>) data.get("carList");

        Assertions.assertEquals(2, carList.size());
        Assertions.assertEquals("BLACK", carList.get(0).get("color"));
        Assertions.assertEquals("BLUE", carList.get(1).get("color"));
    }

    @Test
    @DirtiesContext
    @Disabled("Must pass after completing task #3")
    @SuppressWarnings("unchecked")
    public void carListQuerySortByColorDescending() {
        String query = """
            query($limit: Int!, $ascending: Boolean!) {
              carList(
                limit: $limit
                ascending: $ascending
              ) {
                id
                color
              }
            }
            """;

        GraphQlResponse response = graphql(query, Map.of(
            "limit", 2,
            "ascending", false
        ));

        Assertions.assertTrue(response.getErrors().isEmpty());

        Map<String, Object> data = response.getData();
        List<Map<String, Object>> carList = (List<Map<String, Object>>) data.get("carList");

        Assertions.assertEquals(2, carList.size());
        Assertions.assertEquals("WHITE", carList.get(0).get("color"));
        Assertions.assertEquals("RED", carList.get(1).get("color"));
    }

    @Test
    @DirtiesContext
    @Disabled("Must pass after completing task #5")
    @SuppressWarnings("unchecked")
    public void carUpdateTest() {
        String mutation = "Add mutation here";
        GraphQlResponse response = graphql(mutation, Map.of(
            "id", "5ed6092b-6924-4d31-92d0-b77d4d777b46",
            "color", "BLUE",
            "year", 2019
        ));

        Assertions.assertTrue(response.getErrors().isEmpty());

        Map<String, Object> data = response.getData();
        Map<String, Object> car = (Map<String, Object>) data.get("carUpdate");

        Assertions.assertEquals("5ed6092b-6924-4d31-92d0-b77d4d777b46", car.get("id"));
        Assertions.assertEquals("BLUE", car.get("color"));
        Assertions.assertEquals(2019, car.get("year"));
    }

    // ANY NEW TESTS CAN BE ADDED BELOW HERE...
}
