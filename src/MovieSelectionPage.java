import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class MovieSelectionPage extends JFrame {
    private JComboBox<MovieItem> movieDropdown;
    private JButton proceedButton;
    private String username;

    public MovieSelectionPage(String username) {
        this.username = username;
        setTitle("Select Movie");
        setSize(550, 280);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Colors
        Color bgColor = new Color(28, 40, 51);
        Color panelColor = new Color(41, 58, 74);
        Color accentColor = new Color(0, 153, 255);
        Color textColor = Color.WHITE;

        setLayout(new BorderLayout());
        getContentPane().setBackground(bgColor);

        // Title label
        JLabel titleLabel = new JLabel("🎥 Choose a Movie to Book", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titleLabel.setForeground(accentColor);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
        add(titleLabel, BorderLayout.NORTH);

        // Center panel
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setBackground(panelColor);
        centerPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(accentColor, 2),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Label
        gbc.gridx = 0;
        gbc.gridy = 0;
        JLabel label = new JLabel("Select a movie:");
        label.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        label.setForeground(textColor);
        centerPanel.add(label, gbc);

        // Dropdown
        gbc.gridx = 1;
        movieDropdown = new JComboBox<>();
        movieDropdown.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        movieDropdown.setPreferredSize(new Dimension(260, 30));
        centerPanel.add(movieDropdown, gbc);

        // Proceed Button
        gbc.gridx = 1;
        gbc.gridy = 1;
        proceedButton = new JButton("🎟 Proceed to Seat Booking");
        proceedButton.setFont(new Font("Segoe UI", Font.BOLD, 15));
        proceedButton.setBackground(accentColor);
        proceedButton.setForeground(Color.WHITE);
        proceedButton.setFocusPainted(false);
        proceedButton.setPreferredSize(new Dimension(260, 35));
        centerPanel.add(proceedButton, gbc);

        add(centerPanel, BorderLayout.CENTER);

        // Button logic
        proceedButton.addActionListener(e -> {
            MovieItem selectedMovie = (MovieItem) movieDropdown.getSelectedItem();
            if (selectedMovie != null) {
                new SeatBookingPage(username, selectedMovie).setVisible(true);
                dispose();
            } else {
                JOptionPane.showMessageDialog(null, "Please select a movie.");
            }
        });

        fetchMoviesAndShowtimes();
    }

    private void fetchMoviesAndShowtimes() {
        try (Connection conn = DBConnection.getConnection()) {
            String query = "SELECT id, title, show_time, price FROM movies";
            PreparedStatement stmt = conn.prepareStatement(query);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                int id = rs.getInt("id");
                String title = rs.getString("title");
                String showtime = rs.getString("show_time");
                double price = rs.getDouble("price");
                movieDropdown.addItem(new MovieItem(id, title, showtime, price));
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MovieSelectionPage("testuser").setVisible(true));
    }
}

// Helper class
class MovieItem {
    private int id;
    private String title;
    private String showtime;
    private double price;

    public MovieItem(int id, String title, String showtime, double price) {
        this.id = id;
        this.title = title;
        this.showtime = showtime;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getShowtime() {
        return showtime;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return title + " | " + showtime + " | ₹" + price;
    }
}