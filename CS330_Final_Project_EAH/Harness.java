import java.lang.management.ManagementFactory;
import java.lang.management.ThreadMXBean;
public class Harness{
    public static void main(String[] args){
        ThreadMXBean bean = ManagementFactory.getThreadMXBean();
        int[] sizes = {25, 100, 500, 1000, 5000, 10000};
        int trials = 10;

        // Results saved for each size, then printed as two tables at the end
        double[] selectionMean = new double[sizes.length];
        long[] selectionBestAll = new long[sizes.length];
        long[] selectionWorstAll = new long[sizes.length];
        double[] selectionMs = new double[sizes.length];
        double[] heapMean = new double[sizes.length];
        long[] heapBestAll = new long[sizes.length];
        long[] heapWorstAll = new long[sizes.length];
        double[] heapMs = new double[sizes.length];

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

            selectionMean[i] = (double) selectionCount/trials;
            selectionBestAll[i] = selectionBest;
            selectionWorstAll[i] = selectionWorst;
            selectionMs[i] = selectionTime/trials/1000000.0;
            heapMean[i] = (double) heapCount/trials;
            heapBestAll[i] = heapBest;
            heapWorstAll[i] = heapWorst;
            heapMs[i] = heapTime/trials/1000000.0;
        }

        printTable("Selection Sort", sizes, selectionMean, selectionBestAll, selectionWorstAll, selectionMs);
        System.out.println();
        printTable("Heap Sort", sizes, heapMean, heapBestAll, heapWorstAll, heapMs);
    }

    public static void printTable(String name, int[] sizes, double[] mean, long[] best, long[] worst, double[] ms){
        System.out.println(name);
        System.out.printf("%8s %14s %14s %14s %10s%n", "n", "Mean", "Best", "Worst", "CPU ms");
        System.out.printf("%8s %14s %14s %14s %10s%n", "--------", "--------------", "--------------", "--------------", "----------");
        for(int i=0; i<=sizes.length-1; i++){
            System.out.printf("%,8d %,14.1f %,14d %,14d %10.4f%n", sizes[i], mean[i], best[i], worst[i], ms[i]);
        }
    }
}

