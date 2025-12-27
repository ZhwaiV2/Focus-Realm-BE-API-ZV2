package id.co.focusrealm.backend.PageModules.GachaPage.dto.response;

import id.co.focusrealm.backend.CommonResponse.BaseResponse;
import id.co.focusrealm.backend.PageModules.GachaPage.GachaCharacterSceneryModel.CharacterModel;
import lombok.Data;

import java.util.ArrayList;

@Data
public class ResponseDoGachaCharacter extends BaseResponse {

    private ArrayList<CharacterModel> obtainedCharacter;
    private int user_coins;
    private int user_pity;

}
