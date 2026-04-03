package com.johngonzalez.algorithms.datastructures.heap;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;

import java.util.ArrayList;

import org.junit.Before;
import org.junit.Test;

public class MaxHeapStressTest {

	private MaxHeap<Integer> heap = new MaxHeap<>(6);

	@Before
	public void setUp() {
		heap.insert(10);
		heap.insert(20);
		heap.insert(30);
		heap.insert(40);
		heap.insert(50);
		heap.insert(60);
	}

	@Test
	public void extractRoot_afterAscendingInserts_returnsValuesInDescendingOrder() {

		// testing swaps and root bubbling
		assertEquals(60, (int) heap.extractRoot());
		assertEquals(50, (int) heap.extractRoot());
		assertEquals(40, (int) heap.extractRoot());
		assertEquals(30, (int) heap.extractRoot());
		assertEquals(20, (int) heap.extractRoot());
		assertEquals(10, (int) heap.extractRoot());
	}

	@Test
	public void getHeapList_doesNotChangeHeap_alwaysReturnsHeapList() {
		// This test is to make sure the heap list stays immutable
		ArrayList<Integer> list = heap.getHeapList();

		list.clear();

		assertEquals(0, list.size());

		assertNotEquals(0, heap.getHeapList().size());
		assertNotEquals(list, heap.getHeapList());
	}

}