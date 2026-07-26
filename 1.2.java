public class Main {
    public static void main(String[] args) {
        double cheap = 40000;
        double premium = 55000;
        String description_category = "Категория: ";
        String description_stock = "Наличие: ";

        double price = 54990.0;

        int stock = 5;

        if (price<=cheap){description_category = description_category + " бюджет";}
        if (price>=premium){description_category = description_category + " премиум";}
        if (price<premium && price>cheap) {description_category = description_category + "средний";}
        if (stock>0){description_stock=description_stock+"в наличии";}
        else {description_stock=description_stock+"под заказ";}



        String product = "Цена:      " + price + "\n" + description_stock + "\n" + description_category ;

        System.out.println(product);
        }
    }
