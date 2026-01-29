void main() {
    //Opgave 2.1: Addition - Sammenlægning
    int myMoney = 50;
    int friendmoney = 30;
    int totalMoney = myMoney + friendmoney;
    System.out.println(totalMoney);

    //Opgave 2.2: Subtraction - Penge tilbage
    int wallet = 200;
    int moneySpend = 35;
    int moneyleft = wallet - moneySpend;
    System.out.println(moneyleft);

    //Opgave 2.3: Multiplication - Køb flere
    int pricePerCookie = 12;
    int numberOfCookies = 5;
    int totalcost = pricePerCookie * numberOfCookies;
    System.out.println(totalcost);

    //Opgave 2.4: Division - Dele lige
    int totalPizzaslices = 12;
    int friends = 3;
    int PizzaSlicesPerFriend = totalPizzaslices / friends;
    System.out.println(PizzaSlicesPerFriend);

    //Opgave 2.5: All operators - Restaurant regning
    int burger = 60;
    int fries = 30;
    int drink = 40;
    int totalPrice = burger + fries + drink;
    int paid = 200;
    System.out.println(totalPrice);
    int change = paid - totalPrice;
    System.out.println(change);

    //Opgave 2.6: Integer division problem
    int cookies = 10;
    int people = 3;
    int cookieEach = cookies / people;
    System.out.println(cookieEach);

    //Opgave 2.7: Force decimal division
    int totalScore = 85;
    int amountOftests = 4;
    double result = (double) totalScore / amountOftests;
    System.out.println(result);

    //Opgave 2.8: Split bill fairly
    double totalBill = 235.50;
    int person = 4;
    double perPerson = totalBill / person;
    System.out.println(perPerson);

    //Opgave 2.9: Price per item
    double pack = 49.90;
    int items = 6;
    double pricePerItem = pack / items;
    System.out.println(pricePerItem);

    //Opgave 2.10: Division with object
    int totalSum = 500;
    int kids = 5;
    int eachPays = totalSum / kids;
    System.out.println(eachPays);

    //Opgave 2.11: Find leftovers
    int totalCandy = 23;
    int children = 5;
    int candyPerChild = totalCandy / children;
    int leftover = totalCandy % children;
    System.out.println(candyPerChild);
    System.out.println(leftover);

    //Opgave 2.12: Even or odd (SVÆÆÆÆÆR)
    int variable = 17;
    int remainder = variable % 2;
    if (remainder==0){
        System.out.println("Even");}
    else {
        System.out.println("Odd");
    }

    //Opgave 2.13: Modulo with object
    int pizzaSlice = 15;
    int individuals = 4;
    int pizzaPerIndividuals = pizzaSlice / individuals;
    int pizzaleftovers = pizzaSlice % individuals;
    System.out.println(pizzaPerIndividuals);
    System.out.println(pizzaleftovers);

    //Opgave 2.14: Which turn is it) (SVÆÆÆR)
    int totalTurns = 17;
    int numberOfPlayers = 4;
    int currentPlayer = totalTurns % numberOfPlayers;
    System.out.println("Player " + currentPlayer + "'s turn");

    //Opgave 2.15: Day of week cyckling
    int dayNumber = 25;
    int dayOfWeek = 7;
    int DayInNumbers = dayNumber % dayOfWeek;
    System.out.println(DayInNumbers);

    //Opgave 2.16: Operator Precedence (Rækkefølge)
    int result1 = (5 + 3) * 2;
    int result2 = 5 + 3 * 2;
    System.out.println(result1);
    System.out.println(result2);

    //Opgave 2.17:Clear with parentheses (SVÆÆÆÆR)
    int basicprice = 100;
    int number = 3;
    int discount = 20;
    int total = (basicprice * number) - discount;
    System.out.println(total);

    //Opgave 2.18: Average calculation
    int testresult1 = 80;
    int testresult2 = 90;
    int testresult3 = 85;
    double average = (testresult1 + testresult2 + testresult3) / 3.0;
    System.out.println(average);

    //Opgave 2.19: Complexpression
    int variant1 = 10;
    int variant2 = 5;
    int variant3 = 2;
    int outcome = variant1 + variant2 * variant3 - 4;
    System.out.println(outcome);

    //Opgave 2.20: Percentage calculation
    double value = 200;
    double discount1 = 15;
    double discountprice = value * (discount1 / 100.0);
    double finalPrice = value - discountprice;
    System.out.println(finalPrice);

    //Opgave 2.21: Combine strings
    String name = "Anna";
    String lastname = "Hansen";
    String fullname = name + " " + lastname;
    System.out.println(fullname);

    //Opgave 2.22: String + number
    int Age = 25;
    String message = "You are " + Age + " years old";
    System.out.println(message);

    //Opgave 2.23: Build address
    String adress = "Halfdansgade";
    String Number = "42";
    String city = "Copenhagen";
    String text = adress + " "+ Number + ", " + city;
    System.out.println(text);

    //Opgave 2.24: Watch order of operations
    int a = 5;
    int b = 3;
    System.out.println("Sum:"+ a + b);
    System.out.println("Sum:"+(a + b));

    //Opgave 2.25: TextBuilder object
    StringBuilder sb = new StringBuilder("Hello");
    sb.append(" ");
    sb.append("World");
    System.out.println(sb.toString());

}