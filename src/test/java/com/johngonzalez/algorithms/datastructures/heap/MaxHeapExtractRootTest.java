package com.johngonzalez.algorithms.datastructures.heap;

import static org.junit.Assert.assertEquals;

import java.util.NoSuchElementException;

import org.junit.Before;
import org.junit.Test;

public class MaxHeapExtractRootTest {

	private MaxHeap<Integer> heap;
	private int capacity = 5;

	@Before
	public void setUp() {
		heap = new MaxHeap<>(capacity);
	}

	@Test
	public void extractRoot_correctRoot_largestValueIsExtracted() {
		for (int i = 1; i <= capacity; i++) {
			heap.insert(i);
		}
		int expectedRoot = capacity;
		int peeked = heap.peek();
		int root = heap.extractRoot();

		assertEquals(peeked, root);
		assertEquals(expectedRoot, root);
	}

	@Test
	public void extractRoot_correctTwoRoots_largestValuesAreExtracted() {
		for (int i = 1; i <= capacity; i++) {
			heap.insert(i);
		}
		int firstExpectedRoot = capacity;
		int secondExpectedRoot = capacity - 1;

		int rootFirst = heap.extractRoot();
		int rootSecond = heap.extractRoot();

		assertEquals(firstExpectedRoot, rootFirst);
		assertEquals(secondExpectedRoot, rootSecond);
	}

	@Test(expected = NoSuchElementException.class)
	public void extractRoot_onEmptyHeap_throwsNoSuchElementException() {
		heap.extractRoot();
	}
}
