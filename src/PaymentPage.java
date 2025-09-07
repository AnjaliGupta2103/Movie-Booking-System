import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class PaymentPage extends JFrame {
    private String username;
    private MovieItem selectedMovie;
    private ArrayList<String> selectedSeats;

    public PaymentPage(String username, MovieItem selectedMovie, ArrayList<String> selectedSeats) {
        this.username = username;
        this.selectedMovie = selectedMovie;
        this.selectedSeats = selectedSeats;

        setTitle("💳 Payment Page");
        setSize(420, 280);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Colors
        Color bgColor = new Color(30, 30, 40);
        Color cardColor = new Color(44, 62, 80);
        Color accent = new Color(0, 204, 153);
        Color white = Color.WHITE;

        getContentPane().setBackground(bgColor);

        // Title Label
        JLabel titleLabel = new JLabel("🔐 Confirm Your Payment", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titleLabel.setForeground(accent);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
        add(titleLabel, BorderLayout.NORTH);

        // Center Panel
        JPanel centerPanel = new JPanel(new GridLayout(3, 1, 10, 10));
        centerPanel.setBackground(cardColor);
        centerPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        JLabel movieInfo = new JLabel("🎞 Movie: " + selectedMovie.getTitle());
        movieInfo.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        movieInfo.setForeground(white);
        centerPanel.add(movieInfo);

        JLabel seatsInfo = new JLabel("🪑 Seats: " + String.join(", ", selectedSeats));
        seatsInfo.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        seatsInfo.setForeground(white);
        centerPanel.add(seatsInfo);

        JLabel totalLabel = new JLabel("💰 Total Amount: ₹" + selectedMovie.getPrice() * selectedSeats.size());
        totalLabel.setFont(new Font("Segoe UI", Font.BOLD, 17));
        totalLabel.setForeground(accent);
        centerPanel.add(totalLabel);

        add(centerPanel, BorderLayout.CENTER);

        // Pay Now Button
        JButton payButton = new JButton("✅ Pay Now");
        payButton.setFont(new Font("Segoe UI", Font.BOLD, 15));
        payButton.setBackground(accent);
        payButton.setForeground(Color.BLACK);
        payButton.setFocusPainted(false);
        payButton.setPreferredSize(new Dimension(140, 40));

        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(bgColor);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 20, 0));
        buttonPanel.add(payButton);
        add(buttonPanel, BorderLayout.SOUTH);

        // Button Action
        payButton.addActionListener(e -> {
            new ConfirmationPage(username, selectedMovie, selectedSeats).setVisible(true);
            dispose();
        });
    }
}