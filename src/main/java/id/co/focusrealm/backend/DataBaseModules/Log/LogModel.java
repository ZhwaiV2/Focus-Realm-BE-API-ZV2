package id.co.focusrealm.backend.DataBaseModules.Log;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.Date;

@Data
public class LogModel {

    private String log_id;
    private String user_id;
    private String type;
    private LocalDateTime created_at;

}
