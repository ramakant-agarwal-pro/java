package exp.hood;

import exp.hood.model.Holding;

import java.io.*;
import java.util.*;

public class GetEquityDetails {
    public static void main(String[] args) throws IOException {
        Map<String, Holding> equityHoldingDetails = new TreeMap<>();
        String fileName = "/Users/ramakantagarwal/Downloads/personal/learning/gradle-tutorial/app/src/main/java/exp/hood/inputData/Ram-Individual-Holdings.txt";
        fileName = "/Users/ramakantagarwal/Downloads/personal/learning/gradle-tutorial/app/src/main/java/exp/hood/inputData/Pra-Individual-Holdings.txt";
        File file = new File(fileName);
        if(file.isFile())
            System.out.println("file exists");
        else
            System.out.println("no file");

        List<Integer> lineNumbers = List.of(9,10,11,12);
        Set<String> excludeSymbol = Set.of("AMZN","BRK.B","CMCSA","COF","CTSH","DFS","DIS","INTC","JD","MSFT","UL");
        int linesToSkip = 7, currentLine = 1, startingLine = lineNumbers.get(0);

        String symbol = "";
        double quantity =0,avgPrice = 0,curPrice=0;
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(fileName))) {
            String line;

            while((line  = bufferedReader.readLine()) !=  null) {
                if(currentLine<startingLine) {
                    ++currentLine;
                    continue;
                }
                if(currentLine == lineNumbers.get(0)) {
                    symbol = line;
                    ++currentLine;
                    continue;
                }
                if(currentLine == lineNumbers.get(1)) {
                    quantity = Double.valueOf(line);
                    ++currentLine;
                    continue;
                }
                if(currentLine == lineNumbers.get(2)) {
                    curPrice = Double.valueOf(line);
                    ++currentLine;
                    continue;
                }
                if(currentLine == lineNumbers.get(3)) {
                    avgPrice = Double.valueOf(line);
                    ++currentLine;
                    continue;
                }

                Holding holding = new Holding();
                holding.setEquitySymbol(symbol);
                holding.setAvgPrice(avgPrice);
                holding.setCurPrice(curPrice);
                holding.setQuantity(quantity);
                equityHoldingDetails.put(symbol,holding);

                lineNumbers = List.of(startingLine + linesToSkip,startingLine + linesToSkip+1,startingLine + linesToSkip+2,startingLine + linesToSkip+3 );
                startingLine = lineNumbers.get(0);
                ++currentLine;
                if(currentLine > 380) {
                    System.out.println("GetEquityDetails.main");
                }
            }

        }

        equityHoldingDetails.keySet().removeAll(excludeSymbol);
        equityHoldingDetails.values().forEach(System.out::println);
        System.out.println("GetEquityDetails.main");
    }
}
