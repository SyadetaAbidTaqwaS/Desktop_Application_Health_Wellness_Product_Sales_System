package com.gstock.utils;
// Contoh: Kelas IdGenerator.java (atau bisa di UserRepository jika mau)

import java.sql.ResultSet;
import java.sql.SQLException;

import com.gstock.models.Model;

public class IdGenerator {

    /**
     *
     * 
     * @param tableName
     * @param idColumn
     * @param prefix
     * @return
     */
    public static String generateNextId(String tableName, String idColumn, String prefix) throws SQLException {

        String latestId = prefix + "0001";
        String SQL_SELECT_LAST = String.format("SELECT %s FROM %s ORDER BY %s DESC LIMIT 1", idColumn, tableName,
                idColumn);

        try {
            ResultSet rs = Model.getInstance().getAuthFactory().getSession().prepareStatement(SQL_SELECT_LAST)
                    .executeQuery();

            if (rs.next()) {
                latestId = rs.getString(idColumn);
            }
        } catch (SQLException e) {
            e.printStackTrace();

        }
        int number = Integer.parseInt(latestId.substring(prefix.length()));
        int nextNumber = number + 1;
        String nextNumberPadded = String.format("%04d", nextNumber);
        return prefix + nextNumberPadded;
    }
}