void main() {
    //Opgave 1.1: Din første varibel
    int myAge = 29;
    System.out.println(myAge);

    //Opgave 1.2: Declaration og initialization separat
    int score;
    score = 100;
    System.out.println(score);

    //Opgave 1.3: Declaration på én linje
    double price = 49.99;
    System.out.println(price);

    //Opgave 1.4: Multiple variables
    int quantity = 5;
    Double pricePerItem = 12.50;
    Boolean inStock = true;
    System.out.println(quantity);
    System.out.println(pricePerItem);
    System.out.println(inStock);

    //Opgave 1.5: Char variable
    char grade = 'A';
    System.out.println(grade);

    //Opgave 1.6: Int operations
    int number = 10;
    System.out.println(number);
    number = 20;
    System.out.println(number);

    //Opgave 1.7: Flere int variabler
    int age = 25;
    int year = 2026;
    int antal = 42;
    System.out.println(age);
    System.out.println(year);
    System.out.println(antal);

    //Opgave 1.8: Updating int
    int counter = 0;
    System.out.println(counter);
    counter = 1;
    System.out.println(counter);
    counter = 6;
    System.out.println(counter);

    //Opgave 1.9: Int med negative tal
    int temperature = -5;
    System.out.println(temperature);
    temperature = 10;
    System.out.println(temperature);

    //Opgave 1.10: Int variabel navngivning
    int studentcount = 28;
    int pageCount = 350;
    int daysInmonth = 30;
    System.out.println(studentcount);
    System.out.println(pageCount);
    System.out.println(daysInmonth);

    //Opgave 1.11: Double operations
    Double pris = 19.99;
    System.out.println(pris);
    pris = 24.99;
    System.out.println(pris);

    //Opgave 1.12: Flere double variabler
    Double height = 1.17;
    Double weight = 68.5;
    Double temperatur = 36.6;
    System.out.println(height);
    System.out.println(weight);
    System.out.println(temperatur);

    //Opgave 1.13: Int to double
    int wholeNumber = 10;
    double decimalNumber = wholeNumber;
    System.out.println(decimalNumber);

    //Opgave 1.14: Double til in (casting)
    double variabel = 19.99;
    int roundedprice = (int) price;
    System.out.println(variabel);
    System.out.println(roundedprice);

    //Opgave 1.15: Precision loss
    double exactValue = 99.99;
    int wholeValue = (int) exactValue;
    System.out.println(exactValue);
    System.out.println(wholeValue);

    //Opgave 1.16: Boolean basic
    boolean isRaining = true;
    System.out.println(isRaining);
    isRaining = false;
    System.out.println(isRaining);

    //Opgave 1.17: Multiple booleans
    boolean hasDiscount = true;
    boolean isPremium = false;
    boolean isActive = true;
    System.out.println(hasDiscount);
    System.out.println(isPremium);
    System.out.println(isActive);

    //Opgave 1.18: Boolean naming
    boolean isStudent = true;
    boolean isOpen = false;
    boolean isCompleted = true;
    System.out.println(isStudent);
    System.out.println(isOpen);
    System.out.println(isCompleted);

    //Opgave 1.19: Boolean toggle
    boolean isEnabled = false;
    System.out.println(isEnabled);
    isEnabled = true;
    System.out.println(isEnabled);
    isEnabled = false;
    System.out.println(isEnabled);

    //Opgave 1.22: Multiple chars
    char gradeA ='A';
    char gradeB = 'B';
    char gradeC ='C';
    System.out.println(gradeA);
    System.out.println(gradeB);
    System.out.println(gradeC);

    //Opgave 1.23: Char symbols
    char star = '*';
    char plus = '+';
    char dollar = '$';
    System.out.println(star);
    System.out.println(plus);
    System.out.println(dollar);

    //Opgave 1.24: Char numbers
    char digit = '5';
    System.out.println(digit);
    digit = '9';
    System.out.println(digit);

    //Opgave 1.25: Char vs String
    char singleLetter = 'A';
    String singleLetterString = "A";
    System.out.println(singleLetter);
    System.out.println(singleLetterString);

    //Opgave 1.26: Working with String
    String name = "Anna";
    System.out.println(name);

    //Opgave 1.27: String reassignment
    String city = "Copenhagen";
    System.out.println(city);
    city = "Aarhus";
    System.out.println(city);

    //Opgave 1.28: Multiple Strings
    String firstName = "Anna";
    String lastName = "Jensen";
    String contry = "Denmark";
    System.out.println(firstName);
    System.out.println(lastName);
    System.out.println(contry);

    //Opgave 1.29: Tom String
    String emptyText = "";
    String greeting = "Hello";
    System.out.println(emptyText);
    System.out.println(greeting);

    //Opgave 1.30: String med tal
    String phoneNumber = "12345678";
    String zipCode = "2100";
    System.out.println(phoneNumber);
    System.out.println(zipCode);

    //Opgave 1.31: String med mellemrum og tegn
    String sentence = "Hello World!";
    String adress = "Main Street 42";
    System.out.println(sentence);
    System.out.println(adress);

    //Opgave 1.32: String length, charAt og indexOf (SVÆÆÆÆÆÆÆR)
    String word = "Hello";
    System.out.println(word.length());
    System.out.println(word.charAt(0));
    System.out.println(word.charAt(4));
    System.out.println(word.indexOf('e'));

    //Opgave 1.33: Working with Arrays (Sneak Peek)
    int[] scores = {100, 85, 92, 78};
    System.out.println(scores[0]);
    System.out.println(scores[2]);

    //Opgave 1.34: String array
    String[] names = {"Anna", "Bo", "Carl"};
    System.out.println(names[0]);
    System.out.println(names[2]);

    //Opgave 1.35: Array length (SVÆÆÆÆÆÆR)
    double [] prices = {19.99, 24.50, 9.95, 14.99, 29.99};
    System.out.println(prices.length);
    System.out.println(prices[0]);
    System.out.println(prices[4]);

    //Opgave 1. Mix Types
    String productName = "Laptop";
    int quantityy = 3;
    double pricee = 7999.96;
    boolean inStockk = true;
    char category = 'E';
    System.out.println(productName);
    System.out.println(quantityy);
    System.out.println(pricee);
    System.out.println(inStockk);
    System.out.println(category);

    //Opgave 1.37: Person data
    String navn = "Maria";
    int agee = 28;
    double heightt = 1.72;
    boolean erStudent = false;
    char bloodtype = ('A');
    System.out.println(navn);
    System.out.println(agee);
    System.out.println(heightt);
    System.out.println(erStudent);
    System.out.println(bloodtype);

    //Opgave 1.38: Spil Karakter
    String characterName = "Knight";
    int health = 100;
    int level = 5;
    double speed = 2.5;
    boolean isAlive = true;
    System.out.println (characterName);
    System.out.println(health);
    System.out.println(level);
    System.out.println(speed);
    System.out.println(isAlive);

    //Opgave 1.39: Vejr data
    String cityy = "Copenhagen";
    double temperaturee = 18.5;
    int humidity = 65;
    boolean isRainingg = false;
    char windDirection = 'N';
    System.out.println(cityy);
    System.out.println(temperaturee);
    System.out.println(humidity);
    System.out.println(isRainingg);
    System.out.println(windDirection);

    //Opgave 1.40: Bog data
    String title = "Java Programming";
    String auther = "James Gosling";
    int pages = 450;
    double priceee = 299.95;
    boolean isAvailable = true;
    System.out.println(title);
    System.out.println(auther);
    System.out.println(pages);
    System.out.println(priceee);
    System.out.println(isAvailable);

    //Spm. 1: Declaration = du opretter variablen. Du fortæller typen og navnet. Initialization = du giver variablen en værdi.
    //Spm. 2: int (heltal), double (decimaltal), boolean (true/false), char (ét tegn), string (tekst), Array
    //Spm. 3: Int til hele tal, double til decimaler
    //Spm. 4: Char er ét tegn og string er tekst
    //Spm. 5: ét udsagen er sand eller falsk
    //Spm. 6: Decimalen bliver fjernet og ikke rundet op/ned.
    //Spm. 7: Koden er nemmere af aflæse, man forstår den bedre senere og andre har mulighed for at forstå og læse den.
    //Spm. 8: array er en liste af værdier af samme type. Når man læser et element med indeks starter man fra 0.
}