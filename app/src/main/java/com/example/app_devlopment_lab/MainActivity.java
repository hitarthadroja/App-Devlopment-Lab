package com.example.app_devlopment_lab;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import java.io.FileInputStream;
import java.io.BufferedReader;
import java.io.InputStreamReader;

import androidx.appcompat.app.AppCompatActivity;

import java.io.File;
import java.io.FileOutputStream;

public class MainActivity extends AppCompatActivity {

    EditText etName, etEmail, etAge, etCity, etCourse;
    Button btnInternal, btnExternal , btnReadInternal, btnReadExternal;
    TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etAge = findViewById(R.id.etAge);
        etCity = findViewById(R.id.etCity);
        etCourse = findViewById(R.id.etCourse);

        btnInternal = findViewById(R.id.btnInternal);
        btnExternal = findViewById(R.id.btnExternal);
        btnReadInternal = findViewById(R.id.btnReadInternal);
        btnReadExternal = findViewById(R.id.btnReadExternal);
        tvResult = findViewById(R.id.tvResult);

        btnInternal.setOnClickListener(v -> {
            String data = getData();

            try {
                FileOutputStream fos = openFileOutput("internal.txt", MODE_PRIVATE);
                fos.write(data.getBytes());
                fos.close();

                tvResult.setText("Internal Storage Saved Successfully...");
                Toast.makeText(this, "Saved in Internal Storage", Toast.LENGTH_SHORT).show();
            }
            catch (Exception e) {
                tvResult.setText("Internal Storage Error...");
            }
        });

        btnExternal.setOnClickListener(v -> {
            String data = getData();

            try {
                File directory = getExternalFilesDir(null);

                File file = new File(directory, "external.txt");

                FileOutputStream fos = new FileOutputStream(file);
                fos.write(data.getBytes());
                fos.close();

                tvResult.setText("External Storage Saved Successfully\n\n");
                Toast.makeText(this, "Saved in External Storage", Toast.LENGTH_SHORT).show();
            }
            catch (Exception e) {
                tvResult.setText("External Storage Error");
            }
        });

        btnReadInternal.setOnClickListener(v ->{
            try {
                FileInputStream fis = openFileInput("internal.txt");
                BufferedReader br = new BufferedReader(new InputStreamReader(fis));

                StringBuilder data = new StringBuilder();
                String line;

                while ((line = br.readLine()) != null)
                    data.append(line).append("\n");

                br.close();
                tvResult.setText(data.toString());

            }
            catch (Exception e) {
                tvResult.setText("File not found");
            }
        });

        btnReadExternal.setOnClickListener(v->{
            try {
                File file = new File(getExternalFilesDir(null), "external.txt");
                FileInputStream fis = new FileInputStream(file);

                BufferedReader br = new BufferedReader(new InputStreamReader(fis));

                StringBuilder data = new StringBuilder();
                String line;

                while ((line = br.readLine()) != null)
                    data.append(line).append("\n");

                br.close();
                tvResult.setText(data.toString());

            }
            catch (Exception e) {
                tvResult.setText("File not found");
                }
        });
    }
    private String getData() {

        String name = etName.getText().toString();
        String email = etEmail.getText().toString();
        String age = etAge.getText().toString();
        String city = etCity.getText().toString();
        String course = etCourse.getText().toString();

        return "Name: " + name + "\nEmail: " + email + "\nAge: " + age + "\nCity: " + city + "\nCourse: " + course;
    }
}