package com.johngonzalez.algorithms.datastructures.heap;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;

import java.util.ArrayList;

import org.junit.Before;
import org.junit.Test;

public class MinHeapStressTest {
	private MinHeap<Character> heap;

	@Before
	public void setUp() {
		heap = new MinHeap<>(6);
		heap.insert('a');
		heap.insert('b');
		heap.insert('d');
		heap.insert('c');
		heap.insert('e');
		heap.insert('f');
	}

	@Test
	public void extractRoot_afterAscendingInserts_returnsValuesInDescendingOrder() {
		// testing swaps and root bubbling
		assertEquals('a', (char) heap.extractRoot());
		assertEquals('b', (char) heap.extractRoot());
		assertEquals('c', (char) heap.extractRoot());
		assertEquals('d', (char) heap.extractRoot());
		assertEquals('e', (char) heap.extractRoot());
		assertEquals('f', (char) heap.extractRoot());
	}

	@Test
	public void getHeapList_doesNotChangeHeap_alwaysReturnsHeapList() {
		// This test is to make sure the heap list stays immutable
		ArrayList<Character> list = heap.getHeapList();

		list.clear();

		assertEquals(0, list.size());

		assertNotEquals(0, heap.getHeapList().size());
		assertNotEquals(list, heap.getHeapList());
	}

}
