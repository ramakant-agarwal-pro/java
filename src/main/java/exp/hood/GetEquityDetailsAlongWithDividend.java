package exp.hood;

import exp.hood.model.Holding;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.PrintWriter;
import java.util.*;

public class GetEquityDetailsAlongWithDividend {

    private static Map<String,Holding> finalPrice = new TreeMap<>();

    private static Map<String,Double> equityAndDividends = new TreeMap<>();

    private static void populateEquityToDividend(String fileName) throws Exception {
        try(BufferedReader bufferedReader=new BufferedReader(new FileReader(fileName))) {
            String line;
            while((line=bufferedReader.readLine())!=null) {
                equityAndDividends.put(line.split(",")[0],Double.valueOf(line.split(",")[1]));
            }
        }
    }

    public static void main(String[] args) throws Exception {
        String equityToDividendFile = "/Users/ramakantagarwal/Downloads/personal/learning/gradle-tutorial/app/src/main/java/exp/hood/outputData/consolidate/consolidated-dividend.csv";
        populateEquityToDividend(equityToDividendFile);
        String inputDirectory = "/Users/ramakantagarwal/Downloads/personal/learning/gradle-tutorial/app/src/main/java/exp/hood/inputData/equityData/";
        String outputDirectory = "/Users/ramakantagarwal/Downloads/personal/learning/gradle-tutorial/app/src/main/java/exp/hood/outputData/";
        Set<String> excludeSymbol = Set.of("AMZN", "BRK.B", "CMCSA", "COF", "CTSH", "DFS", "DIS", "INTC", "JD", "MSFT", "UL");
        Map<String, String> inputOutputFileNameMap = new HashMap<>();
        for (File file : new File(inputDirectory).listFiles()) {
            System.out.println("the file name is " + file.getName());
            inputOutputFileNameMap.put(inputDirectory + file.getName(), outputDirectory + "consolidate/Output-" + file.getName());
            File file1 = new File(inputDirectory + file.getName());
            if (file1.isFile())
                System.out.println("file exists");
            else
                System.out.println("no file");

            processFile(inputDirectory + file.getName(), outputDirectory + "Output-" + file.getName());


        }

        String consolidatedFile = outputDirectory + "/consolidate/consolidated-details.csv";
        System.out.println("creating the output file " + consolidatedFile);
        finalPrice.keySet().removeAll(excludeSymbol);

        // To be removed if needed
        finalPrice.forEach((equitySymb,holding)-> {
            double dividend = equityAndDividends.getOrDefault(equitySymb,0d);
            holding.setGain(dividend);
            double newReturnPercentage = ((holding.getCurrentValue() + dividend)/holding.getTotalInvestment() -1) * 100;
            holding.setReturnInPercentage(Double.parseDouble(String.format("%.2f", newReturnPercentage)));
        });

        // To be removed
        try (PrintWriter writer = new PrintWriter(consolidatedFile)) {
            finalPrice.values().forEach(writer::println);
        }
    }

    private static void processFile(String inputFileName, String outputFileName) throws Exception {
        Map<String, Holding> equityHoldingDetails = new TreeMap<>();

        List<Integer> lineNumbers = List.of(9, 10, 11, 12);
        Set<String> excludeSymbol = Set.of("AMZN", "BRK.B", "CMCSA", "COF", "CTSH", "DFS", "DIS", "INTC", "JD", "MSFT", "UL");
        int linesToSkip = 7, currentLine = 1, startingLine = lineNumbers.get(0);

        String symbol = "";
        double quantity = 0, avgPrice = 0, curPrice = 0;
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(inputFileName))) {
            String line;

            while ((line = bufferedReader.readLine()) != null) {
                if (currentLine < startingLine) {
                    ++currentLine;
                    continue;
                }
                if (currentLine == lineNumbers.get(0)) {
                    symbol = line;
                    ++currentLine;
                    continue;
                }
                if (currentLine == lineNumbers.get(1)) {
                    quantity = Double.valueOf(line);
                    ++currentLine;
                    continue;
                }
                if (currentLine == lineNumbers.get(2)) {
                    curPrice = Double.valueOf(line);
                    ++currentLine;
                    continue;
                }
                if (currentLine == lineNumbers.get(3)) {
                    avgPrice = Double.valueOf(line);
                    ++currentLine;
                    continue;
                }

                Holding holding = new Holding();
                holding.setEquitySymbol(symbol);
                holding.setAvgPrice(avgPrice);
                holding.setCurPrice(curPrice);
                holding.setQuantity(quantity);
                holding.setTotalInvestment(avgPrice * quantity);
                holding.setCurrentValue(quantity * curPrice);
                holding.setReturnInPercentage(((holding.getCurrentValue() - holding.getTotalInvestment()) / holding.getTotalInvestment()) * 100);
                double value = ((holding.getCurrentValue() - holding.getTotalInvestment()) / holding.getTotalInvestment())*100;
                String formattedValue = String.format("%.2f", value);
                double roundedValue = Double.parseDouble(formattedValue);
                holding.setReturnInPercentage(roundedValue);
                equityHoldingDetails.put(symbol, holding);

                if (finalPrice.get(symbol) == null) {
                    finalPrice.put(symbol,holding);
                } else {
                    Holding currentHolding = finalPrice.get(symbol);
                    double newQuantity = currentHolding.getQuantity() + holding.getQuantity();
                    double newInvestment = currentHolding.getTotalInvestment() + holding.getTotalInvestment();
                    double newCurValue = currentHolding.getCurrentValue() + holding.getCurrentValue();
                    double newAvgPrice = newInvestment / newQuantity;
                    currentHolding.setQuantity(Double.parseDouble(String.format("%.2f", newQuantity)));
                    currentHolding.setTotalInvestment(newInvestment);
                    currentHolding.setAvgPrice(newAvgPrice);
                    currentHolding.setCurrentValue(newCurValue);
                    currentHolding.setTotalInvestment(Double.parseDouble(String.format("%.2f", newInvestment)));
                    currentHolding.setAvgPrice(Double.parseDouble(String.format("%.2f", newAvgPrice)));
                    currentHolding.setCurrentValue(Double.parseDouble(String.format("%.2f", newCurValue)));
                    finalPrice.put(symbol,currentHolding);
// BLOK,25.608999999999998,49.487635596860486,43.19,1267.32886,511.54236, -12.8
                }

                lineNumbers = List.of(startingLine + linesToSkip, startingLine + linesToSkip + 1, startingLine + linesToSkip + 2, startingLine + linesToSkip + 3);
                startingLine = lineNumbers.get(0);
                ++currentLine;
            }

        }

        equityHoldingDetails.keySet().removeAll(excludeSymbol);
        equityHoldingDetails.forEach((equitySymb,holding)-> {
            double dividend = equityAndDividends.getOrDefault(equitySymb,0d);
            holding.setGain(dividend);
            double newReturnPercentage = (holding.getCurrentValue() + dividend)/holding.getTotalInvestment();
            holding.setReturnInPercentage(Double.parseDouble(String.format("%.2f", newReturnPercentage)));
        });
        System.out.println("summary for input file :" + inputFileName + "\n------------------------------------------------\n");
        equityHoldingDetails.values().forEach(System.out::println);

        System.out.println("creating the output file " + outputFileName);
        try (PrintWriter writer = new PrintWriter(outputFileName)) {
            equityHoldingDetails.values().forEach(writer::println);
        }
    }
}
