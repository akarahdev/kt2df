package kotlin.collections

interface IntIterator {
    operator fun hasNext(): Boolean
    operator fun next(): Int
}