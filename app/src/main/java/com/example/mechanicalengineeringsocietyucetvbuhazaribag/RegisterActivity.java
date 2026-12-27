package com.example.mechanicalengineeringsocietyucetvbuhazaribag;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {

    private ImageView imgPhoto, imgSignature;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        imgPhoto = findViewById(R.id.imgPhoto);
        imgSignature = findViewById(R.id.imgSignature);

        Button btnPhoto = findViewById(R.id.btnPhoto);
        Button btnSignature = findViewById(R.id.btnSignature);
        Button btnRegister = findViewById(R.id.btnRegister);

        ActivityResultLauncher<String> photoPicker =
                registerForActivityResult(
                        new ActivityResultContracts.GetContent(),
                        uri -> {
                            if (uri != null) {
                                imgPhoto.setImageURI(uri);
                            }
                        });

        ActivityResultLauncher<String> signaturePicker =
                registerForActivityResult(
                        new ActivityResultContracts.GetContent(),
                        uri -> {
                            if (uri != null) {
                                imgSignature.setImageURI(uri);
                            }
                        });

        btnPhoto.setOnClickListener(v ->
                photoPicker.launch("image/*"));

        btnSignature.setOnClickListener(v ->
                signaturePicker.launch("image/*"));

        btnRegister.setOnClickListener(v ->
                Toast.makeText(
                        RegisterActivity.this,
                        "MES Registration Submitted Successfully",
                        Toast.LENGTH_LONG
                ).show());
    }
}