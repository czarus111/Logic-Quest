package com.example.myapplication;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class DragGatePuzzle {

    public enum Gates {
        AND,
        NAND,
        OR,
        XOR,
        NOR,
        XNOR
    }

    public static class PuzzleData {
        public final int imageResId;
        public final int expectedOutput;
        public final Gates correctGate;

        public PuzzleData(int imageResId, int expectedOutput, Gates correctGate) {
            this.imageResId = imageResId;
            this.expectedOutput = expectedOutput;
            this.correctGate = correctGate;
        }
    }

    private static final PuzzleData[] PUZZLES = {
            new PuzzleData(R.drawable.zagadka_1_output0_xor,   0, Gates.XOR),
            new PuzzleData(R.drawable.zagadka2_output0_nand,   0, Gates.NAND),
            new PuzzleData(R.drawable.zagadka3_output0_xnor,   0, Gates.XNOR),
            new PuzzleData(R.drawable.zagadka4_output1_xor,    1, Gates.XOR),
            new PuzzleData(R.drawable.zagadka5_output1_and,    1, Gates.AND),
            new PuzzleData(R.drawable.zagadka6_output1_xnor,   1, Gates.XNOR),
            new PuzzleData(R.drawable.zagadka7_output0_nor,    0, Gates.NOR),
            new PuzzleData(R.drawable.zagadka8_output0_xnor,   0, Gates.XNOR),
            new PuzzleData(R.drawable.zagadka9_output0_or,     0, Gates.OR),
            new PuzzleData(R.drawable.zagadka10_output1_or,    1, Gates.OR)
    };

    public final int imageResId;
    public final int expectedOutput;
    public final Gates correctGate;
    public final String puzzleText;
    public final List<Gates> answers;

    public DragGatePuzzle() {
        Random random = new Random();
        PuzzleData selected = PUZZLES[random.nextInt(PUZZLES.length)];

        this.imageResId = selected.imageResId;
        this.expectedOutput = selected.expectedOutput;
        this.correctGate = selected.correctGate;
        this.puzzleText = "Uzupełnij brakującą bramkę. Wyjście układu = " + expectedOutput;

        ArrayList<Gates> wrongPool = new ArrayList<>(Arrays.asList(Gates.values()));
        removeCorrect(wrongPool, correctGate);
        Collections.shuffle(wrongPool, random);

        this.answers = new ArrayList<>();
        this.answers.add(correctGate);
        for (int i = 0; i < 3; i++) {
            this.answers.add(wrongPool.get(i));
        }
        Collections.shuffle(this.answers, random);
    }

    private void removeCorrect(ArrayList<Gates> gates, Gates correctGate) {
        gates.remove(correctGate);
    }

    public boolean checkAnswer(Gates chosenGate) {
        return chosenGate == correctGate;
    }

    public boolean checkAnswerByIndex(int index) {
        if (index < 0 || index >= answers.size()) {
            return false;
        }
        return answers.get(index) == correctGate;
    }
}