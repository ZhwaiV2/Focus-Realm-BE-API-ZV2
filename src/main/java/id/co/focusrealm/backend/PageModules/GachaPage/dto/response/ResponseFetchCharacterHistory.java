package id.co.focusrealm.backend.PageModules.GachaPage.dto.response;

import id.co.focusrealm.backend.CommonResponse.BaseResponse;
import id.co.focusrealm.backend.PageModules.GachaPage.HistoryModels.CharacterHistoryModel;
import lombok.Data;

import java.util.ArrayList;

@Data
public class ResponseFetchCharacterHistory extends BaseResponse {

    private ArrayList<CharacterHistoryModel> characterHistoryModels;

}
