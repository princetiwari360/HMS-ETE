package com.example.hmsete;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.pdf.PdfDocument;
import android.os.Bundle;
import android.os.Environment;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.example.hmsete.databinding.ActivityBillingBinding;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

public class BillingActivity extends AppCompatActivity {

    private ActivityBillingBinding binding;
    private DatabaseHelper databaseHelper;
    private double finalTotal = 0.0;
    private double tax = 0.0;
    private double subTotal = 0.0;
    private String patientName = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityBillingBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        databaseHelper = new DatabaseHelper(this);

        binding.btnGenerateBill.setOnClickListener(v -> calculateInvoice());

        binding.btnSaveBill.setOnClickListener(v -> {
            if (finalTotal > 0 && !patientName.isEmpty()) {
                boolean saved = databaseHelper.insertBill(patientName, finalTotal);
                if (saved) {
                    Toast.makeText(BillingActivity.this, "Invoice Saved Successfully!", Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    Toast.makeText(BillingActivity.this, "Error Saving Invoice", Toast.LENGTH_SHORT).show();
                }
            }
        });

        binding.btnDownloadPdf.setOnClickListener(v -> generatePDF());
    }

    private void calculateInvoice() {
        patientName = binding.etBillPatient.getText().toString().trim();
        String docFeeStr = binding.etDoctorFee.getText().toString().trim();
        String pharmFeeStr = binding.etPharmacyFee.getText().toString().trim();
        String roomFeeStr = binding.etRoomFee.getText().toString().trim();

        if (patientName.isEmpty() || docFeeStr.isEmpty() || pharmFeeStr.isEmpty() || roomFeeStr.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double docFee = Double.parseDouble(docFeeStr);
            double pharmFee = Double.parseDouble(pharmFeeStr);
            double roomFee = Double.parseDouble(roomFeeStr);

            subTotal = docFee + pharmFee + roomFee;
            tax = subTotal * 0.18; // 18% GST
            finalTotal = subTotal + tax;

            binding.invoiceCard.setVisibility(View.VISIBLE);
            binding.tvInvoicePatient.setText("Patient Name: " + patientName);
            binding.tvSubtotal.setText(String.format("Subtotal: ₹ %.2f", subTotal));
            binding.tvTax.setText(String.format("Medical GST (18%%): ₹ %.2f", tax));
            binding.tvGrandTotal.setText(String.format("TOTAL: ₹ %.2f", finalTotal));

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers", Toast.LENGTH_SHORT).show();
        }
    }

    private void generatePDF() {
        if(patientName.isEmpty() || finalTotal == 0) return;

        PdfDocument pdfDocument = new PdfDocument();
        PdfDocument.PageInfo pageInfo = new PdfDocument.PageInfo.Builder(300, 400, 1).create();
        PdfDocument.Page page = pdfDocument.startPage(pageInfo);

        Canvas canvas = page.getCanvas();
        Paint paint = new Paint();

        // Draw Header
        paint.setTextSize(16f);
        paint.setFakeBoldText(true);
        canvas.drawText("HMS ETE - OFFICIAL INVOICE", 40, 40, paint);

        paint.setFakeBoldText(false);
        paint.setTextSize(12f);
        canvas.drawText("Patient: " + patientName, 20, 80, paint);

        // Draw Line
        paint.setColor(Color.DKGRAY);
        canvas.drawLine(20, 95, 280, 95, paint);

        // Draw Details
        paint.setColor(Color.BLACK);
        canvas.drawText("Base Subtotal:", 20, 120, paint);
        canvas.drawText("₹ " + String.format("%.2f", subTotal), 200, 120, paint);

        canvas.drawText("GST (18%):", 20, 150, paint);
        canvas.drawText("₹ " + String.format("%.2f", tax), 200, 150, paint);

        // Draw Line
        paint.setColor(Color.DKGRAY);
        canvas.drawLine(20, 175, 280, 175, paint);

        // Draw Total
        paint.setColor(Color.RED);
        paint.setFakeBoldText(true);
        paint.setTextSize(14f);
        canvas.drawText("GRAND TOTAL:", 20, 210, paint);
        canvas.drawText("₹ " + String.format("%.2f", finalTotal), 180, 210, paint);

        // Developer Signature Watermark
        paint.setColor(Color.GRAY);
        paint.setFakeBoldText(false);
        paint.setTextSize(8f);
        canvas.drawText("System Engine Developed by: PANKAJ SHARMA", 60, 350, paint);

        pdfDocument.finishPage(page);

        // Save PDF to Phone's Documents Folder
        File file = new File(getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS), "Invoice_" + patientName + ".pdf");

        try {
            pdfDocument.writeTo(new FileOutputStream(file));
            Toast.makeText(this, "PDF Saved to Documents folder!", Toast.LENGTH_LONG).show();
        } catch (IOException e) {
            e.printStackTrace();
            Toast.makeText(this, "Failed to create PDF", Toast.LENGTH_SHORT).show();
        }

        pdfDocument.close();
    }
}