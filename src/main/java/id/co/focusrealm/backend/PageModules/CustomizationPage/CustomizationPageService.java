package id.co.focusrealm.backend.PageModules.CustomizationPage;

import id.co.focusrealm.backend.PageModules.CustomizationPage.dto.Request.RequestFetchCustomizationPage;
import id.co.focusrealm.backend.PageModules.CustomizationPage.dto.Request.RequestUpdateUserSettings;
import id.co.focusrealm.backend.PageModules.CustomizationPage.dto.Response.ResponseFetchCustomizationPage;
import id.co.focusrealm.backend.PageModules.CustomizationPage.dto.Response.ResponseUpdateUserSettings;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class CustomizationPageService {

    @Autowired
    private CustomizationPageRepository customizationPageRepository;

    public ResponseFetchCustomizationPage fetchCustomizationPageById(RequestFetchCustomizationPage requestFetchCustomizationPage){
        ResponseFetchCustomizationPage customizationPageResponse = new ResponseFetchCustomizationPage();

        try {
            customizationPageResponse = setCustomizationPageByID(requestFetchCustomizationPage.getUser_id());
            
            customizationPageResponse.setErrorCode("200");
            customizationPageResponse.setErrorMessage("Success");

        } catch (Exception e) {
            customizationPageResponse.setErrorCode("500");
            customizationPageResponse.setErrorMessage("Error");
            log.error("Error At CustomizationPageService fetchCustomizationPageById");
            throw new RuntimeException(e);
        }

        return customizationPageResponse;
    }

    public ResponseUpdateUserSettings updateUserSettings(RequestUpdateUserSettings requestUpdateUserSettings){
        ResponseUpdateUserSettings responseUpdateUserSettings = new ResponseUpdateUserSettings();

        try {
            customizationPageRepository.updateUserSettings(requestUpdateUserSettings.getUser_id(), requestUpdateUserSettings.getNewUsedCharacterId(), requestUpdateUserSettings.getNewUsedSceneryId());

            ResponseFetchCustomizationPage responseFetchCustomizationPage = setCustomizationPageByID(requestUpdateUserSettings.getUser_id());
            responseUpdateUserSettings.setUnobtainedScenery(responseFetchCustomizationPage.getUnobtainedScenery());
            responseUpdateUserSettings.setCurrentlyUsedScenery(responseFetchCustomizationPage.getCurrentlyUsedScenery());
            responseUpdateUserSettings.setObtainedScenery(responseFetchCustomizationPage.getObtainedScenery());

            responseUpdateUserSettings.setUnobtainedCharacter(responseFetchCustomizationPage.getUnobtainedCharacter());
            responseUpdateUserSettings.setCurrentlyUsedCharacter(responseFetchCustomizationPage.getCurrentlyUsedCharacter());
            responseUpdateUserSettings.setObtainedCharacter(responseFetchCustomizationPage.getObtainedCharacter());

            responseUpdateUserSettings.setErrorCode("200");
            responseUpdateUserSettings.setErrorMessage("Success");

        } catch (Exception e) {
            responseUpdateUserSettings.setErrorCode("500");
            responseUpdateUserSettings.setErrorMessage("Error");
            log.error("Error At CustomizationPageService fetchCustomizationPageById");
            throw new RuntimeException(e);
        }

        return responseUpdateUserSettings;
    }

    public ResponseFetchCustomizationPage setCustomizationPageByID(String user_id){
        try {
            ResponseFetchCustomizationPage responseFetchCustomizationPage = new ResponseFetchCustomizationPage();

            responseFetchCustomizationPage.setUnobtainedScenery(customizationPageRepository.getUnobtainedScenery(user_id));
            responseFetchCustomizationPage.setCurrentlyUsedScenery(customizationPageRepository.getCurrentlyUsedScenery(user_id));
            responseFetchCustomizationPage.setObtainedScenery(customizationPageRepository.getObtainedSceneryExcludingCurrentlyUsed(user_id));

            responseFetchCustomizationPage.setUnobtainedCharacter(customizationPageRepository.getUnobtainedCharacter(user_id));
            responseFetchCustomizationPage.setCurrentlyUsedCharacter(customizationPageRepository.getCurrentlyUsedCharacter(user_id));
            responseFetchCustomizationPage.setObtainedCharacter(customizationPageRepository.getObtainedCharacterExcludingCurrentlyUsed(user_id));

            return responseFetchCustomizationPage;

        } catch (Exception e) {
            log.error("Error at CustomizationPageService fetchCustomizationPageById", e);
            throw new RuntimeException(e);
        }
    }

}
