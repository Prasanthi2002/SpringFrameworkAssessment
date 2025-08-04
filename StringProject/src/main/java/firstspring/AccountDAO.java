package firstspring;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.sql.DataSource;

public class AccountDAO {
    private DataSource dataSource;

    public void setDataSource(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public String fetchAccountType(int accountNumber) {
        String accountType = "Unknown";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT account_type FROM accounts WHERE account_number = ?")) {
            ps.setInt(1, accountNumber);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                accountType = rs.getString("account_type");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return accountType;
    }
}