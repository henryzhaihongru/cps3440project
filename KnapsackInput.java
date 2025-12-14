package cps3440;

import java.util.ArrayList;
import java.util.List;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

public class KnapsackInput {

    static class Item {
        int value, weight;
        Item(int value, int weight) {
            this.value = value;
            this.weight = weight;
        }
    }

    // 原贪心算法：按价值
    public static int greedyByValue(List<Item> items, int capacity) {
        Collections.sort(items, (a, b) -> b.value - a.value);
        int total = 0;
        int remaining = capacity;
        for (Item item : items) {
            if (item.weight <= remaining) {
                total += item.value;
                remaining -= item.weight;
            }
        }
        return total;
    }

    // 改进贪心算法：按性价比
    public static int greedyByRatio(List<Item> items, int capacity) {
        Collections.sort(items, (a, b) -> Double.compare((double)b.value/b.weight, (double)a.value/a.weight));
        int total = 0;
        int remaining = capacity;
        for (Item item : items) {
            if (item.weight <= remaining) {
                total += item.value;
                remaining -= item.weight;
            }
        }
        return total;
    }

    // 动态规划求最优解
    public static int dpKnapsack(List<Item> items, int capacity) {
        int n = items.size();
        int[][] dp = new int[n+1][capacity+1];
        for (int i = 1; i <= n; i++) {
            int w = items.get(i-1).weight;
            int v = items.get(i-1).value;
            for (int c = 0; c <= capacity; c++) {
                if (w <= c) dp[i][c] = Math.max(dp[i-1][c], dp[i-1][c-w] + v);
                else dp[i][c] = dp[i-1][c];
            }
        }
        return dp[n][capacity];
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of items: ");
        int n = sc.nextInt();

        List<Item> items = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            System.out.print("Enter value of item " + (i+1) + ": ");
            int value = sc.nextInt();
            System.out.print("Enter weight of item " + (i+1) + ": ");
            int weight = sc.nextInt();
            items.add(new Item(value, weight));
        }

        System.out.print("Enter knapsack capacity: ");
        int capacity = sc.nextInt();

        // 原贪心
        long start = System.nanoTime();
        int greedyValue = greedyByValue(new ArrayList<>(items), capacity);
        long end = System.nanoTime();
        System.out.println("\nGreedy by Value Result = " + greedyValue);
        System.out.println("Runtime (ns) = " + (end - start));

        // 改进贪心
        start = System.nanoTime();
        int greedyRatio = greedyByRatio(new ArrayList<>(items), capacity);
        end = System.nanoTime();
        System.out.println("\nImproved Greedy Result = " + greedyRatio);
        System.out.println("Runtime (ns) = " + (end - start));

        // 动态规划最优解
        start = System.nanoTime();
        int dpValue = dpKnapsack(items, capacity);
        end = System.nanoTime();
        System.out.println("\nDP Optimal Result = " + dpValue);
        System.out.println("Runtime (ns) = " + (end - start));

        sc.close();
    }
}

