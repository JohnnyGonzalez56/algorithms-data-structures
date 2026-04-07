package com.johngonzalez.algorithms.datastructures.heap;

public class MinHeap<T extends Comparable<T>> extends AbstractHeap<T> {

	public MinHeap(int capacity) {
		super(capacity);
	}

	@Override
	protected boolean hasHigherPriority(T a, T b) {
		return a.compareTo(b) < 0;
	}
}
