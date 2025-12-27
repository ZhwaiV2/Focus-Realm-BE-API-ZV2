package id.co.focusrealm.backend.PageModules.ProfilePage;

import id.co.focusrealm.backend.PageModules.ProfilePage.dto.Response.ResponseFetchProfilePageData;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Slf4j
@Repository
public class ProfilePageRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public ResponseFetchProfilePageData fetchUserData(String user_id){

        try {

            String fetchUserDataSql = "SELECT us.username, us.email, c.file_name\n" +
                    "FROM \"User\" us \n" +
                    "JOIN usercharacter uc ON us.user_id = uc.user_id\n" +
                    "JOIN character c ON uc.character_id = c.character_id\n" +
                    "WHERE us.user_id = ? AND uc.chosen_character = true";

            ResponseFetchProfilePageData result = jdbcTemplate.queryForObject(fetchUserDataSql, new Object[]{user_id},
                    (rs, rowNum) -> {
                        ResponseFetchProfilePageData temp = new ResponseFetchProfilePageData();
                        temp.setUsername(rs.getString("username"));
                        temp.setEmail(rs.getString("email"));
                        temp.setProfile_picture_file_name(rs.getString("file_name"));
                        return temp;
                    }
            );

            return result;

        } catch (Exception e) {
            log.error("ERROR At ProfilePageRepository, fetchUserData");
            throw new RuntimeException(e);
        }

    }

    public void updateUserName(String username, String user_id){

        try {
            String updateUserNameSql = "UPDATE \"User\"\n" +
                    "SET username = ?\n" +
                    "WHERE user_id = ?;";

            jdbcTemplate.update(updateUserNameSql, username, user_id);

        } catch (Exception e) {
            log.error("Error at ProfilePageRepository, updateUserName");
            throw new RuntimeException(e);
        }

    }

    public void updateUserPassword(String hashedPassword, String user_id){

        try {
            String updateUserPasswordSql = "UPDATE \"User\"\n" +
                    "SET password = ?\n" +
                    "WHERE user_id = ?";

            jdbcTemplate.update(updateUserPasswordSql, hashedPassword, user_id);

        } catch (Exception e) {
            log.error("Error at ProfilePageRepository, updateUserPassword");
            throw new RuntimeException(e);
        }

    }

    public void updateEmail(String email, String user_id){

        try {
            String updateEmailSql = "UPDATE \"User\"\n" +
                    "SET email = ?\n" +
                    "WHERE user_id = ?";

            jdbcTemplate.update(updateEmailSql, email, user_id);

        } catch (Exception e) {
            log.error("Error at ProfilePageRepository, updateEmail");
            throw new RuntimeException(e);
        }

    }

}
