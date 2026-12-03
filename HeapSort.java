public class HeapSort{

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
