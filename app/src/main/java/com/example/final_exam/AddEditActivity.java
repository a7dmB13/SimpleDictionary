package com.example.final_exam;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AddEditActivity extends AppCompatActivity {

    private EditText etWord;
    private EditText etMeaning;
    private Button btnSave;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit);

        etWord = findViewById(R.id.etWord);
        etMeaning = findViewById(R.id.etMeaning);
        btnSave = findViewById(R.id.btnSave);

        String existingWord = getIntent().getStringExtra(MainActivity.EXTRA_WORD_TEXT);
        String existingMeaning = getIntent().getStringExtra(MainActivity.EXTRA_MEANING_TEXT);

        if (existingWord != null) {
            etWord.setText(existingWord);
            etMeaning.setText(existingMeaning);
        }

        btnSave.setOnClickListener(v -> saveWord());
    }

    private void saveWord() {
        String word = etWord.getText().toString().trim();
        String meaning = etMeaning.getText().toString().trim();

        if (word.isEmpty() || meaning.isEmpty()) {
            Toast.makeText(this, "Please fill both fields", Toast.LENGTH_SHORT).show();
            return;
        }

        Intent resultIntent = new Intent();
        resultIntent.putExtra(MainActivity.EXTRA_WORD_TEXT, word);
        resultIntent.putExtra(MainActivity.EXTRA_MEANING_TEXT, meaning);
        setResult(RESULT_OK, resultIntent);
        finish();
    }
}