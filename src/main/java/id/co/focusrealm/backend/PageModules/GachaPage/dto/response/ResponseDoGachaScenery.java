package id.co.focusrealm.backend.PageModules.GachaPage.dto.response;

import id.co.focusrealm.backend.CommonResponse.BaseResponse;
import id.co.focusrealm.backend.PageModules.GachaPage.GachaCharacterSceneryModel.SceneryModel;
import lombok.Data;

import java.util.ArrayList;

@Data
public class ResponseDoGachaScenery extends BaseResponse {

    private ArrayList<SceneryModel> obtainedScenery;
    private int user_coins;
    private int user_pity;

}
