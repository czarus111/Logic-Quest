package com.example.myapplication;
import java.util.Random;
public class BooleanAlgebraPuzzle2 {
    String puzzleText1;
    String puzzleText2;
    String puzzleText;
    boolean correctAns;
    Random random = new Random();

    public BooleanAlgebraPuzzle2() {
        String AString = "A";
        String BString = "B";
        String CString = "C";
        int AVal = 0;
        int BVal = 0;
        int CVal = 0;
        boolean A = random.nextBoolean();
        boolean B = random.nextBoolean();
        boolean C = random.nextBoolean();
        if (A)
            AVal = 1;
        if (B)
            BVal = 1;
        if (C)
            CVal = 1;
        boolean negative1 = random.nextBoolean();// big negacja na calosc
        int negative2 = random.nextInt(3);// mala negacja 0- brak 1-po lewej 2-po prawej
        boolean Anegative = random.nextBoolean();
        boolean Bnegative = random.nextBoolean();
        boolean Cnegative = random.nextBoolean();
        int symbol1 = random.nextInt(3); //+ * xor
        int symbol2 = random.nextInt(3);
        String symbol1String = generateSymbol(symbol1);
        String symbol2String = generateSymbol(symbol2);
        //9 kombinacji ze znakami,rozstawienie negacji (A+B+C)' (A+B)'+C A+(B+C)' ((A+B)'+C)' (A+(B+C)')'
        puzzleText1 = "A=" + AVal + " B=" + BVal + " C=" + CVal + ". Ile wynosi ";
        if (Anegative) {
            A = !A;
            AString = "A'";
        }
        if (Bnegative) {
            B = !B;
            BString = "B'";
        }
        if (Cnegative) {
            C = !C;
            CString = "C'";
        }
//defaultowo od lewej do prawej jak mala negacja prawa to najpierw nawias prawy
        correctAns = calculateall(A, B, C, negative2, negative1, symbol1, symbol2);
        if (negative1)
            correctAns = !correctAns;
        puzzleText2=generateText(negative1, negative2, symbol1String, symbol2String, AString, BString, CString);
        puzzleText = puzzleText1 + puzzleText2;
    }


    boolean calculateall(boolean A, boolean B, boolean C, int negative2, boolean negative1, int symbol1, int symbol2) {
        boolean result;
        if (negative2 == 2 ) { //mala prawa negacja - najpierw liczymy B i C
            result = !calculatetwo(B, C, symbol2);
            result = calculatetwo(A, result, symbol1);
        } else if (negative2 == 1) {
            result = !calculatetwo(A, B, symbol1);
            result=calculatetwo(result, C, symbol2);
        } else if (symbol1!=0 && symbol2==0){
            result = calculatetwo(B, C, symbol2);
            result=calculatetwo(result, A, symbol1);
        }
        else{
            result=calculatetwo(A,B,symbol1);
            result=calculatetwo(result,C,symbol2);
        }
        return result;
    }

    public boolean calculatetwo(boolean A, boolean B, int symbol) {
        if (symbol == 0)
            return A && B;
        else if (symbol == 1)
            return A || B;
        else if (symbol == 2)
            return A ^ B;
        else
            return false;
    }

    public String generateText(boolean negative1, int negative2, String symbol1String, String symbol2String, String AString, String BString, String CString) {
        String part1 = "";
        String part2 = "";
        String part3 = "";
        String part4 = "";
        String part5 = "";
        String part6 = "";
        if (negative1) {//big negacja
            part1 = "(";
            part6 = ")'";
        }
        if (negative2 == 1) {//mala lewa negacja
            part2 = "(";
            part3 = ")'";
        }
        if (negative2 == 2) {//mala prawa
            part4 = "(";
            part5 = ")'";
        }
        puzzleText2 = part1 + part2 + AString + symbol1String + part4 + BString + part3 + symbol2String + CString + part5 + part6 + "?";
        return puzzleText2;
    }

    String generateSymbol(int symbol) {
        String symbolString = "-";
        if (symbol == 0) {
            symbolString = "*";
        } else if (symbol == 1) {
            symbolString = "+";
        } else if (symbol == 2) {
            symbolString = "⊕";
        }
        return symbolString;
    }
}