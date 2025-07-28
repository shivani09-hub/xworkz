public class InvitationCard {
    int cardId;
    String occasion;
    String senderName;
    String receiverName;
    boolean isCustomized;
    double price;

    public InvitationCard(int cardId, String occasion, String senderName, String receiverName, boolean isCustomized, double price) {
        this.cardId = cardId;
        this.occasion = occasion;
        this.senderName = senderName;
        this.receiverName = receiverName;
        this.isCustomized = isCustomized;
        this.price = price;
    }

    public void getCardInfo() {
        System.out.println("Card ID: " + cardId);
        System.out.println("Occasion: " + occasion);
        System.out.println("Sender: " + senderName);
        System.out.println("Receiver: " + receiverName);
        System.out.println("Customized: " + isCustomized);
        System.out.println("Price: ₹" + price);
        System.out.println("--------------------------------------");
    }
}
