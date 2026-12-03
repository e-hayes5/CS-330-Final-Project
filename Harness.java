import java.lang.management.ManagementFactory;
import java.lang.management.ThreadMXBean;
public class Harness{
    public static void main(String[] args){
        ThreadMXBean bean = ManagementFactory.getThreadMXBean();
        int[] sizes = {25, 100, 500, 1000, 5000, 10000};
        int trials = 10;

        System.out.println("n, Selection Count, Selection CPU ms, Heap Count, Heap CPU ms");

        for(int i=0; i<=sizes.length-1;is++){
            int n = sizes[i];
            long selectionCount = 0;
            long selectionTime = 0;
            long heapCount = 0;
            long heapTime = 0;

            for(int j=0; j<=trials-1; j++){
                int[] A = RandomIntegers.generateArray(n);
                int[] B = A.clone();

                long start = bean.getCurrentThreadCpuTime();
                selectionCount += SelectionSort.sort(A);
                selectionTime += bean.getCurrentThreadCpuTime() - start;

                start = bean.getCurrentThreadCpuTime();
                heapCount += HeapSort.sort(B);
                heapTime += bean.getCurrentThreadCpuTime() - start;
            }

            System.out.println(n + ", "
                + selectionCount/trials + ", "
                + selectionTime/trials/1000000.0 + ", "
                + heapCount/trials + ", "
                + heapTime/trials/1000000.0);
        }
    }
}

