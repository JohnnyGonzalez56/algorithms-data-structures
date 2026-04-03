package com.johngonzalez.algorithms.datastructures.heap;

import static org.junit.Assert.assertEquals;

import java.util.ArrayList;
import java.util.Arrays;

import org.junit.Before;
import org.junit.Test;

public class MaxHeapHeapifyTest {
	private MaxHeap<Integer> heap;
	private int capacity = 4;

	@Before
	public void setUp() {
		heap = new MaxHeap<>(capacity);
	}

	@Test(expected = IndexOutOfBoundsException.class)
	public void heapify_sizeGreaterThanCapacity_throwsIndexOutOfBoundsException() {
		ArrayList<Integer> largeList = new ArrayList<>();

		for (int i = 0; i < capacity; i++) {
			largeList.add(i);
		}
		largeList.add(0);
		heap.heapify(largeList);
	}

	@Test(expected = NullPointerException.class)
	public void heapify_withNullValue_throwsNullPointerException() {
		ArrayList<Integer> list = new ArrayList<>();

		for (int i = 0; i < capacity - 1; i++) {
			list.add(i);
		}
		list.add(null);
		heap.heapify(list);
	}

	@Test
	public void heapify_unOrderedList_correctRoot() {
		ArrayList<Integer> list = new ArrayList<>();
		for (int i = 1; i <= capacity; i++) {
			list.add(i);
		}
		heap.heapify(list);
		assertEquals(list.getLast(), heap.peek());
	}

	@Test
	public void heapify_unOrderedList_correctOrder() {
		ArrayList<Integer> unorderedList = new ArrayList<>(Arrays.asList(1, 5, 3, 6, 4, 2));
		ArrayList<Integer> expectedList = new ArrayList<>(Arrays.asList(6, 5, 3, 1, 4, 2));

		MaxHeap<Integer> maxHeap = new MaxHeap<>(unorderedList.size());
		maxHeap.heapify(unorderedList);
		assertEquals(maxHeap.getHeapList(), expectedList);
	}

	@Test
	public void heapifiesOrderedList() {
		ArrayList<Integer> list = new ArrayList<>(Arrays.asList(10, 3, 4, 1, 2, 1, 2));
		ArrayList<Integer> expectedList = new ArrayList<>(Arrays.asList(10, 3, 4, 1, 2, 1, 2));

		MaxHeap<Integer> maxHeap = new MaxHeap<>(list.size());
		maxHeap.heapify(list);
		assertEquals(maxHeap.getHeapList(), expectedList);
	}

}
