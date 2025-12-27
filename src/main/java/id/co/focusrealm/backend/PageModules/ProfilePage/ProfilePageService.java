package id.co.focusrealm.backend.PageModules.ProfilePage;

import id.co.focusrealm.backend.CommonFunctions.Utility;
import id.co.focusrealm.backend.DataBaseModules.Analytics.AnalyticsRepository;
import id.co.focusrealm.backend.DataBaseModules.FocusSession.FocusSessionRepository;
import id.co.focusrealm.backend.PageModules.LoginPage.LoginPageRepository;
import id.co.focusrealm.backend.PageModules.LoginPage.LoginPageService;
import id.co.focusrealm.backend.PageModules.ProfilePage.dto.Request.RequestChangeEmail;
import id.co.focusrealm.backend.PageModules.ProfilePage.dto.Request.RequestChangePassword;
import id.co.focusrealm.backend.PageModules.ProfilePage.dto.Request.RequestChangeUsername;
import id.co.focusrealm.backend.PageModules.ProfilePage.dto.Request.RequestFetchProfilePageData;
import id.co.focusrealm.backend.PageModules.ProfilePage.dto.Response.ResponseChangeEmail;
import id.co.focusrealm.backend.PageModules.ProfilePage.dto.Response.ResponseChangePassword;
import id.co.focusrealm.backend.PageModules.ProfilePage.dto.Response.ResponseChangeUsername;
import id.co.focusrealm.backend.PageModules.ProfilePage.dto.Response.ResponseFetchProfilePageData;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class ProfilePageService {

    @Autowired
    private ProfilePageRepository profilePageRepository;

    @Autowired
    private AnalyticsRepository analyticsRepository;

    @Autowired
    private FocusSessionRepository focusSessionRepository;

    @Autowired
    private LoginPageRepository loginPageRepository;

    @Autowired
    private LoginPageService loginPageService;

    @Autowired
    private Utility utility;

    public ResponseFetchProfilePageData fetchProfilePageData(RequestFetchProfilePageData requestFetchProfilePageData){

        ResponseFetchProfilePageData responseFetchProfilePageData = new ResponseFetchProfilePageData();

        try {
            responseFetchProfilePageData = profilePageRepository.fetchUserData(requestFetchProfilePageData.getUser_id());

            responseFetchProfilePageData.setAllTimeUserStatistics(analyticsRepository.fetchAnalyticsDataByUserId(requestFetchProfilePageData.getUser_id()));
            responseFetchProfilePageData.setAllUserFocusSessionList(focusSessionRepository.fetchAllFocusSession(requestFetchProfilePageData.getUser_id(), responseFetchProfilePageData.getAllTimeUserStatistics().getAnalytics_id()));

            responseFetchProfilePageData.setErrorCode("200");
            responseFetchProfilePageData.setErrorMessage("SUCCESS");

            return responseFetchProfilePageData;

        } catch (Exception e) {
            responseFetchProfilePageData.setErrorCode("400");
            responseFetchProfilePageData.setErrorMessage("ERROR");
            log.error("ERROR AT ProfilePageService, fetchProfilePageData");
            throw new RuntimeException(e);
        }
    }

    public ResponseChangeUsername changeUserName(RequestChangeUsername requestChangeUsername){

        ResponseChangeUsername responseChangeUsername = new ResponseChangeUsername();

        try {

            boolean checkUserNameTaken = loginPageRepository.checkUserNameExists(requestChangeUsername.getUsername());
            if(checkUserNameTaken == true) {
                responseChangeUsername.setErrorCode("400");
                responseChangeUsername.setErrorMessage("USERNAME TAKEN");
                return responseChangeUsername;
            } else {
                profilePageRepository.updateUserName(requestChangeUsername.getUsername(), requestChangeUsername.getUser_id());
                responseChangeUsername.setUsername(requestChangeUsername.getUsername());

                responseChangeUsername.setErrorCode("200");
                responseChangeUsername.setErrorMessage("SUCCESS");

                return responseChangeUsername;
            }

        } catch (Exception e) {
            responseChangeUsername.setErrorCode("400");
            responseChangeUsername.setErrorMessage("ERROR AT CHANGING USERNAME");
            log.error("ERROR AT ProfilePageService, changeUserName");
            throw new RuntimeException(e);
        }
    }

    public ResponseChangePassword changePassword(RequestChangePassword requestChangePassword){

        ResponseChangePassword responseChangePassword = new ResponseChangePassword();

        try {

            if (loginPageService.checkPasswordCorrect(requestChangePassword.getUsername(), requestChangePassword.getOld_password()) == false){
                responseChangePassword.setErrorCode("204");
                responseChangePassword.setErrorMessage("Wrong Password");
            } else {
                String hashedPassword = utility.passwordEncoder().encode(requestChangePassword.getNew_password());
                profilePageRepository.updateUserPassword(hashedPassword, requestChangePassword.getUser_id());

                responseChangePassword.setErrorCode("200");
                responseChangePassword.setErrorMessage("SUCCESS");
            }

            return responseChangePassword;

        } catch (Exception e) {
            responseChangePassword.setErrorCode("400");
            responseChangePassword.setErrorMessage("ERROR AT CHANGING PASSWORD");
            log.error("ERROR AT ProfilePageService, changeUserName");
            throw new RuntimeException(e);
        }
    }

    public ResponseChangeEmail changeEmail(RequestChangeEmail requestChangeEmail){

        ResponseChangeEmail responseChangeEmail = new ResponseChangeEmail();

        try {

            boolean checkEmailTaken = loginPageRepository.checkEmailTaken(requestChangeEmail.getEmail());
            if(checkEmailTaken == true){
                responseChangeEmail.setErrorCode("400");
                responseChangeEmail.setErrorMessage("EMAIL TAKEN");
                return responseChangeEmail;
            } else {
                profilePageRepository.updateEmail(requestChangeEmail.getEmail(), requestChangeEmail.getUser_id());
                responseChangeEmail.setEmail(requestChangeEmail.getEmail());

                responseChangeEmail.setErrorCode("200");
                responseChangeEmail.setErrorMessage("SUCCESS");

                return responseChangeEmail;
            }

        } catch (Exception e) {
            responseChangeEmail.setErrorCode("400");
            responseChangeEmail.setErrorMessage("ERROR AT CHANGING PASSWORD");
            log.error("ERROR AT ProfilePageService, changeUserName");
            throw new RuntimeException(e);
        }
    }

}
