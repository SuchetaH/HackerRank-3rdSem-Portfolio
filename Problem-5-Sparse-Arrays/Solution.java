
import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in)
        );

        int n = Integer.parseInt(br.readLine().trim());

        List<String> strings = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            strings.add(br.readLine());
        }

        int q = Integer.parseInt(br.readLine().trim());

        for (int i = 0; i < q; i++) {
            String query = br.readLine();
            int count = 0;

            for (String s : strings) {
                if (s.equals(query)) {
                    count++;
                }
            }

            System.out.println(count);
        }

        br.close();
    }
}
