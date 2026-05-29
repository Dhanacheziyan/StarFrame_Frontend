package com.example.starframe;

import android.content.ContentValues;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class CertificateGenerator {

    public static void downloadCertificate(Context context, String userName, String courseName) {
        // 1. Inflate the layout
        View view = LayoutInflater.from(context).inflate(R.layout.view_certificate, null);
        
        // 2. Set dynamic data
        ((TextView) view.findViewById(R.id.certUserName)).setText(userName);
        ((TextView) view.findViewById(R.id.certCourseName)).setText(courseName.toUpperCase());
        
        String date = new SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(new Date());
        ((TextView) view.findViewById(R.id.certDate)).setText(date + " | BADGE ID: SF-LRN-2025-" + (int)(Math.random() * 9000 + 1000));

        // 3. Measure and Layout the view
        int widthSpec = View.MeasureSpec.makeMeasureSpec(1600, View.MeasureSpec.EXACTLY);
        int heightSpec = View.MeasureSpec.makeMeasureSpec(1200, View.MeasureSpec.EXACTLY);
        view.measure(widthSpec, heightSpec);
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());

        // 4. Create Bitmap
        Bitmap bitmap = Bitmap.createBitmap(view.getMeasuredWidth(), view.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);
        view.draw(canvas);

        // 5. Save to Gallery
        saveBitmapToGallery(context, bitmap, "StarFrame_Badge_" + courseName);
    }

    private static void saveBitmapToGallery(Context context, Bitmap bitmap, String fileName) {
        OutputStream fos;
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                ContentValues contentValues = new ContentValues();
                contentValues.put(MediaStore.MediaColumns.DISPLAY_NAME, fileName + ".png");
                contentValues.put(MediaStore.MediaColumns.MIME_TYPE, "image/png");
                contentValues.put(MediaStore.MediaColumns.RELATIVE_PATH, Environment.DIRECTORY_PICTURES + "/StarFrame");
                Uri imageUri = context.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
                fos = context.getContentResolver().openOutputStream(imageUri);
            } else {
                String imagesDir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES).toString();
                java.io.File file = new java.io.File(imagesDir, fileName + ".png");
                fos = new java.io.FileOutputStream(file);
            }
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, fos);
            fos.close();
            Toast.makeText(context, "Badge Saved to Gallery!", Toast.LENGTH_LONG).show();
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(context, "Error saving badge: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }
}
