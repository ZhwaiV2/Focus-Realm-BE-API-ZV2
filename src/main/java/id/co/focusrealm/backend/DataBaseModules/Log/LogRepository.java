package id.co.focusrealm.backend.DataBaseModules.Log;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
@Slf4j
public class LogRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public void insertLog(LogModel logModel){

        String sql = """
                INSERT INTO log\s
                (log_id, user_id, type, created_at)
                VALUES (?, ?, ?, ?)
                """;

        try {

            jdbcTemplate.update(sql,
                    logModel.getLog_id(),
                    logModel.getUser_id(),
                    logModel.getType(),
                    logModel.getCreated_at()
            );

        } catch (Exception e) {
            log.info("Error At logRepository insertLog");
            throw new RuntimeException(e);
        }

    }

}
