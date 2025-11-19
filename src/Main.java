public class Main {
    public static void main(String[] args) {

        System.out.println("Task 1");

        int x = 33169;
        byte y = 69;
        short z = 31069;
        long a = 2500069;
        float b = 2.69f;
        double c = 1.06969;

        System.out.println("Значение переменной x с типом int равно " + x);
        System.out.println("Значение переменной y с типом byte равно " + y);
        System.out.println("Значение переменной z с типом short равно " + z);
        System.out.println("Значение переменной a с типом long равно " + a);
        System.out.println("Значение переменной b с типом float равно " + b);
        System.out.println("Значение переменной c с типом double равно " + c + "\n");

        System.out.println("Task 2");

        double x1 = 27.12;
        long y1 = 987678965549L;
        double z1 = 2.786;
        int a1 = 569;
        short b1 = -159;
        int c1 = 27897;
        byte d1 = 67;

        System.out.println(x1);
        System.out.println(y1);
        System.out.println(z1);
        System.out.println(a1);
        System.out.println(b1);
        System.out.println(c1);
        System.out.println(d1 + "\n");

        System.out.println("Task 3");

        byte teacher1 = 23;
        byte teacher2 = 27;
        byte teacher3 = 30;

        int teachers = 480;
        int sheetPapers = teachers / (teacher1 + teacher2 + teacher3);
        System.out.println("На каждого ученика рассчитано " + sheetPapers + " листов бумаги\n");

        System.out.println("Task 4");

        byte bottlesMakingOneMinute = 16 / 2;
        int bottlesMakingTwentyMinutes = bottlesMakingOneMinute * 20;
        int bottlesMakingOneDay = bottlesMakingOneMinute * 1440;
        int bottlesMakingThreeDay = bottlesMakingOneDay * 3;
        int bottlesMakingOneMonthe = bottlesMakingOneDay * 30;

        System.out.println("За 20 минут машина произвела " + bottlesMakingTwentyMinutes + " штук бутылок");
        System.out.println("За сутки машина произвела " + bottlesMakingOneDay + " штук бутылок");
        System.out.println("За три дня машина произвела " + bottlesMakingThreeDay + " штук бутылок");
        System.out.println("За месяц машина произвела " +  bottlesMakingOneMonthe + " штук бутылок\n");

        System.out.println("Task 5");

        byte allCans = 120;
        byte whitePaint = 2;
        byte brownPaint = 4;

        int cansForClasses = whitePaint + brownPaint;
        int countClasses = allCans / cansForClasses;

        int whiteCans = whitePaint * countClasses;
        int brownCans = brownPaint * countClasses;

        System.out.println("В школе, где " + countClasses + " классов, нужно " + whiteCans +
                " банок белой краски и " + brownCans + " банок коричневой краски\n");

        System.out.println("Task 6");

        double oneBananWeight = 80;
        int allBanans = 5;
        double totalWeightBanans = oneBananWeight * allBanans;

        int oneMilkWeight = 105;
        double allMilk = 2;
        double totalWeightMilk = oneMilkWeight * allMilk;

        int iceCreamWeight = 100;
        int allIceCream = 2;
        double totakWeightIceCream = iceCreamWeight *  allIceCream;

        int oneAggWeight = 70;
        int allAggs = 4;
        double totalWeightAggs = oneAggWeight * allAggs;

        double breakFast =  totalWeightBanans + totalWeightMilk + totakWeightIceCream + totalWeightAggs;
        double breakFast2 = breakFast / 1000;
        System.out.println("Спортзавтрак составляет - " + breakFast + " гр." +
                "или " + breakFast2 + " кг.\n");

        System.out.println("Task 7");

        int needWeight = 7;
        int weight1 = 250;
        int weight2 = 500;

        int needWeightKg = needWeight * 1000;

        int needWeight17 = needWeightKg / weight1;
        int needWeight27 = needWeightKg / weight2;

        int onAverageWeight = (needWeight17 + needWeight27) / 2;
        System.out.println(onAverageWeight + " день может потребоваться дней в среднем, " +
                "чтобы добиться результата похудения\n");

        System.out.println("Task 8");

        double mashaZp = 67760;
        double denisZp = 83690;
        double krisZp = 76230;

        double newMashaZp = mashaZp * 1.10;
        double newDenisZp = denisZp * 1.10;
        double newKrisZp = krisZp * 1.10;

        double newMashaZpYear = newMashaZp * 12;
        double newDenisZpYear = newDenisZp * 12;
        double newKrisZpYear = newKrisZp * 12;

        double differenceMashaZp = newMashaZp - mashaZp;
        double differenceDenisZp = newDenisZp - denisZp;
        double differenceKrisZp = newDenisZp - krisZp;

        System.out.printf("Маша теперь получает " + newMashaZpYear + " рублей. Годовой доход вырос на "
                + differenceMashaZp + " рублей\n");
        System.out.printf("Денис теперь получает " + newDenisZpYear + " рублей. Годовой доход вырос на "
                + differenceDenisZp + " рублей\n");
        System.out.printf("Крис теперь получает " + newKrisZpYear + " рублей. Годовой доход вырос на "
                + differenceKrisZp + " рублей");
        }
    }