package com.example.starframe;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;

public class ViewfinderPreviewView extends View {

    private Paint bgPaint;
    private Paint gridPaint;
    private Paint textPaint;
    private Paint actorAPaint;
    private Paint actorBPaint;
    private Paint propPaint;
    private Paint activeCameraBorderPaint;

    // Positions synchronized from DirectorBlockingActivity
    private float actorAX = 0, actorAY = 0;
    private float actorBX = 0, actorBY = 0;
    private float propX = 0, propY = 0;
    private boolean propActive = false;

    private float cameraX = 0, cameraY = 0;
    private float cameraRotation = 0; // in degrees

    public ViewfinderPreviewView(Context context) {
        super(context);
        init();
    }

    public ViewfinderPreviewView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public ViewfinderPreviewView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    private void init() {
        bgPaint = new Paint();
        bgPaint.setColor(Color.parseColor("#121A2E")); // Dark Slate Blue
        bgPaint.setStyle(Paint.Style.FILL);

        gridPaint = new Paint();
        gridPaint.setColor(Color.parseColor("#4D00E5FF")); // Translucent Cyan
        gridPaint.setStrokeWidth(1f);
        gridPaint.setStyle(Paint.Style.STROKE);

        textPaint = new Paint();
        textPaint.setColor(Color.parseColor("#00E5FF")); // Bright Cyan
        textPaint.setTextSize(24f);
        textPaint.setAntiAlias(true);
        textPaint.setTextAlign(Paint.Align.CENTER);

        actorAPaint = new Paint();
        actorAPaint.setColor(Color.parseColor("#FFC107")); // Amber
        actorAPaint.setStyle(Paint.Style.FILL_AND_STROKE);
        actorAPaint.setStrokeWidth(3f);
        actorAPaint.setAntiAlias(true);

        actorBPaint = new Paint();
        actorBPaint.setColor(Color.parseColor("#FF5252")); // Red
        actorBPaint.setStyle(Paint.Style.FILL_AND_STROKE);
        actorBPaint.setStrokeWidth(3f);
        actorBPaint.setAntiAlias(true);

        propPaint = new Paint();
        propPaint.setColor(Color.parseColor("#90A4AE")); // Slate Gray
        propPaint.setStyle(Paint.Style.FILL_AND_STROKE);
        propPaint.setStrokeWidth(3f);
        propPaint.setAntiAlias(true);

        activeCameraBorderPaint = new Paint();
        activeCameraBorderPaint.setColor(Color.parseColor("#FF5252")); // Recording red
        activeCameraBorderPaint.setStrokeWidth(4f);
        activeCameraBorderPaint.setStyle(Paint.Style.STROKE);
    }

    public void updateScene(float aX, float aY, float bX, float bY, 
                            float pX, float pY, boolean pActive,
                            float camX, float camY, float rotation) {
        this.actorAX = aX;
        this.actorAY = aY;
        this.actorBX = bX;
        this.actorBY = bY;
        this.propX = pX;
        this.propY = pY;
        this.propActive = pActive;
        this.cameraX = camX;
        this.cameraY = camY;
        this.cameraRotation = rotation;
        invalidate();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        int w = getWidth();
        int h = getHeight();

        // 1. Draw Viewfinder Screen Background
        canvas.drawRect(0, 0, w, h, bgPaint);

        // 2. Draw Rule of Thirds Viewfinder Grid
        canvas.drawLine(w / 3f, 0, w / 3f, h, gridPaint);
        canvas.drawLine(2 * w / 3f, 0, 2 * w / 3f, h, gridPaint);
        canvas.drawLine(0, h / 3f, w, h / 3f, gridPaint);
        canvas.drawLine(0, 2 * h / 3f, w, 2 * h / 3f, gridPaint);

        // Center reticle
        canvas.drawCircle(w / 2f, h / 2f, 8, gridPaint);

        // 3. Draw Camera View Title & "REC" dot
        Paint recPaint = new Paint();
        recPaint.setColor(Color.RED);
        recPaint.setStyle(Paint.Style.FILL);
        recPaint.setAntiAlias(true);
        canvas.drawCircle(30, 30, 8, recPaint);

        Paint labelPaint = new Paint(textPaint);
        labelPaint.setTextSize(18f);
        labelPaint.setTextAlign(Paint.Align.LEFT);
        canvas.drawText("REC VIEW", 45, 36, labelPaint);

        // Border to look like a screen overlay
        canvas.drawRect(0, 0, w, h, activeCameraBorderPaint);

        // 4. Project and Draw Actor A, Actor B, and Table
        drawProjectedElement(canvas, actorAX, actorAY, "A", actorAPaint, w, h);
        drawProjectedElement(canvas, actorBX, actorBY, "B", actorBPaint, w, h);
        if (propActive) {
            drawProjectedElement(canvas, propX, propY, "Table", propPaint, w, h);
        }
    }

    private void drawProjectedElement(Canvas canvas, float targetX, float targetY, 
                                      String label, Paint paint, int w, int h) {
        float dx = targetX - cameraX;
        float dy = targetY - cameraY;

        double thetaRad = Math.toRadians(cameraRotation);
        double phiRad = Math.toRadians(cameraRotation - 90);

        // Depth forward (positive in front of camera)
        float dForward = (float) (dx * Math.cos(phiRad) + dy * Math.sin(phiRad));
        // Horizontal offset (positive = right, negative = left)
        float dRight = (float) (dx * Math.cos(thetaRad) + dy * Math.sin(thetaRad));

        // If the object is behind the camera or too close, do not draw it
        if (dForward <= 10) {
            return;
        }

        // Focal scale factor for preview mapping
        float focalLength = w * 0.4f;

        // Map horizontally
        float screenX = (w / 2f) + (dRight / dForward) * focalLength;

        // Clip bounds horizontally (if too far off-screen, don't draw)
        if (screenX < -50 || screenX > w + 50) {
            return;
        }

        // Project size (smaller as distance increases)
        float sizeBase = (label.equals("Table")) ? 50f : 30f;
        float radius = (sizeBase / dForward) * focalLength;

        // Bound radius to reasonable sizes
        if (radius < 10) radius = 10;
        if (radius > h * 0.4f) radius = h * 0.4f;

        // Renders centered vertically with perspective depth
        float screenY = h / 2f;

        // Draw element
        if (label.equals("Table")) {
            // Draw table as ellipse
            canvas.drawOval(screenX - radius * 1.5f, screenY - radius * 0.6f, 
                             screenX + radius * 1.5f, screenY + radius * 0.6f, paint);
            
            Paint textPaintDark = new Paint(textPaint);
            textPaintDark.setColor(Color.BLACK);
            textPaintDark.setTextSize(Math.max(12f, radius * 0.6f));
            canvas.drawText(label, screenX, screenY + radius * 0.2f, textPaintDark);
        } else {
            // Draw actor circle
            canvas.drawCircle(screenX, screenY, radius, paint);

            Paint strokePaint = new Paint();
            strokePaint.setStyle(Paint.Style.STROKE);
            strokePaint.setColor(Color.WHITE);
            strokePaint.setStrokeWidth(2f);
            strokePaint.setAntiAlias(true);
            canvas.drawCircle(screenX, screenY, radius, strokePaint);

            // Draw center letter label
            Paint textPaintDark = new Paint(textPaint);
            textPaintDark.setColor(Color.BLACK);
            textPaintDark.setTextSize(Math.max(16f, radius * 0.8f));
            canvas.drawText(label, screenX, screenY + radius * 0.3f, textPaintDark);
        }
    }
}
