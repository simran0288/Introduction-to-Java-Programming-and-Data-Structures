package Chapter_12;

import java.io.IOException;
import java.net.MalformedURLException;
import java.util.Scanner;
import java.util.ArrayList;
import java.net.URL;

public class Exer12_33 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a word: ");
        String word = input.nextLine();
        System.out.print("Enter a URL: ");
        String url = input.nextLine();
        String foundURL = crawler(url, word); // Traverse the Web from the starting URL

        if (foundURL != null) {
            System.out.println("The word \"" + word + "\" was found in: " + foundURL);
        } else {
            System.out.println("The word \"" + word + "\" was not found in any URL.");
        }
    }

    protected static String crawler(String startingURL, String word)  {
        ArrayList<String> listOfPendingURLs = new ArrayList<>();
        ArrayList<String> listOfTraversedURLs = new ArrayList<>();
        listOfPendingURLs.add(startingURL);

        while (!listOfPendingURLs.isEmpty()) {
            String urlString = listOfPendingURLs.remove(0);
            if (!listOfTraversedURLs.contains(urlString)) {
                listOfTraversedURLs.add(urlString);
                try {
                    URL url = new URL(urlString);
                    if (wordFound(url, word)) {
                        return urlString;
                    }
                } catch (MalformedURLException e) {
                    System.out.println("Invalid URL: " + urlString);
                    continue;
                }

                for (String s : getSubURLs(urlString)) {
                    if (!listOfTraversedURLs.contains(s) && !listOfPendingURLs.contains(s)) {
                        listOfPendingURLs.add(s);
                    }
                }
            }
        }
        return null;
    }

    public static ArrayList<String> getSubURLs(String urlString) {
        ArrayList<String> list = new ArrayList<>();
        try {
            java.net.URL url = new java.net.URL(urlString);
            Scanner input = new Scanner(url.openStream());
            int current = 0;
            while (input.hasNext()) {
                String line = input.nextLine();
                current = line.indexOf("http:", current);
                while (current > 0) {
                    int endIndex = line.indexOf("\"", current);
                    if (endIndex > 0) { // Ensure that a correct URL is found
                        list.add(line.substring(current, endIndex));
                        current = line.indexOf("http:", endIndex);
                    } else {
                        break;
                    }
                }
            }
        } catch (Exception ex) {
            System.out.println("Error: " + ex.getMessage());
        }
        return list;
    }
    public static boolean wordFound(URL url, String word){
        try {
            Scanner sc = new Scanner(url.openStream());
            while (sc.hasNextLine()){
                String line = sc.nextLine();
                if (line.contains(word)){
                    return true;
                }
            }
            sc.close();
        }
        catch (IOException t){
            System.out.println("Can not open URL");
        }
        return false;
    }
}
