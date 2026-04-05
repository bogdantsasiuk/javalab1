public class JumpSearchLab {

    // Сама реалізація алгоритму (без використання бібліотечних функцій)
    public static int jumpSearch(int[] arr, int x) {
        int n = arr.length;
        int step = (int) Math.floor(Math.sqrt(n));
        int prev = 0;

        // Стрибаємо блоками
        while (arr[Math.min(step, n) - 1] < x) {
            prev = step;
            step += (int) Math.floor(Math.sqrt(n));
            if (prev >= n) {
                return -1;
            }
        }

        // Лінійний пошук у знайденому блоці
        while (arr[prev] < x) {
            prev++;
            if (prev == Math.min(step, n)) {
                return -1;
            }
        }

        if (arr[prev] == x) {
            return prev;
        }
        return -1;
    }

    // Блок тестування
    public static void main(String[] args) {
        int n = 100000;
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = i * 2;
        }

        System.out.println("--- Тестування Jump Search (" + n + " елементів) ---");

        long startBest = System.nanoTime();
        jumpSearch(arr, arr[0]);
        long timeBest = System.nanoTime() - startBest;
        System.out.println("Кращий випадок (індекс 0): " + timeBest + " нс");

        long startAvg = System.nanoTime();
        jumpSearch(arr, arr[n / 2]);
        long timeAvg = System.nanoTime() - startAvg;
        System.out.println("Середній випадок (індекс " + (n/2) + "): " + timeAvg + " нс");

        long startWorst = System.nanoTime();
        jumpSearch(arr, -1);
        long timeWorst = System.nanoTime() - startWorst;
        System.out.println("Гірший випадок (елемента немає): " + timeWorst + " нс");
    }
}