public class ChatShop {
    public static void main(String[] args) {
        String[] chats = {
            "Pani Puri", "Sev Puri", "Bhel Puri", "Dahi Puri", "Masala Puri",
            "Ragda Pattice", "Aloo Tikki Chaat", "Papdi Chaat", "Samosa Chaat", "Raj Kachori",
            "Dabeli", "Kachori Chaat", "Chole Chaat", "Moong Dal Chaat", "Fruit Chaat",
            "Corn Chaat", "Cheese Pani Puri", "Tikki Chole", "Churmuri", "Bombay Sandwich Chaat",
            "Chinese Bhel", "Dry Bhel", "Stuffed Puri", "Sprout Chaat", "Peanut Chaat"
        };

        System.out.println("Total number of chaat items: " + chats.length);

        for (String chat : chats) {
            System.out.println(chat);
        }
    }
}
