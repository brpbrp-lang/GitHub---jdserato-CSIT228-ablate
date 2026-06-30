package Jun23;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class FileWriting {
    public static void main(String[] args) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("output.txt", true))) {
            bw.newLine();
            bw.write("jay vince");
            int n = 3/0;
            System.out.println("Completed");
        } catch (ArithmeticException e ){
            System.out.println("div by zero");
        }
        catch (IOException e) {
            System.out.println("Error in writing file");
        }
    }
}
