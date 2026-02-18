package persistence;


import entities.Member;
import exceptions.DatabaseException;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class MemberMapper {

    private DatabaseConnector databaseConnector;

    public MemberMapper(DatabaseConnector databaseConnector) {
        this.databaseConnector = databaseConnector;
    }

    public Member getMemberById(int id) throws DatabaseException {

        String sql = "select * from member where member_id = ?";

        try (Connection connection = databaseConnector.getConnection()) {
            try (PreparedStatement ps = connection.prepareStatement(sql)) {
                ps.setInt(1, id);

                ResultSet rs = ps.executeQuery();

                rs.next();
                String name = rs.getString("name");
                String address = rs.getString("address");
                int postalCode = rs.getInt("postal_code");
                Member member = new Member(id, name, address, postalCode);
                return member;
            }
        }
        catch (SQLException e) {
            throw new DatabaseException("Der findes ikke et medlem med id = " + id);
        }
    }



}
