package id.co.focusrealm.backend.PageModules.GachaPage.GachaTransaction;

import id.co.focusrealm.backend.CommonFunctions.Utility;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class GachaTransactionService {

    @Autowired
    private GachaTransactionRepository gachaTransactionRepository;

    @Autowired
    private Utility utility;

    public String insertGachaTransaction(String log_id, String gacha_type, int coins_used){
        GachaTransactionModel gachaTransactionModel = new GachaTransactionModel();

        try {

            gachaTransactionModel.setGacha_transaction_id(generateGachaTransactionId());
            gachaTransactionModel.setGacha_type(gacha_type);
            gachaTransactionModel.setCoins_used(coins_used);
            gachaTransactionModel.setLog_id(log_id);

            gachaTransactionRepository.insertGachaTransaction(gachaTransactionModel);

        } catch (Exception e) {
            log.info("Error at GachaTransactionService insertGachaTransaction", e);
            throw new RuntimeException(e);
        }

        return gachaTransactionModel.getGacha_transaction_id();

    }

    public String generateGachaTransactionId(){
        String newPurchaseTransactionId = null;

        try {

            newPurchaseTransactionId = Utility.generateId();

        } catch (Exception e) {
            log.error("Error at GachaTransactionService generateGachaTransactionId", e);
            throw new RuntimeException(e);
        }

        return newPurchaseTransactionId;
    }

}
