package id.co.focusrealm.backend.DataBaseModules.FocusSession.dto.Response;

import id.co.focusrealm.backend.CommonResponse.BaseResponse;
import lombok.Data;

@Data
public class ResponseInsertFocusSession extends BaseResponse {

    private int total_coins_made;

}
