import java.util.Scanner;

public class matrixRotation {
    public static void rotatearray(int matrix[][]){
        int arr[][]=new int[3][3];
        int n=matrix.length;
        
        // Flip the matrix clockwise using nested loops
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                arr[j][n - i - 1] = matrix[i][j];
            }
        }

        // Copy result back to mat
        for (int i = 0; i < n; i++) {
            System.arraycopy(arr[i], 0, matrix[i], 0, n);
        }

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int matrix[][]=new int[3][3];
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                matrix[i][j]=sc.nextInt();
            }
        }
        rotatearray(matrix);
        
        System.out.println("matrix is:");
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                System.out.print(matrix[i][j]+" ");
            }
            System.out.println();
        }

    }
    
}
