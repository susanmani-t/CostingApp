package com.example.promeddevicescosting;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "PromedCostCalculator.db";
    private static final int DATABASE_VERSION = 1;

    // Table Names
    private static final String TABLE_BEADWIRE_TYPES = "beadwire_types";
    private static final String TABLE_MONTHLY_DATA = "monthly_data";
    private static final String TABLE_CALCULATIONS = "calculations";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Create BeadwireTypes table
        String createBeadwireTable = "CREATE TABLE " + TABLE_BEADWIRE_TYPES + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "name TEXT UNIQUE NOT NULL, " +
                "wire_rope_type TEXT NOT NULL, " +
                "wire_rope_length REAL NOT NULL, " +
                "box_reuse_count INTEGER NOT NULL, " +
                "lid_reuse_count INTEGER NOT NULL, " +
                "avg_beadwires_per_box INTEGER NOT NULL, " +
                "sleeves_per_kg_rod REAL NOT NULL)";
        db.execSQL(createBeadwireTable);

        // Create MonthlyData table
        String createMonthlyTable = "CREATE TABLE " + TABLE_MONTHLY_DATA + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "month_year TEXT NOT NULL, " +
                "timestamp INTEGER NOT NULL, " +
                "cost_7x7_per_meter REAL NOT NULL, " +
                "cost_1x19_per_meter REAL NOT NULL, " +
                "cost_sleeve_per_sleeve REAL NOT NULL, " +
                "cost_raw_material_per_kg REAL NOT NULL, " +
                "transportation_cost_per_shipment REAL NOT NULL, " +
                "sleeves_per_shipment INTEGER NOT NULL, " +
                "cost_box_per_box REAL NOT NULL, " +
                "cost_lid_per_lid REAL NOT NULL)";
        db.execSQL(createMonthlyTable);

        // Create Calculations table
        String createCalculationsTable = "CREATE TABLE " + TABLE_CALCULATIONS + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "monthly_data_id INTEGER NOT NULL, " +
                "beadwire_type_name TEXT NOT NULL, " +
                "month_year TEXT NOT NULL, " +
                "timestamp INTEGER NOT NULL, " +
                "cost_per_beadwire REAL NOT NULL, " +
                "wire_rope_cost REAL NOT NULL, " +
                "sleeve_cost REAL NOT NULL, " +
                "packaging_cost REAL NOT NULL, " +
                "FOREIGN KEY(monthly_data_id) REFERENCES " + TABLE_MONTHLY_DATA + "(id))";
        db.execSQL(createCalculationsTable);

        // Insert default beadwire types
        insertDefaultBeadwireTypes(db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CALCULATIONS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_MONTHLY_DATA);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_BEADWIRE_TYPES);
        onCreate(db);
    }

    private void insertDefaultBeadwireTypes(SQLiteDatabase db) {
        String[] names = {"20F", "228", "233", "379", "180 big", "180 small", "RLM58"};
        for (String name : names) {
            ContentValues values = new ContentValues();
            values.put("name", name);
            values.put("wire_rope_type", "7x7");
            values.put("wire_rope_length", 1.0);
            values.put("box_reuse_count", 1);
            values.put("lid_reuse_count", 1);
            values.put("avg_beadwires_per_box", 100);
            values.put("sleeves_per_kg_rod", 100.0);
            db.insert(TABLE_BEADWIRE_TYPES, null, values);
        }
    }

    // BeadwireType CRUD operations
    public long insertBeadwireType(BeadwireType type) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("name", type.getName());
        values.put("wire_rope_type", type.getWireRopeType());
        values.put("wire_rope_length", type.getWireRopeLength());
        values.put("box_reuse_count", type.getBoxReuseCount());
        values.put("lid_reuse_count", type.getLidReuseCount());
        values.put("avg_beadwires_per_box", type.getAverageBeadwiresPerBox());
        values.put("sleeves_per_kg_rod", type.getSleevesPerKgRod());
        return db.insert(TABLE_BEADWIRE_TYPES, null, values);
    }

    public int updateBeadwireType(BeadwireType type) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("wire_rope_type", type.getWireRopeType());
        values.put("wire_rope_length", type.getWireRopeLength());
        values.put("box_reuse_count", type.getBoxReuseCount());
        values.put("lid_reuse_count", type.getLidReuseCount());
        values.put("avg_beadwires_per_box", type.getAverageBeadwiresPerBox());
        values.put("sleeves_per_kg_rod", type.getSleevesPerKgRod());
        return db.update(TABLE_BEADWIRE_TYPES, values, "id = ?",
                new String[]{String.valueOf(type.getId())});
    }

    public List<BeadwireType> getAllBeadwireTypes() {
        List<BeadwireType> types = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_BEADWIRE_TYPES, null, null, null, null, null, "name ASC");

        if (cursor.moveToFirst()) {
            do {
                BeadwireType type = new BeadwireType();
                type.setId(cursor.getInt(cursor.getColumnIndexOrThrow("id")));
                type.setName(cursor.getString(cursor.getColumnIndexOrThrow("name")));
                type.setWireRopeType(cursor.getString(cursor.getColumnIndexOrThrow("wire_rope_type")));
                type.setWireRopeLength(cursor.getDouble(cursor.getColumnIndexOrThrow("wire_rope_length")));
                type.setBoxReuseCount(cursor.getInt(cursor.getColumnIndexOrThrow("box_reuse_count")));
                type.setLidReuseCount(cursor.getInt(cursor.getColumnIndexOrThrow("lid_reuse_count")));
                type.setAverageBeadwiresPerBox(cursor.getInt(cursor.getColumnIndexOrThrow("avg_beadwires_per_box")));
                type.setSleevesPerKgRod(cursor.getDouble(cursor.getColumnIndexOrThrow("sleeves_per_kg_rod")));
                types.add(type);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return types;
    }

    public BeadwireType getBeadwireTypeByName(String name) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_BEADWIRE_TYPES, null, "name = ?",
                new String[]{name}, null, null, null);

        BeadwireType type = null;
        if (cursor.moveToFirst()) {
            type = new BeadwireType();
            type.setId(cursor.getInt(cursor.getColumnIndexOrThrow("id")));
            type.setName(cursor.getString(cursor.getColumnIndexOrThrow("name")));
            type.setWireRopeType(cursor.getString(cursor.getColumnIndexOrThrow("wire_rope_type")));
            type.setWireRopeLength(cursor.getDouble(cursor.getColumnIndexOrThrow("wire_rope_length")));
            type.setBoxReuseCount(cursor.getInt(cursor.getColumnIndexOrThrow("box_reuse_count")));
            type.setLidReuseCount(cursor.getInt(cursor.getColumnIndexOrThrow("lid_reuse_count")));
            type.setAverageBeadwiresPerBox(cursor.getInt(cursor.getColumnIndexOrThrow("avg_beadwires_per_box")));
            type.setSleevesPerKgRod(cursor.getDouble(cursor.getColumnIndexOrThrow("sleeves_per_kg_rod")));
        }
        cursor.close();
        return type;
    }

    // MonthlyData CRUD operations
    public long insertMonthlyData(MonthlyData data) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("month_year", data.getMonthYear());
        values.put("timestamp", data.getTimestamp());
        values.put("cost_7x7_per_meter", data.getCost7x7PerMeter());
        values.put("cost_1x19_per_meter", data.getCost1x19PerMeter());
        values.put("cost_sleeve_per_sleeve", data.getCostSleevePerSleeve());
        values.put("cost_raw_material_per_kg", data.getCostRawMaterialPerKg());
        values.put("transportation_cost_per_shipment", data.getTransportationCostPerShipment());
        values.put("sleeves_per_shipment", data.getSleevesPerShipment());
        values.put("cost_box_per_box", data.getCostBoxPerBox());
        values.put("cost_lid_per_lid", data.getCostLidPerLid());
        return db.insert(TABLE_MONTHLY_DATA, null, values);
    }

    // Calculation CRUD operations
    public long insertCalculation(CalculationResult result) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("monthly_data_id", result.getMonthlyDataId());
        values.put("beadwire_type_name", result.getBeadwireTypeName());
        values.put("month_year", result.getMonthYear());
        values.put("timestamp", result.getTimestamp());
        values.put("cost_per_beadwire", result.getCostPerBeadwire());
        values.put("wire_rope_cost", result.getWireRopeCost());
        values.put("sleeve_cost", result.getSleeveCost());
        values.put("packaging_cost", result.getPackagingCost());
        return db.insert(TABLE_CALCULATIONS, null, values);
    }

    public List<CalculationResult> getAllCalculations(String orderBy) {
        List<CalculationResult> results = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        String order = "timestamp DESC";
        if (orderBy != null) {
            switch (orderBy) {
                case "date_asc":
                    order = "timestamp ASC";
                    break;
                case "date_desc":
                    order = "timestamp DESC";
                    break;
                case "type_asc":
                    order = "beadwire_type_name ASC";
                    break;
                case "type_desc":
                    order = "beadwire_type_name DESC";
                    break;
                case "cost_asc":
                    order = "cost_per_beadwire ASC";
                    break;
                case "cost_desc":
                    order = "cost_per_beadwire DESC";
                    break;
            }
        }

        Cursor cursor = db.query(TABLE_CALCULATIONS, null, null, null, null, null, order);

        if (cursor.moveToFirst()) {
            do {
                CalculationResult result = new CalculationResult();
                result.setId(cursor.getInt(cursor.getColumnIndexOrThrow("id")));
                result.setMonthlyDataId(cursor.getInt(cursor.getColumnIndexOrThrow("monthly_data_id")));
                result.setBeadwireTypeName(cursor.getString(cursor.getColumnIndexOrThrow("beadwire_type_name")));
                result.setMonthYear(cursor.getString(cursor.getColumnIndexOrThrow("month_year")));
                result.setTimestamp(cursor.getLong(cursor.getColumnIndexOrThrow("timestamp")));
                result.setCostPerBeadwire(cursor.getDouble(cursor.getColumnIndexOrThrow("cost_per_beadwire")));
                result.setWireRopeCost(cursor.getDouble(cursor.getColumnIndexOrThrow("wire_rope_cost")));
                result.setSleeveCost(cursor.getDouble(cursor.getColumnIndexOrThrow("sleeve_cost")));
                result.setPackagingCost(cursor.getDouble(cursor.getColumnIndexOrThrow("packaging_cost")));
                results.add(result);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return results;
    }

    public List<CalculationResult> getCalculationsByMonthYear(String monthYear) {
        List<CalculationResult> results = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_CALCULATIONS, null, "month_year = ?",
                new String[]{monthYear}, null, null, "beadwire_type_name ASC");

        if (cursor.moveToFirst()) {
            do {
                CalculationResult result = new CalculationResult();
                result.setId(cursor.getInt(cursor.getColumnIndexOrThrow("id")));
                result.setMonthlyDataId(cursor.getInt(cursor.getColumnIndexOrThrow("monthly_data_id")));
                result.setBeadwireTypeName(cursor.getString(cursor.getColumnIndexOrThrow("beadwire_type_name")));
                result.setMonthYear(cursor.getString(cursor.getColumnIndexOrThrow("month_year")));
                result.setTimestamp(cursor.getLong(cursor.getColumnIndexOrThrow("timestamp")));
                result.setCostPerBeadwire(cursor.getDouble(cursor.getColumnIndexOrThrow("cost_per_beadwire")));
                result.setWireRopeCost(cursor.getDouble(cursor.getColumnIndexOrThrow("wire_rope_cost")));
                result.setSleeveCost(cursor.getDouble(cursor.getColumnIndexOrThrow("sleeve_cost")));
                result.setPackagingCost(cursor.getDouble(cursor.getColumnIndexOrThrow("packaging_cost")));
                results.add(result);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return results;
    }

    public List<CalculationResult> filterCalculations(String beadwireType, String monthYear) {
        List<CalculationResult> results = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        StringBuilder selection = new StringBuilder();
        List<String> selectionArgs = new ArrayList<>();

        if (beadwireType != null && !beadwireType.equals("All Types")) {
            selection.append("beadwire_type_name = ?");
            selectionArgs.add(beadwireType);
        }

        if (monthYear != null && !monthYear.equals("All Months")) {
            if (selection.length() > 0) selection.append(" AND ");
            selection.append("month_year = ?");
            selectionArgs.add(monthYear);
        }

        String[] args = selectionArgs.toArray(new String[0]);
        Cursor cursor = db.query(TABLE_CALCULATIONS, null,
                selection.length() > 0 ? selection.toString() : null,
                args.length > 0 ? args : null,
                null, null, "timestamp DESC");

        if (cursor.moveToFirst()) {
            do {
                CalculationResult result = new CalculationResult();
                result.setId(cursor.getInt(cursor.getColumnIndexOrThrow("id")));
                result.setMonthlyDataId(cursor.getInt(cursor.getColumnIndexOrThrow("monthly_data_id")));
                result.setBeadwireTypeName(cursor.getString(cursor.getColumnIndexOrThrow("beadwire_type_name")));
                result.setMonthYear(cursor.getString(cursor.getColumnIndexOrThrow("month_year")));
                result.setTimestamp(cursor.getLong(cursor.getColumnIndexOrThrow("timestamp")));
                result.setCostPerBeadwire(cursor.getDouble(cursor.getColumnIndexOrThrow("cost_per_beadwire")));
                result.setWireRopeCost(cursor.getDouble(cursor.getColumnIndexOrThrow("wire_rope_cost")));
                result.setSleeveCost(cursor.getDouble(cursor.getColumnIndexOrThrow("sleeve_cost")));
                result.setPackagingCost(cursor.getDouble(cursor.getColumnIndexOrThrow("packaging_cost")));
                results.add(result);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return results;
    }

    public List<String> getDistinctMonthYears() {
        List<String> months = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(true, TABLE_CALCULATIONS, new String[]{"month_year"},
                null, null, null, null, "timestamp DESC", null);

        if (cursor.moveToFirst()) {
            do {
                months.add(cursor.getString(0));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return months;
    }
}