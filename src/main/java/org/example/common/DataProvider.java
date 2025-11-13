package org.example.common;

import com.mysql.cj.jdbc.MysqlDataSource;

import javax.sql.DataSource;
import java.sql.SQLException;

public class DataProvider {

    private static DataSource dataSource;

    private DataProvider() {}

    public static DataSource getDataSource() {
        if(dataSource == null) {
            var ds = new MysqlDataSource();
            ds.setURL("jdbc:mysql://localhost:3306/ad");
            ds.setUser("root");
            ds.setPassword("root");
            dataSource = ds;
        }
        return dataSource;
    }

}
