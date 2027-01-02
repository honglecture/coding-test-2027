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
        int a = Integer.parseInt(line[0]);
        int b = Integer.parseInt(line[1]);
        int c = Integer.parseInt(line[2]);
        int result1 = (a + b) % c;
        int result2 = ((a % c) + (b % c)) % c; 
        int result3 = (a * b) % c;
        int result4 = ((a % c) * (b % c)) % c; 

        bw.write(result1 + "\n");
        bw.write(result2 + "\n");
        bw.write(result3 + "\n");
        bw.write(result4 + "\n");
        br.close();
        bw.flush();
        bw.close();



    }

}
