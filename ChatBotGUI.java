import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class ChatBotGUI extends JFrame {
    private JTextArea chatArea;
    private JTextField inputField;
    private JButton sendButton;
    private Map<String, String> faqResponses;

    public ChatBotGUI() {
        setTitle("AI ChatBot");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setLineWrap(true);

        JScrollPane scrollPane = new JScrollPane(chatArea);

        inputField = new JTextField();
        sendButton = new JButton("Send");

        // Layout
        JPanel panel = new JPanel(new BorderLayout());
        panel.add(inputField, BorderLayout.CENTER);
        panel.add(sendButton, BorderLayout.EAST);

        add(scrollPane, BorderLayout.CENTER);
        add(panel, BorderLayout.SOUTH);

        // FAQs (rule-based responses)
        faqResponses = new HashMap<>();
        faqResponses.put("hello", "Hi there! How can I help you?");
        faqResponses.put("hi", "Hello! Ask me anything.");
        faqResponses.put("how are you", "I’m just a bot, but I’m doing great!");
        faqResponses.put("what is java", "Java is a high-level, class-based, object-oriented programming language.");
        faqResponses.put("bye", "Goodbye! Have a nice day!");
        faqResponses.put("who are you", "I’m your AI chatbot built in Java!");

        // Action listeners
        sendButton.addActionListener(e -> processInput());
        inputField.addActionListener(e -> processInput());
    }

    private void processInput() {
        String userInput = inputField.getText().trim().toLowerCase();
        if (userInput.isEmpty()) return;

        chatArea.append("You: " + userInput + "\n");
        String response = generateResponse(userInput);
        chatArea.append("Bot: " + response + "\n\n");

        inputField.setText("");
    }

    // Simple NLP logic: keyword-based matching
    private String generateResponse(String input) {
        for (String key : faqResponses.keySet()) {
            if (input.contains(key)) {
                return faqResponses.get(key);
            }
        }
        return "Sorry, I don’t understand. Can you rephrase?";
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ChatBotGUI chatbot = new ChatBotGUI();
            chatbot.setVisible(true);
        });
    }
}
