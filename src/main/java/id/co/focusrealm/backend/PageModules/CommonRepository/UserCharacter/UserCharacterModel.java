package id.co.focusrealm.backend.PageModules.CommonRepository.UserCharacter;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.Date;

@Data
public class UserCharacterModel {
    private String user_character_id;
    private String user_id;
    private String character_id;
    private LocalDateTime acquire_date;
    private boolean chosen_character;
}
