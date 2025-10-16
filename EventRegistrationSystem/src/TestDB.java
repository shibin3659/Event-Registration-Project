public class TestDB {
    public static void main(String[] args) {
        if (DBConnection.getConnection() != null) {
            System.out.println("✅ DBConnection works!");
        } else {
            System.out.println("❌ DBConnection failed!");
        }
    }
}
