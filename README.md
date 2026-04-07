# EBlock Interview Challenge

## Introduction
Welcome to the EBlock Interview Challenge. Please carefully read the instructions and complete the assigned tasks.
You can modify any file in the project unless otherwise stated.
Please commit your changes into a new branch and create a pull request when the challenge is complete.

Good luck!

## Technology stack
- Spring Boot as the main application framework
- Spring Data JPA + Hibernate as persistence layer
- Flyway as DB migration framework <https://flywaydb.org/documentation>
- Spring for GraphQL as API layer <https://docs.spring.io/spring-graphql/reference/index.html>
- Lombok for boilerplate elimination <https://projectlombok.org/setup/intellij>
- IntelliJ IDEA is a recommended IDE

## Quickstart

1. Execute `mvn spring-boot:run` in the root of the project.
2. Open <http://localhost:8080/graphiql>.
3. Try executing this query: `{ hello }`. You should see `World!` in the response body.
4. Open <http://localhost:8080/h2-console>; set `JDBC URL` to `jdbc:h2:mem:eblock`.
5. Click `Connect` and explore the database schema.
    
## Challenge

**Before you start:** in the codebase you may notice some inconsistencies or pieces worth improving\optimizing\refactoring. 
In such case, please refactor it to a more optimal way.

### Complete the following tasks:

1. Add a new field `year: Int!` to the `Car` type which stores the year when the car was manufactured. Start by editing
   `src/main/resources/schema.graphqls` and then update all layers as necessary. Migrate all Chevrolets to year `2020` and all other cars
   to year `2018`.
2. Handle these potential invalid inputs in the `carCreate` mutation:
   - invalid model ID
   - year out of range [1900-2021]
3. Create a new class `CarListQuery` and add a query handler that returns a list of cars: 
   ```graphql
   type Query {
     carList(
       limit: Int! 
       ascending: Boolean! = true
       color: Color
     ): [Car!]!
   }
   ```
   - results are filtered by the specified `color` unless the parameter is `null` or omitted
   - results are sorted by `color` (alphabetically) in the direction specified by `ascending`
   - results can have up to `limit` of elements
4. Add a new type called `Customer` and a way to query and create it:
   ```graphql
   type Customer { 
     id: ID!
     firstName: String 
     lastName: String!
     # list of cars that the customer is interested in
     carsInterested: [Car!]!
   }
   
   type Query {
     customer(id: ID!): Customer
   }
   
   type Mutation {
     customerCreate(
       firstName: String
       lastName: String!
       carsInterestedIds: [ID!]!
     ): Customer
   }
   ``` 
   - use `V03` migration to add sample data
   - implement type resolver `GraphQLResolver<Customer>` to resolve the `carsInterested` field
   - add tests to file `CustomerIT` similar to those in `CarIT`
5. Add a new mutation `carUpdate` that updates the `color` or `year` of an existing car:
    - Create GraphQL schema definition and Java mutation class to handle update 
    - Handle invalid inputs
    - Consider concurrent updates
    - Write `V04` migration to add any required db changes
    
6. Add a new service which will log(level INFO) a report every 30 seconds with the following data:
    - Number of vehicles aggregated by Make. 
      Should be ordered by the number DESC and show only makes where the number is higher than 2(threshold may be changed in the future).
    - Number of interested customers aggregated by car color, sorted by that number DESC.
    
    Result example:
    ```
    Number of vehicles by make:
        Ford : 8
        Audi : 4
        Honda : 3
    
    Number of interested customers by vehicle color:
        RED : 16
        SILVER : 10
        WHITE : 7
    ```

## Bonus challenge
Currently, an invalid car record can be created where a car has a model that does not belong to its make,
(for example the car with ID `bcc1da6d-393a-4232-870f-80a759ac4fe1`: `Pilot` is a `Honda's` model). Think about how could you prevent this from happening and
how would you fix the existing invalid records. Implementing the solution is not necessary as long as you can describe it.

## Evaluation criteria
- Completeness of assigned tasks 
- Test implementation
- Code style and consistency with the existing codebase (this doesn't mean you can't improve existing code)
- Effective use of git
