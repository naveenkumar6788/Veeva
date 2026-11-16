// Q10. Priority Queue - Process Tasks - Moderate
//
// Problem:
// Each task has an id and priority. Process tasks by highest priority first;
// for equal priority, process the smaller task id first.
// Use a PriorityQueue with a Comparator. Print task ids in processing order.
//
// Input: N followed by id and priority pairs
// Expected Output: Task ids in processing order
//
// Test Cases:
// Input:
// 4
// 10 2
// 5 3
// 8 3
// 2 1
// Output: 5 8 10 2
//
// Input:
// 3
// 9 1
// 3 1
// 7 2
// Output: 7 3 9

import java.util.*;

public class Q10_PriorityQueueTasks {
    static class Task {
        int id;
        int priority;

        Task(int id, int priority) {
            this.id = id;
            this.priority = priority;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        PriorityQueue<Task> pq = new PriorityQueue<>((a, b) -> {
            int cmp = Integer.compare(b.priority, a.priority);
            if (cmp != 0) {
                return cmp;
            }
            return Integer.compare(a.id, b.id);
        });

        for (int i = 0; i < n; i++) {
            int id = sc.nextInt();
            int priority = sc.nextInt();
            pq.offer(new Task(id, priority));
        }

        StringBuilder sb = new StringBuilder();
        while (!pq.isEmpty()) {
            if (sb.length() > 0) {
                sb.append(" ");
            }
            sb.append(pq.poll().id);
        }
        System.out.println(sb.toString());
    }
}

