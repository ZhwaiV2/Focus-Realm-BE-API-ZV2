package id.co.focusrealm.backend.PageModules.GachaPage.GachaTransaction;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
@Slf4j
public class GachaTransactionRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public void insertGachaTransaction(GachaTransactionModel gachaTransactionModel){

        String sql = """
                    INSERT INTO gachatransaction
                    (gacha_transaction_id, log_id, gacha_type, coins_used)
                    VALUES (?, ?, ?, ?)
                """;

        try {

            jdbcTemplate.update(sql,
                    gachaTransactionModel.getGacha_transaction_id(),
                    gachaTransactionModel.getLog_id(),
                    gachaTransactionModel.getGacha_type(),
                    gachaTransactionModel.getCoins_used()
            );

        } catch (Exception e) {
            log.info("Error At GachaTransactionRepository insertLog");
            throw new RuntimeException(e);
        }

    }
}
