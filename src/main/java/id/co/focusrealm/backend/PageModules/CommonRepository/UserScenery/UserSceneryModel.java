package id.co.focusrealm.backend.PageModules.CommonRepository.UserScenery;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.Date;

@Data
public class UserSceneryModel {
    private String user_scenery_id;
    private String user_id;
    private String scenery_id;
    private LocalDateTime acquire_date;
    private boolean chosen_scenery;
}
