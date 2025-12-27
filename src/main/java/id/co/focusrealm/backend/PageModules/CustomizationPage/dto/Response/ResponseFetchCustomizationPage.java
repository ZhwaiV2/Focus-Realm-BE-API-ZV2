package id.co.focusrealm.backend.PageModules.CustomizationPage.dto.Response;

import id.co.focusrealm.backend.CommonResponse.BaseResponse;
import id.co.focusrealm.backend.PageModules.CommonModels.CharacterSceneryModelPackage.ObtainedCharacterModel;
import id.co.focusrealm.backend.PageModules.CommonModels.CharacterSceneryModelPackage.ObtainedSceneryModel;
import id.co.focusrealm.backend.PageModules.CommonModels.CharacterSceneryModelPackage.UnobtainedCharacterModel;
import id.co.focusrealm.backend.PageModules.CommonModels.CharacterSceneryModelPackage.UnobtainedSceneryModel;
import lombok.Data;

import java.util.ArrayList;

@Data
public class ResponseFetchCustomizationPage extends BaseResponse {

    private ObtainedCharacterModel currentlyUsedCharacter;
    private ObtainedSceneryModel currentlyUsedScenery;

    private ArrayList<UnobtainedCharacterModel> unobtainedCharacter;
    private ArrayList<UnobtainedSceneryModel>  unobtainedScenery;
    private ArrayList<ObtainedCharacterModel> obtainedCharacter;
    private ArrayList<ObtainedSceneryModel> obtainedScenery;

}
