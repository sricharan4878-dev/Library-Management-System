import java.sql.*;
import java.util.Scanner;

public class Library {

    // Add a new book
    public void addBook() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Book Title: ");
        String title = sc.nextLine();
        System.out.print("Enter Author Name: ");
        String author = sc.nextLine();

        try (Connection conn = DBConnection.getConnection()) {
            String query = "INSERT INTO books (title, author, isIssued) VALUES (?, ?, false)";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, title);
            ps.setString(2, author);
            ps.executeUpdate();
            System.out.println("✅ Book added successfully!");
        } catch (Exception e) {
            System.out.println("❌ Error adding book: " + e.getMessage());
        }
    }

    // View all books
    public void viewBooks() {
        try (Connection conn = DBConnection.getConnection()) {
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM books");

            System.out.println("\n📚 List of Books:");
            System.out.println("-------------------------------------------");
            System.out.printf("%-5s %-25s %-20s %-10s%n", "ID", "Title", "Author", "Status");
            System.out.println("-------------------------------------------");

            while (rs.next()) {
                System.out.printf("%-5d %-25s %-20s %-10s%n",
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getBoolean("isIssued") ? "Issued" : "Available");
            }
        } catch (Exception e) {
            System.out.println("❌ Error fetching books: " + e.getMessage());
        }
    }

    // Issue a book
    public void issueBook() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Book ID to issue: ");
        int id = sc.nextInt();

        try (Connection conn = DBConnection.getConnection()) {
            String query = "UPDATE books SET isIssued = true WHERE id = ?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, id);
            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("✅ Book issued successfully!");
            else
                System.out.println("❌ Book not found!");
        } catch (Exception e) {
            System.out.println("❌ Error issuing book: " + e.getMessage());
        }
    }

    // Return a book
    public void returnBook() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Book ID to return: ");
        int id = sc.nextInt();

        try (Connection conn = DBConnection.getConnection()) {
            String query = "UPDATE books SET isIssued = false WHERE id = ?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, id);
            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("✅ Book returned successfully!");
            else
                System.out.println("❌ Book not found!");
        } catch (Exception e) {
            System.out.println("❌ Error returning book: " + e.getMessage());
        }
    }
}
