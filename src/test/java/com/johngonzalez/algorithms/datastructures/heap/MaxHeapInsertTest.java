package com.johngonzalez.algorithms.datastructures.heap;

import static org.junit.Assert.assertEquals;

import org.junit.Before;
import org.junit.Test;

public class MaxHeapInsertTest {
	private MaxHeap<Integer> heap;
	private int capacity = 4;

	@Before
	public void setUp() {
		heap = new MaxHeap<>(capacity);
	}

	@Test
	public void insert_onToHeap_insertsCorrectValues() {
		for (int i = 1; i <= capacity; i++) {
			heap.insert(i);
		}

		int peek = heap.peek();

		assertEquals(peek, capacity);
		assertEquals(heap.size(), capacity);
	}

	@Test(expected = IndexOutOfBoundsException.class)
	public void insert_onFullHeap_throwsIndexOutOfBoundsException() {

		for (int i = 0; i < capacity; i++) {
			heap.insert(i);
		}

		heap.insert(0);
	}

	@Test(expected = NullPointerException.class)
	public void insert_nullValueOnFullHeap_throwsNullPointerException() {
		for (int i = 0; i < capacity; i++) {
			heap.insert(i);
		}

		heap.insert(null);
	}

	@Test(expected = NullPointerException.class)
	public void insert_nullValueOnHeap_throwsNullPointerException() {
		heap.insert(null);
	}
}
