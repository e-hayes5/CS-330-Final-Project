import java.util.Random;
import java.util.Scanner;
import java.util.Arrays;
public class HeapSort{
  public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    Random random = new Random();
    int n = scanner.nextInt();
    int[] A = new int[n];

    for(int i=0; i<=n-1; i++){
      A[i] = random.nextInt(4*n)+1;
    }

    boolean hasDuplicates = true;
    while(hasDuplicates){
      hasDuplicates = false;
      for(int i=0; i<=n-1; i++){
        for(int j=i+1; j<=n-1; j++){
          if(A[i] == A[j]){
            A[j] = random.nextInt(4*n)+1;
            hasDuplicates = true;
          }
        }
      }
    }
    long comparisons = sort(A);
    System.out.println(Arrays.toString(A));
    System.out.println("Basic Operation Count: " + comparisons);
    scanner.close();
  }

  public static long sort(int[] A){
    int n = A.length;
    long comparisons = 0;

    comparisons += heapBottomUp(A, n);

    for(int i = n-1; i >= 1; i--){
      int temp = A[0];
      A[0] = A[i];
      A[i] = temp;
      comparisons += siftDown(A, 0, i);
    }
    return comparisons;
  }
  public static long heapBottomUp(int[] A, int n){
    long comparisons = 0;
    for(int i = n/2-1; i >= 0; i--){
      comparisons += siftDown(A, i, n);
    }
    return comparisons;
  }

  public static long siftDown(int[] A, int i, int n){
    long comparisons = 0;
    int k = i;
    int v = A[k];
    boolean heap = false;
    while(!heap && 2*k+1 <= n-1){
      int j = 2*k+1;
      if(j < n-1){
        comparisons++;
        if(A[j] < A[j+1]){
          j = j+1;
        }
      }
      comparisons++;
      if(v >= A[j]){
        heap = true;
      }
      else {
        A[k] = A[j];
        k = j;
      }
    }
    A[k] = v;
    return comparisons;
  }
}
