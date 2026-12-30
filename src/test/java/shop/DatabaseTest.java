package shop;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;

import org.junit.jupiter.api.Test;

// A test of the course: does the database of the job answer on localhost?
class DatabaseTest {

    @Test
    void theDatabaseAnswers() throws Exception {
        String url = "jdbc:postgresql://localhost:5432/shop";
        try (Connection c = DriverManager.getConnection(url, "shop", "invented-for-the-test");
             ResultSet r = c.createStatement().executeQuery("select 1")) {
            assertTrue(r.next());
        }
    }
}
