package edu.cnm.deepdive;

import java.util.Arrays;
import java.util.HashSet;
import java.util.random.RandomGenerator;
import java.util.stream.IntStream;

public class Main {

  static void main() {
    int[] deck = IntStream.rangeClosed(1,52).toArray();
    Shuffler shuffler = new Shuffler(RandomGenerator.getDefault());
    shuffler.shuffle(deck);
    System.out.println(Arrays.toString(deck));
  }

}
