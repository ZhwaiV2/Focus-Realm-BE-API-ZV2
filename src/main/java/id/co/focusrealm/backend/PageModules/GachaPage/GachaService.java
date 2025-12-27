package id.co.focusrealm.backend.PageModules.GachaPage;

import id.co.focusrealm.backend.PageModules.GachaPage.GachaCharacterSceneryModel.CharacterModel;
import id.co.focusrealm.backend.PageModules.GachaPage.GachaCharacterSceneryModel.SceneryModel;
import id.co.focusrealm.backend.PageModules.GachaPage.GachaTransaction.GachaTransactionService;
import id.co.focusrealm.backend.PageModules.GachaPage.GachaTransaction.userCharacterGacha.UserCharacterGachaService;
import id.co.focusrealm.backend.PageModules.GachaPage.GachaTransaction.userSceneryGacha.UserSceneryGachaService;
import id.co.focusrealm.backend.DataBaseModules.Log.LogService;
import id.co.focusrealm.backend.PageModules.CommonRepository.UserCharacter.UserCharacterModel;
import id.co.focusrealm.backend.PageModules.CommonRepository.UserCharacter.UserCharacterRepository;
import id.co.focusrealm.backend.PageModules.CommonRepository.UserCharacter.UserCharacterService;
import id.co.focusrealm.backend.PageModules.CommonRepository.UserScenery.UserSceneryModel;
import id.co.focusrealm.backend.PageModules.CommonRepository.UserScenery.UserSceneryService;
import id.co.focusrealm.backend.PageModules.GachaPage.dto.request.*;
import id.co.focusrealm.backend.PageModules.GachaPage.dto.response.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.concurrent.ThreadLocalRandom;

@Service
@Slf4j
public class GachaService {

    @Autowired
    private GachaRepository gachaRepository;

    @Autowired
    private UserCharacterService userCharacterService;

    @Autowired
    private GachaTransactionService gachaTransactionService;

    @Autowired
    private UserCharacterGachaService userCharacterGachaService;

    @Autowired
    private LogService logService;

    @Autowired
    private UserSceneryService userSceneryService;

    @Autowired
    private UserSceneryGachaService userSceneryGachaService;

    @Value("${gacha.common.chance}")
    private int commonChance;

    @Value("${gacha.rare.chance}")
    private int rareChance;

    @Value("${gacha.legendary.chance}")
    private int legendaryChance;

    @Value("${gacha.current.character.banner}")
    private String currentCharacterBannerId;

    @Value("${gacha.current.scenery.banner}")
    private String currentSceneryBannerId;

    @Value("${gacha.legendary.duplicate.amount}")
    private int legendaryDuplicateAmount;

    @Value("${gacha.rare.duplicate.amount}")
    private int rareDuplicateAmount;

    @Value("${gacha.common.duplicate.amount}")
    private int commonDuplicateAmount;

    @Value("${gacha.default.price}")
    private int defaultGachaPrice;

    public ResponseFetchCharacterHistory fetchCharacterHistoryByUserId(RequestFetchCharacterHistory requestFetchCharacterHistory){

        ResponseFetchCharacterHistory responseFetchCharacterHistory = new ResponseFetchCharacterHistory();

        try {
            responseFetchCharacterHistory.setCharacterHistoryModels(gachaRepository.getCharacterHistory(requestFetchCharacterHistory.getUser_id()));

            responseFetchCharacterHistory.setErrorCode("200");
            responseFetchCharacterHistory.setErrorMessage("Success");

        } catch (Exception e) {
            responseFetchCharacterHistory.setErrorCode("500");
            responseFetchCharacterHistory.setErrorMessage("Error");
            log.error("Error At GachaService fetchGachaPageByUserId");
            throw new RuntimeException(e);
        }

        return responseFetchCharacterHistory;
    }

    public ResponseFetchSceneryHistory fetchSceneryHistoryByUserId(RequestFetchSceneryHistory requestFetchSceneryHistory){
        ResponseFetchSceneryHistory responseFetchSceneryHistory = new ResponseFetchSceneryHistory();

        try {

            responseFetchSceneryHistory.setSceneryHistoryModels(gachaRepository.getSceneryHistory(requestFetchSceneryHistory.getUser_id()));

            responseFetchSceneryHistory.setErrorCode("200");
            responseFetchSceneryHistory.setErrorMessage("Success");

        } catch (Exception e) {
            responseFetchSceneryHistory.setErrorCode("500");
            responseFetchSceneryHistory.setErrorMessage("Error");
            log.error("Error At GachaService fetchSceneryHistoryByUserId");
            throw new RuntimeException(e);
        }

        return responseFetchSceneryHistory;
    }

    public ResponseFetchGachaPageModel fetchGachaPageByUserId(RequestFetchGachaPageModel requestFetchGachaPageModel){
        ResponseFetchGachaPageModel responseFetchGachaPageModel = new ResponseFetchGachaPageModel();

        try {

            responseFetchGachaPageModel = gachaRepository.fetchUserDataGachaPage(requestFetchGachaPageModel.getUser_id());

            // Ngambil Data Banner
            responseFetchGachaPageModel.setCurrentCharacterBanner(gachaRepository.fetchCharacterData(currentCharacterBannerId));
            responseFetchGachaPageModel.setCurrentSceneryBanner(gachaRepository.fetchSceneryData(currentSceneryBannerId));

            responseFetchGachaPageModel.setErrorCode("200");
            responseFetchGachaPageModel.setErrorMessage("Success");

        } catch (Exception e) {
            responseFetchGachaPageModel.setErrorCode("500");
            responseFetchGachaPageModel.setErrorMessage("Error");
            log.error("Error At GachaService fetchGachaPageByUserId");
            throw new RuntimeException(e);
        }

        return responseFetchGachaPageModel;
    }

        public ResponseDoGachaCharacter doGachaCharacter(RequestDoGachaCharacter requestDoGachaCharacter){
        ResponseDoGachaCharacter responseDoGachaCharacter = new ResponseDoGachaCharacter();

        try {

            if(checkIsUserCoinsSufficient(requestDoGachaCharacter.getUser_id(), requestDoGachaCharacter.getGacha_amount()) == true){
                updateUserCoinPreGacha(requestDoGachaCharacter.getGacha_amount(), requestDoGachaCharacter.getUser_id());
                responseDoGachaCharacter.setObtainedCharacter(gachaCharacter(requestDoGachaCharacter.getUser_id(), requestDoGachaCharacter.getGacha_amount()));

                ResponseFetchGachaPageModel temp = gachaRepository.fetchUserDataGachaPage(requestDoGachaCharacter.getUser_id());
                responseDoGachaCharacter.setUser_pity(temp.getUser_pity());
                responseDoGachaCharacter.setUser_coins(temp.getUser_coins());

                responseDoGachaCharacter.setErrorCode("200");
                responseDoGachaCharacter.setErrorMessage("Success");
            } else {
                responseDoGachaCharacter.setErrorCode("400");
                responseDoGachaCharacter.setErrorMessage("Inssuficient Coins");
            }

        } catch (Exception e) {
            responseDoGachaCharacter.setErrorCode("400");
            responseDoGachaCharacter.setErrorMessage("Error");
            log.error("Error At GachaService doGachaCharacter");
            throw new RuntimeException(e);
        }

        return responseDoGachaCharacter;
    }

    public ResponseDoGachaScenery doGachaScenery(RequestDoGachaScenery requestDoGachaScenery){
        ResponseDoGachaScenery responseDoGachaScenery = new ResponseDoGachaScenery();

        try {

            if(checkIsUserCoinsSufficient(requestDoGachaScenery.getUser_id(), requestDoGachaScenery.getGacha_amount()) == true){
                updateUserCoinPreGacha(requestDoGachaScenery.getGacha_amount(), requestDoGachaScenery.getUser_id());
                responseDoGachaScenery.setObtainedScenery(gachaScenery(requestDoGachaScenery.getUser_id(), requestDoGachaScenery.getGacha_amount()));

                // Refresh Page
                ResponseFetchGachaPageModel temp = gachaRepository.fetchUserDataGachaPage(requestDoGachaScenery.getUser_id());
                responseDoGachaScenery.setUser_pity(temp.getUser_pity());
                responseDoGachaScenery.setUser_coins(temp.getUser_coins());

                responseDoGachaScenery.setErrorCode("200");
                responseDoGachaScenery.setErrorMessage("Success");
            } else {

                responseDoGachaScenery.setErrorCode("500");
                responseDoGachaScenery.setErrorMessage("Inssuficient Coins");
            }

        } catch (Exception e) {
            responseDoGachaScenery.setErrorCode("500");
            responseDoGachaScenery.setErrorMessage("Error");
            log.error("Error At GachaService doGachaScenery");
            throw new RuntimeException(e);
        }

        return responseDoGachaScenery;
    }

    public ArrayList<CharacterModel> gachaCharacter(String user_id, int gacha_amount){
        try {
            ArrayList<CharacterModel> allCharacters = gachaRepository.getAllCharacter();
            int currentUserPity = gachaRepository.getUserPity(user_id);

            ArrayList<CharacterModel> characterObtained = new ArrayList<CharacterModel>();

            for(int i = 0; i < gacha_amount; i++){
                LocalDateTime created_at = LocalDateTime.now();
                int number = ThreadLocalRandom.current().nextInt(1, 101);
                currentUserPity = currentUserPity - 1;

                if (currentUserPity == 0) {

                    boolean checkExists = gachaRepository.checkCharacterExists(currentCharacterBannerId, user_id);

                    if(checkExists == false){

                        UserCharacterModel userCharacterModel = new UserCharacterModel();
                        userCharacterModel.setUser_id(user_id);
                        userCharacterModel.setCharacter_id(currentCharacterBannerId);
                        userCharacterModel.setAcquire_date(created_at);
                        userCharacterModel.setChosen_character(false);

                        CharacterModel obtainedCharacter = new CharacterModel();
                        obtainedCharacter = gachaRepository.fetchCharacterData(currentCharacterBannerId);
                        characterObtained.add(obtainedCharacter);

                        String lastUserCharacterId = userCharacterService.insertUserCharacter(userCharacterModel);
                        String lastLogId = logService.insertLog(user_id, "Gacha", created_at);
                        String lastPurchaseTransactionId = gachaTransactionService.insertGachaTransaction(lastLogId, "Character", defaultGachaPrice);
                        userCharacterGachaService.insertUserCharacterGacha(lastPurchaseTransactionId, lastUserCharacterId);

                    } else {

                        CharacterModel obtainedCharacter = new CharacterModel();
                        obtainedCharacter = gachaRepository.fetchCharacterData(currentCharacterBannerId);
                        characterObtained.add(obtainedCharacter);

                        String lastUserCharacterId = gachaRepository.getUserCharacterId(currentCharacterBannerId, user_id);
                        String lastLogId = logService.insertLog(user_id, "Gacha", created_at);
                        String lastPurchaseTransactionId = gachaTransactionService.insertGachaTransaction(lastLogId, "Character", defaultGachaPrice);
                        userCharacterGachaService.insertUserCharacterGacha(lastPurchaseTransactionId, lastUserCharacterId);

                        gachaRepository.increaseUserCoins(user_id, legendaryDuplicateAmount);
                    }

                    currentUserPity = 100;

                } else if(number <= legendaryChance){

                    boolean checkExists = gachaRepository.checkCharacterExists(currentCharacterBannerId, user_id);

                    if(checkExists == false){

                        UserCharacterModel userCharacterModel = new UserCharacterModel();
                        userCharacterModel.setUser_id(user_id);
                        userCharacterModel.setCharacter_id(currentCharacterBannerId);
                        userCharacterModel.setAcquire_date(created_at);
                        userCharacterModel.setChosen_character(false);

                        CharacterModel obtainedCharacter = new CharacterModel();
                        obtainedCharacter = gachaRepository.fetchCharacterData(currentCharacterBannerId);
                        characterObtained.add(obtainedCharacter);

                        String lastUserCharacterId = userCharacterService.insertUserCharacter(userCharacterModel);
                        String lastLogId = logService.insertLog(user_id, "Gacha", created_at);
                        String lastPurchaseTransactionId = gachaTransactionService.insertGachaTransaction(lastLogId, "Character", defaultGachaPrice);
                        userCharacterGachaService.insertUserCharacterGacha(lastPurchaseTransactionId, lastUserCharacterId);

                    } else {

                        CharacterModel obtainedCharacter = new CharacterModel();
                        obtainedCharacter = gachaRepository.fetchCharacterData(currentCharacterBannerId);
                        characterObtained.add(obtainedCharacter);

                        String lastUserCharacterId = gachaRepository.getUserCharacterId(currentCharacterBannerId, user_id);
                        String lastLogId = logService.insertLog(user_id, "Gacha", created_at);
                        String lastPurchaseTransactionId = gachaTransactionService.insertGachaTransaction(lastLogId, "Character", defaultGachaPrice);
                        userCharacterGachaService.insertUserCharacterGacha(lastPurchaseTransactionId, lastUserCharacterId);

                        gachaRepository.increaseUserCoins(user_id, legendaryDuplicateAmount);
                    }

                    currentUserPity = 100;

                } else if (number <= rareChance + legendaryChance){

                    ArrayList<CharacterModel> rareCharacters = new ArrayList<>();
                    setCharacterBasedOnRarity(allCharacters, rareCharacters, "Rare");
                    int index = ThreadLocalRandom.current().nextInt(0, rareCharacters.size());

                    boolean checkExists = gachaRepository.checkCharacterExists(rareCharacters, index, user_id);
                    if(checkExists == false){
                        UserCharacterModel userCharacterModel = new UserCharacterModel();
                        userCharacterModel.setUser_id(user_id);
                        userCharacterModel.setCharacter_id(rareCharacters.get(index).getCharacter_id());
                        userCharacterModel.setAcquire_date(created_at);
                        userCharacterModel.setChosen_character(false);

                        CharacterModel obtainedCharacter = new CharacterModel();
                        obtainedCharacter = gachaRepository.fetchCharacterData(rareCharacters.get(index).getCharacter_id());
                        characterObtained.add(obtainedCharacter);

                        String lastUserCharacterId = userCharacterService.insertUserCharacter(userCharacterModel);
                        String lastLogId = logService.insertLog(user_id, "Gacha", created_at);
                        String lastPurchaseTransactionId = gachaTransactionService.insertGachaTransaction(lastLogId, "Character", defaultGachaPrice);
                        userCharacterGachaService.insertUserCharacterGacha(lastPurchaseTransactionId, lastUserCharacterId);
                    } else {

                        CharacterModel obtainedCharacter = new CharacterModel();
                        obtainedCharacter = gachaRepository.fetchCharacterData(rareCharacters.get(index).getCharacter_id());
                        characterObtained.add(obtainedCharacter);

                        String lastUserCharacterId = gachaRepository.getUserCharacterId(rareCharacters, index, user_id);
                        String lastLogId = logService.insertLog(user_id, "Gacha", created_at);
                        String lastPurchaseTransactionId = gachaTransactionService.insertGachaTransaction(lastLogId, "Character", defaultGachaPrice);
                        userCharacterGachaService.insertUserCharacterGacha(lastPurchaseTransactionId, lastUserCharacterId);

                        gachaRepository.increaseUserCoins(user_id, rareDuplicateAmount);
                    }

                } else if (number <= commonChance + rareChance + legendaryChance){

                    ArrayList<CharacterModel> commonCharacters = new ArrayList<>();
                    setCharacterBasedOnRarity(allCharacters, commonCharacters, "Common");
                    int index = ThreadLocalRandom.current().nextInt(0, commonCharacters.size());

                    boolean checkExists = gachaRepository.checkCharacterExists(commonCharacters, index, user_id);
                    if(checkExists == false){
                        // Setting User Character Data
                        UserCharacterModel userCharacterModel = new UserCharacterModel();
                        userCharacterModel.setUser_id(user_id);
                        userCharacterModel.setCharacter_id(commonCharacters.get(index).getCharacter_id());
                        userCharacterModel.setAcquire_date(created_at);
                        userCharacterModel.setChosen_character(false);

                        CharacterModel obtainedCharacter = new CharacterModel();
                        obtainedCharacter = gachaRepository.fetchCharacterData(commonCharacters.get(index).getCharacter_id());
                        characterObtained.add(obtainedCharacter);

                        String lastUserCharacterId = userCharacterService.insertUserCharacter(userCharacterModel);
                        String lastLogId = logService.insertLog(user_id, "Gacha", created_at);
                        String lastPurchaseTransactionId = gachaTransactionService.insertGachaTransaction(lastLogId, "Character", defaultGachaPrice);
                        userCharacterGachaService.insertUserCharacterGacha(lastPurchaseTransactionId, lastUserCharacterId);
                    } else {

                        CharacterModel obtainedCharacter = new CharacterModel();
                        obtainedCharacter = gachaRepository.fetchCharacterData(commonCharacters.get(index).getCharacter_id());
                        characterObtained.add(obtainedCharacter);

                        String lastUserCharacterId = gachaRepository.getUserCharacterId(commonCharacters, index, user_id);
                        String lastLogId = logService.insertLog(user_id, "Gacha", created_at);
                        String lastPurchaseTransactionId = gachaTransactionService.insertGachaTransaction(lastLogId, "Character", defaultGachaPrice);
                        userCharacterGachaService.insertUserCharacterGacha(lastPurchaseTransactionId, lastUserCharacterId);

                        gachaRepository.increaseUserCoins(user_id, commonDuplicateAmount);
                    }
                }
            }

            gachaRepository.updateUserPity(user_id, currentUserPity);
            return characterObtained;

        } catch (Exception e) {
            log.error("Error At GachaService gachaCharacter");
            throw new RuntimeException(e);
        }
    }

    public ArrayList<SceneryModel> gachaScenery(String user_id, int gacha_amount){
        try {
            ArrayList<SceneryModel> allScenery = gachaRepository.getAllScenery();
            int currentUserPity = gachaRepository.getUserPity(user_id);

            ArrayList<SceneryModel> sceneryObtained = new ArrayList<SceneryModel>();

            for(int i = 0; i < gacha_amount; i++){
                LocalDateTime created_at = LocalDateTime.now();
                int number = ThreadLocalRandom.current().nextInt(1, 101);
                currentUserPity = currentUserPity - 1;

                if (currentUserPity == 0) {

                    boolean checkExists = gachaRepository.checkSceneryExists(currentSceneryBannerId, user_id);

                    if(checkExists == false){

                        UserSceneryModel userSceneryModel = new UserSceneryModel();
                        userSceneryModel.setUser_id(user_id);
                        userSceneryModel.setScenery_id(currentSceneryBannerId);
                        userSceneryModel.setAcquire_date(created_at);
                        userSceneryModel.setChosen_scenery(false);

                        SceneryModel obtainedScenery = new SceneryModel();
                        obtainedScenery = gachaRepository.fetchSceneryData(currentSceneryBannerId);
                        sceneryObtained.add(obtainedScenery);

                        String lastUserSceneryId = userSceneryService.insertUserScenery(userSceneryModel);
                        String lastLogId = logService.insertLog(user_id, "Gacha", created_at);
                        String lastPurchaseTransactionId = gachaTransactionService.insertGachaTransaction(lastLogId, "Scenery", defaultGachaPrice);
                        userSceneryGachaService.insertUserSceneryGacha(lastPurchaseTransactionId, lastUserSceneryId);

                    } else {

                        SceneryModel obtainedScenery = new SceneryModel();
                        obtainedScenery = gachaRepository.fetchSceneryData(currentSceneryBannerId);
                        sceneryObtained.add(obtainedScenery);

                        String lastUserSceneryId = gachaRepository.getUserSceneryId(currentSceneryBannerId, user_id);
                        String lastLogId = logService.insertLog(user_id, "Gacha", created_at);
                        String lastPurchaseTransactionId = gachaTransactionService.insertGachaTransaction(lastLogId, "Scenery", defaultGachaPrice);
                        userSceneryGachaService.insertUserSceneryGacha(lastPurchaseTransactionId, lastUserSceneryId);

                        gachaRepository.increaseUserCoins(user_id, legendaryDuplicateAmount);
                    }

                    currentUserPity = 100;

                } else if(number <= legendaryChance){
                    ArrayList<SceneryModel> legendaryScenery = new ArrayList<>();
                    setSceneryBasedOnRarity(allScenery, legendaryScenery, "Legendary");
                    int index = ThreadLocalRandom.current().nextInt(0, legendaryScenery.size());

                    boolean checkExists = gachaRepository.checkSceneryExists(legendaryScenery, index, user_id);
                    if(checkExists == false){
                        UserSceneryModel userSceneryModel = new UserSceneryModel();
                        userSceneryModel.setUser_id(user_id);
                        userSceneryModel.setScenery_id(legendaryScenery.get(index).getScenery_id());
                        userSceneryModel.setAcquire_date(created_at);
                        userSceneryModel.setChosen_scenery(false);

                        SceneryModel obtainedScenery = new SceneryModel();
                        obtainedScenery = gachaRepository.fetchSceneryData(legendaryScenery.get(index).getScenery_id());
                        sceneryObtained.add(obtainedScenery);

                        String lastUserSceneryId = userSceneryService.insertUserScenery(userSceneryModel);
                        String lastLogId = logService.insertLog(user_id, "Gacha", created_at);
                        String lastPurchaseTransactionId = gachaTransactionService.insertGachaTransaction(lastLogId, "Scenery", defaultGachaPrice);
                        userSceneryGachaService.insertUserSceneryGacha(lastPurchaseTransactionId, lastUserSceneryId);
                    } else {

                        SceneryModel obtainedScenery = new SceneryModel();
                        obtainedScenery = gachaRepository.fetchSceneryData(legendaryScenery.get(index).getScenery_id());
                        sceneryObtained.add(obtainedScenery);

                        String lastUserSceneryId = gachaRepository.getUserSceneryId(legendaryScenery, index, user_id);
                        String lastLogId = logService.insertLog(user_id, "Gacha", created_at);
                        String lastPurchaseTransactionId = gachaTransactionService.insertGachaTransaction(lastLogId, "Scenery", defaultGachaPrice);
                        userSceneryGachaService.insertUserSceneryGacha(lastPurchaseTransactionId, lastUserSceneryId);

                        gachaRepository.increaseUserCoins(user_id, legendaryDuplicateAmount);
                    }

                    currentUserPity = 100;

                } else if (number <= rareChance + legendaryChance){

                    ArrayList<SceneryModel> rareScenery = new ArrayList<>();
                    setSceneryBasedOnRarity(allScenery, rareScenery, "Rare");
                    int index = ThreadLocalRandom.current().nextInt(0, rareScenery.size());

                    boolean checkExists = gachaRepository.checkSceneryExists(rareScenery, index, user_id);
                    if(checkExists == false){
                        UserSceneryModel userSceneryModel = new UserSceneryModel();
                        userSceneryModel.setUser_id(user_id);
                        userSceneryModel.setScenery_id(rareScenery.get(index).getScenery_id());
                        userSceneryModel.setAcquire_date(created_at);
                        userSceneryModel.setChosen_scenery(false);

                        SceneryModel obtainedScenery = new SceneryModel();
                        obtainedScenery = gachaRepository.fetchSceneryData(rareScenery.get(index).getScenery_id());
                        sceneryObtained.add(obtainedScenery);

                        String lastUserSceneryId = userSceneryService.insertUserScenery(userSceneryModel);
                        String lastLogId = logService.insertLog(user_id, "Gacha", created_at);
                        String lastPurchaseTransactionId = gachaTransactionService.insertGachaTransaction(lastLogId, "Scenery", defaultGachaPrice);
                        userSceneryGachaService.insertUserSceneryGacha(lastPurchaseTransactionId, lastUserSceneryId);
                    } else {

                        SceneryModel obtainedScenery = new SceneryModel();
                        obtainedScenery = gachaRepository.fetchSceneryData(rareScenery.get(index).getScenery_id());
                        sceneryObtained.add(obtainedScenery);

                        String lastUserSceneryId = gachaRepository.getUserSceneryId(rareScenery, index, user_id);
                        String lastLogId = logService.insertLog(user_id, "Gacha", created_at);
                        String lastPurchaseTransactionId = gachaTransactionService.insertGachaTransaction(lastLogId, "Scenery", defaultGachaPrice);
                        userSceneryGachaService.insertUserSceneryGacha(lastPurchaseTransactionId, lastUserSceneryId);

                        gachaRepository.increaseUserCoins(user_id, rareDuplicateAmount);
                    }

                } else if (number <= commonChance + rareChance + legendaryChance){

                    ArrayList<SceneryModel> commonScenery = new ArrayList<>();
                    setSceneryBasedOnRarity(allScenery, commonScenery, "Common");
                    int index = ThreadLocalRandom.current().nextInt(0, commonScenery.size());

                    boolean checkExists = gachaRepository.checkSceneryExists(commonScenery, index, user_id);
                    if(checkExists == false){
                        UserSceneryModel userSceneryModel = new UserSceneryModel();
                        userSceneryModel.setUser_id(user_id);
                        userSceneryModel.setScenery_id(commonScenery.get(index).getScenery_id());
                        userSceneryModel.setAcquire_date(created_at);
                        userSceneryModel.setChosen_scenery(false);

                        SceneryModel obtainedScenery = new SceneryModel();
                        obtainedScenery = gachaRepository.fetchSceneryData(commonScenery.get(index).getScenery_id());
                        sceneryObtained.add(obtainedScenery);

                        String lastUserSceneryId = userSceneryService.insertUserScenery(userSceneryModel);
                        String lastLogId = logService.insertLog(user_id, "Gacha", created_at);
                        String lastPurchaseTransactionId = gachaTransactionService.insertGachaTransaction(lastLogId, "Scenery", defaultGachaPrice);
                        userSceneryGachaService.insertUserSceneryGacha(lastPurchaseTransactionId, lastUserSceneryId);
                    } else {

                        SceneryModel obtainedScenery = new SceneryModel();
                        obtainedScenery = gachaRepository.fetchSceneryData(commonScenery.get(index).getScenery_id());
                        sceneryObtained.add(obtainedScenery);

                        String lastUserSceneryId = gachaRepository.getUserSceneryId(commonScenery, index, user_id);
                        String lastLogId = logService.insertLog(user_id, "Gacha", created_at);
                        String lastPurchaseTransactionId = gachaTransactionService.insertGachaTransaction(lastLogId, "Scenery", defaultGachaPrice);
                        userSceneryGachaService.insertUserSceneryGacha(lastPurchaseTransactionId, lastUserSceneryId);

                        gachaRepository.increaseUserCoins(user_id, commonDuplicateAmount);
                    }
                }
            }

            gachaRepository.updateUserPity(user_id, currentUserPity);
            return sceneryObtained;

        } catch (Exception e) {
            log.error("Error At GachaService gachaScenery");
            throw new RuntimeException(e);
        }
    }

    public void updateUserCoinPreGacha(int gacha_amount, String user_id){

        try {

            int totalCoinsDeducted = gacha_amount * defaultGachaPrice;
            gachaRepository.decreaseUserCoins(user_id, totalCoinsDeducted);

        } catch (Exception e) {
            log.error("Error At GachaService gachaCharacter");
            throw new RuntimeException(e);
        }

    }

    public void setCharacterBasedOnRarity(ArrayList<CharacterModel> allCharacter, ArrayList<CharacterModel> RarityBasedCharacter, String Rarity){
        try {
            for(int i = 0; i < allCharacter.size(); i++){
                if(allCharacter.get(i).getCharacter_rarity().equalsIgnoreCase(Rarity)){
                    CharacterModel temp = new CharacterModel();
                    temp = allCharacter.get(i);
                    RarityBasedCharacter.add(temp);
                }
            }

        } catch (Exception e) {
            log.error("Error At GachaService setCharacterBasedOnRarity");
            throw new RuntimeException(e);
        }
    }

    public void setSceneryBasedOnRarity(ArrayList<SceneryModel> allScenery, ArrayList<SceneryModel> RarityBasedScenery, String Rarity){
        try {
            for(int i = 0; i < allScenery.size(); i++){
                if(allScenery.get(i).getScenery_rarity().equalsIgnoreCase(Rarity)){
                    SceneryModel temp = new SceneryModel();
                    temp = allScenery.get(i);
                    RarityBasedScenery.add(temp);
                }
            }

        } catch (Exception e) {
            log.error("Error At GachaService setSceneryBasedOnRarity");
            throw new RuntimeException(e);
        }
    }

    public boolean checkIsUserCoinsSufficient(String user_id, int gacha_amount){
        try {
            int currentUserCoins = gachaRepository.getUserCoin(user_id);
            int coinsCost = gacha_amount * defaultGachaPrice;

            if(currentUserCoins < coinsCost){
                return false;
            } else {
                return true;
            }

        } catch (Exception e) {
            log.error("Error At GachaService checkIsUserCoinsSufficient");
            throw new RuntimeException(e);
        }
    }

}
