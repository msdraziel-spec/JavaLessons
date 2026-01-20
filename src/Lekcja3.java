public class Lekcja3 {

    public static void main(String[] args) {
// INSTRUKCJE WARUNKOWE

        // == sprawdza równość
        // != Różny
        // >= większy lub równy
        // <= , < , >

        //  || - or
        //  && - and
        //  ! - przed false to true i odwrotnie

        // % - modulo  5%4 wynik 1 bo 4 w 5 mieści się 1 i RESZTA (wynik) to akurat też 1
        // sout(5%4)
        // sout(5%2) wynik 1 liczba 5 nieparzysta, wynik 0 liczba 5 parzysta


        //   PRZYKŁAD 1:


        //   String name = "Ariel5";
        //   if (name.equals("Ariel")){
        //   System.out.println("Tak! To Ariel");
        // } else {
        //    System.out.println("Nie! To nie Ariel");


        //   PRZYKŁAD 2:

//        String name = "Ariel3";
//        if (2 <= 2){
//            System.out.println("true");
//        } else{
//            System.out.println("false");
//        }
        String carBrand = "HONDA";
        int year = 2015;
//        printIfNewHondaFanShouldBuy(carBrand, year);


//        boolean b = shouldNewHondaFanBuy(carBrand= "honda", year= 2017);
//        System.out.println(b);

        // dwie powyższe linijki również można tak zapisać:

//        System.out.println(shouldNewHondaFanBuy(carBrand= "honda", year= 2017));

//     Do przykład 5

//        boolean b = shouldBigHondaFanAndNewToyotaFanBuy(carBrand = "toyota", year = 1999);
//        System.out.println(b);

//    Do Przykład 6

//        System.out.println(isEven(1));
//        System.out.println(isEven(2));
//        System.out.println(isEven(4));
//        System.out.println(isEven(7));

//    Do Przykład 7

//        printDividers(25);

//    Do przykład 8
//
//       System.out.println(is21Here(20, 1));
//
//    Do Przykład 9

        System.out.println(order(2, 2, 3, false));

    }

//    public static void printIfNewHondaFanShouldBuy(String carBrand, int year) {
//
//        // toLowerCase().  - wielkosc wpisanych liter przez klienta nie ma znaczenia
//


//   PRZYKŁAD 3:
//
//        if (carBrand.toLowerCase().equals("honda") && year > 2017) {
//            System.out.println("Should buy");
//        } else
//
//    {
//        System.out.println("Shouldn't buy");
//    }
//}


//    Przykład 4:

//    public static boolean shouldNewHondaFanBuy(String carBrand, int year) {
//
//
//        if (carBrand.toLowerCase().equals("honda") && year > 2017) {
//            return true;
//        } else {
//            return false;
//            TO SAMO NIŻEJ:
//        }
//        return carBrand.toLowerCase().equals("honda") && year > 2017;
//    }
//}


//    Przykład 5:

//    public static boolean shouldBigHondaFanAndNewToyotaFanBuy(String carBrand, int year) {
//        return carBrand.toLowerCase().equals("honda") || carBrand.toLowerCase().equals("toyota") && year > 2016;
//    }
//}


//    Przykład 6:

// Return true if given number is even, otherwise return false

//    public static boolean isEven(int i)
//    {
//        return i % 2==0;
//    }


//     Przykład 7:

//      if given number is dividable by 3 print "{i} is dividable by 3"
//      if given number is dividable by 4 print "{i} is dividable by 4"
//      if given number is dividable by 5 print "{i} is dividable by 5"
//      if given number is dividable by 9 print "{i} is dividable by 9"

//      otherwise print "{i} is not dividable by 3/4/5/9"

//    public static void printDividers(int i) {
//        if (i % 3 == 0) {
//            System.out.println(i + " is dividable by 3");
//        }
//        if (i % 4 == 0) {
//            System.out.println(i + " is dividable by 4");
//        }
//        if (i % 5 == 0) {
//            System.out.println(i + " is dividable by 5");
//        }
//        if (i % 9 == 0) {
//            System.out.println(i + " is dividable by 9");
//        }
//        if (i % 3 != 0 &&
//                i % 4 != 0 &&
//                i % 5 != 0 &&
//                i % 9 != 0
//        ) {
//            System.out.println(i + " is not dividable by 3");
//
//        }
//    }
//}


//      PRZYKŁAD 8:

    //  return true if any of parameters is equal to 21
    //  or if sum is equal to 21
    //  or if difference is equal to 21
    //  otherwise return false

//    public static boolean is21Here(int a, int b) {
//        if (a == 21 || b == 21) {
//            return true;
//        }
//        if (a + b == 21) {
//            return true;
//        }
//        if (a - b == 21 || b - a == 21) { // ewentualnie if (Math.abs(a-b) == 21)
//            return true;
//        } else {
//
//            return false;
//        }
//    }
//}


//      to samo zadanie w jednej linijce:


//    public static boolean is21Here(int a, int b) {
//        return (a == 21 || b == 21 || Math.abs(a + b) == 21 || Math.abs(a - b) == 21);
//    }
//}


//         PRZYKŁAD 9:

//   return true if parameters are in ascemding order (a<b<c)
//   if equalAllowed is true parameters can be equal (a<=b<=c)
//   otherwise return false

//    public static boolean order(int a, int b, int c, boolean equalAllowed) {
//        if (a < b && b < c) {
//            return true;
//        }
//        if (a <= b && b <= c && equalAllowed) {
//            return true;
//        } else {
//            return false;
//        }
//    }
//}

//
//      to samo zadanie w jednej linijce:

    public static boolean order(int a, int b, int c, boolean equalAllowed) {
        return ((a < b && b < c) || (a <= b && b <= c && equalAllowed));
    }
}
