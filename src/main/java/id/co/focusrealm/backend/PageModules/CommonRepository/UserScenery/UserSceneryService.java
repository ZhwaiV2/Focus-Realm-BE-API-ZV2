package id.co.focusrealm.backend.PageModules.CommonRepository.UserScenery;

import id.co.focusrealm.backend.CommonFunctions.Utility;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class UserSceneryService {

    @Autowired
    private UserSceneryRepository userSceneryRepository;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private Utility utility;

    public String insertUserScenery(UserSceneryModel userSceneryModel){

        try {

            userSceneryModel.setUser_scenery_id(generateUserSceneryId());
            userSceneryRepository.insertUserScenery(userSceneryModel);

        } catch (Exception e) {
            log.error("Error at UserSceneryService insertUserScenery", e);
            throw new RuntimeException(e);
        }

        return userSceneryModel.getUser_scenery_id();

    }

    public String generateUserSceneryId(){
        String newUserSceneryId = null;

        try {

            newUserSceneryId = Utility.generateId();

        } catch (Exception e) {
            log.error("Error at UserSceneryService generateUserSceneryId", e);
            throw new RuntimeException(e);
        }

        return newUserSceneryId;
    }

}
