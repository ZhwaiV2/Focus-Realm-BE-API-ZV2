package id.co.focusrealm.backend.PageModules.GachaPage.dto.response;

import id.co.focusrealm.backend.CommonResponse.BaseResponse;
import id.co.focusrealm.backend.PageModules.GachaPage.HistoryModels.SceneryHistoryModel;
import lombok.Data;

import java.util.ArrayList;

@Data
public class ResponseFetchSceneryHistory extends BaseResponse {

    private ArrayList<SceneryHistoryModel> sceneryHistoryModels;

}
