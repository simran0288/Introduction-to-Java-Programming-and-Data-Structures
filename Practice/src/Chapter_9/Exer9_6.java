package Chapter_9;

import java.util.Arrays;

public class Exer9_6 {
    public static void main(String[] args) {
        int[] numbers = new int[10000];
        for (int i = 0; i < 10000; i++)
            numbers[i] = (int) (Math.random() * 10000);
        StopWatch object = new StopWatch();
        object.start();
        Arrays.sort(numbers);
        object.stop();
        System.out.println(object.getElapsedTime());
    }
}
class StopWatch {
    private long startTime;

    private long endTime;

    long getStartTime() {
        return startTime;
    }

    StopWatch() {
        startTime = System.currentTimeMillis();
    }

    long getEndTime() {
        return endTime;
    }

    void start() {
        startTime = System.currentTimeMillis();
    }

    void stop() {
        endTime = System.currentTimeMillis();
    }

    long getElapsedTime() {
        return (endTime - startTime);
    }
}

