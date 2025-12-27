package id.co.focusrealm.backend.PageModules.ProfilePage.dto.Response;

import id.co.focusrealm.backend.CommonResponse.BaseResponse;
import lombok.Data;

@Data
public class ResponseChangeUsername extends BaseResponse {

    private String username;

}
