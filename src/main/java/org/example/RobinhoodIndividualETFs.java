package org.example;

import com.itextpdf.text.pdf.PdfReader;
import com.itextpdf.text.pdf.parser.PdfTextExtractor;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RobinhoodIndividualETFs {
    public static void main(String[] args) throws Exception {
        PdfReader pdfReader = new PdfReader("/Users/ramakantagarwal/Downloads/hood-ram-ira-nov-24.pdf");
        pdfReader = new PdfReader("/Users/ramakantagarwal/Downloads/hood-nov-24.pdf");
        int etfCount = 0;
        /*
        for regular trading
         */
        for (int i = 2; i <= 5; i++) {
            String textFromPage = PdfTextExtractor.getTextFromPage(pdfReader, i);
            for (String line : textFromPage.split("\\n")) {
                if(line.contains("Margin")) {
                    System.out.println("line " + line + " - symbol: " +line.substring(0,line.indexOf(" "))); // + line.substring(line.indexOf("\\$"),6));

                    try {
                        String pattern = "\\$(\\d+\\.\\d{2})"; // Regex to match numbers prefixed by '$' and extract up to 2 decimal places

                        Pattern regex = Pattern.compile(pattern);
                        Matcher matcher = regex.matcher(line);
                        if (matcher.find()) {
                            String extractedNumber = matcher.group(1);
                            System.out.println("symbol: " +line.substring(0,line.indexOf(" ")) + " - current price : " +  extractedNumber);
                        }
                    } catch (Exception e) {
                        System.out.println("exception thrown");
                    }
                }


            }
        }

        // For IRA
        for (int i = 2; i <= 3; i++) {
            String textFromPage = PdfTextExtractor.getTextFromPage(pdfReader, i);
            for (String line : textFromPage.split("\\n")) {
                if(line.contains("Cash")) {
                    int  position = line.indexOf("Cash");
                    System.out.println(" symbol:" + line.substring(position-5,position));

                }


            }
        }
        for (int i = 2; i <= 5; i++) {
            String textFromPage = PdfTextExtractor.getTextFromPage(pdfReader, i);
            for (String line : textFromPage.split("\\n")) {
                //if(line.contains("ETF")) {
                    System.out.println("line: " + line);
                    int etfIndex = line.indexOf("ETF");
                    int marginIndex = line.indexOf("Margin");
                    //System.out.println("RobinhoodIndividualETFs.main" + line);
                    String symbol  = line.substring(etfIndex+3,marginIndex).trim();
                    System.out.println("symbol is " + symbol);
                    etfCount++;
                    /*String[] lineAsArry = line.split(" ");
                    System.out.println("symbol name is " + lineAsArry[3]);*/
                //}
                //System.out.println("line is " + line);

            }
        }
        System.out.println("total etfs " +  etfCount);
    }
}
