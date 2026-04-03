import java.util.Scanner;

class AfterClassProject {
    public static void main(String args[]){
        Scanner s = new Scanner(System.in);

        System.out.println("Enter the number of rows in the first matrix");
        int n1 = s.nextInt();
        System.out.println("Enter the number of columns in the first matrix");
        int m1 = s.nextInt();

        int[][] arr1 = new int[n1][m1];

        System.out.println("Enter the elements of the first matrix");

        for(int i = 0; i < n1; i++){
            for(int j = 0; j < m1; j++){
                arr1[i][j] = s.nextInt();
            }
        }

        //for(int i = 0; i < n1; i++){
            //for(int j = 0; j < m1; j++){
                //System.out.print(arr1[i][j] + " ");
            //}
            //System.out.println();
        //}


        System.out.println("Enter the number of rows in the second matrix");
        int n2 = s.nextInt();
        System.out.println("Enter the number of columns in the second matrix");
        int m2 = s.nextInt();

        int[][] arr2 = new int[n2][m2];

        System.out.println("Enter the elements of the second matrix");

        for(int i = 0; i < n2; i++){
            for(int j = 0; j < m2; j++){
                arr2[i][j] = s.nextInt();
            }
        }

        //for(int i = 0; i < n2; i++){
            //for(int j = 0; j < m2; j++){
                //System.out.print(arr2[i][j] + " ");
            //}
            //System.out.println();
        //}

        if (m1 != n2) {
            System.out.println("The matrices cannot be multiplied.");
            return;
        }

        int[][] result = new int[n1][m2];

        for (int i = 0; i < n1; i++) { 
            for (int j = 0; j < m2; j++) { 
                for (int k = 0; k < n1; k++) { 
                    result[i][j] += arr1[i][k] * arr2[k][j];
                }
            }
        }

        
        System.out.println("The multiplication of the two matrices is:");
        for (int[] row : result) {
            for (int val : row) System.out.print(val + " ");
            System.out.println();
        }
    }
}


