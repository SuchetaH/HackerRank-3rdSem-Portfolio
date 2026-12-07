
import java.io.*;
import java.util.*;

public class Solution {

    public static List<Integer> dynamicArray(int n, List<List<Integer>> queries) {

        List<List<Integer>> seqList = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            seqList.add(new ArrayList<>());
        }

        int lastAnswer = 0;

        List<Integer> answers = new ArrayList<>();

        for (List<Integer> query : queries) {

            int type = query.get(0);
            int x = query.get(1);
            int y = query.get(2);

            int idx = (x ^ lastAnswer) % n;

            if (type == 1) {
                seqList.get(idx).add(y);
            } 
            else if (type == 2) {
                lastAnswer = seqList.get(idx).get(
                    y % seqList.get(idx).size()
                );

                answers.add(lastAnswer);
            }
        }

        return answers;
    }

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in)
        );

        int n, q;

        String[] first = br.readLine().trim().split("\\s+");

        n = Integer.parseInt(first[0]);
        q = Integer.parseInt(first[1]);

        List<List<Integer>> queries = new ArrayList<>();

        for (int i = 0; i < q; i++) {

            String[] values = br.readLine().trim().split("\\s+");

            List<Integer> query = new ArrayList<>();

            for (String value : values) {
                query.add(Integer.parseInt(value));
            }

            queries.add(query);
        }

        List<Integer> result = dynamicArray(n, queries);

        for (int answer : result) {
            System.out.println(answer);
        }

        br.close();
    }
}
