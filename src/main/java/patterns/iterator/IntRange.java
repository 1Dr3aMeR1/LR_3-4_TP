package patterns.iterator;

public class IntRange {
    private final int start;
    private final int end;

    public IntRange(int start, int end) {
        if (end < start) {
            throw new IllegalArgumentException("Некорректный диапазон");
        }
        this.start = start;
        this.end = end;
    }

    public Iterator<Integer> iterator() {
        return new RangeIterator();
    }

    private class RangeIterator implements Iterator<Integer> {
        private int current = start;

        @Override
        public boolean hasNext() {
            return current < end;
        }

        @Override
        public Integer next() {
            return current++;
        }
    }
}