package id.co.focusrealm.backend.PageModules.ShopPage;

import id.co.focusrealm.backend.DataBaseModules.Log.LogService;
import id.co.focusrealm.backend.PageModules.ShopPage.PurchaseTransaction.PurchaseTransactionService;
import id.co.focusrealm.backend.PageModules.ShopPage.PurchaseTransaction.userCharacterPurchase.UserCharacterPurchaseService;
import id.co.focusrealm.backend.PageModules.ShopPage.PurchaseTransaction.userSceneryPurchase.UserSceneryPurchaseService;
import id.co.focusrealm.backend.PageModules.CommonRepository.UserCharacter.UserCharacterModel;
import id.co.focusrealm.backend.PageModules.CommonRepository.UserCharacter.UserCharacterService;
import id.co.focusrealm.backend.PageModules.CommonRepository.UserScenery.UserSceneryModel;
import id.co.focusrealm.backend.PageModules.CommonRepository.UserScenery.UserSceneryService;
import id.co.focusrealm.backend.PageModules.ShopPage.dto.Request.RequestFetchShopPage;
import id.co.focusrealm.backend.PageModules.ShopPage.dto.Request.RequestPurchaseCharacter;
import id.co.focusrealm.backend.PageModules.ShopPage.dto.Request.RequestPurchaseScenery;
import id.co.focusrealm.backend.PageModules.ShopPage.dto.Response.ResponseFetchShopPage;
import id.co.focusrealm.backend.PageModules.ShopPage.dto.Response.ResponsePurchaseCharacter;
import id.co.focusrealm.backend.PageModules.ShopPage.dto.Response.ResponsePurchaseScenery;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.Date;

@Service
@Slf4j
public class ShopPageService {

    @Autowired
    private ShopPageRepository shopPageRepository;

    @Autowired
    private UserCharacterService userCharacterService;

    @Autowired
    private UserSceneryService userSceneryService;

    @Autowired
    private LogService logService;

    @Autowired
    private PurchaseTransactionService purchaseTransactionService;

    @Autowired
    private UserSceneryPurchaseService userSceneryPurchaseService;

    @Autowired
    private UserCharacterPurchaseService userCharacterPurchaseService;

    public ResponseFetchShopPage fetchShopPageByUserId(RequestFetchShopPage requestFetchShopPage){
        ResponseFetchShopPage responseFetchShopPage = new ResponseFetchShopPage();

        try {

            responseFetchShopPage = setShopPageDataByUserId(requestFetchShopPage.getUser_id());

            responseFetchShopPage.setErrorCode("200");
            responseFetchShopPage.setErrorMessage("Success");

        } catch (Exception e) {
            responseFetchShopPage.setErrorCode("500");
            responseFetchShopPage.setErrorMessage("Error");
            log.error("Error At ShopPageService fetchShopPageByUserId");
            throw new RuntimeException(e);
        }

        return responseFetchShopPage;
    }

    public ResponsePurchaseCharacter purchaseCharacter(RequestPurchaseCharacter requestPurchaseCharacter){
        ResponsePurchaseCharacter responsePurchaseCharacter = new ResponsePurchaseCharacter();

        try {
            if(shopPageRepository.checkUserHaveTheCharacter(requestPurchaseCharacter.getCharacter_id(), requestPurchaseCharacter.getUser_id()) == true){
                responsePurchaseCharacter.setErrorCode("400");
                responsePurchaseCharacter.setErrorMessage("User Already Have The Character");
                return responsePurchaseCharacter;
            }

            if(shopPageRepository.checkUserCoinSufficientCharacter(requestPurchaseCharacter.getUser_id(), requestPurchaseCharacter.getCharacter_id()) == true){
                shopPageRepository.updateUserRemainingCoinCharacter(requestPurchaseCharacter.getUser_id(), requestPurchaseCharacter.getCharacter_id());

                LocalDateTime created_at = LocalDateTime.now();
                // Setting User Character Data
                UserCharacterModel userCharacterModel = new UserCharacterModel();
                userCharacterModel.setUser_id(requestPurchaseCharacter.getUser_id());
                userCharacterModel.setCharacter_id(requestPurchaseCharacter.getCharacter_id());
                userCharacterModel.setAcquire_date(created_at);
                userCharacterModel.setChosen_character(false);
                String lastUserCharacterId = userCharacterService.insertUserCharacter(userCharacterModel);

                String lastLogId = logService.insertLog(requestPurchaseCharacter.getUser_id(), "Purchase", created_at);
                String lastPurchaseTransactionId = purchaseTransactionService.insertPurchaseTransaction(lastLogId, "Character", shopPageRepository.getCharacterPrice(requestPurchaseCharacter.getCharacter_id()));
                userCharacterPurchaseService.insertUserCharacterPurchase(lastPurchaseTransactionId, lastUserCharacterId);

                ResponseFetchShopPage responseFetchShopPage = setShopPageDataByUserId(requestPurchaseCharacter.getUser_id());
                responsePurchaseCharacter.setObtainedCharacter(responseFetchShopPage.getObtainedCharacter());
                responsePurchaseCharacter.setUnobtainedCharacter(responseFetchShopPage.getUnobtainedCharacter());
                responsePurchaseCharacter.setObtainedScenery(responseFetchShopPage.getObtainedScenery());
                responsePurchaseCharacter.setUnobtainedScenery(responseFetchShopPage.getUnobtainedScenery());
                responsePurchaseCharacter.setUser_coins(responseFetchShopPage.getUser_coins());

                responsePurchaseCharacter.setErrorCode("200");
                responsePurchaseCharacter.setErrorMessage("Successfully Purchased the character");

            } else {
                responsePurchaseCharacter.setErrorCode("400");
                responsePurchaseCharacter.setErrorMessage("Insufficient Coins");
                return responsePurchaseCharacter;
            }

        } catch (Exception e) {
            responsePurchaseCharacter.setErrorCode("500");
            responsePurchaseCharacter.setErrorMessage("Error");
            log.error("Error At ShopPageService ");
            throw new RuntimeException(e);
        }

        return responsePurchaseCharacter;
    }

    public ResponsePurchaseScenery purchaseScenery(RequestPurchaseScenery requestPurchaseScenery){
        ResponsePurchaseScenery responsePurchaseScenery = new ResponsePurchaseScenery();

        try {
            if(shopPageRepository.checkUserHaveTheScenery(requestPurchaseScenery.getScenery_id(), requestPurchaseScenery.getUser_id()) == true){
                responsePurchaseScenery.setErrorCode("400");
                responsePurchaseScenery.setErrorMessage("User Already Have The Scenery");
                return responsePurchaseScenery;
            }

            if(shopPageRepository.checkUserCoinSufficientScenery(requestPurchaseScenery.getUser_id(), requestPurchaseScenery.getScenery_id()) == true){
                shopPageRepository.updateUserRemainingCoinScenery(requestPurchaseScenery.getUser_id(), requestPurchaseScenery.getScenery_id());

                LocalDateTime created_at = LocalDateTime.now();
                // Setting User Scenery Data
                UserSceneryModel userSceneryModel = new UserSceneryModel();
                userSceneryModel.setUser_id(requestPurchaseScenery.getUser_id());
                userSceneryModel.setScenery_id(requestPurchaseScenery.getScenery_id());
                userSceneryModel.setAcquire_date(created_at);
                userSceneryModel.setChosen_scenery(false);
                String lastUserSceneryId = userSceneryService.insertUserScenery(userSceneryModel);

                String lastLogId = logService.insertLog(requestPurchaseScenery.getUser_id(), "Purchase", created_at);
                String lastPurchaseTransactionId = purchaseTransactionService.insertPurchaseTransaction(lastLogId, "Scenery", shopPageRepository.getSceneryPrice(requestPurchaseScenery.getScenery_id()));
                userSceneryPurchaseService.insertUserSceneryPurchase(lastPurchaseTransactionId, lastUserSceneryId);

                ResponseFetchShopPage responseFetchShopPage = setShopPageDataByUserId(requestPurchaseScenery.getUser_id());
                responsePurchaseScenery.setObtainedCharacter(responseFetchShopPage.getObtainedCharacter());
                responsePurchaseScenery.setUnobtainedCharacter(responseFetchShopPage.getUnobtainedCharacter());
                responsePurchaseScenery.setObtainedScenery(responseFetchShopPage.getObtainedScenery());
                responsePurchaseScenery.setUnobtainedScenery(responseFetchShopPage.getUnobtainedScenery());
                responsePurchaseScenery.setUser_coins(responseFetchShopPage.getUser_coins());


                responsePurchaseScenery.setErrorCode("200");
                responsePurchaseScenery.setErrorMessage("Successfully Purchased the Scenery");

            } else {
                responsePurchaseScenery.setErrorCode("400");
                responsePurchaseScenery.setErrorMessage("Insufficient Coins");
                return responsePurchaseScenery;
            }

        } catch (Exception e) {
            responsePurchaseScenery.setErrorCode("500");
            responsePurchaseScenery.setErrorMessage("Error");
            log.error("Error At ShopPageService ");
            throw new RuntimeException(e);
        }

        return responsePurchaseScenery;
    }

    public ResponseFetchShopPage setShopPageDataByUserId(String user_id){
        try {

            ResponseFetchShopPage responseFetchShopPage = new ResponseFetchShopPage();

            responseFetchShopPage.setUser_coins(shopPageRepository.getUserCoin(user_id));
            responseFetchShopPage.setUnobtainedScenery(shopPageRepository.getUnobtainedSceneryShopPage(user_id));
            responseFetchShopPage.setObtainedScenery(shopPageRepository.getObtainedSceneryShopPage(user_id));
            responseFetchShopPage.setUnobtainedCharacter(shopPageRepository.getUnobtainedCharacterShopPage(user_id));
            responseFetchShopPage.setObtainedCharacter(shopPageRepository.getObtainedCharacterShopPage(user_id));

            return responseFetchShopPage;

        } catch (Exception e) {
            log.error("Error at ShopPageService fetchShopPageByUserId", e);
            throw new RuntimeException(e);
        }
    }

}
