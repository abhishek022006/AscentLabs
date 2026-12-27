
import javax.swing.*;
import java.util.HashMap;

public class Main {

    // Global (class-level) variable
    static String paragraph = "";

    public static void main(String[] args) {

        JFrame frame = new JFrame("Text Analysis Tool");

        JLabel heading = new JLabel("Enter Your Paragraph:");

        JTextArea textArea = new JTextArea();
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        JTextArea resultArea = new JTextArea();
        resultArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(textArea);
        JScrollPane resultScroll = new JScrollPane(resultArea);
        JButton analyzeButton = new JButton("Analyze Text");

        analyzeButton.addActionListener(e -> {

            // Store user input in class-level variable
            paragraph = textArea.getText();

            if (paragraph.trim().isEmpty()) {
                JOptionPane.showMessageDialog(frame,
                        "Please enter a paragraph!");
                return;
            }


            System.out.println(paragraph);

            // Get analysis results
            String results = analyzeText();

            // Display results in GUI
            resultArea.setText(results);
        });

        heading.setBounds(30, 20, 250, 30);
        scrollPane.setBounds(30, 60, 400, 180);
        analyzeButton.setBounds(30, 260, 150, 35);

        frame.add(heading);
        frame.add(scrollPane);
        frame.add(analyzeButton);

        frame.setSize(500, 380);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        resultScroll.setBounds(30, 275, 400, 150);

        frame.add(resultScroll);
    }

    // Another method can access the paragraph
    public static String  analyzeText() {
        String[] words = paragraph.trim().split("\\s+");
        boolean a= palindromeCheck(words);
        int b= vowelCount(paragraph);
        String c= longestWord(words);
        // Prepare results
        String results =
                "Total Words: " + words.length +
                        "\nPalindrome Check: " + a +
                        "\nVowel Count: " + b +
                        "\nLongest Word: " + c;

        return results;
    }

    private static String longestWord(String[] paragraph) {
    String longest="";
    for(String word : paragraph){
        if(word.length()>longest.length()){
            longest=word;
        }
    }
    return longest;
    }

    private static int vowelCount(String paragraph) {
        int count=0;
        HashMap<Character,Integer> map = new HashMap<>();
        map.put('a',1);
        map.put('e',1);
        map.put('i',1);
        map.put('o',1);
        map.put('u',1);
        for(char i : paragraph.toCharArray()){
            if(map.containsKey(i)){
                count++;
            }
        }
        return count;
    }

    private static boolean palindromeCheck(String[] paragraph) {
        int low=0;
        int high=paragraph.length-1;
        while (low<high){
            if(paragraph[low]!=paragraph[high]){
                return false;
            }
        }
        return true;
    }
}
