package id.co.focusrealm.backend.PageModules.ShopPage.PurchaseTransaction;

import id.co.focusrealm.backend.CommonFunctions.Utility;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class PurchaseTransactionService {

    @Autowired
    private PurchaseTransactionRepository purchaseTransactionRepository;

    @Autowired
    private Utility utility;

    public String insertPurchaseTransaction(String log_id, String purchase_type, int coins_used){
        PurchaseTransactionModel purchaseTransactionModel = new PurchaseTransactionModel();

        try {

            purchaseTransactionModel.setPurchase_transaction_id(generatePurchaseTransactionId());
            purchaseTransactionModel.setPurchase_type(purchase_type);
            purchaseTransactionModel.setCoins_used(coins_used);
            purchaseTransactionModel.setLog_id(log_id);

            purchaseTransactionRepository.insertPurchaseTransaction(purchaseTransactionModel);

        } catch (Exception e) {
            log.info("Error at PurchaseTransactionService purchaseTransactionModel", e);
            throw new RuntimeException(e);
        }

        return purchaseTransactionModel.getPurchase_transaction_id();

    }

    public String generatePurchaseTransactionId(){
        String newPurchaseTransactionId = null;

        try {

            newPurchaseTransactionId = Utility.generateId();

        } catch (Exception e) {
            log.error("Error at PurchaseTransactionService generatePurchaseTransactionId", e);
            throw new RuntimeException(e);
        }

        return newPurchaseTransactionId;
    }

}
