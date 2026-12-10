package oy.interact.tira.student;

import java.util.Comparator;


public class Algorithms {

   private Algorithms() {
      // nada
   }

   ///////////////////////////////////////////
   // HELPER SWAP method to help swap elements in an generic array
   ///////////////////////////////////////////
   public static <T> void swap(T[] array, int first, int second) {

      T temp = array[first];
      array[first] = array[second];
      array[second] = temp;
   }

   ///////////////////////////////////////////
   // Insertion Sort for the whole array
   ///////////////////////////////////////////

   public static <T extends Comparable<T>> void insertionSort(T[] array) {

      insertionSort(array, 0, array.length);
   }

   ///////////////////////////////////////////
   // Insertion Sort for a slice of the array
   ///////////////////////////////////////////

   public static <T extends Comparable<T>> void insertionSort(T[] array, int fromIndex, int toIndex) {

      // check that indexes are in bounds and valid
      if (fromIndex < 0 || toIndex > array.length || fromIndex >= toIndex) {
         throw new IllegalArgumentException("Invalid index range");
      }

      for (int i = fromIndex + 1; i < toIndex; i++) {
         T key = array[i];
         int j = i - 1;

         // Move elements that are greater than key, to one position ahead
         // of their current position

         while (j >= fromIndex && array[j].compareTo(key) > 0) {
            array[j + 1] = array[j];
            j--;
         }
         array[j + 1] = key;
      }
   }

   //////////////////////////////////////////////////////////
   // Insertion Sort for the whole array using a Comparator
   //////////////////////////////////////////////////////////

   public static <T> void insertionSort(T[] array, Comparator<T> comparator) {
      // Calling insertionSort method below
      insertionSort(array, 0, array.length, comparator);
   }

   ////////////////////////////////////////////////////////////
   // Insertion Sort for slice of the array using a Comparator
   ////////////////////////////////////////////////////////////

   public static <T> void insertionSort(T[] array, int fromIndex, int toIndex, Comparator<T> comparator) {

      // check that indexes are in bounds and valid
      if (fromIndex < 0 || toIndex > array.length || fromIndex >= toIndex) {
         throw new IllegalArgumentException("Invalid index range");
      }

      for (int i = fromIndex + 1; i < toIndex; i++) {
         T key = array[i];
         int j = i - 1;

         // Move elements that are greater than key, to one position ahead
         // of their current position

         while (j >= fromIndex && comparator.compare(array[j], key) > 0) {
            array[j + 1] = array[j];
            j--;
         }
         array[j + 1] = key;
      }
   }

   ///////////////////////////////////////////
   // Reversing an array
   ///////////////////////////////////////////

   public static <T> void reverse(T[] array) {

      reverse(array, 0, array.length);
   }

   ///////////////////////////////////////////
   // Reversing a slice of an array
   ///////////////////////////////////////////

   public static <T> void reverse(T[] array, int fromIndex, int toIndex) {

      // check that indexes are in bounds and valid
      if (fromIndex < 0 || toIndex > array.length || fromIndex >= toIndex) {
         throw new IllegalArgumentException("Invalid index range");
      }

      int left = fromIndex;
      int right = toIndex - 1;

      while (left < right) {
         // Use self created swap -method to swap elements
         swap(array, left, right);

         left++;
         right--;
      }
   }

   ///////////////////////////////////////////
   // Recursive binary search bw indices
   ///////////////////////////////////////////

   public enum BSearchImplementation {
      RECURSIVE,
      ITERATIVE
   }

   public static <T extends Comparable<T>> int binarySearch(T aValue, T[] fromArray, int fromIndex, int toIndex) {
      return binarySearchRecursive(aValue, fromArray, fromIndex, toIndex - 1);
   }

   public static <T extends Comparable<T>> int binarySearch(T aValue, T[] fromArray, int fromIndex, int toIndex,
         BSearchImplementation impl) {
      if (impl == BSearchImplementation.RECURSIVE) {
         return binarySearchRecursive(aValue, fromArray, fromIndex, toIndex - 1);
      }
      if (impl == BSearchImplementation.ITERATIVE) {
         Comparator<T> comparator = Comparator.naturalOrder();
         return binarySearchIterative(aValue, fromArray, fromIndex, toIndex - 1, comparator);
      }

      return -1;
   }

   public static <T extends Comparable<T>> int binarySearchRecursive(T aValue, T[] fromArray, int fromIndex,
         int toIndex) {

      if (aValue == null || fromArray == null || fromIndex > toIndex) {
         return -1;
      }

      int mid = fromIndex + (toIndex - fromIndex) / 2;

      if (fromArray[mid].compareTo(aValue) > 0) {
         return binarySearchRecursive(aValue, fromArray, fromIndex, mid - 1);
      } else if (fromArray[mid].compareTo(aValue) < 0) {
         return binarySearchRecursive(aValue, fromArray, mid + 1, toIndex);
      } else {
         return mid;
      }

   }

   ///////////////////////////////////////////
   // Binary search using a Comparator
   ///////////////////////////////////////////

   public static <T> int binarySearch(T aValue, T[] fromArray, int fromIndex, int toIndex, Comparator<T> comparator) {
      return binarySearchRecursive(aValue, fromArray, fromIndex, toIndex - 1, comparator);
   }

   public static <T> int binarySearch(T aValue, T[] fromArray, int fromIndex, int toIndex, Comparator<T> comparator,
         BSearchImplementation impl) {
      if (impl == BSearchImplementation.RECURSIVE) {
         return binarySearchRecursive(aValue, fromArray, fromIndex, toIndex - 1, comparator);
      }
      if (impl == BSearchImplementation.ITERATIVE) {
         return binarySearchIterative(aValue, fromArray, fromIndex, toIndex - 1, comparator);
      }
      return -1;
   }

   public static <T> int binarySearchRecursive(T aValue, T[] fromArray, int fromIndex,
         int toIndex, Comparator<T> comparator) {
      if (aValue == null || fromArray == null || fromIndex > toIndex) {
         return -1;
      }

      int mid = fromIndex + (toIndex - fromIndex) / 2;

      if (comparator.compare(fromArray[mid], aValue) > 0) {
         return binarySearchRecursive(aValue, fromArray, fromIndex, mid - 1, comparator);
      } else if (comparator.compare(fromArray[mid], aValue) < 0) {
         return binarySearchRecursive(aValue, fromArray, mid + 1, toIndex, comparator);
      } else {
         return mid;
      }

   }

   public static <T> int binarySearchIterative(T aValue, T[] fromArray, int fromIndex, int toIndex,
         Comparator<T> comparator) {

      if (aValue == null || fromArray == null || fromIndex > toIndex) {
         return -1;
      }

      while (fromIndex <= toIndex) {
         int mid = fromIndex + (toIndex - fromIndex) / 2;

         if (comparator.compare(fromArray[mid], aValue) == 0) {
            return mid;
         }
         // If aValue greater, ignore left half
         if (comparator.compare(fromArray[mid], aValue) < 0) {
            fromIndex = mid + 1;
         }
         // If aValue is smaller, ignore right half
         else {
            toIndex = mid - 1;
         }
      }
      return -1;
   }

   public enum FastSortAlgorithm {
      QUICKSORT,
      HEAPSORT,
      MERGESORT
   }

   private static <E> int partition(E[] array, int fromIndex, int toIndex, Comparator<E> comparator) {
      // Hoare's partition method (fastest) FOR quickSort algorithm

      E pivot = array[fromIndex];
      int i = fromIndex - 1;
      int j = toIndex + 1;

      while (true) {
         // Find leftmost element greater
         // than or equal to pivot
         do {
            i++;
         } while (comparator.compare(array[i], pivot) < 0);

         // Find rightmost element smaller
         // than or equal to pivot
         do {
            j--;
         } while (comparator.compare(array[j], pivot) > 0);

         // If two pointers met.
         if (i >= j) {
            return j;
         }

         swap(array, i, j);
      }
   }

   public static <E> void quickSort(E[] array, int fromIndex, int toIndex, Comparator<E> comparator) {

      if (fromIndex < toIndex) {
         int pi = partition(array, fromIndex, toIndex, comparator); // pi is partitioningIndex

         quickSort(array, fromIndex, pi, comparator); // Separately sort elements before partition
         quickSort(array, pi + 1, toIndex, comparator); // and after partition
      }

   }

   private static <E> void merge(E[] array, int fromIndex, int m, int toIndex, Comparator<E> comparator) {
      // HELPER method for MegerSort algorithm
      // Find sizes of two subarrays to be merged
      int n1 = m - fromIndex + 1;
      int n2 = toIndex - m;

      // Create temp arrays
      @SuppressWarnings("unchecked")
      E[] L = (E[]) new Object[n1];
      @SuppressWarnings("unchecked")
      E[] R = (E[]) new Object[n2];

      // Copy data to temp arrays
      for (int i = 0; i < n1; ++i)
         L[i] = array[fromIndex + i];
      for (int j = 0; j < n2; ++j)
         R[j] = array[m + 1 + j];

      // Merge the temp arrays

      // Initial indices of first and second subarrays
      int i = 0, j = 0;

      // Initial index of merged subarray array
      int k = fromIndex;
      while (i < n1 && j < n2) {
         if (comparator.compare(L[i], R[j]) <= 0) {
            array[k] = L[i];
            i++;
         } else {
            array[k] = R[j];
            j++;
         }
         k++;
      }

      // Copy remaining elements of L[] if any
      while (i < n1) {
         array[k] = L[i];
         i++;
         k++;
      }

      // Copy remaining elements of R[] if any
      while (j < n2) {
         array[k] = R[j];
         j++;
         k++;
      }
   }

   public static <E> void mergeSort(E[] array, int fromIndex, int toIndex, Comparator<E> comparator) {
      if (fromIndex < toIndex) {

         // Find the middle point
         int m = fromIndex + (toIndex - fromIndex) / 2;

         // Sort first and second halves
         mergeSort(array, fromIndex, m, comparator);
         mergeSort(array, m + 1, toIndex, comparator);

         // Merge the sorted halves
         merge(array, fromIndex, m, toIndex, comparator);
      }
   }

   private static <E> void heapify(E[] array, int size, int root, int fromIndex, Comparator<E> comparator) {
      //HELPER method for heapSort
      int largest = root; // Initialize largest as root
      int left = 2 * (root - fromIndex) + 1 + fromIndex; // Left child index
      int right = 2 * (root - fromIndex) + 2 + fromIndex; // Right child index

      // If left child is larger than root
      if (left < fromIndex + size && comparator.compare(array[left], array[largest]) > 0) {
         largest = left;
      }

      // If right child is larger than the largest so far
      if (right < fromIndex + size && comparator.compare(array[right], array[largest]) > 0) {
         largest = right;
      }

      // If largest is not root
      if (largest != root) {
         swap(array, root, largest);
         // Recursively heapify the affected subtree
         heapify(array, size, largest, fromIndex, comparator);
      }
   }

   public static <E> void heapSort(E[] array, int fromIndex, int toIndex, Comparator<E> comparator) {
      if (fromIndex < 0 || toIndex >= array.length || fromIndex > toIndex) {
         throw new IllegalArgumentException("Invalid range for heapSort");
      }

      // Build heap within the specified range
      int rangeSize = toIndex - fromIndex + 1;
      for (int i = fromIndex + (rangeSize / 2 - 1); i >= fromIndex; i--) {
         heapify(array, rangeSize, i, fromIndex, comparator);
      }

      // Extract elements one by one from heap
      for (int i = toIndex; i > fromIndex; i--) {
         // Swap the root (maximum) with the last element in the range
         swap(array, fromIndex, i);
         // Re-heapify the reduced heap
         heapify(array, i - fromIndex, fromIndex, fromIndex, comparator);
      }
   }


   public static <E> void fastSort(E[] array, Comparator<E> comparator) {
      fastSort(array, 0, array.length, comparator, FastSortAlgorithm.QUICKSORT);
   }

   public static <E extends Comparable<E>> void fastSort(E[] array) {
      fastSort(array, 0, array.length, Comparator.naturalOrder(), FastSortAlgorithm.QUICKSORT);
   }

   public static <E> void fastSort(E[] array, int fromIndex, int toIndex, Comparator<E> comparator) {
      fastSort(array, fromIndex, toIndex, comparator, FastSortAlgorithm.QUICKSORT);
   }

   public static <E> void fastSort(E[] array, int fromIndex, int toIndex, Comparator<E> comparator,
         FastSortAlgorithm algorithm) {
      switch (algorithm) {
         case QUICKSORT:
            quickSort(array, fromIndex, toIndex - 1, comparator);
            break;
         case HEAPSORT:
            heapSort(array, fromIndex, toIndex - 1, comparator);
            break;
         case MERGESORT:
            mergeSort(array, fromIndex, toIndex - 1, comparator);
            break;
         default:
            break;
      }
   }

} // End of class Algorithms
