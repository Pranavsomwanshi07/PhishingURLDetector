import java.util.Scanner;
import java.util.regex.Pattern;

public class PhishingURLDetector {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter URL: ");
        String url = sc.nextLine().toLowerCase();

        int riskScore = 0;

       
        if (Pattern.matches(".*\\d+\\.\\d+\\.\\d+\\.\\d+.*", url))
            riskScore++;

        
        if (url.contains("@"))
            riskScore++;

        if (url.length() > 75)
            riskScore++;

       
        if (url.indexOf("//") != url.lastIndexOf("//"))
            riskScore++;

       
        String[] keywords = {
            "login", "verify", "update", "secure",
            "account", "bank", "free", "offer"
        };

        for (String key : keywords) {
            if (url.contains(key)) {
                riskScore++;
                break;
            }
        }

        if (riskScore >= 3)
            System.out.println(" Phishing URL Detected!");
        else
            System.out.println("URL seems Safe.");

        sc.close();
    }
}