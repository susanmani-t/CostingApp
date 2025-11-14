package com.example.promeddevicescosting;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class CalculationActivity extends AppCompatActivity {

    private TextView tvMonthYear;
    private RecyclerView recyclerView;
    private CalculationAdapter adapter;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_calculation);

        getSupportActionBar().setTitle("Calculation Results");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        dbHelper = new DatabaseHelper(this);

        tvMonthYear = findViewById(R.id.tvMonthYear);
        recyclerView = findViewById(R.id.recyclerViewCalculations);

        String monthYear = getIntent().getStringExtra("month_year");
        tvMonthYear.setText("Results for " + monthYear);

        List<CalculationResult> results = dbHelper.getCalculationsByMonthYear(monthYear);

        adapter = new CalculationAdapter(results);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}