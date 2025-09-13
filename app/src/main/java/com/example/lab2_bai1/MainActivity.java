package com.example.lab2_bai1;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private TextView tvKetQua;
    private EditText etHeSoA, etHeSoB, etHeSoC;
    private Button btnGiaiPhuongTrinh, btnThoat;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        initViews();
        setupButtons();
    }

    public void initViews() {
        etHeSoA = findViewById(R.id.etHeSoA);
        etHeSoB = findViewById(R.id.etHeSoB);
        etHeSoC = findViewById(R.id.etHeSoC);
        btnGiaiPhuongTrinh = findViewById(R.id.btnGiaiPhuongTrinh);
        btnThoat = findViewById(R.id.btnThoat);
        tvKetQua = findViewById(R.id.tvKetQua);
    }

    public void setupButtons() {
        btnGiaiPhuongTrinh.setOnClickListener(v -> {
            if (validateInputs()) {
                double a = Double.parseDouble(etHeSoA.getText().toString().trim());
                double b = Double.parseDouble(etHeSoB.getText().toString().trim());
                double c = Double.parseDouble(etHeSoC.getText().toString().trim());

                String result = solveQuadratic(a, b, c);
                tvKetQua.setText(result);
            }
        });

        btnThoat.setOnClickListener(v -> finish());
    }

    public boolean validateInputs() {
        String strA = etHeSoA.getText().toString().trim();
        String strB = etHeSoB.getText().toString().trim();
        String strC = etHeSoC.getText().toString().trim();

        if (strA.isEmpty()) {
            etHeSoA.setError("Nhap a");
            Toast.makeText(this, "Vui long nhap he so a", Toast.LENGTH_SHORT).show();
            etHeSoA.requestFocus();
            return false;
        }
        if (strB.isEmpty()) {
            etHeSoB.setError("Nhap b");
            Toast.makeText(this, "Vui long nhap he so b", Toast.LENGTH_SHORT).show();
            etHeSoB.requestFocus();
            return false;
        }
        if (strC.isEmpty()) {
            etHeSoC.setError("Nhap c");
            Toast.makeText(this, "Vui long nhap he so c", Toast.LENGTH_SHORT).show();
            etHeSoC.requestFocus();
            return false;
        }

        return true;
    }

    public String solveQuadratic(double a, double b, double c) {
        if (a == 0) {
            if (b == 0) {
                return c == 0 ? "Phuong trinh vo so nghiem" : "Phuong trinh vo nghiem";
            } else {
                return "Phuong trinh co nghiem: x = " + (-c / b);
            }
        }

        double delta = b * b - 4 * a * c;
        if (delta < 0) {
            return "Phuong trinh vo nghiem";
        } else if (delta == 0) {
            return "Phuong trinh co nghiem kep: x1 = x2 = " + (-b / (2 * a));
        } else {
            double x1 = (-b + Math.sqrt(delta)) / (2 * a);
            double x2 = (-b - Math.sqrt(delta)) / (2 * a);
            return "Phuong trinh co hai nghiem: x1 = " + x1 + ", x2 = " + x2;
        }
    }

}