package com.example.myapplication;

import android.view.View;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;

public class GameView extends View {
    private Map map;
    private Player player;
    private Paint paint;

    public GameView(Context context) {
        super(context);
        initPaint();
    }

    public GameView(Context context, AttributeSet attrs) {
        super(context, attrs);
        initPaint();
    }

    public GameView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        initPaint();
    }

    private void initPaint() {
        paint = new Paint();
        paint.setAntiAlias(true);
    }

    public void setGameData(Map map, Player player) {
        this.map = map;
        this.player = player;
        invalidate();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        if (map == null || player == null) {
            return;
        }

        int roomWidth = map.getCurrentRoomWidth();
        int roomHeight = map.getCurrentRoomHeight();

        float tileWidth = (float) getWidth() / roomWidth;
        float tileHeight = (float) getHeight() / roomHeight;
        float tileSize = Math.min(tileWidth, tileHeight);

        float offsetX = (getWidth() - (tileSize * roomWidth)) / 2f;
        float offsetY = (getHeight() - (tileSize * roomHeight)) / 2f;

        for (int y = 0; y < roomHeight; y++) {
            for (int x = 0; x < roomWidth; x++) {
                int tileType = map.getTileType(x, y);

                switch (tileType) {
                    case 0: // podloga
                        paint.setColor(Color.parseColor("#3A3A3A"));
                        break;
                    case 1: // sciana
                        paint.setColor(Color.parseColor("#121212"));
                        break;
                    case 2: // otwarte drzwi
                        paint.setColor(Color.parseColor("#8D6E63"));
                        break;
                    case 3: // skrzynia
                        paint.setColor(Color.parseColor("#FFD54F"));
                        break;
                    case 4: // drzwi na klucz
                        paint.setColor(Color.parseColor("#D32F2F"));
                        break;
                    case 5: //npc
                        paint.setColor(Color.parseColor("#29B6F6"));
                        break;
                    default:
                        paint.setColor(Color.MAGENTA);
                        break;
                }

                float left = offsetX + x * tileSize;
                float top = offsetY + y * tileSize;
                float right = left + tileSize;
                float bottom = top + tileSize;

                canvas.drawRect(left + 1, top + 1, right - 1, bottom - 1, paint);
            }
        }

        paint.setColor(Color.parseColor("#66BB6A"));
        float playerCenterX = offsetX + (player.getX() * tileSize) + (tileSize / 2f);
        float playerCenterY = offsetY + (player.getY() * tileSize) + (tileSize / 2f);
        float radius = tileSize * 0.35f;

        canvas.drawCircle(playerCenterX, playerCenterY, radius, paint);
    }
}
