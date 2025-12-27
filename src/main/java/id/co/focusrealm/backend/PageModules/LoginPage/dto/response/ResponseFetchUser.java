package id.co.focusrealm.backend.PageModules.LoginPage.dto.response;

import id.co.focusrealm.backend.CommonResponse.BaseResponse;
import lombok.Data;

@Data
public class ResponseFetchUser extends BaseResponse {

    private String user_Id;
    private String accessToken;

}
