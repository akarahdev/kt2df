package kotlin.ranges

class IntRange(val from: Int, val to: Int) {
    companion object {
        val EMPTY: IntRange = IntRange(1, 0)
    }
    operator fun iterator(): IntIterator {
        return IntRangeIterator(from, to)
    }

    private class IntRangeIterator(var idx: Int, val to: Int) : IntIterator {
        override fun hasNext(): Boolean {
            return idx <= to;
        }

        override fun next(): Int {
            return idx++
        }
    }
}