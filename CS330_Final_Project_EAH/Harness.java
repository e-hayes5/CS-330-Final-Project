import java.lang.management.ManagementFactory;
import java.lang.management.ThreadMXBean;
public class Harness{
    public static void main(String[] args){
        ThreadMXBean bean = ManagementFactory.getThreadMXBean();
        int[] sizes = {25, 100, 500, 1000, 5000, 10000};
        int trials = 10;

        System.out.println("n, Selection Mean Count, Selection Best Count, Selection Worst Count, Selection CPU ms, "
            + "Heap Mean Count, Heap Best Count, Heap Worst Count, Heap CPU ms");

        for(int i=0; i<=sizes.length-1;i++){
            int n = sizes[i];
            long selectionCount = 0;
            long selectionBest = Long.MAX_VALUE;
            long selectionWorst = 0;
            long selectionTime = 0;
            long heapCount = 0;
            long heapBest = Long.MAX_VALUE;
            long heapWorst = 0;
            long heapTime = 0;

            for(int j=0; j<=trials-1; j++){
                int[] A = RandomIntegers.generateArray(n);
                int[] B = A.clone();

                long start = bean.getCurrentThreadCpuTime();
                long selectionResult = SelectionSort.sort(A);
                selectionTime += bean.getCurrentThreadCpuTime() - start;

                start = bean.getCurrentThreadCpuTime();
                long heapResult = HeapSort.sort(B);
                heapTime += bean.getCurrentThreadCpuTime() - start;

                selectionCount += selectionResult;
                if(selectionResult < selectionBest){
                    selectionBest = selectionResult;
                }
                if(selectionResult > selectionWorst){
                    selectionWorst = selectionResult;
                }

                heapCount += heapResult;
                if(heapResult < heapBest){
                    heapBest = heapResult;
                }
                if(heapResult > heapWorst){
                    heapWorst = heapResult;
                }
            }

            System.out.println(n + ", "
                + String.format("%.1f", (double) selectionCount/trials) + ", "
                + selectionBest + ", "
                + selectionWorst + ", "
                + selectionTime/trials/1000000.0 + ", "
                + String.format("%.1f", (double) heapCount/trials) + ", "
                + heapBest + ", "
                + heapWorst + ", "
                + heapTime/trials/1000000.0);
        }
    }
}

