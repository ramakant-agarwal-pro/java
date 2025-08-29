package org.example;

import com.itextpdf.text.pdf.PdfReader;
import com.itextpdf.text.pdf.parser.PdfTextExtractor;

import java.io.File;
import java.util.HashSet;
import java.util.Set;

public class PdfReaderMainApp {
    public static void main(String[] args) throws Exception {

        String directory = "/Users/ramakantagarwal/Downloads/personal/learning/pseg/";
        for (String fileName : new File(directory).list()) {

            PdfReader pdfReader = new PdfReader(directory + fileName);
            int pages = pdfReader.getNumberOfPages();

            //System.out.println("TempApp.main file was read properly and total number of pages:" + pages);

            System.out.println("------------" + fileName + "-----------------------");
            String patternToSearch = "charges and credits $";
            String patternToSearch1 = "Total electric you used";
            String patternToSearch2 = "Total electric delivery charges";
            String patternToSearch3 = "Total electric supply charges";
            String patternToSearch4 = "For the first";
            String patternToSearch5 = "For the next";
            String patternToSearch6 = "reading";
             patternToSearch = "For the first";
             patternToSearch1 = "For the first";
             patternToSearch2 = "For the first";
             patternToSearch3 = "For the first";
            patternToSearch6 = "For the first";

            Set<String> interestedText = new HashSet<>();
            for (int i = 1; i <= pages; i++) {
                String textFromPage = PdfTextExtractor.getTextFromPage(pdfReader, i);

                for (String line : textFromPage.split("\\n")) {
                    if (line.contains(patternToSearch) || line.contains(patternToSearch1)
                            || line.contains(patternToSearch2) || line.contains(patternToSearch3)
                            || line.contains(patternToSearch4) || line.contains(patternToSearch5)
                            || line.contains(patternToSearch6)
                    ) {
                        //System.out.println("the line is :" + line + " and page is " + i);
                        interestedText.add(line);
                    }
                }
            }

            interestedText.forEach(System.out::println);
            System.out.println("-------------------------");
            pdfReader.close();
        }

        System.out.println("check the string content");

    }
}
