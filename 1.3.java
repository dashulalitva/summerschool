public class Main {
    public static void main(String[] args) {
        double cheap = 40000;
        double premium = 55000;
        String description_category = "Категория: ";
        String description_stock = "Наличие: ";


        String[] brand = new String[]{"Burton", "Jones", "Lib Tech","Nitro", "Bataleon", "Völkl","Versta","Burton","Jones","Lib Tech" };
        String[] model = new String[]{"Custom Camber","Flagship","Skate Banana","Team Pro","Evil Twin","Revoltage","Freeride One","Process Flying V","Mind Expander","Orca"};
        String[] profile = new String[]{"Camber", "Hybrid", "Rocker", "Camber", "Hybrid", "Camber", "Flat", "Hybrid", "Rocker", "Hybrid"};

        int[] length = new int[]{158, 161, 154, 159, 156, 158, 162, 155, 154, 156};
        int[] stiffness = new int[]{7, 8, 4, 7, 6, 8, 5, 5, 3, 7};
        int[] price = new int[]{54990, 62990, 49990, 44990, 51990, 46990, 34990, 47990, 52990, 59990};
        for (int i = 0; i < brand.length; i++) {
            System.out.println((i + 1) + " " + brand[i] + " " + model[i]+ " " + length[i] + " " + profile[i] + " " + stiffness[i] + " " + price[i]);
        }

        }
    }
