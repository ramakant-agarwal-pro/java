package gen.exp;

import java.util.ArrayList;
import java.util.List;

public class TestProg {
    public static void main(String[] args) {
        List<Integer> integerList = List.of(1,2,3,4);
        int linesToSkip = 7;
        integerList = List.of(linesToSkip+1,linesToSkip+2,linesToSkip+3,linesToSkip+4);
        System.out.println("TestProg.main");

    }
}
