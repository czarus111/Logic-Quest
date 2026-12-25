package com.example.myapplication;
import java.util.Random;
public class BooleanAlgebraPuzzle1 {
    String puzzleText1;
    String puzzleText2;
    String puzzleText;
    int correctAns;
    int userAns;
    Random random = new Random();

    public BooleanAlgebraPuzzle1() {
        int AVal=0;
        int BVal=0;

        boolean A = random.nextBoolean();
        boolean B = random.nextBoolean();
        if (A)
            AVal=1;
        if (B)
            BVal=1;

        String AString="A";
        String BString="B";
        int pattern = random.nextInt(3);
        boolean negative = random.nextBoolean();
        boolean Anegative = random.nextBoolean();
        boolean Bnegative = random.nextBoolean();
        puzzleText1 = "A=" + AVal + " B=" + BVal + ". Ile wynosi ";
        if (Anegative) {
            A = !A;
            AString = "A'";
        }

        if (Bnegative) {
            B = !B;
            BString = "B'";
        }

        if (pattern == 0) {
            if (negative) {
                puzzleText2 = "(" + AString + "+" + BString + ")'";
                if (A || B)
                    correctAns = 0;
                else
                    correctAns = 1;
            } else {
                puzzleText2 = AString + "+" + BString;
                if (A || B)
                    correctAns = 1;
                else
                    correctAns = 0;

            }
        }
        if (pattern == 1) {
            if (negative) {
                puzzleText2 = "(" + AString + "*" + BString + ")'";
                if (A && B)
                    correctAns = 0;
                else
                    correctAns = 1;
            } else {
                puzzleText2 = AString + "*" + BString;
                if (A && B)
                    correctAns = 1;
                else
                    correctAns = 0;

            }
        }
        if (pattern == 2) {
            if (negative) {
                puzzleText2 = "(" + AString + "⊕" + BString + ")'";
                if ((A && !B) || (!A && B))
                    correctAns = 0;
                else
                    correctAns = 1;
            } else {
                puzzleText2 =  AString + "⊕" + BString ;
                if ((A && !B) || (!A && B))
                    correctAns = 1;
                else
                    correctAns = 0;

            }
        }
        puzzleText = puzzleText1 + puzzleText2;
    }
//    public boolean checkAnswer(int userAnswer){
//        if(userAns==correctAns){
//            return true;
//        }
//        else{
//            return false;
//        }
//   }
}
