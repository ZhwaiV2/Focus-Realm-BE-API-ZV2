package id.co.focusrealm.backend.DataBaseModules.FocusSession.dto.Request;

import id.co.focusrealm.backend.CommonResponse.BaseResponse;
import lombok.Data;

@Data
public class RequestInsertFocusSession extends BaseResponse {

    private String user_id;
    private int total_focus_duration;
    private int total_break_duration;
    private int interval;

}
