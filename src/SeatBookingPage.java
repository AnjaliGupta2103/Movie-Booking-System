import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class SeatBookingPage extends JFrame {
    private String username;
    private MovieItem selectedMovie;

    public SeatBookingPage(String username, MovieItem selectedMovie) {
        this.username = username;
        this.selectedMovie = selectedMovie;

        setTitle("🎟 Seat Booking - " + selectedMovie.getTitle());
        setSize(650, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Theme Colors
        Color bgColor = new Color(30, 30, 40);
        Color cardColor = new Color(44, 62, 80);
        Color accentColor = new Color(0, 204, 153);
        Color seatTextColor = Color.WHITE;

        getContentPane().setBackground(bgColor);

        // Title
        JLabel titleLabel = new JLabel("🪑 Select Your Seats", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titleLabel.setForeground(accentColor);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
        add(titleLabel, BorderLayout.NORTH);

        // Seats Grid
        JPanel seatPanel = new JPanel(new GridLayout(6, 5, 12, 12));
        seatPanel.setBackground(cardColor);
        seatPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        ArrayList<JCheckBox> seatCheckboxes = new ArrayList<>();
        for (int i = 1; i <= 30; i++) {
            JCheckBox seat = new JCheckBox("Seat " + i);
            seat.setFont(new Font("Segoe UI", Font.BOLD, 13));
            seat.setForeground(seatTextColor);
            seat.setBackground(cardColor);
            seat.setFocusPainted(false);
            seat.setOpaque(true);
            seatCheckboxes.add(seat);
            seatPanel.add(seat);
        }
        add(seatPanel, BorderLayout.CENTER);

        // Proceed Button
        JButton proceedToPayment = new JButton("🎫 Proceed to Payment");
        proceedToPayment.setFont(new Font("Segoe UI", Font.BOLD, 15));
        proceedToPayment.setBackground(accentColor);
        proceedToPayment.setForeground(Color.BLACK);
        proceedToPayment.setFocusPainted(false);
        proceedToPayment.setPreferredSize(new Dimension(200, 40));

        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(bgColor);
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 20, 0));
        bottomPanel.add(proceedToPayment);
        add(bottomPanel, BorderLayout.SOUTH);

        // Button Action
        proceedToPayment.addActionListener(e -> {
            ArrayList<String> selectedSeats = new ArrayList<>();
            for (JCheckBox seat : seatCheckboxes) {
                if (seat.isSelected()) {
                    selectedSeats.add(seat.getText());
                }
            }

            if (selectedSeats.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please select at least one seat.");
            } else {
                new PaymentPage(username, selectedMovie, selectedSeats).setVisible(true);
                dispose();
            }
        });
    }
}