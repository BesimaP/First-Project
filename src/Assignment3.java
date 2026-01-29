void main() {
    //Opgave 3.1: Navngiv en alder variabel: age, personAge, userAge

    //Opgave 3.2: Navngiv en pris variabel
    double productprice = 99.99;
    System.out.println(productprice);

    //Opgave 3.3: Navngiv en pris variabel
    boolean hasLoggedIn = true;
    System.out.println(hasLoggedIn);

    //Opgave 3.4:Navngiv en counter
    int studentamount = 0;
    System.out.println(studentamount);

    //Opgave 3.5: Navngiv en String
    String userName = "Anna";
    System.out.println(userName);

    //Opgave 3.6: Find de dårlige navne
    //int a = enkelt bogstav, ikke beskrivende
    //double prc = 99.99; = forkortelse, uklart
    //boolean b = true; = enkelt bogstav, ikke beskrivende
    //String usrnm = "test"; = Uklar
    //int num_students = 30; = Bruger underscore i stedet for camelCase (burde være numStudents eller studentCount)

    //Opgave 3.7: Ret de dårlige navne
    //int x --> int Age = 30;
    //double p = 199.99; --> double price = 199.99;
    //boolean f = false; --> boolean isActive = false;
    //String n = "Anna"; --> String name = "Anna";

    //Opgave 3.8:  camelCase praksis
    //int max_age = 150; --> int maxAge = 150;
    //double product_price = 50.0; --> double productPrice = 50.0;
    //boolean is_logged_in = true; --> boolean isLoggedIn = true;
    //String user_name = "bob"; --> String userName = "bob";

    //Opgave 3.9: For lange navne
    //int theCurrentNumberOfStudentsInTheClass = 25; --> int numberOfStudent = 25;
    //double theTotalPriceIncludingTaxAndShipping = 299.99; --> double totalPrice = 299.99;
    //boolean isTheUserCurrentlyLoggedIntoTheSystem = true; --> boolean isLoggedIn = true;

    //Opgave 3.10: For korte navne
    //int c = 10;	Counter af items	--> int itemsCount = 10;
    //double p = 50;	Pris per item	--> double pricePerItem = 50;
    //boolean f = true;	Er valid        --> boolean isValid = true;

    //Opgave 3.11: Boolean med is prefix
    boolean isEven = true;
    System.out.println(isEven);

    //Opgave 3.12: Boolean med has prefix
    boolean hasPermissionRights = true;
    System.out.println(isEven);

    //Opgave 3.13: Boolean med can prefix
    boolean canEdit = true;
    System.out.println(canEdit);

    /*Opgave 3.14: Multiple boolean scenarios
    //Tracker om password er korrekt    --> boolean isPasswordCorrect = true;
    //Tracker om form har fejl	        --> boolean hasError = false;
    //Tracker om user kan delete	    --> boolean canDelete = true;
    //Tracker om data er loaded         --> boolean canLoaded = true;
    */

    /*Opgave 3.15: Boolean anti-patterns
    boolean isActive = true;
    boolean isOnline = false;
    boolean isValid = true;
    boolean isComplete = false;
     */

    /*Opgave 3.16: Shopping context
    double totalPrice = 0.0;
    int itemCount = 0;
    boolean hasDiscountCode = false;
    double shippingCost = 25.0;
     */

    /*Opgave 3.17: User profile context
    String firstName = "Anna";
    String lastName = "Jensen";
    String email = "anna@example.com";
    int age = 25;
    boolean isProfileComplete = true;
     */

    /*Opgave 3.18: Game context
    int playerScore = 0;
    int playerHealth = 100;
    boolean isPaused = false;
    int currentLevel = 1;
     */

    /*Opgave 3.19: Temperature tracking
    double currentTemperature = 22.5;
    double maxTemperature = 25.0;
    double minTemperature = 18.0;
    boolean isRaining = false;
     */

    /*Opgave 3.20: Bank account context
    double accountBalance = 5000.0;
    double monthlyFee = 25.0;
    boolean isActive = true;
    int transactionCount = 12;
     */

    /*Opgave 3.21: Min and max pattern
    int minAge = 0;
    int maxAge = 150;
    int personAge = 25;
     */

    /*Opgave 3.22: Previous and current pattern
    double previousPrice = 199.99;
    double currentPrice = 149.99;
     */

    /*Opgave 3.23: Start and end pattern
    int startTime = 9;
    int endTime = 17;
     */

    /*Opgave 3.24: First and last pattern
    int firstIndex = 0;
    int lastIndex = 9;
     */

    /*Opgave 3.25: Best/worst pattern
    int firstIndex = 0;
    int lastIndex = 9;
     */

    /*Refleksionsspørgsmål
    1. Beskrivende variabelnavne er vigtige fordi det gør koden lettere at læse og forstå.

    2. CamelCase er en navngivningskonvention, hvor ordene skrives uden mellemrum og hvert nyt ord starter med stort.

    3. I begrænsede kontekster f.eks. som tæller i loops, hvor betydningen er indlysende og variablen bruges kortvarigt.

    4. Boolean-variabler starter ofte med: is, has eller can.
       For at gøre det klart at de repræsenterer en tilstand eller et ja/nej svar.

    5. Forkortelser kan være uklare og misforstås af andre eller en selv. Skaber forvirring.

    6. Man finder balance mellem for kort og for lange navne ved at fokusere på klarhed.

    7. Context hjælper med at vælge gode navne ved at man overvejer kodens sammenhæng.

    8. Variabelnavn er godt, hvis det er beskrivende, letlæseligt og relevant for konteksten.
       Koden bliver lettere at læse for en selv og andre.
     */
}