package id.co.focusrealm.backend.PageModules.LoginPage;

import id.co.focusrealm.backend.DataBaseModules.Analytics.AnalyticsModel;
import id.co.focusrealm.backend.DataBaseModules.Analytics.AnalyticsService;
import id.co.focusrealm.backend.CommonFunctions.Utility;
import id.co.focusrealm.backend.PageModules.CommonRepository.UserCharacter.UserCharacterModel;
import id.co.focusrealm.backend.PageModules.CommonRepository.UserCharacter.UserCharacterRepository;
import id.co.focusrealm.backend.PageModules.CommonRepository.UserCharacter.UserCharacterService;
import id.co.focusrealm.backend.PageModules.CommonRepository.UserScenery.UserSceneryModel;
import id.co.focusrealm.backend.PageModules.CommonRepository.UserScenery.UserSceneryService;
import id.co.focusrealm.backend.PageModules.LoginPage.dto.request.RequestFetchUser;
import id.co.focusrealm.backend.PageModules.LoginPage.dto.request.RequestInsertUser;
import id.co.focusrealm.backend.PageModules.LoginPage.dto.response.ResponseFetchUser;
import id.co.focusrealm.backend.PageModules.LoginPage.dto.response.ResponseInsertUser;
import id.co.focusrealm.backend.Security.JwtService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.Date;

@Service
@Slf4j
public class LoginPageService {

    @Autowired
    private LoginPageRepository loginPageRepository;

    @Autowired
    private UserCharacterService  userCharacterService;

    @Autowired
    private UserSceneryService userSceneryService;

    @Autowired
    private AnalyticsService  analyticsService;

    @Autowired
    private Utility utility;

    @Autowired
    private JwtService jwtService;

    @Value("${default.music}")
    private String defaultMusic;

    @Value("${default.ambient}")
    private String defaultAmbient;

    @Value("${default.character}")
    private String defaultCharacter;

    @Value("${default.scenery}")
    private String defaultScenery;

    @Value("${default.coins}")
    private int defaultCoins;

    @Value("${default.pity}")
    private int defaultPity;

    @Autowired
    private UserCharacterRepository userCharacterRepository;

    public ResponseInsertUser insertUser(RequestInsertUser requestInsertUser){
        ResponseInsertUser responseInsertUser = new ResponseInsertUser();
        LoginPageModel user = new LoginPageModel();

        try {

            if(loginPageRepository.checkUserNameExists(requestInsertUser.getUsername()) == true){
                responseInsertUser.setErrorCode("204");
                responseInsertUser.setErrorMessage("Username already exists");
            } else if (loginPageRepository.checkEmailTaken(requestInsertUser.getEmail()) == true){
                responseInsertUser.setErrorCode("204");
                responseInsertUser.setErrorMessage("Email already exists");
            } else {

                // Setting User Data
                user.setUsername(requestInsertUser.getUsername());
                user.setEmail(requestInsertUser.getEmail());
                user.setPassword(requestInsertUser.getPassword());

                user.setUser_Id(generateUserId());
                user.setMusic_Id(defaultMusic);
                user.setAmbient_Id(defaultAmbient);

                Date user_created_at = (new Timestamp(System.currentTimeMillis()));
                user.setCreated_at(user_created_at);
                user.setPity(defaultPity);
                user.setCoins(defaultCoins);

                String hashedPassword = utility.passwordEncoder().encode(user.getPassword());
                user.setPassword(hashedPassword);
                loginPageRepository.insertUser(user);

                // Setting User Character Data
                LocalDateTime created_at = LocalDateTime.now();

                UserCharacterModel userCharacterModel = new UserCharacterModel();
                userCharacterModel.setUser_id(user.getUser_Id());
                userCharacterModel.setCharacter_id(defaultCharacter);
                userCharacterModel.setAcquire_date(created_at);
                userCharacterModel.setChosen_character(true);
                userCharacterService.insertUserCharacter(userCharacterModel);

                // Setting User Scenery Data
                UserSceneryModel userSceneryModel = new UserSceneryModel();
                userSceneryModel.setUser_id(user.getUser_Id());
                userSceneryModel.setScenery_id(defaultScenery);
                userSceneryModel.setAcquire_date(created_at);
                userSceneryModel.setChosen_scenery(true);
                userSceneryService.insertUserScenery(userSceneryModel);

                // Setting User Analytics Data
                AnalyticsModel analyticsModel = new AnalyticsModel();
                analyticsModel.setUser_id(user.getUser_Id());
                analyticsModel.setTotal_focus_duration(0);
                analyticsModel.setTotal_focus_session(0);
                analyticsModel.setTotal_coins_made(0);
                analyticsService.insertAnalytics(analyticsModel);

                responseInsertUser.setErrorCode("200");
                responseInsertUser.setErrorMessage("Success");
            }

        } catch (Exception e) {
            log.error("Error at UserService.insertUser");
            responseInsertUser.setErrorCode("500");
            responseInsertUser.setErrorMessage("Error");

            throw new RuntimeException(e);
        }

        return responseInsertUser;
    }

    public String generateUserId(){
        String newUserId = null;

        try {

            newUserId = Utility.generateId();

        } catch (Exception e) {
            log.error("Error at UserService.generateUserId");
            throw new RuntimeException(e);
        }

        return newUserId;
    }

    public boolean checkPasswordCorrect(String userName, String password){

        try {
            String hashedPassword = loginPageRepository.getUserHashedPassword(userName);
            return utility.passwordEncoder().matches(password, hashedPassword);
        } catch (Exception e) {
            log.error("Error at UserService.checkPasswordCorrect");
            throw new RuntimeException(e);
        }
    }

    public ResponseFetchUser fetchUser(RequestFetchUser requestFetchUser){
        ResponseFetchUser responseFetchUser = new ResponseFetchUser();
          try {

              if(loginPageRepository.checkHasValue() == false){
                  responseFetchUser.setErrorCode("204");
                  responseFetchUser.setErrorMessage("User Not Found");
              } else if (loginPageRepository.checkUserNameExists(requestFetchUser.getUsername()) == false){
                  responseFetchUser.setErrorCode("204");
                  responseFetchUser.setErrorMessage("User Not Found");
              } else if (checkPasswordCorrect(requestFetchUser.getUsername(), requestFetchUser.getPassword()) == false){
                  responseFetchUser.setErrorCode("204");
                  responseFetchUser.setErrorMessage("Wrong Password");
              } else {
                  responseFetchUser.setUser_Id(loginPageRepository.fetchUser(requestFetchUser.getUsername()));

                  String token = jwtService.generateToken(
                          responseFetchUser.getUser_Id(),
                          requestFetchUser.getUsername()
                  );

                  responseFetchUser.setAccessToken(token);
                  responseFetchUser.setErrorCode("200");
                  responseFetchUser.setErrorMessage("Success");
              }

          } catch (Exception e) {
              responseFetchUser.setErrorCode("500");
              responseFetchUser.setErrorMessage("Error");
              log.error("Error at UserService.fetchUser");
              throw new RuntimeException(e);
          }

          return responseFetchUser;
    }

}
