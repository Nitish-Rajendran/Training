import java.util.Scanner;

class Main {
    static void selectionSort(int[] finish, int[] start) {
        int n = finish.length;
        for (int i = 0; i < n - 1; i++) {
            int minInd = i;
            for (int j = i + 1; j < n; j++) {
                if (finish[j] < finish[minInd] ||
                    (finish[j] == finish[minInd] && start[j] < start[minInd])) {
                    minInd = j;
                }
            }
            // Swap finish times
            int temp = finish[minInd];
            finish[minInd] = finish[i];
            finish[i] = temp;

            // Swap start times
            temp = start[minInd];
            start[minInd] = start[i];
            start[i] = temp;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] start = new int[n];
        int[] finish = new int[n];
        for (int i = 0; i < n; i++) start[i] = sc.nextInt();
        for (int i = 0; i < n; i++) finish[i] = sc.nextInt();

        selectionSort(finish, start);

        int prev = finish[0];
        int cnt = 1;
        for (int i = 1; i < n; i++) {
            if (prev <= start[i]) {
                cnt++; // (no of activity)
                // System.out.println(start[i]+" "+finish[i]); // (for start and finish time printing)
                // System.out.println(i); //include 1st index too (for index printing)
                prev = finish[i];
            }
        }
        System.out.print(cnt);
    }
}
