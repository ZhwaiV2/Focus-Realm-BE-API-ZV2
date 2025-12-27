package id.co.focusrealm.backend.PageModules.ShopPage.PurchaseTransaction;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
@Slf4j
public class PurchaseTransactionRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public void insertPurchaseTransaction(PurchaseTransactionModel purchaseTransactionModel){

        String sql = """
                    INSERT INTO purchasetransaction
                    (purchase_transaction_id, log_id, purchase_type, coins_used)
                    VALUES (?, ?, ?, ?)
                """;

        try {

            jdbcTemplate.update(sql,
                    purchaseTransactionModel.getPurchase_transaction_id(),
                    purchaseTransactionModel.getLog_id(),
                    purchaseTransactionModel.getPurchase_type(),
                    purchaseTransactionModel.getCoins_used()
            );

        } catch (Exception e) {
            log.info("Error At logRepository insertLog");
            throw new RuntimeException(e);
        }

    }

    public boolean checkHasValue(){
        boolean check = false;

        try {

            String checkHasValueSql = """
                    SELECT COUNT(*) FROM purchasetransaction
            """;

            int hasValue =  jdbcTemplate.queryForObject(checkHasValueSql, Integer.class);

            if(hasValue > 0){
                check = true;
            } else {
                check = false;
            }

        } catch (Exception e) {
            log.error("Error At PurchaseTransactionRepository checkHasValue");
            throw new RuntimeException(e);
        }

        return check;
    }

}
