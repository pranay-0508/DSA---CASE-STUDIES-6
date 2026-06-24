import java.util.*;

public class SmartDeliveryRouteOptimizer{

    // ==========================================
    // GRAPH IMPLEMENTATION
    // ==========================================
    static class Edge {
        String destination;
        int distance;

        Edge(String destination, int distance) {
            this.destination = destination;
            this.distance = distance;
        }
    }

    static class Graph {
        Map<String, List<Edge>> network = new HashMap<>();

        public void addLocation(String location) {
            network.putIfAbsent(location, new ArrayList<>());
        }

        public void addRoute(String source,
                             String destination,
                             int distance) {

            network.get(source).add(
                    new Edge(destination, distance));

            network.get(destination).add(
                    new Edge(source, distance));
        }

        public void displayNetwork() {

            System.out.println("\n===== DELIVERY NETWORK =====");

            for (String city : network.keySet()) {

                System.out.print(city + " -> ");

                for (Edge edge : network.get(city)) {
                    System.out.print(
                            edge.destination +
                            "(" + edge.distance + "km) ");
                }

                System.out.println();
            }
        }
    }

    // ==========================================
    // HEAP SORT
    // ==========================================
    public static void heapSort(int[] arr) {

        int n = arr.length;

        for (int i = n / 2 - 1; i >= 0; i--)
            heapify(arr, n, i);

        for (int i = n - 1; i > 0; i--) {

            int temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;

            heapify(arr, i, 0);
        }
    }

    public static void heapify(int[] arr,
                               int n,
                               int i) {

        int largest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;

        if (left < n &&
                arr[left] > arr[largest])
            largest = left;

        if (right < n &&
                arr[right] > arr[largest])
            largest = right;

        if (largest != i) {

            int temp = arr[i];
            arr[i] = arr[largest];
            arr[largest] = temp;

            heapify(arr, n, largest);
        }
    }

    // ==========================================
    // ORDER PRIORITY USING HEAP
    // ==========================================
    static class Order {

        int orderId;
        int priority;

        Order(int orderId,
              int priority) {

            this.orderId = orderId;
            this.priority = priority;
        }
    }

    // ==========================================
    // GREEDY ACTIVITY SELECTION
    // ==========================================
    static class Delivery {

        int start;
        int finish;

        Delivery(int start,
                 int finish) {

            this.start = start;
            this.finish = finish;
        }
    }

    public static void deliveryScheduling(
            Delivery[] deliveries) {

        Arrays.sort(deliveries,
                Comparator.comparingInt(
                        d -> d.finish));

        System.out.println(
                "\n===== DELIVERY SCHEDULE =====");

        int lastFinish =
                deliveries[0].finish;

        System.out.println(
                deliveries[0].start +
                " -> " +
                deliveries[0].finish);

        for (int i = 1;
             i < deliveries.length;
             i++) {

            if (deliveries[i].start
                    >= lastFinish) {

                System.out.println(
                        deliveries[i].start +
                        " -> " +
                        deliveries[i].finish);

                lastFinish =
                        deliveries[i].finish;
            }
        }
    }

    // ==========================================
    // DYNAMIC PROGRAMMING
    // 0/1 KNAPSACK
    // ==========================================
    public static int knapsack(
            int capacity,
            int[] weight,
            int[] profit,
            int n) {

        int[][] dp =
                new int[n + 1][capacity + 1];

        for (int i = 0; i <= n; i++) {

            for (int w = 0;
                 w <= capacity;
                 w++) {

                if (i == 0 || w == 0)
                    dp[i][w] = 0;

                else if
                (weight[i - 1] <= w)

                    dp[i][w] =
                            Math.max(
                                    profit[i - 1]
                                            + dp[i - 1][w
                                            - weight[i - 1]],

                                    dp[i - 1][w]);

                else
                    dp[i][w] =
                            dp[i - 1][w];
            }
        }

        return dp[n][capacity];
    }

    // ==========================================
    // REPORT GENERATION
    // ==========================================
    public static void generateReport() {

        System.out.println(
                "\n===== PERFORMANCE REPORT =====");

        System.out.println(
                "Heap Sort Time Complexity : O(n log n)");

        System.out.println(
                "Heap Operations : O(log n)");

        System.out.println(
                "Graph Traversal : O(V + E)");

        System.out.println(
                "Greedy Scheduling : O(n log n)");

        System.out.println(
                "Dynamic Programming : O(n * W)");
    }

    // ==========================================
    // PRINT ARRAY
    // ==========================================
    public static void printArray(
            int[] arr) {

        for (int x : arr)
            System.out.print(x + " ");

        System.out.println();
    }

    // ==========================================
    // MAIN APPLICATION
    // ==========================================
    public static void main(String[] args) {

        System.out.println(
                "====================================");

        System.out.println(
                " SMART DELIVERY ROUTE OPTIMIZER ");

        System.out.println(
                "====================================");

        // --------------------------------------
        // 1. Graph-Based Route Network
        // --------------------------------------

        Graph graph = new Graph();

        graph.addLocation("Warehouse");
        graph.addLocation("AreaA");
        graph.addLocation("AreaB");
        graph.addLocation("AreaC");
        graph.addLocation("AreaD");

        graph.addRoute(
                "Warehouse",
                "AreaA",
                10);

        graph.addRoute(
                "Warehouse",
                "AreaB",
                15);

        graph.addRoute(
                "AreaA",
                "AreaC",
                12);

        graph.addRoute(
                "AreaB",
                "AreaD",
                20);

        graph.addRoute(
                "AreaC",
                "AreaD",
                8);

        graph.displayNetwork();

        // --------------------------------------
        // 2. Order Priority Management
        // --------------------------------------

        PriorityQueue<Order> pq =
                new PriorityQueue<>(
                        (a, b) ->
                                b.priority -
                                a.priority);

        pq.add(new Order(101, 5));
        pq.add(new Order(102, 2));
        pq.add(new Order(103, 4));
        pq.add(new Order(104, 1));

        System.out.println(
                "\n===== ORDER PRIORITY =====");

        while (!pq.isEmpty()) {

            Order o = pq.poll();

            System.out.println(
                    "Order ID: "
                            + o.orderId
                            + " Priority: "
                            + o.priority);
        }

        // --------------------------------------
        // 3. Heap Sort
        // --------------------------------------

        int[] orderNumbers =
                {45, 12, 78, 34, 90, 23};

        System.out.println(
                "\nBefore Sorting:");

        printArray(orderNumbers);

        heapSort(orderNumbers);

        System.out.println(
                "After Heap Sort:");

        printArray(orderNumbers);

        // --------------------------------------
        // 4. Delivery Scheduling
        // --------------------------------------

        Delivery[] deliveries = {
                new Delivery(1, 2),
                new Delivery(3, 4),
                new Delivery(0, 6),
                new Delivery(5, 7),
                new Delivery(8, 9)
        };

        deliveryScheduling(deliveries);

        // --------------------------------------
        // 5. Vehicle Optimization
        // --------------------------------------

        int[] profits =
                {60, 100, 120};

        int[] weights =
                {10, 20, 30};

        int capacity = 50;

        int maxProfit =
                knapsack(
                        capacity,
                        weights,
                        profits,
                        profits.length);

        System.out.println(
                "\nMaximum Profit: "
                        + maxProfit);

        // --------------------------------------
        // 6. Performance Report
        // --------------------------------------

        generateReport();

        System.out.println(
                "\n===== WORKFLOW COMPLETED =====");
    }
}