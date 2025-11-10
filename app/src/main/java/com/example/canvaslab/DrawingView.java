package com.example.canvaslab;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import android.view.MotionEvent;
import android.view.View;

public class DrawingView extends View implements Runnable {

    private Paint paint;
    private float sunX = 300, sunY = 300;
    private float dx = 2; // скорость движения солнца по оси X
    private Thread drawThread;
    private boolean isRunning = true;

    public DrawingView(Context context) {
        super(context);
        paint = new Paint();
        paint.setAntiAlias(true);

        // Запуск потока обновления
        drawThread = new Thread(this);
        drawThread.start();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        int width = getWidth();
        int height = getHeight();

        // Фон
        Paint bgPaint = new Paint();
        bgPaint.setShader(new LinearGradient(0, 0, 0, height,
                Color.parseColor("#87CEEB"),
                Color.parseColor("#FFFFFF"), Shader.TileMode.CLAMP));
        canvas.drawRect(0, 0, width, height, bgPaint);

        // Анимация движения солнца
        sunX += dx;
        if (sunX > width || sunX < 0) {
            dx = -dx; // отскок от края
        }

        // Солнце
        paint.setColor(Color.YELLOW);
        paint.setStyle(Paint.Style.FILL);
        canvas.drawCircle(sunX, sunY, 80, paint);

        // Земля
        paint.setColor(Color.GREEN);
        canvas.drawRect(0, height - 300, width, height, paint);

        // Дом
        paint.setColor(Color.rgb(200, 140, 100));
        canvas.drawRect(200, height - 450, 500, height - 300, paint);

        // Крыша
        paint.setColor(Color.RED);
        Path roof = new Path();
        roof.moveTo(200, height - 450);
        roof.lineTo(500, height - 450);
        roof.lineTo(350, height - 550);
        roof.close();
        canvas.drawPath(roof, paint);

        // Окно
        paint.setColor(Color.CYAN);
        canvas.drawCircle(350, height - 400, 30, paint);

        // Дерево
        paint.setColor(Color.rgb(120, 70, 30));
        canvas.drawRect(600, height - 380, 640, height - 300, paint);

        paint.setColor(Color.rgb(30, 160, 30));
        canvas.drawCircle(620, height - 430, 60, paint);
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        sunX = event.getX();
        sunY = event.getY();
        return true;
    }

    // Поток перерисовки
    @Override
    public void run() {
        while (isRunning) {
            try {
                Thread.sleep(16); // ~60 FPS
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            postInvalidate();
        }
    }
}