package id.co.focusrealm.backend.PageModules.HomePage.dto.Response;

import id.co.focusrealm.backend.CommonResponse.BaseResponse;
import lombok.Data;

@Data
public class ResponseFetchHomePageData extends BaseResponse {

    private String username;
    private int user_coins;

    private String scenery_id;
    private String scenery_name;
    private String scenery_file_name;

    private String character_id;
    private String character_name;
    private String character_file_name;

}
