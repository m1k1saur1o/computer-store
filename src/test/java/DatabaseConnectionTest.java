
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.computec.computerstore.database.DBConnection;

public class DatabaseConnectionTest {

    @Test
    void shouldReturnSameConnectionForSingleton() {
        Connection firstConnection = DBConnection.get();
        Connection secondConnection = DBConnection.get();
        assertSame(firstConnection, secondConnection, "Singleton should always return the same connection instance");
    }

    @Test
    void shouldHaveValidOpenConnection() throws SQLException {
        Connection connection = DBConnection.get();
        assertNotNull(connection, "Connection should not be null");
        assertFalse(connection.isClosed(), "Connection should be open");
    }

    @Test
    void shouldExecuteSimpleQuerySuccessfully() throws SQLException {
        try (Statement statement = DBConnection.get().createStatement();
             ResultSet resultSet = statement.executeQuery("SELECT 1")) {

            assertTrue(resultSet.next(), "Result set should contain at least one row");
            assertEquals(1, resultSet.getInt(1), "Query 'SELECT 1' should return 1");
        }
    }
}