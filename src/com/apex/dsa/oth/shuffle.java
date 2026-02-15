package com.apex.dsa.oth;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class shuffle {

        public static void main(String[] args) {

            List<String> songs = Arrays.asList(
                    "Song A", "Song B", "Song C", "Song D", "Song E"
            );

            // Convert to modifiable list
            List<String> playlist = new ArrayList<>(songs);

            shuffleList(playlist);

            System.out.println("Shuffled playlist:");
            for (String s : playlist) {
                System.out.println(s);
            }
        }

        // Fisher–Yates Shuffle (Unbiased)
        public static <T> void shuffleList(List<T> list) {
            Random random = new Random();

            for (int i = list.size() - 1; i > 0; i--) {
                int j = random.nextInt(i + 1);  // random index from 0 to i
                Collections.swap(list, i, j);
            }
        }

}
