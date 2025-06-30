public class HotelMenu {
    public static void main(String[] args) {
        String[] menuItems = {
            "Idli", "Dosa", "Vada", "Upma", "Pongal", "Poori", "Chapati", "Paratha",
            "Biryani", "Fried Rice", "Noodles", "Paneer Butter Masala", "Chicken Curry",
            "Fish Fry", "Mutton Gravy", "Veg Pulao", "Tomato Rice", "Lemon Rice",
            "Curd Rice", "Sambar", "Rasam", "Butter Naan", "Ghee Roast", "Kichdi", "Pav Bhaji"
        };

        System.out.println(
            "Hotel Menu: " +
            menuItems[0] + ", " + menuItems[1] + ", " + menuItems[2] + ", " + menuItems[3] + ", " +
            menuItems[4] + ", " + menuItems[5] + ", " + menuItems[6] + ", " + menuItems[7] + ", " +
            menuItems[8] + ", " + menuItems[9] + ", " + menuItems[10] + ", " + menuItems[11] + ", " +
            menuItems[12] + ", " + menuItems[13] + ", " + menuItems[14] + ", " + menuItems[15] + ", " +
            menuItems[16] + ", " + menuItems[17] + ", " + menuItems[18] + ", " + menuItems[19] + ", " +
            menuItems[20] + ", " + menuItems[21] + ", " + menuItems[22] + ", " + menuItems[23] + ", " +
            menuItems[24]
        );

        System.out.println("Total number of items on the menu: " + menuItems.length);
    }
}
