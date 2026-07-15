package com.example.hmsete;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "HMS_Database.db";
    private static final int DATABASE_VERSION = 5;

    private static final String TABLE_USERS = "users";
    private static final String COLUMN_USER_ID = "user_id";
    private static final String COLUMN_USER_NAME = "user_name";
    private static final String COLUMN_USER_EMAIL = "user_email";
    private static final String COLUMN_USER_PASSWORD = "user_password";

    private static final String TABLE_PATIENTS = "patients";
    private static final String COLUMN_PATIENT_ID = "patient_id";
    private static final String COLUMN_PATIENT_NAME = "name";
    private static final String COLUMN_PATIENT_AGE = "age";
    private static final String COLUMN_PATIENT_GENDER = "gender";
    private static final String COLUMN_PATIENT_PHONE = "phone";
    private static final String COLUMN_PATIENT_DISEASE = "disease";

    private static final String TABLE_APPOINTMENTS = "appointments";
    private static final String COLUMN_APP_ID = "app_id";
    private static final String COLUMN_APP_PATIENT = "patient_name";
    private static final String COLUMN_APP_DOCTOR = "doctor_name";
    private static final String COLUMN_APP_DATE = "app_date";
    private static final String COLUMN_APP_TIME = "app_time";

    private static final String TABLE_MEDICINES = "medicines";
    private static final String COLUMN_MED_ID = "med_id";
    private static final String COLUMN_MED_NAME = "med_name";
    private static final String COLUMN_MED_CATEGORY = "med_category";
    private static final String COLUMN_MED_STOCK = "med_stock";
    private static final String COLUMN_MED_PRICE = "med_price";

    private static final String TABLE_BILLS = "bills";
    private static final String COLUMN_BILL_ID = "bill_id";
    private static final String COLUMN_BILL_PATIENT = "bill_patient";
    private static final String COLUMN_BILL_TOTAL = "bill_total";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABLE_USERS + "(" + COLUMN_USER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT," + COLUMN_USER_NAME + " TEXT," + COLUMN_USER_EMAIL + " TEXT UNIQUE," + COLUMN_USER_PASSWORD + " TEXT)");
        db.execSQL("CREATE TABLE " + TABLE_PATIENTS + "(" + COLUMN_PATIENT_ID + " INTEGER PRIMARY KEY AUTOINCREMENT," + COLUMN_PATIENT_NAME + " TEXT," + COLUMN_PATIENT_AGE + " TEXT," + COLUMN_PATIENT_GENDER + " TEXT," + COLUMN_PATIENT_PHONE + " TEXT," + COLUMN_PATIENT_DISEASE + " TEXT)");
        db.execSQL("CREATE TABLE " + TABLE_APPOINTMENTS + "(" + COLUMN_APP_ID + " INTEGER PRIMARY KEY AUTOINCREMENT," + COLUMN_APP_PATIENT + " TEXT," + COLUMN_APP_DOCTOR + " TEXT," + COLUMN_APP_DATE + " TEXT," + COLUMN_APP_TIME + " TEXT)");
        db.execSQL("CREATE TABLE " + TABLE_MEDICINES + "(" + COLUMN_MED_ID + " INTEGER PRIMARY KEY AUTOINCREMENT," + COLUMN_MED_NAME + " TEXT," + COLUMN_MED_CATEGORY + " TEXT," + COLUMN_MED_STOCK + " INTEGER," + COLUMN_MED_PRICE + " REAL)");
        db.execSQL("CREATE TABLE " + TABLE_BILLS + "(" + COLUMN_BILL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT," + COLUMN_BILL_PATIENT + " TEXT," + COLUMN_BILL_TOTAL + " REAL)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PATIENTS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_APPOINTMENTS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_MEDICINES);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_BILLS);
        onCreate(db);
    }

    // USERS
    public boolean insertUser(String name, String email, String password) {
        SQLiteDatabase db = this.getWritableDatabase(); ContentValues values = new ContentValues();
        values.put(COLUMN_USER_NAME, name); values.put(COLUMN_USER_EMAIL, email); values.put(COLUMN_USER_PASSWORD, password);
        long result = db.insert(TABLE_USERS, null, values); db.close(); return result != -1;
    }
    public boolean checkUser(String email, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USERS, new String[]{COLUMN_USER_ID}, COLUMN_USER_EMAIL + " = ? AND " + COLUMN_USER_PASSWORD + " = ?", new String[]{email, password}, null, null, null);
        int count = cursor.getCount(); cursor.close(); db.close(); return count > 0;
    }
    public boolean checkEmailExists(String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USERS, new String[]{COLUMN_USER_ID}, COLUMN_USER_EMAIL + " = ?", new String[]{email}, null, null, null);
        int count = cursor.getCount(); cursor.close(); return count > 0;
    }

    // PATIENTS
    public boolean insertPatient(String name, String age, String gender, String phone, String disease) {
        SQLiteDatabase db = this.getWritableDatabase(); ContentValues values = new ContentValues();
        values.put(COLUMN_PATIENT_NAME, name); values.put(COLUMN_PATIENT_AGE, age); values.put(COLUMN_PATIENT_GENDER, gender); values.put(COLUMN_PATIENT_PHONE, phone); values.put(COLUMN_PATIENT_DISEASE, disease);
        long result = db.insert(TABLE_PATIENTS, null, values); db.close(); return result != -1;
    }
    public Cursor getAllPatients() {
        SQLiteDatabase db = this.getReadableDatabase(); return db.rawQuery("SELECT * FROM " + TABLE_PATIENTS, null);
    }
    public Cursor searchPatients(String keyword) {
        SQLiteDatabase db = this.getReadableDatabase(); return db.rawQuery("SELECT * FROM " + TABLE_PATIENTS + " WHERE " + COLUMN_PATIENT_NAME + " LIKE ?", new String[]{"%" + keyword + "%"});
    }
    public boolean deletePatient(String id) {
        SQLiteDatabase db = this.getWritableDatabase(); int result = db.delete(TABLE_PATIENTS, COLUMN_PATIENT_ID + "=?", new String[]{id}); db.close(); return result > 0;
    }

    // APPOINTMENTS
    public boolean insertAppointment(String patientName, String doctorName, String date, String time) {
        SQLiteDatabase db = this.getWritableDatabase(); ContentValues values = new ContentValues();
        values.put(COLUMN_APP_PATIENT, patientName); values.put(COLUMN_APP_DOCTOR, doctorName); values.put(COLUMN_APP_DATE, date); values.put(COLUMN_APP_TIME, time);
        long result = db.insert(TABLE_APPOINTMENTS, null, values); db.close(); return result != -1;
    }

    // MEDICINES
    public boolean insertMedicine(String name, String category, int stock, double price) {
        SQLiteDatabase db = this.getWritableDatabase(); ContentValues values = new ContentValues();
        values.put(COLUMN_MED_NAME, name); values.put(COLUMN_MED_CATEGORY, category); values.put(COLUMN_MED_STOCK, stock); values.put(COLUMN_MED_PRICE, price);
        long result = db.insert(TABLE_MEDICINES, null, values); db.close(); return result != -1;
    }
    public Cursor getAllMedicines() {
        SQLiteDatabase db = this.getReadableDatabase(); return db.rawQuery("SELECT * FROM " + TABLE_MEDICINES, null);
    }

    // BILLING
    public boolean insertBill(String patientName, double totalAmount) {
        SQLiteDatabase db = this.getWritableDatabase(); ContentValues values = new ContentValues();
        values.put(COLUMN_BILL_PATIENT, patientName); values.put(COLUMN_BILL_TOTAL, totalAmount);
        long result = db.insert(TABLE_BILLS, null, values); db.close(); return result != -1;
    }

    // --- DASHBOARD ANALYTICS COUNTERS (NEW) ---
    public int getPatientCount() {
        Cursor c = getReadableDatabase().rawQuery("SELECT COUNT(*) FROM " + TABLE_PATIENTS, null);
        c.moveToFirst(); int count = c.getInt(0); c.close(); return count;
    }
    public int getAppointmentCount() {
        Cursor c = getReadableDatabase().rawQuery("SELECT COUNT(*) FROM " + TABLE_APPOINTMENTS, null);
        c.moveToFirst(); int count = c.getInt(0); c.close(); return count;
    }
    public int getMedicineCount() {
        Cursor c = getReadableDatabase().rawQuery("SELECT COUNT(*) FROM " + TABLE_MEDICINES, null);
        c.moveToFirst(); int count = c.getInt(0); c.close(); return count;
    }
}