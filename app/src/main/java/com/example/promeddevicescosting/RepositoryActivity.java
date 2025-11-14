package com.example.promeddevicescosting;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class RepositoryActivity extends AppCompatActivity {

    private Spinner spinnerFilterType, spinnerFilterMonth, spinnerSort;
    private RecyclerView recyclerView;
    private CalculationAdapter adapter;
    private DatabaseHelper dbHelper;
    private List<CalculationResult> allResults;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_repository);

        getSupportActionBar().setTitle("Cost Repository");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        dbHelper = new DatabaseHelper(this);

        spinnerFilterType = findViewById(R.id.spinnerFilterType);
        spinnerFilterMonth = findViewById(R.id.spinnerFilterMonth);
        spinnerSort = findViewById(R.id.spinnerSort);
        recyclerView = findViewById(R.id.recyclerViewRepository);

        setupSpinners();
        loadData();

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new CalculationAdapter(allResults);
        recyclerView.setAdapter(adapter);
    }

    private void setupSpinners() {
        // Filter by beadwire type
        List<String> typeList = new ArrayList<>();
        typeList.add("All Types");
        List<BeadwireType> types = dbHelper.getAllBeadwireTypes();
        for (BeadwireType type : types) {
            typeList.add(type.getName());
        }
        ArrayAdapter<String> typeAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, typeList);
        typeAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerFilterType.setAdapter(typeAdapter);

        // Filter by month
        List<String> monthList = new ArrayList<>();
        monthList.add("All Months");
        monthList.addAll(dbHelper.getDistinctMonthYears());
        ArrayAdapter<String> monthAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, monthList);
        monthAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerFilterMonth.setAdapter(monthAdapter);

        // Sort options
        String[] sortOptions = {"Date (Newest First)", "Date (Oldest First)",
                "Type (A-Z)", "Type (Z-A)", "Cost (Low to High)", "Cost (High to Low)"};
        ArrayAdapter<String> sortAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, sortOptions);
        sortAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerSort.setAdapter(sortAdapter);

        // Set listeners
        spinnerFilterType.setOnItemSelectedListener(filterListener);
        spinnerFilterMonth.setOnItemSelectedListener(filterListener);
        spinnerSort.setOnItemSelectedListener(sortListener);
    }

    private void loadData() {
        allResults = dbHelper.getAllCalculations(null);
    }

    private AdapterView.OnItemSelectedListener filterListener = new AdapterView.OnItemSelectedListener() {
        @Override
        public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
            applyFilters();
        }

        @Override
        public void onNothingSelected(AdapterView<?> parent) {}
    };

    private AdapterView.OnItemSelectedListener sortListener = new AdapterView.OnItemSelectedListener() {
        @Override
        public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
            applyFilters();
        }

        @Override
        public void onNothingSelected(AdapterView<?> parent) {}
    };

    // Inside RepositoryActivity.java, the applyFilters method:
    private void applyFilters() {
        String selectedType = (String) spinnerFilterType.getSelectedItem();
        String selectedMonth = (String) spinnerFilterMonth.getSelectedItem();

        List<CalculationResult> filtered = dbHelper.filterCalculations(
                selectedType.equals("All Types") ? null : selectedType,
                selectedMonth.equals("All Months") ? null : selectedMonth
        );

        int sortPosition = (int) ((Spinner) spinnerSort).getSelectedItem();

        String sortOrder = null;
        switch (sortPosition) {
            case 0: sortOrder = "date_desc"; break; // Index 0: "Date (Newest First)"
            case 1: sortOrder = "date_asc"; break;  // Index 1: "Date (Oldest First)"
            case 2: sortOrder = "type_asc"; break;  // Index 2: "Type (A-Z)"
            case 3: sortOrder = "type_desc"; break; // Index 3: "Type (Z-A)"
            case 4: sortOrder = "cost_asc"; break;  // Index 4: "Cost (Low to High)"
            case 5: sortOrder = "cost_desc"; break; // Index 5: "Cost (High to Low)"
        }

        if (selectedType.equals("All Types") && selectedMonth.equals("All Months")) {
            // NOTE: This logic seems redundant, as 'filtered' is already set above.
            // If the goal is to fetch ALL data with sorting applied when no filters are active,
            // this should overwrite the previous fetch.
            filtered = dbHelper.getAllCalculations(sortOrder);
        }

        // Check your existing logic for updating the adapter
        adapter.updateData(filtered);
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}