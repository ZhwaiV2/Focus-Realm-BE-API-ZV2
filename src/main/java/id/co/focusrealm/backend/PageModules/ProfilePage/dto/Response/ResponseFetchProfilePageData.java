package id.co.focusrealm.backend.PageModules.ProfilePage.dto.Response;

import id.co.focusrealm.backend.CommonResponse.BaseResponse;
import id.co.focusrealm.backend.DataBaseModules.Analytics.AnalyticsModel;
import id.co.focusrealm.backend.DataBaseModules.FocusSession.FocusSessionModel;
import lombok.Data;

import java.util.List;

@Data
public class ResponseFetchProfilePageData extends BaseResponse {

    private String username;
    private String email;

    private String profile_picture_file_name;

    private AnalyticsModel allTimeUserStatistics;
    private List<FocusSessionModel> allUserFocusSessionList;

}
