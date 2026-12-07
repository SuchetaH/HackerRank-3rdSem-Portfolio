
import java.io.*;
import java.util.*;

public class Solution {

    public static List<Integer> compareTriplets(List<Integer> a, List<Integer> b) {

        int alice = 0;
        int bob = 0;

        for (int i = 0; i < 3; i++) {

            if (a.get(i) > b.get(i)) {
                alice++;
            }
            else if (a.get(i) < b.get(i)) {
                bob++;
            }
        }

        List<Integer> result = new ArrayList<>();

        result.add(alice);
        result.add(bob);

        return result;
    }

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in)
        );

        List<Integer> a = new ArrayList<>();
        List<Integer> b = new ArrayList<>();

        String[] first = br.readLine().trim().split("\\s+");
        String[] second = br.readLine().trim().split("\\s+");

        for (String value : first) {
            a.add(Integer.parseInt(value));
        }

        for (String value : second) {
            b.add(Integer.parseInt(value));
        }

        List<Integer> result = compareTriplets(a, b);

        System.out.println(result.get(0) + " " + result.get(1));

        br.close();
    }
}
