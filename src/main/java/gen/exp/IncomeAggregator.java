package gen.exp;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class IncomeAggregator {

    static class IncomeRecord {
        String firstName;
        String lastName;
        String incomeType;
        double basicIncome;
        double tip;

        IncomeRecord(String firstName, String lastName, String incomeType, double basicIncome, double tip) {
            this.firstName = firstName;
            this.lastName = lastName;
            this.incomeType = incomeType;
            this.basicIncome = basicIncome;
            this.tip = tip;
        }

        String getFullName() {
            return firstName + " " + lastName;
        }
    }

    static class IncomeSummary {
        double totalBasicIncome;
        double totalTip;

        void add(double basicIncome, double tip) {
            this.totalBasicIncome += basicIncome;
            this.totalTip += tip;
        }

        @Override
        public String toString() {
            return totalBasicIncome + ", " + totalTip;
        }
    }

    public static void main(String[] args) {
        List<IncomeRecord> records = List.of(
                new IncomeRecord("Alice", "Smith", "salary", 120000, 5000),
                new IncomeRecord("Alice", "Smith", "freelance", 30000, 2000),
                new IncomeRecord("Alice", "Smith", "vlog", 20000, 12000),
                new IncomeRecord("Bob", "Brown", "salary", 90000, 3000),
                new IncomeRecord("Bob", "Brown", "bonus", 20000, 1000)
        );

        Map<String, IncomeSummary> summaryMap = new LinkedHashMap<>();

        for (IncomeRecord record : records) {
            String fullName = record.getFullName();
            summaryMap
                    .computeIfAbsent(fullName, k -> new IncomeSummary())
                    .add(record.basicIncome, record.tip);
        }

        // Output
        summaryMap.forEach((name, summary) ->
                System.out.println(name + ", Basic Income: " + summary.totalBasicIncome + ", Tip: " + summary.totalTip)
        );
    }
}
