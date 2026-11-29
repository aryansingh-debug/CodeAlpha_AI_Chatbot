
import javax.swing.*;
import java.awt.*;

public class AIChatbot {

    public static void main(String[] args) {

        JFrame frame = new JFrame("CodeAlpha AI Chatbot");
        frame.setSize(600, 500);
        frame.setMinimumSize(new Dimension(600, 500));
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // Chat Area
        JTextArea chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        chatArea.setBackground(new Color(245, 247, 250));
        chatArea.setForeground(new Color(35, 40, 50));
        chatArea.setLineWrap(true);
        chatArea.setWrapStyleWord(true);
        chatArea.setMargin(new Insets(15, 15, 15, 15));

        // Input Field
        JTextField inputField = new JTextField();
        inputField.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        inputField.setPreferredSize(new Dimension(100, 42));

        // Buttons
        JButton sendButton = new JButton("Send");
        JButton clearButton = new JButton("Clear Chat");

        sendButton.setBackground(new Color(35, 120, 220));
        sendButton.setForeground(Color.WHITE);
        sendButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        sendButton.setFocusPainted(false);

        clearButton.setBackground(new Color(230, 230, 230));
        clearButton.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        clearButton.setFocusPainted(false);

        // Bottom Panel
        JPanel bottomPanel = new JPanel(new BorderLayout());
        JPanel buttonPanel = new JPanel(new FlowLayout());

        buttonPanel.add(sendButton);
        buttonPanel.add(clearButton);

        bottomPanel.add(inputField, BorderLayout.CENTER);
        bottomPanel.add(buttonPanel, BorderLayout.EAST);

        frame.add(new JScrollPane(chatArea), BorderLayout.CENTER);
        frame.add(bottomPanel, BorderLayout.SOUTH);

        // Chat Service
        ChatService bot = new ChatService();

        // Send Button
        sendButton.addActionListener(e -> {

            String message = inputField.getText().trim();

            if (!message.isEmpty()) {

                chatArea.append("You: " + message + "\n");
                inputField.setText("");
                sendButton.setEnabled(false);

                chatArea.append("Bot: Thinking...\n");

                new SwingWorker<String, Void>() {

                    protected String doInBackground() {
                        return bot.getResponse(message);
                    }

                    protected void done() {
                        try {
                            String response = get();
                            chatArea.append(response + "\n\n");
                        } catch (Exception ex) {
                            chatArea.append(
                                "Error: " + ex.getMessage() + "\n\n"
                            );
                        }

                        sendButton.setEnabled(true);
                    }

                }.execute();
            }
        });

        // Enter Key
        inputField.addActionListener(e -> sendButton.doClick());

        // Clear Chat
        clearButton.addActionListener(e -> chatArea.setText(""));

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
