package id.co.focusrealm.backend.PageModules.GachaPage.dto.response;

import id.co.focusrealm.backend.CommonResponse.BaseResponse;
import id.co.focusrealm.backend.PageModules.GachaPage.GachaCharacterSceneryModel.CharacterModel;
import id.co.focusrealm.backend.PageModules.GachaPage.GachaCharacterSceneryModel.SceneryModel;
import lombok.Data;

@Data
public class ResponseFetchGachaPageModel extends BaseResponse {
    private int user_coins;
    private int user_pity;
    private CharacterModel currentCharacterBanner;
    private SceneryModel currentSceneryBanner;
}
