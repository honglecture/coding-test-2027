import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

public class Main {
    

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        String[] line = br.readLine().split(" ");
        double num1 = Double.parseDouble(line[0]);
        double num2 = Double.parseDouble(line[1]);
        double num3 = num1 / num2;
        bw.write(num3 + "\n");
        br.close();
        bw.flush();
        bw.close();

    }

}
