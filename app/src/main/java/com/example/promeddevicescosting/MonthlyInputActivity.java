package com.example.promeddevicescosting;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class MonthlyInputActivity extends AppCompatActivity {

    private EditText etMonthYear, etCost7x7, etCost1x19, etCostSleeve, etCostRawMaterial,
            etTransportationCost, etSleevesPerShipment, etCostBox, etCostLid;
    private Button btnCalculate;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_monthly_input);

        getSupportActionBar().setTitle("Monthly Input");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        dbHelper = new DatabaseHelper(this);

        etMonthYear = findViewById(R.id.etMonthYear);
        etCost7x7 = findViewById(R.id.etCost7x7);
        etCost1x19 = findViewById(R.id.etCost1x19);
        etCostSleeve = findViewById(R.id.etCostSleeve);
        etCostRawMaterial = findViewById(R.id.etCostRawMaterial);
        etTransportationCost = findViewById(R.id.etTransportationCost);
        etSleevesPerShipment = findViewById(R.id.etSleevesPerShipment);
        etCostBox = findViewById(R.id.etCostBox);
        etCostLid = findViewById(R.id.etCostLid);
        btnCalculate = findViewById(R.id.btnCalculate);

        // Set current month and year
        SimpleDateFormat sdf = new SimpleDateFormat("MMMM yyyy", Locale.getDefault());
        etMonthYear.setText(sdf.format(new Date()));

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateAndSave();
            }
        });
    }

    private void calculateAndSave() {
        try {
            MonthlyData monthlyData = new MonthlyData();
            monthlyData.setMonthYear(etMonthYear.getText().toString());
            monthlyData.setTimestamp(System.currentTimeMillis());
            monthlyData.setCost7x7PerMeter(Double.parseDouble(etCost7x7.getText().toString()));
            monthlyData.setCost1x19PerMeter(Double.parseDouble(etCost1x19.getText().toString()));
            monthlyData.setCostSleevePerSleeve(Double.parseDouble(etCostSleeve.getText().toString()));
            monthlyData.setCostRawMaterialPerKg(Double.parseDouble(etCostRawMaterial.getText().toString()));
            monthlyData.setTransportationCostPerShipment(Double.parseDouble(etTransportationCost.getText().toString()));
            monthlyData.setSleevesPerShipment(Integer.parseInt(etSleevesPerShipment.getText().toString()));
            monthlyData.setCostBoxPerBox(Double.parseDouble(etCostBox.getText().toString()));
            monthlyData.setCostLidPerLid(Double.parseDouble(etCostLid.getText().toString()));

            long monthlyDataId = dbHelper.insertMonthlyData(monthlyData);
            monthlyData.setId((int) monthlyDataId);

            // Calculate for all beadwire types
            List<BeadwireType> types = dbHelper.getAllBeadwireTypes();
            for (BeadwireType type : types) {
                CalculationResult result = CostCalculator.calculateCost(type, monthlyData);
                result.setMonthlyDataId((int) monthlyDataId);
                dbHelper.insertCalculation(result);
            }

            Toast.makeText(this, "Calculations saved successfully", Toast.LENGTH_SHORT).show();

            // Navigate to calculation results
            Intent intent = new Intent(MonthlyInputActivity.this, CalculationActivity.class);
            intent.putExtra("month_year", monthlyData.getMonthYear());
            startActivity(intent);
            finish();

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers in all fields", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}
