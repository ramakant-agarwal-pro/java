package gen.exp;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.SQLException;

public class MultipleExceptions {
    public static void main(String[] args) {
        /*try {
            callSomeMethod();
        } catch (SQLException | IOException e) {
            throw new RuntimeException(e);
        }*/
        for (int i = 1; i <= 6; i++) {
            int loopVar = i;
            Runnable action = () -> {
                if (loopVar % 2 == 0) {
                    System.out.println(loopVar + " is even");
                } else {
                    System.out.println(loopVar + " is odd");
                }
            };
            action.run(); // Execute the lambda block
        }

    }

    private static void callSomeMethod() throws SQLException, IOException, FileNotFoundException {

    }
}
