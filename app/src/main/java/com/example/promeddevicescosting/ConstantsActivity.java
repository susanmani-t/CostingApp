package com.example.promeddevicescosting;


import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.List;

public class ConstantsActivity extends AppCompatActivity {

    private Spinner spinnerBeadwireType, spinnerWireRopeType;
    private EditText etWireRopeLength, etBoxReuseCount, etLidReuseCount,
            etAvgBeadwiresPerBox, etSleevesPerKgRod;
    private Button btnSave;
    private DatabaseHelper dbHelper;
    private List<BeadwireType> beadwireTypes;
    private BeadwireType selectedType;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_constants);

        getSupportActionBar().setTitle("Beadwire Constants");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        dbHelper = new DatabaseHelper(this);

        spinnerBeadwireType = findViewById(R.id.spinnerBeadwireType);
        spinnerWireRopeType = findViewById(R.id.spinnerWireRopeType);
        etWireRopeLength = findViewById(R.id.etWireRopeLength);
        etBoxReuseCount = findViewById(R.id.etBoxReuseCount);
        etLidReuseCount = findViewById(R.id.etLidReuseCount);
        etAvgBeadwiresPerBox = findViewById(R.id.etAvgBeadwiresPerBox);
        etSleevesPerKgRod = findViewById(R.id.etSleevesPerKgRod);
        btnSave = findViewById(R.id.btnSave);

        loadBeadwireTypes();
        setupWireRopeSpinner();

        spinnerBeadwireType.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                selectedType = beadwireTypes.get(position);
                loadBeadwireData(selectedType);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveBeadwireData();
            }
        });
    }

    private void loadBeadwireTypes() {
        beadwireTypes = dbHelper.getAllBeadwireTypes();
        String[] names = new String[beadwireTypes.size()];
        for (int i = 0; i < beadwireTypes.size(); i++) {
            names[i] = beadwireTypes.get(i).getName();
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, names);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerBeadwireType.setAdapter(adapter);
    }

    private void setupWireRopeSpinner() {
        String[] wireTypes = {"7x7", "1x19"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, wireTypes);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerWireRopeType.setAdapter(adapter);
    }

    private void loadBeadwireData(BeadwireType type) {
        spinnerWireRopeType.setSelection(type.getWireRopeType().equals("7x7") ? 0 : 1);
        etWireRopeLength.setText(String.valueOf(type.getWireRopeLength()));
        etBoxReuseCount.setText(String.valueOf(type.getBoxReuseCount()));
        etLidReuseCount.setText(String.valueOf(type.getLidReuseCount()));
        etAvgBeadwiresPerBox.setText(String.valueOf(type.getAverageBeadwiresPerBox()));
        etSleevesPerKgRod.setText(String.valueOf(type.getSleevesPerKgRod()));
    }

    private void saveBeadwireData() {
        try {
            selectedType.setWireRopeType(spinnerWireRopeType.getSelectedItem().toString());
            selectedType.setWireRopeLength(Double.parseDouble(etWireRopeLength.getText().toString()));
            selectedType.setBoxReuseCount(Integer.parseInt(etBoxReuseCount.getText().toString()));
            selectedType.setLidReuseCount(Integer.parseInt(etLidReuseCount.getText().toString()));
            selectedType.setAverageBeadwiresPerBox(Integer.parseInt(etAvgBeadwiresPerBox.getText().toString()));
            selectedType.setSleevesPerKgRod(Double.parseDouble(etSleevesPerKgRod.getText().toString()));

            dbHelper.updateBeadwireType(selectedType);
            Toast.makeText(this, "Constants updated successfully", Toast.LENGTH_SHORT).show();
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}