package id.co.focusrealm.backend.PageModules.LoginPage;

import id.co.focusrealm.backend.PageModules.GachaPage.GachaCharacterSceneryModel.SceneryModel;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Slf4j
@Repository
public class LoginPageRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public void insertUser(LoginPageModel user) {
        try {

            String insertUserSql = """
                    INSERT INTO "User" (
                    user_id, music_id, ambient_id,
                    username, email, password, coins, pity, created_at
                    ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
                    """;

            jdbcTemplate.update(insertUserSql,
                    user.getUser_Id(),
                    user.getMusic_Id(),
                    user.getAmbient_Id(),
                    user.getUsername(),
                    user.getEmail(),
                    user.getPassword(),
                    user.getCoins(),
                    user.getPity(),
                    user.getCreated_at()
            );

        } catch (Exception e) {
            log.error("Error At UserRepository.insertUser");
            throw new RuntimeException(e);
        }
    }

    public boolean checkHasValue(){
        boolean check = false;

        try {

            String checkHasValueSql = """
                    SELECT COUNT(*) FROM "User"
            """;

            int hasValue =  jdbcTemplate.queryForObject(checkHasValueSql, Integer.class);

            if(hasValue > 0){
                check = true;
            } else {
                check = false;
            }

        } catch (Exception e) {
            log.error("Error At UserRepository.checkHasValue");
            throw new RuntimeException(e);
        }

        return check;
    }

    public String fetchUser(String username) {
        try {

            String fetchUserSql = """
                    SELECT user_id FROM "User" WHERE username = ?
                    """;

            String result = jdbcTemplate.queryForObject(fetchUserSql, new Object[]{username}, (rs, rowNum) -> {
                String temp;
                return temp = rs.getString("user_id");
            });

            return result;

        } catch (Exception e) {
            log.error("Error At UserRepository.fetchUser");
            throw new RuntimeException(e);
        }
    }

    public boolean checkUserNameExists(String userName){
        boolean check = false;
        try {

            String checkUserNameExistsSql = """
                        SELECT COUNT (username) FROM "User" WHERE username = ?;
                    """;

            int hasValue =  jdbcTemplate.queryForObject(checkUserNameExistsSql, Integer.class, userName);

            if(hasValue > 0){
                check = true;
            } else {
                check = false;
            }

        } catch (Exception e) {
            log.error("Error At UserRepository.checkUserNameExists");
            throw new RuntimeException(e);
        }
        return check;
    }

    public String getUserHashedPassword(String userName){
        try {

            String getUserHashedPasswordSql = """
                SELECT password FROM "User" WHERE username = ?
            """;

            String hashedPassword =  jdbcTemplate.queryForObject(getUserHashedPasswordSql, String.class, userName);
            return hashedPassword;

        } catch (Exception e) {
            log.error("Error At UserRepository.checkPasswordCorrect");
            throw new RuntimeException(e);
        }
    }

    public boolean checkEmailTaken(String email){
        boolean check = false;

        try {
            String checkEmailTakenSql = """
                    SELECT COUNT (username) FROM "User" WHERE email = ?
                    """;

            int hasValue =  jdbcTemplate.queryForObject(checkEmailTakenSql, Integer.class, email);

            if(hasValue > 0){
                check = true;
            } else  {
                check = false;
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return check;
    }

}
