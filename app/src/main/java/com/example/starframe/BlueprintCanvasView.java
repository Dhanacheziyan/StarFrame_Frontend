package com.example.starframe;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

public class BlueprintCanvasView extends View {

    private Paint gridPaint;
    private Paint linePaint;
    private Paint conePaint;
    private Paint inactiveConePaint;
    private Paint sightPaintA;
    private Paint sightPaintB;
    private Paint propPaint;
    private Paint pathPaintA;
    private Paint pathPaintB;

    // Actor Coordinates & Rotations
    private float actorAX = 200, actorAY = 300, actorARot = 0;
    private float actorBX = 600, actorBY = 300, actorBRot = 0;

    // Cameras (Cam A, B, C positions and rotations)
    private float[] cameraX = new float[]{400, 300, 500};
    private float[] cameraY = new float[]{600, 550, 550};
    private float[] cameraRotation = new float[]{0, 0, 0};
    private int activeCameraIndex = 0;

    // Props
    private float propX = 400, propY = 300;
    private boolean propActive = false;

    // Paths for animation
    private List<float[]> pathA = new ArrayList<>();
    private List<float[]> pathB = new ArrayList<>();

    public BlueprintCanvasView(Context context) {
        super(context);
        init();
    }

    public BlueprintCanvasView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public BlueprintCanvasView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    private void init() {
        // Grid Paint (blueprint style)
        gridPaint = new Paint();
        gridPaint.setColor(Color.parseColor("#152238")); // Faint slate blue
        gridPaint.setStrokeWidth(1.5f);
        gridPaint.setStyle(Paint.Style.STROKE);

        // 180 Line Paint (Dashed Red Axis of Action)
        linePaint = new Paint();
        linePaint.setColor(Color.parseColor("#FF5252"));
        linePaint.setStrokeWidth(3f);
        linePaint.setStyle(Paint.Style.STROKE);
        linePaint.setPathEffect(new DashPathEffect(new float[]{15, 10}, 0));
        linePaint.setAntiAlias(true);

        // Active Camera Cone Paint (translucent cyan)
        conePaint = new Paint();
        conePaint.setColor(Color.parseColor("#2500E5FF")); // 15% alpha cyan
        conePaint.setStyle(Paint.Style.FILL);
        conePaint.setAntiAlias(true);

        // Inactive Camera Cone Paint (very faint gray/blue)
        inactiveConePaint = new Paint();
        inactiveConePaint.setColor(Color.parseColor("#0AFFFFFF")); // 4% alpha white
        inactiveConePaint.setStyle(Paint.Style.FILL);
        inactiveConePaint.setAntiAlias(true);

        // Actor A Sight Vector
        sightPaintA = new Paint();
        sightPaintA.setColor(Color.parseColor("#FFC107")); // Amber
        sightPaintA.setStrokeWidth(4f);
        sightPaintA.setStyle(Paint.Style.STROKE);
        sightPaintA.setAntiAlias(true);

        // Actor B Sight Vector
        sightPaintB = new Paint();
        sightPaintB.setColor(Color.parseColor("#FF5252")); // Red
        sightPaintB.setStrokeWidth(4f);
        sightPaintB.setStyle(Paint.Style.STROKE);
        sightPaintB.setAntiAlias(true);

        // Prop Paint
        propPaint = new Paint();
        propPaint.setColor(Color.parseColor("#4090A4AE")); // Translucent Slate gray
        propPaint.setStyle(Paint.Style.FILL);
        propPaint.setAntiAlias(true);

        // Path Paint A (Amber dotted)
        pathPaintA = new Paint();
        pathPaintA.setColor(Color.parseColor("#80FFC107"));
        pathPaintA.setStrokeWidth(4f);
        pathPaintA.setStyle(Paint.Style.STROKE);
        pathPaintA.setPathEffect(new DashPathEffect(new float[]{8, 8}, 0));
        pathPaintA.setAntiAlias(true);

        // Path Paint B (Red dotted)
        pathPaintB = new Paint();
        pathPaintB.setColor(Color.parseColor("#80FF5252"));
        pathPaintB.setStrokeWidth(4f);
        pathPaintB.setStyle(Paint.Style.STROKE);
        pathPaintB.setPathEffect(new DashPathEffect(new float[]{8, 8}, 0));
        pathPaintB.setAntiAlias(true);
    }

    public void updateCoordinates(float aX, float aY, float aRot,
                                  float bX, float bY, float bRot,
                                  float[] camX, float[] camY, float[] camRot, int activeCamIndex,
                                  float pX, float pY, boolean pActive) {
        this.actorAX = aX;
        this.actorAY = aY;
        this.actorARot = aRot;
        this.actorBX = bX;
        this.actorBY = bY;
        this.actorBRot = bRot;
        this.cameraX = camX.clone();
        this.cameraY = camY.clone();
        this.cameraRotation = camRot.clone();
        this.activeCameraIndex = activeCamIndex;
        this.propX = pX;
        this.propY = pY;
        this.propActive = pActive;
        invalidate();
    }

    public void setPaths(List<float[]> pathA, List<float[]> pathB) {
        this.pathA = pathA != null ? new ArrayList<>(pathA) : new ArrayList<>();
        this.pathB = pathB != null ? new ArrayList<>(pathB) : new ArrayList<>();
        invalidate();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        int w = getWidth();
        int h = getHeight();

        // 1. Draw Grid Lines (Blueprint Graph Style)
        int gridSize = 50;
        for (int i = 0; i < w; i += gridSize) {
            canvas.drawLine(i, 0, i, h, gridPaint);
        }
        for (int j = 0; j < h; j += gridSize) {
            canvas.drawLine(0, j, w, j, gridPaint);
        }

        // 2. Draw Recorded Motion Paths
        drawPathTrail(canvas, pathA, pathPaintA);
        drawPathTrail(canvas, pathB, pathPaintB);

        // 3. Draw 180-Degree Line of Action (Connecting Actor A and B)
        canvas.drawLine(actorAX, actorAY, actorBX, actorBY, linePaint);

        // 4. Draw Props (Table)
        if (propActive) {
            canvas.drawOval(propX - 60, propY - 40, propX + 60, propY + 40, propPaint);
            Paint propStroke = new Paint();
            propStroke.setColor(Color.parseColor("#90A4AE"));
            propStroke.setStyle(Paint.Style.STROKE);
            propStroke.setStrokeWidth(2f);
            canvas.drawOval(propX - 60, propY - 40, propX + 60, propY + 40, propStroke);
        }

        // 5. Draw Actor Sight Vector Lines (Facing directions)
        drawSightVector(canvas, actorAX, actorAY, actorARot, sightPaintA);
        drawSightVector(canvas, actorBX, actorBY, actorBRot, sightPaintB);

        // 6. Draw Camera View Cones
        for (int i = 0; i < cameraX.length; i++) {
            boolean isActive = (i == activeCameraIndex);
            drawCameraCone(canvas, cameraX[i], cameraY[i], cameraRotation[i], isActive);
        }
    }

    private void drawPathTrail(Canvas canvas, List<float[]> pathList, Paint paint) {
        if (pathList == null || pathList.size() < 2) return;
        Path drawPath = new Path();
        drawPath.moveTo(pathList.get(0)[0], pathList.get(0)[1]);
        for (int i = 1; i < pathList.size(); i++) {
            drawPath.lineTo(pathList.get(i)[0], pathList.get(i)[1]);
        }
        canvas.drawPath(drawPath, paint);
    }

    private void drawSightVector(Canvas canvas, float cx, float cy, float rotation, Paint paint) {
        float length = 100f;
        double angleRad = Math.toRadians(rotation - 90); // 0 degrees points UP
        float targetX = (float) (cx + length * Math.cos(angleRad));
        float targetY = (float) (cy + length * Math.sin(angleRad));

        // Draw primary sightline
        canvas.drawLine(cx, cy, targetX, targetY, paint);

        // Draw arrow head
        double arrowAngle = Math.toRadians(30);
        float arrowSize = 18f;
        float leftX = (float) (targetX - arrowSize * Math.cos(angleRad - arrowAngle));
        float leftY = (float) (targetY - arrowSize * Math.sin(angleRad - arrowAngle));
        float rightX = (float) (targetX - arrowSize * Math.cos(angleRad + arrowAngle));
        float rightY = (float) (targetY - arrowSize * Math.sin(angleRad + arrowAngle));

        canvas.drawLine(targetX, targetY, leftX, leftY, paint);
        canvas.drawLine(targetX, targetY, rightX, rightY, paint);
    }

    private void drawCameraCone(Canvas canvas, float cx, float cy, float rotation, boolean isActive) {
        float fovAngle = 45f;
        float coneLength = isActive ? 350f : 200f; // Active camera sees deeper

        double angleRad = Math.toRadians(rotation - 90);
        double leftRad = angleRad - Math.toRadians(fovAngle / 2);
        double rightRad = angleRad + Math.toRadians(fovAngle / 2);

        float leftX = (float) (cx + coneLength * Math.cos(leftRad));
        float leftY = (float) (cy + coneLength * Math.sin(leftRad));

        float rightX = (float) (cx + coneLength * Math.cos(rightRad));
        float rightY = (float) (cy + coneLength * Math.sin(rightRad));

        Path path = new Path();
        path.moveTo(cx, cy);
        path.lineTo(leftX, leftY);
        path.lineTo(rightX, rightY);
        path.close();

        canvas.drawPath(path, isActive ? conePaint : inactiveConePaint);

        // If inactive, draw dotted border for the cone
        if (!isActive) {
            Paint borderPaint = new Paint();
            borderPaint.setColor(Color.parseColor("#40FFFFFF"));
            borderPaint.setStyle(Paint.Style.STROKE);
            borderPaint.setStrokeWidth(1.5f);
            borderPaint.setPathEffect(new DashPathEffect(new float[]{5, 5}, 0));
            canvas.drawPath(path, borderPaint);
        }
    }
}
