package assign10;

import static org.junit.Assert.assertEquals;

import java.util.Comparator;

import org.junit.jupiter.api.Test;

public class BinaryMaxHeapTest {

	@Test
	public void testHeapCreation() {
		BinaryMaxHeap<Integer> heap = new BinaryMaxHeap<>();
		assertEquals(0, heap.size());
	}

	@Test
	public void testHeapComparatorCreation() {
		Comparator<Integer> intComparator = (obj1, obj2) -> Integer.compare(obj1, obj2);
		BinaryMaxHeap<Integer> heap = new BinaryMaxHeap<>(intComparator);
		assertEquals(0, heap.size());
	}

}
