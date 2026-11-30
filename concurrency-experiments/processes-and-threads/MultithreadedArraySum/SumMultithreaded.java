package MultithreadedArraySum;

import java.util.List;
import java.util.concurrent.Callable;

public class SumMultithreaded implements Callable<Long>
{

    List<Integer> arr;
    Integer start, end;

    public SumMultithreaded(List<Integer> arr, Integer start, Integer end) {
        this.arr = arr;
        this.start = start;
        this.end = end;
    }

    @Override
    public Long call() throws Exception {

        Long sum = 0L;
        for (int i = start; i < end; i++) {
            sum += arr.get(i);
        }
        return sum;
    }

}
