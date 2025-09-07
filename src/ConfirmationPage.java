import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class ConfirmationPage extends JFrame {
    public ConfirmationPage(String username, MovieItem selectedMovie, ArrayList<String> selectedSeats) {
        setTitle("✅ Booking Confirmed");
        setSize(420, 350); // Increased height to ensure all content fits
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Theme Colors
        Color bgColor = new Color(36, 37, 42);
        Color textColor = Color.WHITE;
        Color accentColor = new Color(0, 204, 153);

        getContentPane().setBackground(bgColor);

        // Title Label
        JLabel titleLabel = new JLabel("🎉 Booking Successful!", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titleLabel.setForeground(accentColor);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
        add(titleLabel, BorderLayout.NORTH);

        // Info Panel with BoxLayout to allow flexible resizing
        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));
        infoPanel.setBackground(bgColor);
        infoPanel.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));

        JLabel userLabel = new JLabel("👤 Thank you, " + username + "!");
        JLabel movieLabel = new JLabel("🎬 Movie: " + selectedMovie.getTitle());
        JLabel showtimeLabel = new JLabel("🕒 Showtime: " + selectedMovie.getShowtime());
        JLabel seatsLabel = new JLabel("💺 Seats: " + String.join(", ", selectedSeats));
        JLabel totalLabel = new JLabel("💰 Total Paid: ₹" + selectedMovie.getPrice() * selectedSeats.size());

        JLabel[] labels = { userLabel, movieLabel, showtimeLabel, seatsLabel, totalLabel };
        for (JLabel label : labels) {
            label.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            label.setForeground(textColor);
            label.setAlignmentX(CENTER_ALIGNMENT); // Center align the labels
            infoPanel.add(label);
            infoPanel.add(Box.createVerticalStrut(10)); // Adds spacing between labels
        }

        add(infoPanel, BorderLayout.CENTER);
    }
}