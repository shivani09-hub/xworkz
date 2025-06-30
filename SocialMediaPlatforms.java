public class SocialMediaPlatforms {
    public static void main(String[] args) {
        String[] mediaNames = {
            "Facebook",
            "Instagram",
            "Twitter (X)",
            "WhatsApp",
            "Snapchat",
            "YouTube",
            "LinkedIn",
            "Telegram",
            "Pinterest",
            "Reddit"
        };

        System.out.println("Total number of social media platforms: " + mediaNames.length);
        System.out.println("\nList of Social Media Platforms:");

        for (String name : mediaNames) {
            System.out.println(name);
        }
    }
}
