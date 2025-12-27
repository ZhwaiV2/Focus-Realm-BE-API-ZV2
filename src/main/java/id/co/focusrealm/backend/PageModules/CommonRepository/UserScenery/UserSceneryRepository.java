package id.co.focusrealm.backend.PageModules.CommonRepository.UserScenery;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Slf4j
@Repository
public class UserSceneryRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public void insertUserScenery(UserSceneryModel userSceneryModel){

        try {
            String insertUserCharacterSql = """
                    INSERT INTO "userscenery" (
                    	user_scenery_id, user_id, scenery_id, acquire_date, chosen_scenery
                    ) VALUES (?, ?, ?, ?, ?)
                    """;

            jdbcTemplate.update(insertUserCharacterSql,
                    userSceneryModel.getUser_scenery_id(),
                    userSceneryModel.getUser_id(),
                    userSceneryModel.getScenery_id(),
                    userSceneryModel.getAcquire_date(),
                    userSceneryModel.isChosen_scenery()
            );

        } catch (Exception e) {
            log.info("Error in UserSceneryRepository insertUserScenery");
            throw new RuntimeException(e);
        }

    }

}
