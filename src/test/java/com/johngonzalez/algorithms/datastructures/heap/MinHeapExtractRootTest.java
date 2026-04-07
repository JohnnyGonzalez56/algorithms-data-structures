package com.johngonzalez.algorithms.datastructures.heap;

import static org.junit.Assert.assertEquals;

import java.util.NoSuchElementException;

import org.junit.Before;
import org.junit.Test;

public class MinHeapExtractRootTest {

	private MinHeap<Integer> heap;
	private int capacity = 3;

	@Before
	public void setUp() {
		heap = new MinHeap<>(capacity);
	}

	@Test
	public void extractRoot_correctRoot_smallestValueIsExtracted() {
		for (int i = 1; i <= capacity; i++) {
			heap.insert(i);
		}
		int expectedRoot = 1;
		int peeked = heap.peek();
		int root = heap.extractRoot();

		assertEquals(peeked, root);
		assertEquals(expectedRoot, root);
	}

	@Test
	public void extractRoot_correctTwoRoots_smallestValuesAreExtracted() {
		for (int i = 1; i <= capacity; i++) {
			heap.insert(i);
		}
		int firstExpectedRoot = 1;
		int secondExpectedRoot = 2;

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
