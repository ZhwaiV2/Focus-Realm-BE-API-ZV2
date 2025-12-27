package id.co.focusrealm.backend.PageModules.CommonRepository.UserCharacter;

import id.co.focusrealm.backend.CommonFunctions.Utility;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class UserCharacterService {

    @Autowired
    private UserCharacterRepository userCharacterRepository;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private Utility utility;

    public String insertUserCharacter(UserCharacterModel userCharacterModel){

        try {

            userCharacterModel.setUser_character_id(generateUserCharacterId());
            userCharacterRepository.insertUserCharacter(userCharacterModel);

        } catch (Exception e) {
            log.error("Error at UserCharacterService insertUserCharacter", e);
            throw new RuntimeException(e);
        }

        return  userCharacterModel.getUser_character_id();

    }

    public String generateUserCharacterId(){
        String newUserCharacterId = null;

        try {

            newUserCharacterId = Utility.generateId();

        } catch (Exception e) {
            log.error("Error at userCharacterService generateUserCharacterId", e);
            throw new RuntimeException(e);
        }

        return newUserCharacterId;
    }

}
