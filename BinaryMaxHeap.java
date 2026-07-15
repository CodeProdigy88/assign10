package assign10;

import java.util.Comparator;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * Makes a BinaryMaxHeap Data Structure, where the highest item is at the front
 * of the heap.
 * 
 * @author Daler Turyssov and Cameron McKay
 * @version July 13, 2026
 *
 * @param <E>
 */
public class BinaryMaxHeap<E> implements PriorityQueue<E> {
	E[] heapArray;
	int size;
	Comparator<? super E> cmp;

	/**
	 * Constructor for empty BMH assuming natural ordering (implements comparable)
	 */
	@SuppressWarnings("unchecked")
	public BinaryMaxHeap() {
		heapArray = (E[]) new Object[10];
		size = 0;
		cmp = null;
	}

	/**
	 * Constructor for empty BHM that uses parameter as comparator
	 * 
	 * @param cmp - The comparable used for comparing data
	 */
	@SuppressWarnings("unchecked")
	public BinaryMaxHeap(Comparator<? super E> cmp) {
		heapArray = (E[]) new Object[10];
		size = 0;
		this.cmp = cmp;
	}

	/**
	 * Makes a BHM using natural ordering from list in O(N) time
	 * 
	 * @param list - A list of all data input
	 */
	@SuppressWarnings("unchecked")
	public BinaryMaxHeap(List<? extends E> list) {
		size = list.size();
		heapArray = (E[]) list.toArray();
		cmp = null;

		buildHeap();
	}

	/**
	 * Constructor for BHM that uses parameter as comparator and a list input
	 * 
	 * @param list - A list of all data input
	 * @param cmp  - The comparable used for comparing data
	 */
	@SuppressWarnings("unchecked")
	public BinaryMaxHeap(List<? extends E> list, Comparator<? super E> cmp) {
		size = list.size();
		heapArray = (E[]) list.toArray();
		this.cmp = cmp;

		buildHeap();
	}

	@Override
	public void add(E item) {
		heapArray[size] = item;
		percolateUp(size);
		size++;
	}

	@Override
	public E peek() throws NoSuchElementException {
		if (isEmpty()) {
			throw new NoSuchElementException();
		} else {
			return heapArray[0];
		}
	}

	@Override
	public E extract() throws NoSuchElementException {
		if (isEmpty()) {
			throw new NoSuchElementException();
		}

		return null;
	}

	@Override
	public int size() {
		return size;
	}

	@Override
	public boolean isEmpty() {
		return (size == 0);
	}

	@SuppressWarnings("unchecked")
	@Override
	public void clear() {
		heapArray = (E[]) new Object[10];
		size = 0;
	}

	@Override
	public Object[] toArray() {
		Object[] returnArray = new Object[size];
		for (int i = 0; i < size; i++) {
			returnArray[i] = heapArray[i];
		}
		return returnArray;
	}

	/**
	 * Builds a heap in O(1) time with input list
	 * 
	 * @param list - List of data added to the BMH
	 * @param cmp  - null if no comparator, otherwise the custom comparator
	 */
	private void buildHeap() {
		for (int i = (size / 2) - 1; i >= 0; i--) {
			percolateDown(i);
		}
	}

	/**
	 * Compares a node to nodes above it. Swaps with nodes above it it is bigger.
	 * 
	 * @param index - The index of the value to be percolated
	 * @param cmp   - null if no comparator, otherwise the custom comparator
	 */
	private void percolateUp(int index) {
		while (index > 0) {
			int parent = (index - 1) / 2;
			if (innerCompare(heapArray[index], heapArray[parent]) <= 0) {
				break;
			}
			// swaps index with their parent
			E holder = heapArray[parent];
			heapArray[parent] = heapArray[index];
			heapArray[index] = holder;
			index = parent;
		}
	}

	/**
	 * Compares a node to nodes below it. Swaps with nodes below it it is smaller.
	 * 
	 * @param index - The index of the value to be percolated
	 * @param cmp   - null if no comparator, otherwise the custom comparator
	 */
	private void percolateDown(int index) {
		while (true) {
			int leftChild = 2 * index + 1;
			int rightChild = 2 * index + 2;
			int smallest = index;
			int endOfArray = size - 1;
			if (leftChild <= endOfArray && innerCompare(heapArray[leftChild], heapArray[smallest]) >= 0) {
				smallest = leftChild;
			}
			if (rightChild <= endOfArray && innerCompare(heapArray[rightChild], heapArray[smallest]) >= 0) {
				smallest = rightChild;
			}
			if (smallest == index) {
				break;
			}
			// swaps parent with their child
			E holder = heapArray[smallest];
			heapArray[smallest] = heapArray[index];
			heapArray[index] = holder;
			index = smallest;
		}
	}

	/**
	 * If the comparator provided is null uses generic ordering. If the comparator
	 * is not null, uses that for comparisons. Returns a positive value if obj1 is
	 * greater than obj2. Returns a negative value if obj1 is less than obj2. Retuns
	 * 0 if the objects are equal.
	 * 
	 * @param obj1 - First object compared
	 * @param obj2 - Second object compared
	 * @param cmp  - Comparator to compare with
	 * @return positive if obj1 is greater, negative if obj2 is greater, 0 if equal
	 */
	@SuppressWarnings("unchecked")
	private int innerCompare(Object obj1, Object obj2) {
		if (cmp == null) {
			return ((Comparable<Object>) obj1).compareTo(obj2);
		} else {
			return cmp.compare((E) obj1, (E) obj2);
		}

	}

	/**
	 * Copies current values into a larger array
	 */
	private void resize() {
		E[] doubleArray = (E[]) new Object[heapArray.length * 2];
		for (int i = 0; i < size; i++) {
			doubleArray[i] = heapArray[i];
		}
		heapArray = doubleArray;
	}

}
