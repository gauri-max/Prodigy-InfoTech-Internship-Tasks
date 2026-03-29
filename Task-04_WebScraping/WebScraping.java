import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.io.FileWriter;
import java.io.IOException;

public class WebScraper {
    public static void main(String[] args) {
        String url = "http://books.toscrape.com/";
        double GBP_TO_INR = 105.0; // conversion rate

        try {
            Document doc = Jsoup.connect(url).get();
            Elements products = doc.select("article.product_pod");

            FileWriter csvWriter = new FileWriter("products_inr.csv");
            csvWriter.append("Name,Price (INR),Rating\n");

            for (Element product : products) {
                String name = product.select("h3 a").attr("title");
                String priceText = product.select("p.price_color").text().replace("£", "");
                double priceGBP = Double.parseDouble(priceText);
                double priceINR = priceGBP * GBP_TO_INR;
                String rating = product.select("p.star-rating").attr("class").replace("star-rating ", "");

                csvWriter.append(name).append(",")
                        .append("₹").append(String.format("%.2f", priceINR)).append(",")
                        .append(rating).append("\n");
            }

            csvWriter.flush();
            csvWriter.close();
            System.out.println("Scraping complete. Data saved to products_inr.csv");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
