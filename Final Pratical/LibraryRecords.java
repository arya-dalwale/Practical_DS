public class LibraryRecords {
    public static void main(String args[]) {

        
        int booksBorrowed[] = {2, 0, 3, 3, 1, 0};

        int n = booksBorrowed.length;

        
        double sum = 0;
        for (int i = 0; i < n; i++) {
            sum += booksBorrowed[i];
        }
        double average = sum / n;
        System.out.println("Average number of books borrowed: " + average);

        
        int max = booksBorrowed[0];
        int min = booksBorrowed[0];
        for (int i = 1; i < n; i++) {
            if (booksBorrowed[i] > max)
                max = booksBorrowed[i];
            if (booksBorrowed[i] < min)
                min = booksBorrowed[i];
        }
        System.out.println("Highest number of books borrowed by a member: " + max);
        System.out.println("Lowest number of books borrowed by a member: " + min);

        
        int zeroCount = 0;
        for (int i = 0; i < n; i++) {
            if (booksBorrowed[i] == 0)
                zeroCount++;
        }
        System.out.println("Members who have not borrowed any books: " + zeroCount);

        
        int mode = booksBorrowed[0];
        int maxCount = 0;
        for (int i = 0; i < n; i++) {
            int count = 0;
            for (int j = 0; j < n; j++) {
                if (booksBorrowed[j] == booksBorrowed[i])
                    count++;
            }
            if (count > maxCount) {
                maxCount = count;
                mode = booksBorrowed[i];
            }
        }
        System.out.println("Most frequent borrow count (mode): " + mode);

        
        System.out.println("\nTime and Space Complexity:");
        System.out.println("1. Average computation → Time: O(n), Space: O(1)");
        System.out.println("2. Max/Min finding → Time: O(n), Space: O(1)");
        System.out.println("3. Zero count → Time: O(n), Space: O(1)");
        System.out.println("4. Mode finding → Time: O(n²), Space: O(1)");
    }
}
