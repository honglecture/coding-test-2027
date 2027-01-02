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
        int num1 = Integer.parseInt(line[0]);
        int num2 = Integer.parseInt(line[1]);

        bw.write(num1 + num2 + "\n");
        bw.write(num1 - num2 + "\n");
        bw.write(num1 * num2 + "\n");
        bw.write(num1 / num2 + "\n");
        bw.write(num1 % num2 + "\n");
        br.close();
        bw.flush();
        bw.close();



    }

}
