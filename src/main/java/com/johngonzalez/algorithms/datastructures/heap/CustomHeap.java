package com.johngonzalez.algorithms.datastructures.heap;

import java.util.ArrayList;

public interface CustomHeap<T> {
	void insert(T data);

	T extractRoot();

	T peek();

	boolean isEmpty();

	int size();

	void heapify(ArrayList<T> list);
}
