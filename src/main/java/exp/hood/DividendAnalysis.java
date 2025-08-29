package exp.hood;


import java.io.BufferedReader;
import java.io.FileReader;
import java.io.PrintWriter;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class DividendAnalysis {
    private static Map<String, Double> equityAndDividend = new TreeMap<>();


    public static void main(String[] args) throws Exception {


        String inputFileName = "/Users/ramakantagarwal/Downloads/personal/learning/gradle-tutorial/app/src/main/java/exp/hood/inputData/dividendData/hood-dividend-pr.txt";
        consolidateDividend(inputFileName);
        inputFileName = "/Users/ramakantagarwal/Downloads/personal/learning/gradle-tutorial/app/src/main/java/exp/hood/inputData/dividendData/hood-dividend-rk.txt";
        consolidateDividend(inputFileName);

        System.out.println("\n-----------------------------------------------------------");
        String outputFileName = "/Users/ramakantagarwal/Downloads/personal/learning/gradle-tutorial/app/src/main/java/exp/hood/outputData/consolidate/consolidated-dividend.csv";
        generateOutputFile(equityAndDividend, outputFileName);
        equityAndDividend.keySet().stream().sorted().forEach(System.out::println);

    }

    private static void generateOutputFile(Map<String, Double> descToDividend, String fileName) throws Exception {
        String equityDescToSymbolFileName = "/Users/ramakantagarwal/Downloads/personal/learning/gradle-tutorial/app/src/main/java/exp/hood/inputData/equity-desc-to-symbol.txt";
        Map<String, String> equityDescToSymbolMap = getEquityDescToSymbolMap(equityDescToSymbolFileName);

        try (PrintWriter writer = new PrintWriter(fileName)) {
            descToDividend.forEach((desc, dividend) -> {
                String symbol = equityDescToSymbolMap.get(desc);
                if (symbol != null)
                    writer.write(symbol + "," + dividend + "\n");
            });
        }
    }

    private static Map<String, String> getEquityDescToSymbolMap(String fileName) throws Exception {
        Map<String, String> descToSymbolMap = new TreeMap<>();
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                descToSymbolMap.put("Dividend from " +line.split(",")[0], line.split(",")[1]);
            }
        }
        return descToSymbolMap;
    }

    private static void consolidateDividend(String inputFileName) throws Exception {
        List<Integer> lineNumbers = List.of(1, 3);
        int currentLine = 1, startingLine = 1;
        String equityDesc = "";
        double dividend = 0;
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(inputFileName))) {
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                if (currentLine < startingLine) {
                    ++currentLine;
                    continue;
                }
                if (currentLine == lineNumbers.get(0)) {
                    equityDesc = line;
                    ++currentLine;
                    continue;
                }
                if (currentLine == lineNumbers.get(1)) {
                    dividend = Double.parseDouble(line);
                    if (equityAndDividend.get(equityDesc) != null) {
                        equityAndDividend.put(equityDesc, equityAndDividend.get(equityDesc) + dividend);
                    } else {
                        equityAndDividend.put(equityDesc, dividend);
                    }
                    ++currentLine;
                    startingLine += 4;
                    lineNumbers = List.of(startingLine, startingLine + 2);
                    continue;
                }
                ++currentLine;
            }
        }
    }


}
