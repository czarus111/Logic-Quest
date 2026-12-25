package com.example.myapplication;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Random;

public class MainActivity extends AppCompatActivity {
    private boolean gameOver = false;
    private int targetInteractX;
    private int targetInteractY;
    private int targetInteractType;
    private LinearLayout dialogueContainer;
    private TextView tvDialogueName;
    private TextView tvDialogueText;
    private LinearLayout tvChest;
    private EditText tvChestInput;
    private Npc activeNpc = null;
    private int dialogueStep;
    private Chest activeChest = null;
    private GameView gameView;
    private Map map;
    private Player player;
    private Controls controls;
    private LinearLayout battleInput;
    Random random = new Random();

    private Button btnInteract;
    private Button btnPause;
    private Button btnConfirm;
    private Button btnRun;
    private Button btnAttack;
    private Button btnItem;
    private Button btnAns1;
    private Button btnAns2;
    private LinearLayout combatMenu;
    private LinearLayout partySlot2, partySlot3, partySlot4;
    private TextView tvP1Name, tvP1Lvl, tvP1Hp;
    private TextView tvP2Name, tvP3Name, tvP4Name;
    private Enemy activeEnemy = null;
    private BooleanAlgebraPuzzle1 activeBoolPuzzle = null;
    private int battleTurn = 0;
    private Boolean BFON = false;// boss fight on
    private ImageView ivPuzzleImage;
    private LinearLayout dragGateInput;
    private Button btnGate0, btnGate1, btnGate2, btnGate3;
    private DragGatePuzzle activeDragPuzzle = null;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        map = new Map();
        player = new Player("hero", 5, 5, 100);//imie do wpisanie przez gracza ma byc
        controls = new Controls(player, map);

        ivPuzzleImage = findViewById(R.id.ivPuzzleImage);
        dragGateInput = findViewById(R.id.dragGateInput);
        btnGate0 = findViewById(R.id.btnGate0);
        btnGate1 = findViewById(R.id.btnGate1);
        btnGate2 = findViewById(R.id.btnGate2);
        btnGate3 = findViewById(R.id.btnGate3);

        btnGate0.setOnClickListener(v -> handleDragGateAnswer(0));
        btnGate1.setOnClickListener(v -> handleDragGateAnswer(1));
        btnGate2.setOnClickListener(v -> handleDragGateAnswer(2));
        btnGate3.setOnClickListener(v -> handleDragGateAnswer(3));
        gameView = findViewById(R.id.gameView);
        gameView.setGameData(map, player);
        dialogueContainer = findViewById(R.id.dialogueContainer);
        tvDialogueName = findViewById(R.id.tvDialogueName);
        tvDialogueText = findViewById(R.id.tvDialogueText);
        tvChest = findViewById(R.id.tvChest);
        tvChestInput = findViewById(R.id.tvChestInput);
        btnConfirm = findViewById(R.id.btnConfirm);
        btnRun = findViewById(R.id.btnRun);
        btnAttack = findViewById(R.id.btnAttack);
        btnItem = findViewById(R.id.btnItem);
        btnAns1 = findViewById(R.id.btnAns1);
        btnAns2 = findViewById(R.id.btnAns2);
        combatMenu = findViewById(R.id.combatMenu);
        battleInput = findViewById(R.id.battleInput);
        tvP2Name = findViewById(R.id.tvP2Name);
        tvP3Name = findViewById(R.id.tvP3Name);
        tvP4Name = findViewById(R.id.tvP4Name);
        btnPause = findViewById(R.id.btnPause);
        btnInteract = findViewById(R.id.btnInteract);
        tvP1Name = findViewById(R.id.tvP1Name);
        tvP1Lvl = findViewById(R.id.tvP1Lvl);
        tvP1Hp = findViewById(R.id.tvP1Hp);

        partySlot2 = findViewById(R.id.partySlot2);
        partySlot3 = findViewById(R.id.partySlot3);
        partySlot4 = findViewById(R.id.partySlot4);

        updatePartyUI();
        updateInteractButton();

        btnPause.setOnClickListener(v -> {
        });
        btnInteract.setOnClickListener(v -> {
            if (targetInteractType == 6) {
                player.currentHP = player.maxHP;
                updatePartyUI();
                tvDialogueName.setVisibility(View.GONE);
                tvDialogueText.setText("HP przywrócone!");
                dialogueContainer.setVisibility(View.VISIBLE);
                tvChest.setVisibility(View.GONE);
            } else if (targetInteractType == 5) {
                Npc npc = map.getNpcAt(map.getCurrentRoomIndex(), targetInteractX, targetInteractY);
                if (npc != null) {
                    tvDialogueName.setVisibility(View.VISIBLE);
                    tvDialogueName.setText(npc.name);
                    tvDialogueText.setText(npc.message1);
                    dialogueContainer.setVisibility(View.VISIBLE);
                    activeNpc = npc;
                    dialogueStep = 1;
                }
            } else if (targetInteractType == 3) {
                Chest chest = map.getChestAt(map.getCurrentRoomIndex(), targetInteractX, targetInteractY);
                if (chest != null) {
                    tvDialogueName.setVisibility(View.GONE);
                    dialogueContainer.setVisibility(View.VISIBLE);
                    if (chest.isLocked) {
                        activeChest = chest;
                        tvDialogueText.setText(chest.puzzle.puzzleText);
                        tvChest.setVisibility(View.VISIBLE);
                    } else {
                        tvDialogueText.setText("Skrzynia jest już otwarta!");
                        tvChest.setVisibility(View.GONE);
                        activeChest = null;
                    }
                }
            }

        });

        Button btnUp = findViewById(R.id.btnUp);
        Button btnDown = findViewById(R.id.btnDown);
        Button btnLeft = findViewById(R.id.btnLeft);
        Button btnRight = findViewById(R.id.btnRight);

        btnUp.setOnClickListener(v -> handleMove(controls.moveUp()));
        btnDown.setOnClickListener(v -> handleMove(controls.moveDown()));
        btnLeft.setOnClickListener(v -> handleMove(controls.moveLeft()));
        btnRight.setOnClickListener(v -> handleMove(controls.moveRight()));

        btnRun.setOnClickListener(v -> {
            if (checkEscape() && !BFON) {
                tvDialogueText.setText(player.name + " ucieka!");
                combatMenu.setVisibility(View.GONE);
                battleTurn = 4;
            } else if (BFON) {
                tvDialogueText.setText("Nie można uciec z tej walki!");
                combatMenu.setVisibility(View.GONE);
                player.currentHP -= activeEnemy.ATK;
                tvDialogueText.setText("Nie można uciec z tej walki! " + activeEnemy.name + " zadał " + activeEnemy.ATK + " obrażeń " + player.name + "!");
                updatePartyUI();
                battleTurn = 2;
            } else {
                combatMenu.setVisibility(View.GONE);
                player.currentHP -= activeEnemy.ATK;
                tvDialogueText.setText("Ucieczka nieudana! " + activeEnemy.name + " zadał " + activeEnemy.ATK + " obrażeń " + player.name + "!");
                updatePartyUI();
                battleTurn = 2;
            }
        });
        btnAttack.setOnClickListener(v -> {
            combatMenu.setVisibility(View.GONE);
            if (BFON) {
                activeDragPuzzle = new DragGatePuzzle();
                ivPuzzleImage.setImageResource(activeDragPuzzle.imageResId);
                ivPuzzleImage.setVisibility(View.VISIBLE);
                tvDialogueText.setText(activeDragPuzzle.puzzleText);

                btnGate0.setText(activeDragPuzzle.answers.get(0).name());
                btnGate1.setText(activeDragPuzzle.answers.get(1).name());
                btnGate2.setText(activeDragPuzzle.answers.get(2).name());
                btnGate3.setText(activeDragPuzzle.answers.get(3).name());
                dragGateInput.setVisibility(View.VISIBLE);
            } else {
                activeBoolPuzzle = new BooleanAlgebraPuzzle1();
                tvDialogueText.setText(activeBoolPuzzle.puzzleText);
                battleInput.setVisibility(View.VISIBLE);
            }
        });
        btnItem.setOnClickListener(v -> {
            if (player.beerCount > 0) {
                player.currentHP += 20;
                if (player.currentHP > player.maxHP) {
                    player.currentHP = player.maxHP;
                }
                player.beerCount--;
                updatePartyUI();
                combatMenu.setVisibility(View.GONE);
                tvDialogueText.setText(player.name + " wypił piwo! Przywrócono 20HP!");
                battleTurn = 2;

            } else {
                tvDialogueText.setText(player.name + " nie ma piwa!");
            }
        });
        btnAns1.setOnClickListener(v -> {
            handleBattleAnswer(0);
        });
        btnAns2.setOnClickListener(v -> {
            handleBattleAnswer(1);


        });
        dialogueContainer.setOnClickListener(v -> {

            if (activeChest != null) {
                return;
            }
            if (activeNpc != null) {
                if (activeNpc.name.equals("student Libed") && player.hasMagicBeer) {
                    player.hasMagicBeer = false;
                    player.hasKey1 = true;
                    activeNpc.message5 = "Masz piwo??? cos tam cos tam";
                    //activeNpc.message6="jakis tekst";
                }
                dialogueStep++;
                String nextMsg = "-";
                if (dialogueStep == 2) {
                    nextMsg = activeNpc.message2;
                } else if (dialogueStep == 3) {
                    nextMsg = activeNpc.message3;
                } else if (dialogueStep == 4) {
                    nextMsg = activeNpc.message4;
                } else if (dialogueStep == 5) {
                    nextMsg = activeNpc.message5;
                } else if (dialogueStep == 6) {
                    nextMsg = activeNpc.message6;
                }
                if (nextMsg != null && !nextMsg.equals("-")) {
                    tvDialogueText.setText(nextMsg);
                    return;
                }

                if (activeNpc.name.equals("kot Gabrys pg") && !activeNpc.hasJoined) {
                    Npc npcToRecruit = activeNpc;
                    activeNpc = null;
                    recruit(npcToRecruit, 25, 15, 2);
                    return;
                }

                if (activeNpc.name.equals("student Libed") && player.hasKey1 && !activeNpc.hasJoined) {
                    Npc npcToRecruit = activeNpc;
                    activeNpc = null;
                    recruit(npcToRecruit, 20, 20, 3);
                    return;
                }

                if (activeNpc.isBoss && activeNpc.name.equals("Boss 1")) {
                    activeNpc = null;
                    BFON = true;
                    Enemy boss1 = new Enemy("Boss 1", 100, 100, 20, 100);
                    startBattle(boss1);
                    return;
                }

                activeNpc = null;
            }

            if (activeEnemy != null) {
                if (battleTurn == 2) {
                    combatMenu.setVisibility(View.VISIBLE);
                    tvDialogueText.setText("Co robisz?");
                    battleTurn = 3;
                    return;
                }
                if (battleTurn == 3) {
                    return;
                }
                if (battleTurn == 5) {
                    tvDialogueText.setText(player.name + " pokonał " + activeEnemy.name + "!");
                    battleTurn = 4;
                    return;
                }
                if (battleTurn == 4) {
                    activeEnemy = null;
                    BFON = false;
                    ivPuzzleImage.setVisibility(View.GONE);
                    dragGateInput.setVisibility(View.GONE);
                }
            }
            dialogueContainer.setVisibility(View.GONE);
        });

        btnConfirm.setOnClickListener(v -> {
            String answer = tvChestInput.getText().toString().trim();
            if (activeChest.puzzle.checkAnswer(answer)) {
                activeChest.isLocked = false;
                if (activeChest.reward.equals("piwo")) {
                    player.beerCount++;
                } else if (activeChest.reward.equals("magiczne piwo")) {
                    player.hasMagicBeer = true;
                }
                tvDialogueText.setText(player.name + " znalazł w skrzyni " + activeChest.reward);
                activeChest = null;
                tvChestInput.setText("");
                tvChest.setVisibility(View.GONE);
            } else {
                tvChestInput.setText("");
                tvDialogueText.setText("Niepoprawny kod!");
                tvChest.setVisibility(View.GONE);
                activeChest = null;
            }
        });
    }

    private void handleMove(boolean moved) {
        if (dialogueContainer.getVisibility() == View.VISIBLE) {
            return;
        }
        if (moved) {
            gameView.invalidate();
            updateInteractButton();
            if (controls.RET) {
                startBattle(Enemy.getEnemy());
            }
        }
    }

    private void updatePartyUI() {
        tvP1Name.setText(player.name);
        tvP1Lvl.setText("LVL " + player.lvl);
        tvP1Hp.setText("HP: " + player.currentHP + "/" + player.maxHP);
    }

    private void updateInteractButton() {
        int px = player.getX();
        int py = player.getY();

        int[][] directions = {
                {0, -1}, // gora
                {0, 1},  // dol
                {-1, 0}, // lewo
                {1, 0}   // prawo
        };
        boolean foundChest = false;
        boolean foundNpc = false;
        boolean foundRestSpot = false;

        for (int[] dir : directions) {
            int checkX = px + dir[0];
            int checkY = py + dir[1];

            if (checkY >= 0 && checkY < map.getCurrentRoomHeight()
                    && checkX >= 0 && checkX < map.getCurrentRoomWidth()) {
                int tile = map.getTileType(checkX, checkY);
                if (tile == 3) {
                    foundChest = true;
                    targetInteractX = checkX;
                    targetInteractY = checkY;
                    targetInteractType = 3;
                } else if (tile == 5) {
                    foundNpc = true;
                    targetInteractX = checkX;
                    targetInteractY = checkY;
                    targetInteractType = 5;
                } else if (tile == 6) {
                    foundRestSpot = true;
                    targetInteractX = checkX;
                    targetInteractY = checkY;
                    targetInteractType = 6;

                }
            }
        }

        if (foundNpc) {
            btnInteract.setText("Rozmawiaj");
            btnInteract.setVisibility(View.VISIBLE);
        } else if (foundChest) {
            btnInteract.setText("Otwórz");
            btnInteract.setVisibility(View.VISIBLE);
        } else if (foundRestSpot) {
            btnInteract.setText("Przywróć HP");
            btnInteract.setVisibility(View.VISIBLE);
        } else {
            btnInteract.setText("");
            btnInteract.setVisibility(View.INVISIBLE);
        }

    }

    public void startBattle(Enemy enemy) {//battleturn 1- nazwa przeciwnika, 2- co bys zrobil (PDK) 3- menu walki, 4-koniec walki
        ivPuzzleImage.setVisibility(View.GONE);
        dragGateInput.setVisibility(View.GONE);
        this.activeEnemy = enemy;
        battleTurn = 1;
        if (battleTurn == 1) {
            tvDialogueText.setText("Pojawia się " + activeEnemy.name + "!");
            battleTurn = 2;
        }
        this.activeEnemy = enemy;
        tvDialogueName.setVisibility(View.GONE);
        tvChest.setVisibility(View.GONE);
        combatMenu.setVisibility(View.GONE);
        battleInput.setVisibility(View.GONE);
        dialogueContainer.setVisibility(View.VISIBLE);
    }

    private boolean checkEscape() {
        int chance = random.nextInt(100);
        if (chance < 50) {
            return true;
        } else {
            return false;
        }
    }

    private void handleBattleAnswer(int chosenAns) {
        battleInput.setVisibility(View.GONE);
        if (chosenAns == activeBoolPuzzle.correctAns) {
            activeEnemy.currentHp -= player.ATK;
            tvDialogueText.setText(player.name + " zadał " + player.ATK + " obrażeń " + activeEnemy.name + "!");
            if (activeEnemy.currentHp <= 0) {
                battleTurn = 5;
            } else {
                battleTurn = 2;
            }
        } else {
            player.currentHP -= activeEnemy.ATK;
            tvDialogueText.setText("Błąd! " + activeEnemy.name + " zadał " + activeEnemy.ATK + " obrażeń " + player.name + "!");
            updatePartyUI();
            if (checkGO()) {
                battleTurn = 4;
            } else {
                battleTurn = 2;
            }
        }
    }

    private boolean checkGO() {//check game over
        if (player.currentHP <= 0) {
            gameOver = true;
            return true;
        }
        return false;
    }

    public void recruit(Npc npc, int bonusHP, int bonusATK, int slotNumber) {
        if (npc.hasJoined) {
            return;
        }
        player.maxHP += bonusHP;
        player.ATK += bonusATK;
        updatePartyUI();

        if (slotNumber == 2) {
            tvP2Name.setText(npc.name);
            partySlot2.setVisibility(View.VISIBLE);
        } else if (slotNumber == 3) {
            tvP3Name.setText(npc.name);
            partySlot3.setVisibility(View.VISIBLE);
        } else if (slotNumber == 4) {
            tvP4Name.setText(npc.name);
            partySlot4.setVisibility(View.VISIBLE);
        }
        npc.hasJoined = true;
        tvDialogueName.setVisibility(View.GONE);
        dialogueContainer.setVisibility(View.VISIBLE);
        tvDialogueText.setText(npc.name + " dołącza do drużyny! Maksymalne HP i ATK zostały zwiększone!");
    }

    private void handleDragGateAnswer(int index) {
        dragGateInput.setVisibility(View.GONE);
        ivPuzzleImage.setVisibility(View.GONE);

        if (activeDragPuzzle.checkAnswerByIndex(index)) {
            activeEnemy.currentHp -= player.ATK;
            tvDialogueText.setText(player.name + " zadał " + player.ATK + " obrażeń " + activeEnemy.name + "!");
            if (activeEnemy.currentHp <= 0) {
                battleTurn = 5;
            } else {
                battleTurn = 2;
            }
        } else {
            player.currentHP -= activeEnemy.ATK;
            tvDialogueText.setText("Błąd! " + activeEnemy.name + " zadał " + activeEnemy.ATK + " obrażeń " + player.name + "!");
            updatePartyUI();
            if (checkGO()) {
                battleTurn = 4;
            } else {
                battleTurn = 2;
            }
        }
    }
}

