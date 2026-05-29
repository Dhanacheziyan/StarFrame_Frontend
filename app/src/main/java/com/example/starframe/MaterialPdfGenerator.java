package com.example.starframe;

import android.content.ContentValues;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.pdf.PdfDocument;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.widget.Toast;

import java.io.OutputStream;

public class MaterialPdfGenerator {

    public static void generateAndSavePdf(Context context, String title, String content) {
        PdfDocument document = new PdfDocument();
        
        TextPaint textPaint = new TextPaint();
        textPaint.setAntiAlias(true);
        textPaint.setTextSize(12f);
        textPaint.setColor(Color.BLACK);

        TextPaint titlePaint = new TextPaint();
        titlePaint.setAntiAlias(true);
        titlePaint.setTextSize(20f);
        titlePaint.setFakeBoldText(true);
        titlePaint.setColor(Color.rgb(0, 51, 102)); // Deep Blue

        TextPaint headerPaint = new TextPaint();
        headerPaint.setAntiAlias(true);
        headerPaint.setTextSize(14f);
        headerPaint.setFakeBoldText(true);
        headerPaint.setColor(Color.BLACK);

        int pageWidth = 595; // A4 width in points
        int pageHeight = 842; // A4 height in points
        int margin = 50;
        int contentWidth = pageWidth - (2 * margin);

        // Split content by lines for manual pagination
        String[] lines = content.split("\n");
        
        int currentPageNumber = 1;
        PdfDocument.PageInfo pageInfo = new PdfDocument.PageInfo.Builder(pageWidth, pageHeight, currentPageNumber).create();
        PdfDocument.Page page = document.startPage(pageInfo);
        Canvas canvas = page.getCanvas();

        // Draw Title on first page
        StaticLayout titleLayout = new StaticLayout(title, titlePaint, contentWidth, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        canvas.save();
        canvas.translate(margin, margin);
        titleLayout.draw(canvas);
        canvas.restore();

        int y = margin + titleLayout.getHeight() + 20;

        for (String line : lines) {
            // Basic handling for headers (starting with #)
            TextPaint activePaint = textPaint;
            String cleanLine = line;
            if (line.startsWith("#")) {
                activePaint = headerPaint;
                cleanLine = line.replace("#", "").trim();
            }

            StaticLayout lineLayout = new StaticLayout(cleanLine, activePaint, contentWidth, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            
            // Check if line fits on current page
            if (y + lineLayout.getHeight() > pageHeight - margin) {
                // Add page number at bottom
                drawPageNumber(canvas, currentPageNumber, pageWidth, pageHeight);
                
                document.finishPage(page);
                
                currentPageNumber++;
                pageInfo = new PdfDocument.PageInfo.Builder(pageWidth, pageHeight, currentPageNumber).create();
                page = document.startPage(pageInfo);
                canvas = page.getCanvas();
                y = margin;
            }

            canvas.save();
            canvas.translate(margin, y);
            lineLayout.draw(canvas);
            canvas.restore();
            
            y += lineLayout.getHeight() + 5; // Spacing between lines
        }

        // Final page number
        drawPageNumber(canvas, currentPageNumber, pageWidth, pageHeight);
        document.finishPage(page);

        // Save file
        String fileName = title.replaceAll("[^a-zA-Z0-9]", "_") + ".pdf";
        
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                ContentValues values = new ContentValues();
                values.put(MediaStore.MediaColumns.DISPLAY_NAME, fileName);
                values.put(MediaStore.MediaColumns.MIME_TYPE, "application/pdf");
                values.put(MediaStore.MediaColumns.RELATIVE_PATH, Environment.DIRECTORY_DOWNLOADS);

                Uri uri = context.getContentResolver().insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, values);
                if (uri != null) {
                    OutputStream outputStream = context.getContentResolver().openOutputStream(uri);
                    document.writeTo(outputStream);
                    outputStream.close();
                    Toast.makeText(context, "Full PDF Saved to Downloads!", Toast.LENGTH_LONG).show();
                }
            } else {
                Toast.makeText(context, "PDF generated!", Toast.LENGTH_SHORT).show();
            }
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(context, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }

        document.close();
    }

    private static void drawPageNumber(Canvas canvas, int pageNum, int pageWidth, int pageHeight) {
        Paint paint = new Paint();
        paint.setColor(Color.GRAY);
        paint.setTextSize(10f);
        String text = "Page " + pageNum;
        float x = (pageWidth - paint.measureText(text)) / 2;
        canvas.drawText(text, x, pageHeight - 20, paint);
    }
}
