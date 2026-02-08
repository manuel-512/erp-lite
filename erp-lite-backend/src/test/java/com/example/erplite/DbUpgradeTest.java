package com.example.erplite;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.io.ClassPathResource;
import org.springframework.jdbc.datasource.init.ScriptUtils;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;

@SpringBootTest
public class DbUpgradeTest {

    @Autowired
    private DataSource dataSource;

    @Test
    public void runUpgradeScript() throws SQLException {
        try (Connection conn = dataSource.getConnection()) {
            ScriptUtils.executeSqlScript(conn, new ClassPathResource("sql/V1.1__Security_Upgrade.sql"));
            System.out.println("Database upgraded successfully!");
        }
    }
}
