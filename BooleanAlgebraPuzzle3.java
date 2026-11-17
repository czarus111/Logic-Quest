package com.example.myapplication;
import java.util.Random;
public class BooleanAlgebraPuzzle3 {
    Random random = new Random();
    boolean result = false;
    String puzzleText1;
    String puzzleText2;
    String puzzleText;
    //4 zmienne A x B x C x D - 3 symbole 4 zmeinne
    public BooleanAlgebraPuzzle3() {
        String AString = "A";
        String BString = "B";
        String CString = "C";
        String DString = "D";

        int AVal = 0;
        int BVal = 0;
        int CVal = 0;
        int DVal = 0;
        boolean A = random.nextBoolean();
        boolean B = random.nextBoolean();
        boolean C = random.nextBoolean();
        boolean D = random.nextBoolean();
        if (A)
            AVal = 1;
        if (B)
            BVal = 1;
        if (C)
            CVal = 1;
        if (D)
            DVal = 1;
        puzzleText1 = "A=" + AVal + " B=" + BVal + " C=" + CVal + " D=" + DVal + ". Ile wynosi ";
        boolean Anegative = random.nextBoolean();
        boolean Bnegative = random.nextBoolean();
        boolean Cnegative = random.nextBoolean();
        boolean Dnegative = random.nextBoolean();
        int symbol1 = random.nextInt(3);
        int symbol2 = random.nextInt(3);
        int symbol3 = random.nextInt(3);
        String symbol1String = generateSymbol(symbol1);
        String symbol2String = generateSymbol(symbol2);
        String symbol3String = generateSymbol(symbol3);
        boolean negative1 = random.nextBoolean();
        int negative2 = random.nextInt(6);
        // (AxB)x(CxD) Ax(BxC)xD (AxBxC)xD Ax(BxCxD) (AxB)xCxD AxBx(CxD) - 6 roznych rozstawow negacji+big negacaj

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
        if (Dnegative) {
            D = !D;
            DString = "D'";
        }
        switch (negative2) {
            case 0: {// (AxB)x(CxD)
                boolean result1 = !calculatetwo(A, B, symbol1);
                boolean result2 = !calculatetwo(C, D, symbol3);
                result = calculatetwo(result1, result2, symbol2);
                if (negative1)
                    puzzleText2 = "(("+AString + symbol1String + BString+")'" + symbol2String + "("+CString + symbol3String + DString+")')'?";
                else
                    puzzleText2 = "("+AString + symbol1String + BString+")'" + symbol2String + "("+CString + symbol3String + DString+")'?";

                break;
            }
            case 1: { //Ax(BxC)xD
                boolean result1 = !calculatetwo(B, C, symbol2);
                result = calculatethree(A, result1, D, symbol1, symbol3);
                if (negative1)
                    puzzleText2 = "("+AString + symbol1String + "("+BString + symbol2String + CString+")'" + symbol3String + DString+")'?";
                else
                    puzzleText2 = AString + symbol1String + "("+BString+ symbol2String + CString+")'" + symbol3String + DString+"?";
                break;
            }
            case 2: {//(AxBxC)xD
                boolean result1 = !calculatethree(A, B, C, symbol1, symbol2);
                result = calculatetwo(result1, D, symbol3);
                if (negative1)
                    puzzleText2 = "(("+AString + symbol1String + BString + symbol2String + CString+")'" + symbol3String + DString+")'?";
                else
                    puzzleText2 = "("+AString + symbol1String + BString + symbol2String + CString+")'" + symbol3String + DString+"?";
                break;
            }
            case 3: {//Ax(BxCxD)
                boolean result1 = !calculatethree(B, C, D, symbol2, symbol3);
                result = calculatetwo(A, result1, symbol1);
                if (negative1)
                    puzzleText2 = "("+AString + symbol1String+"(" + BString + symbol2String + CString + symbol3String + DString+")')'?";
                else
                    puzzleText2 = AString + symbol1String + "("+BString + symbol2String + CString + symbol3String + DString+")'?";

                break;
            }
            case 4: {//(AxB)xCxD
                boolean result1 = !calculatetwo(A, B, symbol1);
                result = calculatethree(result1, C, D, symbol2, symbol3);
                if (negative1)
                    puzzleText2 = "(("+AString + symbol1String + BString +")'" + symbol2String + CString + symbol3String + DString+")'?";
                else
                    puzzleText2 = "("+AString + symbol1String + BString +")'" + symbol2String + CString + symbol3String + DString+"?";
                break;
            }
            case 5: {//AxBx(CxD)
                boolean result1 = !calculatetwo(C, D, symbol3);
                result = calculatethree(A, B, result1, symbol1, symbol2);
                if (negative1)
                    puzzleText2 = "("+AString + symbol1String + BString + symbol2String + "("+CString + symbol3String + DString+")')'?";
                else
                    puzzleText2 = AString + symbol1String + BString + symbol2String + "("+CString+  symbol3String + DString+")'?";

                break;
            }
        }
        puzzleText = puzzleText1 + puzzleText2;
        if(negative1)
            result=!result;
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
    public boolean calculatethree(boolean A, boolean B, boolean C, int symbol1, int symbol2){
    if (symbol2==0) {
        boolean result1 = calculatetwo(B, C, symbol2);
        boolean result = calculatetwo(A, result1, symbol1);
        return result;
    }
    else {
        boolean result1= calculatetwo(A,B,symbol1);
        boolean result = calculatetwo(result1,C,symbol2);
        return result;
    }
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