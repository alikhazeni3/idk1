package com.example.testemtehan;

import android.app.AlertDialog;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    AppDatabase db;
    TextAdapter adapter;
    Handler handler = new Handler();

    RecyclerView recyclerView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = AppDatabase.getInstance(this);

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        loadData();
        showDialogWithLoop();
    }

    void loadData() {
        List<TextEntity> list = db.textDao().getAll();
        adapter = new TextAdapter(list);
        recyclerView.setAdapter(adapter);
    }

    void showDialogWithLoop() {
        AlertDialog dialog = new AlertDialog.Builder(this).create();

        LayoutInflater inflater = LayoutInflater.from(this);
        android.view.View view = inflater.inflate(R.layout.dialog_input, null);

        EditText et = view.findViewById(R.id.etText);
        Button btn = view.findViewById(R.id.btnSave);

        btn.setOnClickListener(v -> {
            String text = et.getText().toString().trim();
            if (!text.isEmpty()) {
                db.textDao().insert(new TextEntity(text));
                loadData();
            }
            dialog.dismiss();
        });

        dialog.setView(view);
        dialog.setCancelable(true);
        dialog.show();

        dialog.setOnDismissListener(d ->
                handler.postDelayed(this::showDialogWithLoop, 3000)
        );
    }
}

