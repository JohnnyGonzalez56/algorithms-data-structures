package com.johngonzalez.algorithms.datastructures.heap;

import static org.junit.Assert.assertEquals;

import java.util.NoSuchElementException;

import org.junit.Before;
import org.junit.Test;

public class MinHeapPeekTest {
	private MinHeap<Double> heap;

	@Before
	public void setUp() {
		heap = new MinHeap<>(10);
	}

	@Test(expected = NoSuchElementException.class)
	public void peek_onEmptyHeap_throwsNoSuchElementException() {
		heap.peek();
	}

	@Test
	public void peek_onValidHeap_peeksExpectedValue() {
		Double expectedPeek = -200.0;

		heap.insert(-15.0);
		heap.insert(100.0);
		heap.insert(expectedPeek);

		assertEquals(expectedPeek, heap.peek());
	}
}
