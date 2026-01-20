public class Lekcja2 {
    public static void main(String[] args) {
        String string = "text";
        String string2 = new String("text2");
//  TYPY PROSTE: (do testow ==, a przy stringach equal)

        byte b;  // 8bit
        short s; // 16bit
        int i;   // 32bit
        long l;  // 64bit
//  byte, short, int, long - dla peplnych liczb
        float f; // 32bit
        double d;// 64bit
//  float i double dla niepełnych liczb,zmiennoprzecinkowe  (nieprecyzyjny)

        boolean piwo = true;
        boolean wodka = false;

//  || - or
//  && - and
//  ! - przed false to true i odwrotnie

    char c = 'c';
//  char dla znakow, tylko jeden znak

        boolean canEnter = piwo || wodka;
        System.out.println(canEnter);

        System.out.println((int)'a');   // wynik 97 (każdy znak to cyfra gdy "int"

        test1();
        test2();
        test3();
        test4();
//   - test1(); to wywolanie testu

    }
//   Do testow  Lekcja2 - Edit Conf. - VM options - dodac: "-ea"
    private static void test1() {
        // Behavior Privent Development

        //given - dane testowe do testow
        int int1 = 1;
        int int2 = 2;
        int expectedResult = 3;
        //when - to co chce testowac
        int result = int1 + int2;
        //then - to jaki ma byc wynik testu
        assert result == expectedResult;
    }

     private static void test2() {
    //given
        int int1 = 1;
        int int2 = -2;
        int expectedResult = -1;
     //when
        int result = int1 + int2;
     //then
     assert result == expectedResult;

    }
    private static void test3() {
    //given
        byte a = 127;
        byte b = 3;
        int expectedResult = 130;
     //when
        int result = a + b;
     //then
     assert result == expectedResult;
    }

    private static void test4() {
    //given
        String s = "kupa";
        int b = 0;
        String expectedresult = "kupa1";
     //when
        String result = s + b;
     //then
     assert result.equals(expectedresult) : "Error! result " + result + " is not equal to expected: " + expectedresult;
    }
}


