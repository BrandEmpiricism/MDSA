package com.apex.dsa.heap;

public class MinHeap {

        int[] heap;
        int size;

        public MinHeap(int capacity) {
            heap = new int[capacity];
            size = 0;
        }

        public void insert(int value) {
            if (size == heap.length) {
                System.out.println("Heap is full");
                return;
            }
            heap[size] = value;
            int current = size;
            size++;

            // Bubble up
            while (current > 0 && heap[current] < heap[(current - 1) / 2]) {
                int temp = heap[current];
                heap[current] = heap[(current - 1) / 2];
                heap[(current - 1) / 2] = temp;
                current = (current - 1) / 2;
            }
        }

        public int removeMin() {
            if (size == 0) throw new IllegalStateException("Heap is empty");

            int min = heap[0];
            heap[0] = heap[size - 1];
            size--;

            // Bubble down
            int current = 0;
            while (true) {
                int left = 2 * current + 1;
                int right = 2 * current + 2;
                int smallest = current;

                if (left < size && heap[left] < heap[smallest]) smallest = left;
                if (right < size && heap[right] < heap[smallest]) smallest = right;

                if (smallest == current) break;


                // Swap current with smallest child
                int temp = heap[current];
                heap[current] = heap[smallest];
                heap[smallest] = temp;

                current = smallest;

            }

            return min;
        }

        public void displayHeap() {
            for (int i = 0; i < size; i++) {
                System.out.print(heap[i] + " ");
            }
            System.out.println();
        }


}
