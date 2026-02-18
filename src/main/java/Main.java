import entities.Member;
import exceptions.DatabaseException;
import persistence.DatabaseConnector;
import persistence.MemberMapper;

public class Main {

    private static final String USERNAME = "postgres";
    private static final String PASSWORD = "postgres";
    private static final String URL = "jdbc:postgresql://localhost:5432/library?currentSchema=public";
    private static DatabaseConnector databaseConnector;

    static {
        try {
            databaseConnector = new DatabaseConnector(USERNAME, PASSWORD, URL);
        }
        catch (DatabaseException e) {
            System.out.println(e.getMessage());
        }
    }

    static void main() {
        System.out.println("****** Bibliotek og databaser *****");

        MemberMapper memberMapper = new MemberMapper(databaseConnector);

        try {
            Member m = memberMapper.getMemberById(15);
            System.out.println(m);
        } catch (DatabaseException e){
            System.out.println(e.getMessage());
        }

    }
}
