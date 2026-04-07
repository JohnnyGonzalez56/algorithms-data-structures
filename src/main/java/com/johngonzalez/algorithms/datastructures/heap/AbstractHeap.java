package com.johngonzalez.algorithms.datastructures.heap;

import java.util.ArrayList;
import java.util.NoSuchElementException;

public abstract class AbstractHeap<T extends Comparable<T>> implements CustomHeap<T> {
	protected ArrayList<T> heapList;
	protected int capacity;
	protected int heapSize;

	public AbstractHeap(int capacity) {
		this.capacity = capacity;
		heapList = new ArrayList<>(capacity);
		heapSize = 0;
	}

	/**
	 * Determines the priority between two elements. MaxHeap returns true when a >
	 * b. MinHeap returns true when a < b.
	 *
	 * @param a
	 * @param b
	 * @return true if a has higher priority than b
	 */
	protected abstract boolean hasHigherPriority(T a, T b);

	/**
	 * Inserts new value into the heap and restores the heap properly. Heapifies up
	 * the value in and runs O(Log n) complexity.
	 *
	 * Throws NullPointerException if the data inserted is null.
	 * 
	 * Throws IndexOutOfBoundsException if the heap is at capacity.
	 *
	 * @param data
	 */
	@Override
	public void insert(T data) {
		if (data == null)
			throw new NullPointerException("We can not insert a null value");

		if (heapSize >= capacity)
			throw new IndexOutOfBoundsException("Heap is out of capacity, can not insert");

		// Insert new value at the bottom of the list
		heapList.add(heapSize, data);

		heapifyUp(heapSize);
		heapSize++;
	}

	/**
	 * Removes the root element if available. This will take the largest value out
	 * of the heap. Heapifies down and will re-balance the heap and runs O(Log n)
	 * complexity.
	 *
	 * Throws NoSuchElementException if the heap is empty,
	 *
	 * @return T
	 */
	@Override
	public T extractRoot() {
		if (isEmpty())
			throw new NoSuchElementException("The heap is empty! Can not extract.");
		T root = heapList.get(0);

		heapSize--;
		if (heapSize > 0) {
			heapList.set(0, heapList.get(heapSize));
			heapList.set(heapSize, null);
			heapifyDown(0);
		} else {
			heapList.set(0, null);
		}

		return root;
	}

	/**
	 * Checks and returns the root value in the heap. This does not remove the root.
	 * 
	 * Throws NoSuchElementException if the heap is empty.
	 *
	 * @return T
	 */
	@Override
	public T peek() {
		if (isEmpty())
			throw new NoSuchElementException("The heap is empty! Can not peak.");
		return heapList.getFirst();
	}

	/**
	 * Checks if the heap isEmpty
	 * 
	 * @return boolean value on the status of emptiness of the heap
	 */
	@Override
	public boolean isEmpty() {
		return heapSize < 1;
	}

	/**
	 * Returns the size of the heap, the number of elements held in the heap.
	 * 
	 * @returns the number of elements in the heap
	 */
	@Override
	public int size() {
		return heapSize;
	}

	/**
	 * Builds a heap from a unsorted ArrayList of elements. Time complexity of O(n)
	 * 
	 * @param the list to heapify to current heap
	 */
	@Override
	public void heapify(ArrayList<T> list) {
		if (list.size() > capacity)
			throw new IndexOutOfBoundsException("List exceeds heap capacity");

		// This will ensure list parameter is not mutated
		heapList = new ArrayList<T>(list);
		heapSize = list.size();

		// Start at the last non-leaf and work up to the root
		for (int i = (heapSize / 2) - 1; i >= 0; i--) {
			heapifyDown(i);
		}
	}

	/**
	 * Returns a copy of the Heaps list
	 * 
	 * @return heap's list of elements
	 */
	public ArrayList<T> getHeapList() {
		return new ArrayList<>(heapList);
	}

	/**
	 * Restores the heap property by bubbling the element at the given index upward
	 * until it is in its correct position.
	 *
	 * @param the index of the element to bubble up
	 */
	private void heapifyUp(int index) {
		if (index <= 0)
			return;

		int parentIndex = getParentIndex(index);

		if (parentIndex >= 0 && hasHigherPriority(heapList.get(index), heapList.get(parentIndex))) {
			swap(index, parentIndex);
			heapifyUp(parentIndex);
		}
	}

	/**
	 * Restores the heap property by bubbling the element at the given index
	 * downward until it is in its correct position.
	 *
	 * @param the index of the element to bubble down
	 */
	private void heapifyDown(int index) {
		int currentElmIndex = index;
		int leftChildIndex = getLeftChildIndex(currentElmIndex);
		int rightChildIndex = getRightChildIndex(currentElmIndex);

		if (leftChildIndex < heapSize && hasHigherPriority(heapList.get(leftChildIndex), heapList.get(currentElmIndex)))
			currentElmIndex = leftChildIndex;

		if (rightChildIndex < heapSize
				&& hasHigherPriority(heapList.get(rightChildIndex), heapList.get(currentElmIndex)))
			currentElmIndex = rightChildIndex;

		if (currentElmIndex != index) {
			swap(currentElmIndex, index);
			// will recursively loop through the list until bubbling is complete
			heapifyDown(currentElmIndex);
		}
	}

	/**
	 * Gets the parent index of the passed in parameter.
	 *
	 * @param index
	 * @return index of parent
	 */
	private int getParentIndex(int index) {
		return (index - 1) / 2;
	}

	/**
	 * Gets the left child index of the passed in parameter.
	 * 
	 * @param index
	 * @return index of left child
	 */
	private int getLeftChildIndex(int index) {
		return (2 * index) + 1;
	}

	/**
	 * Gets the right child index of the passed in parameter.
	 * 
	 * @param index
	 * @return index of right child
	 */
	private int getRightChildIndex(int index) {
		return (2 * index) + 2;
	}

	/**
	 * Swaps the places of element a and b in the heap.
	 * 
	 * @param a
	 * @param b
	 */
	private void swap(int a, int b) {
		T temp = heapList.get(a);
		heapList.set(a, heapList.get(b));
		heapList.set(b, temp);
	}
}
