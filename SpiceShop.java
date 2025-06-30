public class SpiceShop {
    public static void main(String[] args) {
               String[] wholeSpices = {
            "Cumin Seeds", "Mustard Seeds", "Coriander Seeds", "Fennel Seeds", "Fenugreek Seeds",
            "Cloves", "Black Pepper", "Cardamom", "Cinnamon Stick", "Star Anise",
            "Nutmeg", "Bay Leaf", "Caraway", "Dried Red Chilli", "Ajwain"
        };

               String[] powderedSpices = {
            "Turmeric Powder", "Chilli Powder", "Coriander Powder", "Cumin Powder", "Ginger Powder",
            "Garlic Powder", "Black Pepper Powder", "Onion Powder", "Clove Powder", "Cinnamon Powder",
            "Cardamom Powder", "Amchur Powder", "Fennel Powder", "Mustard Powder", "Nutmeg Powder"
        };

        String[] blendedSpices = {
            "Garam Masala", "Chaat Masala", "Sambar Powder", "Rasam Powder", "Curry Powder",
            "Kitchen King Masala", "Biryani Masala", "Pav Bhaji Masala", "Tandoori Masala", "Paneer Tikka Masala",
            "Meat Masala", "Fish Masala", "Tea Masala", "Pickle Masala", "Chole Masala"
        };

                String[] exoticSpices = {
            "Saffron", "Sumac", "Za'atar", "Paprika", "Allspice",
            "Galangal", "Mace", "Dried Lemon", "White Pepper", "Dill Seeds",
            "Rosemary", "Thyme", "Basil", "Oregano", "Tarragon"
        };

                      System.out.println("1. Whole Spices (" + wholeSpices.length + " items):");
        for (String spice : wholeSpices) {
            System.out.println("- " + spice);
        }

        System.out.println("\n2. Powdered Spices (" + powderedSpices.length + " items):");
        for (String spice : powderedSpices) {
            System.out.println("- " + spice);
        }

        System.out.println("\n3. Blended Spices (" + blendedSpices.length + " items):");
        for (String spice : blendedSpices) {
            System.out.println("- " + spice);
        }

        System.out.println("\n4. Exotic Spices (" + exoticSpices.length + " items):");
        for (String spice : exoticSpices) {
            System.out.println("- " + spice);
        }

          }
}
