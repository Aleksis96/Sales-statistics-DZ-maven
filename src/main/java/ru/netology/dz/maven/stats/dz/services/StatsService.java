package ru.netology.dz.maven.stats.dz.services;


public class StatsService {

    public long sumSales(long[] sales) {
        long total = 0;
        for (int i = 0; i < sales.length; i++) {
            total += sales[i];
        }
        return total;
    }


    public double getAverage(long[] sales) {
        double averageSales;
        averageSales = (double) sumSales(sales) / sales.length;
        return averageSales;
    }


    public int findMinMonth(long[] sales) {
        int minMonth = 0;

        for (int i = 0; i < sales.length; i++) {
            if (sales[i] <= sales[minMonth]) {
                minMonth = i;
            }
        }
        return minMonth + 1;
    }

    public int findPickMonth(long[] sales) {
        int pickMonth = 0;

        for (int i = 0; i < sales.length; i++) {
            if (sales[i] >= sales[pickMonth]) {
                pickMonth = i;
            }
        }

        return pickMonth + 1;
    }

    public int salesBelowAverage(long[] sales) {
        double salesBelowAverageForMonth = getAverage(sales);
        int countLowAverageMonth = 0;
        for (int i = 0; i < sales.length; i++) {
            if (sales[i] < salesBelowAverageForMonth) {
                countLowAverageMonth++;
            }
        }
        return countLowAverageMonth;
    }

    public int salesAboveAverage(long[] sales) {
        double salesAboveAverageForMonth = getAverage(sales);
        int countLowAverageMonth = 0;
        for (int i = 0; i < sales.length; i++) {
            if (sales[i] > salesAboveAverageForMonth) {
                countLowAverageMonth++;
            }
        }
        return countLowAverageMonth;
    }


}