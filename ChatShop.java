public class ChatShop {

static String PaniPuri="PANIPURI";
static String SevPuri="SEVPURI";
static String BelPuri="BHEL";
static String RagdaPattice="RAGDAPATTICE";
static String AlooTikkiChaat="TIKKICHAAT";
static String PapdiChat="PAPDICHAAT";
static String papdiSamosa="SAMOSACHAT";
static String RajKachori="RAJ KACHORI";





    public static void main(String[] args) {
   String[] chats={PaniPuri,SevPuri,BelPuri,RagdaPattice,AlooTikkiChaat,PapdiChat,papdiSamosa,RajKachori};

        System.out.println("Total number of chaat items: " + chats.length);

        for (String chat : chats) {
            System.out.println(chat);
        }
    }
}
