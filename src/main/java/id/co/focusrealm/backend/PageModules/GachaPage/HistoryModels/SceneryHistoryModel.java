package id.co.focusrealm.backend.PageModules.GachaPage.HistoryModels;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.Date;

@Data
public class SceneryHistoryModel {

    private String scenery_id;
    private String scenery_name;
    private String scenery_rarity;
    private LocalDateTime obtainedDate;

}
