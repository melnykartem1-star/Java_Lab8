void main() {
    int[] array = generateArray(1_000_000, 0, 100);
    ForkJoinPool pool = ForkJoinPool.commonPool();
    SumTask mainTask = new SumTask(array, 0, array.length);
    long totalSum = pool.invoke(mainTask);
    System.out.println("Total sum: " + totalSum);
}

public int[] generateArray(int arraySize, int lowerBound, int higherBound){
    Random random = new Random();
    return IntStream.generate(() -> random.nextInt(lowerBound, higherBound + 1))
            .limit(arraySize)
            .toArray();
}