package com.example.app_devlopment_lab;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import com.example.app_devlopment_lab.R;

public class MainActivity extends AppCompatActivity {

    EditText etName, etEmail, etAge, etCity, etCourse;
    Button btnSave, btnRead, btnDelete;
    TextView tvResult;

    SharedPreferences sp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etAge = findViewById(R.id.etAge);
        etCity = findViewById(R.id.etCity);
        etCourse = findViewById(R.id.etCourse);

        btnSave = findViewById(R.id.btnSave);
        btnRead = findViewById(R.id.btnRead);
        btnDelete = findViewById(R.id.btnDelete);

        tvResult = findViewById(R.id.tvResult);

        sp = getSharedPreferences("MyData", MODE_PRIVATE);

        btnSave.setOnClickListener(v -> {

            SharedPreferences.Editor editor = sp.edit();

            editor.putString("name", etName.getText().toString());
            editor.putString("email", etEmail.getText().toString());
            editor.putString("age", etAge.getText().toString());
            editor.putString("city", etCity.getText().toString());
            editor.putString("course", etCourse.getText().toString());

            editor.apply();

            Toast.makeText(this, "Data Saved Successfully",
                    Toast.LENGTH_SHORT).show();
        });


        btnRead.setOnClickListener(v -> {

            String name = sp.getString("name", "No Data");
            String email = sp.getString("email", "No Data");
            String age = sp.getString("age", "No Data");
            String city = sp.getString("city", "No Data");
            String course = sp.getString("course", "No Data");

            tvResult.setText("Name: " + name + "\nEmail: " + email + "\nAge: " + age + "\nCity: " + city + "\nCourse: " + course
            );
        });


        btnDelete.setOnClickListener(v -> {

            SharedPreferences.Editor editor = sp.edit();

            editor.clear();
            editor.apply();

            etName.setText("");
            etEmail.setText("");
            etAge.setText("");
            etCity.setText("");
            etCourse.setText("");

            tvResult.setText("Data Deleted");

            Toast.makeText(this, "Data Deleted Successfully",
                    Toast.LENGTH_SHORT).show();
        });
    }
}