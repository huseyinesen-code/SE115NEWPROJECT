// Main.java — Students version
import java.io.*;
import java.util.*;

public class Main {
    static final int MONTHS = 12;
    static final int DAYS = 28;
    static final int COMMS = 5;
    static String[] commodities = {"Gold", "Oil", "Silver", "Wheat", "Copper"};
    static String[] months = {"January", "February", "March", "April", "May", "June",
            "July", "August", "September", "October", "November", "December"};

    static int[] profits = new int[COMMS * DAYS * MONTHS];

    // ======== REQUIRED METHOD LOAD DATA (Students fill this) ========
    public static void loadData() {
        for (int i = 0; i < months.length; i++) {
            File file = new File("src/Data_Files/" + months[i] + ".txt");
            try (Scanner reader = new Scanner(file)) {
                while (reader.hasNextLine()) {
                    String line = reader.nextLine();
                    System.out.println(line);
                    if (line.trim().isEmpty() || line.indexOf("Day") == 0) { //Hata verebilir bunu sorabiliriz
                        continue;
                    }
                    String[] parts = line.split(",");
                    if (parts.length != 3) {
                        System.out.println("Hata var" + months[i]);
                        break;
                    } else {
                        int day = Integer.parseInt(parts[0].trim());
                        String comms = parts[1].trim();
                        int profit = Integer.parseInt(parts[2].trim());
                        if (day < 1 || day > 28) {
                            System.out.println("hata:" + months[i]);
                        }
                        int coomms = -1;
                        for (int j = 0; j < commodities.length; j++) {
                            if (commodities[j].equals(comms)) {
                                coomms = j;
                                break;
                            }
                        }
                        if (coomms == -1) {
                            System.out.println("hatalı comms:" + months[i]);
                            break;
                        }
                        if (day >= 1 && day <= DAYS && coomms != -1) {
                            int profitIndex = (i * DAYS * COMMS) + ((day - 1) * COMMS) + coomms;
                            profits[profitIndex] = profit;
                        }

                    }
                }
            } catch (Exception e) {
                System.out.println("Dosya okunurken hata: " + months[i]);
                e.printStackTrace();
            }
        }
    }


    // ======== 10 REQUIRED METHODS (Students fill these) ========

    public static String mostProfitableCommodityInMonth(int month) {
        if (month < 0 || month >= MONTHS) {
            return "INVALID_MONTH";
        }
        int max = profits[0];
        int maxIndex = -1;
        for (int c = 0; c < COMMS; c++) {
            int currentTotal = 0;
            for (int d = 0; d < DAYS; d++) {
                int index = (month * DAYS * COMMS) + (d * COMMS) + c;
                currentTotal += profits[index];
            }
            if (currentTotal > max) {
                max = currentTotal;
                maxIndex = c;
            }
        }
         return commodities[maxIndex] + " " + max;
    }
    public static int totalProfitOnDay(int month, int day) {
        if (month < 0 || month >= MONTHS || day < 1 || DAYS < day) {
            return -99999;
        }
        int currentTotal = 0;
        int dayIndex=day-1;
        for (int c = 0; c < COMMS; c++) {
                int index = (month * DAYS * COMMS)+(dayIndex*COMMS)+c;
                currentTotal += profits[index];
            }
            return currentTotal;
        }


    public static int commodityProfitInRange(String commodity, int from, int to) {

        return 1234;
    }

    public static int bestDayOfMonth(int month) {
        if(month<0 || month>MONTHS){
            return -1;
        }
        int bestDay =profits[0];
        int bestIndexOfDay = -1;
        for (int d = 0; d < DAYS; d++) {
            int currentTotal = 0;
            for (int c = 0; c < COMMS; c++) {
                int index = (month * DAYS * COMMS) + (d * COMMS) + c;
                currentTotal += profits[index];
            }
            if(currentTotal>bestDay){
                bestDay=currentTotal;
                bestIndexOfDay=d;
            }
        }
        return (bestIndexOfDay+1);
    }

    public static String bestMonthForCommodity(String comm) {
        if(!comm.equals(commodities)){
            return "INVALID_COMMODITY";
        }
        int bestComm=profits[0];
        int bestIndexOfCommodities=-1;
        for(int month=0; month<MONTHS;month++) {
            for (int d = 0; d < DAYS; d++) {
                int currentTotal = 0;
                for (int c = 0; c < COMMS; c++) {
                    int index = (month * DAYS * COMMS) + (d * COMMS) + c;
                    
                    }
            }
        }

        return "DUMMY";
    }

    public static int consecutiveLossDays(String comm) {
        return 1234;
    }

    public static int daysAboveThreshold(String comm, int threshold) {
        return 1234;
    }

    public static int biggestDailySwing(int month) {
        return 1234;
    }

    public static String compareTwoCommodities(String c1, String c2) {
        return "DUMMY is better by 1234";
    }

    public static String bestWeekOfMonth(int month) {
        return "DUMMY";
    }

    public static void main(String[] args) {
        loadData();
        Main main=new Main();
        System.out.println(Main.mostProfitableCommodityInMonth(12));
        System.out.println(Main.totalProfitOnDay(10,23));
        System.out.println(Main.bestDayOfMonth(4));
        System.out.println(Main.bestMonthForCommodity("ğsfpe"));

    }
}