import ru.netology.dz.maven.stats.dz.services.StatsService;

public class Main {
    public static void main(String[] args) {

        long[] sales = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};
        StatsService service = new StatsService();

        System.out.println("Сумма всех продаж " + service.sumSales(sales));
        System.out.println("Средняя сумма продаж " + service.getAverage(sales));
        System.out.println("Месяц, в котором была минимальная продажа " + service.findMinMonth(sales));
        System.out.println("Месяц, в котором был пик продаж " + service.findPickMonth(sales));
        System.out.println("Количество месяцев, в которых продажи были ниже среднего " + service.salesBelowAverage(sales));
        System.out.println("Количество месяцев, в которых продажи были выше среднего " + service.salesAboveAverage(sales));
    }
}
