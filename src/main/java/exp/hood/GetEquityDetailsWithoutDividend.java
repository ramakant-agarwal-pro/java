package exp.hood;

import exp.hood.model.Holding;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.PrintWriter;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

public class GetEquityDetailsWithoutDividend {

    private static Map<String, Holding> finalPrice = new TreeMap<>();

    public static void main(String[] args) throws Exception {
        String inputDirectory = "/Users/ramakantagarwal/Downloads/personal/learning/gradle-tutorial/app/src/main/java/exp/hood/inputData/";
        String outputDirectory = "/Users/ramakantagarwal/Downloads/personal/learning/gradle-tutorial/app/src/main/java/exp/hood/outputData/";
        /*Set<String> excludeSymbol = Set.of("AMZN", "BRK.B", "CMCSA", "COF", "CTSH", "DFS", "DIS", "INTC", "JD", "MSFT", "UL");
        Map<String, String> inputOutputFileNameMap = new HashMap<>();
        for (File file : new File(inputDirectory).listFiles()) {
            System.out.println("the file name is " + file.getName());
            inputOutputFileNameMap.put(inputDirectory + file.getName(), outputDirectory + "Output-" + file.getName());
            File file1 = new File(inputDirectory + file.getName());
            if (file1.isFile())
                System.out.println("file exists");
            else
                System.out.println("no file");

            processFile(inputDirectory + file.getName(), outputDirectory + "Output-" + file.getName());


        }
*/

        String fileName = "equity-holdings.txt";
         fileName = "crypto-holdings.txt";
        processFile(inputDirectory + fileName, outputDirectory + "Output-" + fileName);

        /*String consolidatedFile = outputDirectory + "consolidated-details.csv";
        System.out.println("creating the output file " + consolidatedFile);
        finalPrice.keySet().removeAll(excludeSymbol);
        try (PrintWriter writer = new PrintWriter(consolidatedFile)) {
            finalPrice.values().forEach(writer::println);
        }*/
    }

    private static void processFile(String inputFileName, String outputFileName) throws Exception {
        Map<String, Holding> equityHoldingDetails = new TreeMap<>();

        List<Integer> lineNumbers = List.of(9, 10, 11, 12);
        Set<String> excludeSymbol = Set.of("AMZN", "BRK.B", "CMCSA", "COF", "CTSH", "DFS", "DIS", "INTC", "JD", "MSFT", "UL");
        // excludeSymbol = Set.of("");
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
                holding.setReturnInPercentage((holding.getCurrentValue() / holding.getTotalInvestment() * 100) - 100);
                double value = ((holding.getCurrentValue() - holding.getTotalInvestment()) / holding.getTotalInvestment()) * 100;
                String formattedValue = String.format("%.2f", value);
                double roundedValue = Double.parseDouble(formattedValue);
                holding.setReturnInPercentage(roundedValue);
                equityHoldingDetails.put(symbol, holding);

                if (finalPrice.get(symbol) == null) {
                    finalPrice.put(symbol, holding);
                } else {
                    Holding currentHolding = finalPrice.get(symbol);
                    double newQuantity = currentHolding.getQuantity() + holding.getQuantity();
                    double newInvestment = currentHolding.getTotalInvestment() + holding.getTotalInvestment();
                    double newAvgPrice = newInvestment / newQuantity;
                    double newCurrentValue = holding.getCurrentValue() + currentHolding.getCurrentValue();
                    newQuantity = Double.parseDouble(String.format("%.2f", newQuantity));
                    newInvestment = Double.parseDouble(String.format("%.2f", newInvestment));
                    newAvgPrice = Double.parseDouble(String.format("%.2f", newAvgPrice));
                    newCurrentValue = Double.parseDouble(String.format("%.2f", newCurrentValue));
                    currentHolding.setQuantity(newQuantity);
                    currentHolding.setTotalInvestment(newInvestment);
                    currentHolding.setAvgPrice(newAvgPrice);
                    currentHolding.setCurrentValue(newCurrentValue);
                    finalPrice.put(symbol, currentHolding);
                }

                lineNumbers = List.of(startingLine + linesToSkip, startingLine + linesToSkip + 1, startingLine + linesToSkip + 2, startingLine + linesToSkip + 3);
                startingLine = lineNumbers.get(0);
                ++currentLine;
            }

        }

        finalPrice.keySet().removeAll(excludeSymbol);
        finalPrice.values().forEach(holding -> {
            holding.setReturnInPercentage(1);
            var gainOrLoss = holding.getCurrentValue() - holding.getTotalInvestment();
            holding.setGain(Double.parseDouble(String.format("%.2f", gainOrLoss)));

            var percentage = gainOrLoss / holding.getTotalInvestment() * 100;
            System.out.println("for equity " + holding.getEquitySymbol() + " gainOrLoss is " + gainOrLoss + " :percentage " + percentage);
            percentage = Double.parseDouble(String.format("%.2f", percentage));
            System.out.println("post format for equity " + holding.getEquitySymbol() + " gainOrLoss is " + gainOrLoss + " :percentage " + percentage);
            holding.setReturnInPercentage(percentage);
        });
        System.out.println("summary for input file :" + inputFileName + "\n------------------------------------------------\n");
        //finalPrice.values().forEach(System.out::println);

        System.out.println("creating the output file " + outputFileName);
        try (PrintWriter writer = new PrintWriter(outputFileName)) {
            writer.println("ETF,Qty,Avg Price,Cur Price,Inv Val,Cur Val,Gain,Ret%");
            finalPrice.values().forEach(writer::println);
        }
    }
}
