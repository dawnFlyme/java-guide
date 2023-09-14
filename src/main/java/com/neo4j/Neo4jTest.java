package com.neo4j;


import org.neo4j.driver.AuthTokens;
import org.neo4j.driver.Driver;
import org.neo4j.driver.GraphDatabase;
import org.neo4j.driver.Record;
import org.neo4j.driver.Result;
import org.neo4j.driver.Session;
import org.neo4j.driver.Values;

public class Neo4jTest {
    public static void main(String[] args) {
        Driver driver = GraphDatabase.driver("bolt://localhost:7687", AuthTokens.basic("neo4j", "xiao_123"));
        Session session = driver.session();

        String jsonString = "{\"name\":\"Alice\",\"age\":30}";

        // Create the node using the JSON string


        String createNodeCypher = "CREATE (n:Person {props}) RETURN n";

        System.out.println(Values.parameters("props", jsonString));

        final Result result = session.run(createNodeCypher, Values.parameters("props", jsonString));


        while (result.hasNext()) {
            Record record = result.next();
            System.out.println( record.get( "age" ).asString() + "" + record.get( "name" ).asString() );
        }
        session.close();
        driver.close();
    }
}
