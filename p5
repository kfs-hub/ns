Program 5: Develop a program to implement a sliding window protocol in the data link layer.
import java.util.Scanner;

public class SlidingWindowProtocol {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input for window size
        System.out.print("Enter the window size: ");
        int windowSize = scanner.nextInt();

        // Input for total number of frames
        System.out.print("Enter the total number of frames to send: ");
        int totalFrames = scanner.nextInt();

        int[] frames = new int[totalFrames];
        for (int i = 0; i < totalFrames; i++) {
            frames[i] = i; // Assign frame numbers
        }

        int sent = 0; // Number of frames sent
        while (sent < totalFrames) {
            System.out.println("\nSending frames in the window:");
            for (int i = sent; i < Math.min(sent + windowSize, totalFrames); i++) {
                System.out.println("Frame " + frames[i] + " sent");
            }

            // Simulate receiving acknowledgments
            System.out.println("\nAcknowledgment received for frames:");
            for (int i = sent; i < Math.min(sent + windowSize, totalFrames); i++) {
                System.out.println("Acknowledgment for Frame " + frames[i]);
            }

            // Slide the window
            sent += windowSize;
        }

        System.out.println("\nAll frames sent successfully!");
        scanner.close();
    }
}
