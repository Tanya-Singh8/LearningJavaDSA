package Sorting.BasicSortingTechnique;

public class SortLexicographicalString {
    public static void main(String[] args) {
        String[] fruits = { "kiwi", "apple", "papaya", "mango" };
        sortFruits(fruits);
        for (String val : fruits) {
            System.out.print(val + " ");
        }
    }

    public static void sortFruits(String[] fruits) {
        for (int i = 0; i < fruits.length - 1; i++) {
            int min_index = i;
            for (int j = i + 1; j < fruits.length; j++) {
                if (fruits[j].compareTo(fruits[min_index]) < 0) {
                    min_index = j;
                }
            }
            String temp = fruits[i]; // Selection sort implementation
            fruits[i] = fruits[min_index];
            fruits[min_index] = temp;

        }
    }
}
