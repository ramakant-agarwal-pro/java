package gen.exp;

import com.google.common.collect.Sets;

import java.util.HashSet;
import java.util.Set;

public class CommonElements {
    public static void main(String[] args) {
        Set<String> firstSet = new HashSet<>(Set.of("APLD", "BITF", "BTBT", "BTDR", "CAN", "CIFR", "CLSK", "COIN", "CORZ", "CPAY", "DLO", "EDEN", "FLYW", "FOUR", "GPN", "HIVE", "HUT", "IREN", "MA", "MARA", "MQ", "NEXI", "PAYO", "RIOT", "SHOP", "STNE", "V", "WEX", "WULF", "ZIP"
        ));
        Set<String> secondSet = new HashSet<>(Set.of("AMD", "APLD", "AVGO", "BABA", "BEN", "BIGG", "BITB", "BLK", "BTCO", "BTDR", "BYON", "CACI", "CAN", "CIFR", "CLSK", "CME", "CMPO", "COIN", "CORZ", "CUBI", "DELL", "FBTC", "HIVE", "HODL", "HOOD", "HUT", "IBIT", "IBM", "MA", "MARA", "MELI", "MOGO", "MSTR", "NU", "NVDA", "OPRA", "ORCL", "PYPL", "QCOM", "RBLX", "RIOT", "SQ", "TSM", "V", "WT", "WULF"
        ));

        System.out.println("CommonElements.main: " + Sets.intersection(firstSet, secondSet));
        System.out.println("exclusive to first " + Sets.difference(firstSet, secondSet));
        System.out.println("exclusive to second " + Sets.difference(secondSet, firstSet));
    }
}
