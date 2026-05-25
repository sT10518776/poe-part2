package part2;

import java.util.Random;
import java.util.Scanner;

public class MessageManager {

    private Message[] sentMessages = new Message[100];
    private Message[] disregardedMessages = new Message[100];
    private Message[] storedMessages = new Message[100];

    private int sentCount = 0;
    private int disregardCount = 0;
    private int storedCount = 0;
    private int totalMessages = 0;

    private final Scanner scanner;

    public MessageManager(Scanner scanner) {
        this.scanner = scanner;
    }

    public void startMessageSession() {
        System.out.println("\nWelcome to QuickChat.");

        int option = 0;

        while (option != 3) {
            System.out.println("\nQUICKCHAT MENU");
            System.out.println("1) Send Messages");
            System.out.println("2) Show Recently Sent Messages");
            System.out.println("3) Exit");
            System.out.print("Enter option: ");
            option = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (option) {
                case 1:
                    sendMultipleMessages();
                    break;
                case 2:
                    showSentMessages();
                    break;
                case 3:
                    System.out.println("Thank you for using QuickChat. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private void sendMultipleMessages() {
        System.out.print("How many messages would you like to send? ");
        int numberMessages = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < numberMessages; i++) {
            System.out.println("\n--- Message " + (i + 1) + " ---");
            sendMessage(i);
        }

        System.out.println("\nTotal messages processed: " + totalMessages);
    }

    private void sendMessage(int messageNumber) {
        System.out.print("Enter recipient cell number (+27xxxxxxxxx): ");
        String recipient = scanner.nextLine();

        if (!checkRecipientCell(recipient)) {
            System.out.println("Cell phone number incorrectly formatted or does not contain international code.");
            return;
        }
        System.out.println("Cell phone number successfully captured.");

        System.out.print("Enter your message (max 250 characters): ");
        String messageText = scanner.nextLine();

        if (messageText.length() > 250) {
            System.out.println("Message exceeds 250 characters by " + (messageText.length() - 250) + ". Please reduce size.");
            return;
        }

        String messageID = generateMessageID();
        String messageHash = createCustomHash(messageID, messageNumber, messageText);

        Message newMessage = new Message(messageID, recipient, messageText, messageHash);

        System.out.println("\n1. Send Message");
        System.out.println("2. Disregard Message");
        System.out.println("3. Store Message");
        System.out.print("Choose option: ");
        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {
            case 1:
                sentMessages[sentCount] = newMessage;
                sentCount++;
                totalMessages++;
                System.out.println("\n✅ Message successfully sent!");
                System.out.println(newMessage);
                break;

            case 2:
                disregardedMessages[disregardCount] = newMessage;
                disregardCount++;
                System.out.println("Message disregarded.");
                break;

            case 3:
                storedMessages[storedCount] = newMessage;
                storedCount++;
                System.out.println("Message successfully stored.");
                break;

            default:
                System.out.println("Invalid choice.");
        }
    }

    private String createCustomHash(String id, int num, String message) {
        String[] words = message.split(" ");
        String firstWord = words.length > 0 ? words[0].toUpperCase() : "EMPTY";
        String lastWord = words.length > 1 ? words[words.length - 1].toUpperCase() : "EMPTY";
        return id.substring(0, 2) + ":" + num + ":" + firstWord + lastWord;
    }

    public boolean checkRecipientCell(String number) {
        return number != null && number.matches("^\\+27\\d{9}$");
    }

    public String generateMessageID() {
        Random random = new Random();
        long number = 1000000000L + (long) (random.nextDouble() * 9000000000L);
        return String.valueOf(number);
    }

    public void showSentMessages() {
        if (sentCount == 0) {
            System.out.println("No sent messages available yet.");
            return;
        }

        System.out.println("\n=== SENT MESSAGES ===");
        for (int i = 0; i < sentCount; i++) {
            System.out.println(sentMessages[i]);
            System.out.println("------------------------");
        }
    }
}