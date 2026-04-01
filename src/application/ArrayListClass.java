package application;

import java.util.Arrays;
import java.util.NoSuchElementException;
import java.util.Objects;

public class ArrayListClass<E> {

	private int size = 0; // size of the arraylist
	private static final int DEFAULT_CAPACITY = 10; // default capacity for the array list if no capacity have been
													// entered
	private static final Object[] empty_element = {}; // empty array
	private static final Object[] Def_element = {};
	Object[] elements;

	// constructer to construct an empty list with the default capacity
	public ArrayListClass() {
		elements = Def_element;
	}

	// constructor to initiallize an empty list with an entered capacity
	public ArrayListClass(int initialCap) {
		if (initialCap > 0) { // check of the capacity enetered is greater than 0
			this.elements = new Object[initialCap]; // it will initialize new object using the capacity
		} else if (initialCap == 0) { // else if the capacity entered is 0 (no capacity enetered)
			this.elements = empty_element; // it will initialize an empty array
		} else {
			// else if the capacity is less than 0 (the capacity is in the minus) throw an
			// illegal argument exception
			throw new IllegalArgumentException("Illegal Capacity: " + initialCap);
		}
	}

	// method to return the arraylist size
	public int size() {
		return size;
	}


	// method to check of the arrayList is empty
	public boolean isEmpty() {
		return size == 0;
	}

	// method to check if the arraylist contain a specific element
	public boolean Contain(Object o) {
		return indexOf(o) >= 0;
	}

	// returns the index of an element in the list
	public int indexOf(Object o) {
		return indexOfRange(0, 0, size);
	}

	// returns an array containing all the arraylist elements
	public Object[] toArray() {
		return Arrays.copyOf(elements, size);
	}

	public int indexOfRange(Object o, int start, int end) {
		Object[] res = elements;
		if (o == null) { // Returns the index of the first occurrence of the specified element in this
							// list
			for (int i = start; i < end; i++) {
				if (res[i] == null) {
					return i;
				}
			}
		} else { // returns the lowest index
			for (int i = start; i < end; i++) {
				if (o.equals(res[i])) {
					return i;
				}
			}
		}
		return -1; // or -1 if this list does not contain the element.
	}

	// method to trim the capacity of the arraylist according to the list current
	// size
	public void trimSize() {
		if (size < elements.length) {
			if (size == 0) {
				elements = empty_element;
			} else {
				Arrays.copyOf(elements, size);
			}
		}
	}

	// returns the element at a specific index
	public E get(int index) {
		if (index >= size || index < 0) {
			throw new IndexOutOfBoundsException("Index: " + index + ", Size " + index);
		}
		return (E) elements[index];
	}

	// method to get the first element in the list
	public E getFirst() {
		if (size == 0) {   //check the array size 
			throw new NoSuchElementException();
		} else { //else return the index 0
			return (E) elements[0];
		}
	}

	//method to get the last element in the array
	public E getLast() {
		int lastelement = size-1;
		if (lastelement < 0) {   //check the last element index 
			throw new NoSuchElementException();
		} else {     //else return the last index element
			return (E) elements[lastelement];
		}
	}
	
	//method to replace the elemenet at a specific location in the arraylist with the specified element
	public E set(int index , E element) {
		Objects.checkIndex(index, size);   //check the index of the elemenet to be replaced 
		E oldEl = (E) elements[index];   // oldEl to store the element at a specific location
		elements[index] = element;   //store the new element at this index
		return oldEl;
	}
	
	 /**
     * This helper method split out from add(E) to keep method
     * bytecode size under 35 (the -XX:MaxInlineSize default value),
     * which helps when add(E) is called in a C1-compiled loop.
     */
    private void add(E e, Object[] elementData, int s) {
        if (s == elementData.length)
           // elementData = ensureCapacity(s);
        elementData[s] = e;
        size = s + 1;
    }
	
	public boolean add(E e) {
		add(size,e);
		return true;
	}
	
	public void add(int index, E element) {
		if (index > size || index < 0) {
			throw new IndexOutOfBoundsException("Index: " + index + ", Size " + index);
		}
		for (int i = size - 1; i >= index; i--) {
			elements[i + 1] = elements[i];
		}
		elements[index] = element;
		size++;
	}

	public E remove(int index) {
		if (index >= size || index < 0) {
			throw new IndexOutOfBoundsException("Index: " + index + ", Size " + index);
		}
		Object item = elements[index];
		for (int i = index; i < size - 1; i++) {
			elements[i] = elements[i + 1];
		}
		size--;
		return (E) item;
	}

	private void ensureCapacity() {
		if (size > elements.length && (elements != Def_element && size <= DEFAULT_CAPACITY)) {
			int newSize = elements.length * 2;
			elements = Arrays.copyOf(elements, newSize);
		}
	}

}
