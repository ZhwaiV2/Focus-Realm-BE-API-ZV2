package id.co.focusrealm.backend.PageModules.HomePage;

import id.co.focusrealm.backend.PageModules.HomePage.dto.Response.ResponseFetchHomePageData;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository
@Slf4j
public class HomePageRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    RowMapper<ResponseFetchHomePageData> homePageRowMapper = ((rs, rowNum) -> {
        ResponseFetchHomePageData responseFetchHomePageData = new ResponseFetchHomePageData();

        // User Information For HomePage
        responseFetchHomePageData.setUsername(rs.getString("username"));
        responseFetchHomePageData.setUser_coins(rs.getInt("coins"));

        // Character Information For HomePage
        responseFetchHomePageData.setCharacter_id(rs.getString("character_id"));
        responseFetchHomePageData.setCharacter_name(rs.getString("character_name"));
        responseFetchHomePageData.setCharacter_file_name(rs.getString("character_file_name"));

        // Scenery Information For Homepage
        responseFetchHomePageData.setScenery_id(rs.getString("scenery_id"));
        responseFetchHomePageData.setScenery_name(rs.getString("scenery_name"));
        responseFetchHomePageData.setScenery_file_name(rs.getString("scenery_file_name"));

        return responseFetchHomePageData;
    });

    public ResponseFetchHomePageData fetchHomePageDataByUserId(String user_id){
        try {

            String fetchDataSql = """ 
                        SELECT "User".user_id, "User".username, "User".coins,
                        Character.character_id, Character.character_name, Character.file_name AS "character_file_name",
                        Scenery.scenery_id, Scenery.scenery_name, Scenery.file_name AS "scenery_file_name"
                        
                        FROM "User" JOIN UserCharacter ON "User".user_id = UserCharacter.user_id
                        JOIN Character ON UserCharacter.character_id = Character.character_id
                        JOIN UserScenery ON "User".user_id = UserScenery.user_id
                        JOIN Scenery ON UserScenery.scenery_id = Scenery.scenery_id
                        WHERE UserScenery.chosen_scenery = True AND UserCharacter.chosen_character = True AND "User".user_id = ?
                    """;

            ResponseFetchHomePageData result = jdbcTemplate.queryForObject(fetchDataSql, homePageRowMapper, user_id);

            return result;

        } catch (Exception e) {
            log.error("Error At HomePageRepository.fetchHomePageDataByUserId");
            throw new RuntimeException(e);
        }
    }

}
