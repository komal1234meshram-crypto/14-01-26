package Assignment;

import java.util.Scanner;

public class Task2 {
	//check if all element are unique
	public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        boolean isUnique = true;
        
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (arr[i] == arr[j]) {
                    isUnique = false;
                    break;
                }
            }
            if (!isUnique) {
                break;
            }
        }

        if (isUnique) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }

        sc.close();
    }
}