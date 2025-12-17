#!/bin/bash
# Quick Database Query Tool for Derby

QUERY="$1"

if [ -z "$QUERY" ]; then
    echo "Usage: ./query-db.sh \"SELECT * FROM tablename\""
    echo ""
    echo "Examples:"
    echo "  ./query-db.sh \"SELECT * FROM HD_Customer\""
    echo "  ./query-db.sh \"SELECT * FROM product\""
    echo "  ./query-db.sh \"SHOW TABLES\""
    echo ""
    echo "Available tables:"
    echo "  - HD_Customer (customers table)"
    echo "  - product (products table)"
    exit 1
fi

# Compile and run a quick Java program to query the DB
cat > /tmp/QueryDB.java << 'JAVA_EOF'
import java.sql.*;

public class QueryDB {
    public static void main(String[] args) {
        // Try both locations: project dir and GlassFish dir
        String dbUrl = "jdbc:derby:/home/happyman/glassfish7/glassfish/domains/domain1/config/shoestoredb;create=false;user=shoestoredb;password=shoestoredb";
        String query = args[0];

        try (Connection conn = DriverManager.getConnection(dbUrl);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            ResultSetMetaData meta = rs.getMetaData();
            int columnCount = meta.getColumnCount();

            // Print column headers
            System.out.println("========================================");
            for (int i = 1; i <= columnCount; i++) {
                System.out.print(meta.getColumnLabel(i));
                if (i < columnCount) System.out.print(" | ");
            }
            System.out.println();
            System.out.println("========================================");

            // Print rows
            int rowCount = 0;
            while (rs.next()) {
                for (int i = 1; i <= columnCount; i++) {
                    System.out.print(rs.getString(i));
                    if (i < columnCount) System.out.print(" | ");
                }
                System.out.println();
                rowCount++;
            }

            System.out.println("========================================");
            System.out.println("Total rows: " + rowCount);

        } catch (SQLException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}
JAVA_EOF

# Compile
javac -cp lib/derby.jar /tmp/QueryDB.java 2>/dev/null

# Run
java -cp /tmp:lib/derby.jar QueryDB "$QUERY"
