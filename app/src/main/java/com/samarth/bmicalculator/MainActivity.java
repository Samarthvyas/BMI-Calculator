package com.samarth.bmicalculator;


import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

    public class MainActivity extends AppCompatActivity {

        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.layout);
            TextView txtResult;
            EditText edtWeight,edtHeightFt,edtHeightInch;
            Button b;

            edtWeight=findViewById(R.id.edtweight);
            edtHeightFt=findViewById(R.id.edtheightft);
            edtHeightInch=findViewById(R.id.edtheightinch);
            txtResult=findViewById(R.id.txt_result);
            b= findViewById(R.id.btn_id);

            b.setOnClickListener(new View.OnClickListener() {
                @SuppressLint("SetTextI18n")
                @Override
                public void onClick(View view) {
                    String weightInput = edtWeight.getText().toString();
                    String heightFtInput = edtHeightFt.getText().toString();
                    String heightInchInput = edtHeightInch.getText().toString();

                    if (weightInput.isEmpty() || heightFtInput.isEmpty() || heightInchInput.isEmpty()) {
                        txtResult.setText("Please enter all fields!");
                        return;
                    }

                    try {
                        int wt = Integer.parseInt(weightInput);
                        int htft = Integer.parseInt(heightFtInput);
                        int htinch = Integer.parseInt(heightInchInput);

                        int totalInch = (htft * 12) + htinch;
                        double totalCm = totalInch * 2.54;
                        double totalM = totalCm / 100;

                        if (totalM == 0) {
                            txtResult.setText("Height cannot be zero!");
                            return;
                        }

                        double bmi = wt / (totalM * totalM);

                        if (bmi > 25) {
                            txtResult.setText("You are Overweight!");
                        } else if (bmi < 18) {
                            txtResult.setText("You are Underweight!");
                        } else {
                            txtResult.setText("You are Healthy!");
                        }
                    } catch (NumberFormatException e) {
                        txtResult.setText("Please enter valid numeric values!");
                    }

                }
            });

        }




}
