package com.example.final_exam;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private FloatingActionButton fab;
    private WordAdapter adapter;
    private List<Word> wordList;

    private int editPosition = -1;

    public static final String EXTRA_WORD_TEXT = "extra_word_text";
    public static final String EXTRA_MEANING_TEXT = "extra_meaning_text";
    public static final String EXTRA_POSITION = "extra_position";
    public static final int REQUEST_CODE = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);
        fab = findViewById(R.id.fab);

        wordList = new ArrayList<>();
        wordList.add(new Word("Apple", "A round fruit with red or green skin"));
        wordList.add(new Word("Book", "A set of printed pages bound together"));
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new WordAdapter(wordList);
        recyclerView.setAdapter(adapter);

        adapter.setOnItemClickListener(position -> openEditActivity(position));

        adapter.setOnItemLongClickListener(position -> deleteWord(position));

        fab.setOnClickListener(v -> openAddActivity());
    }

    private void openAddActivity() {
        editPosition = -1;
        Intent intent = new Intent(MainActivity.this, AddEditActivity.class);
        startActivityForResult(intent, REQUEST_CODE);
    }

    private void openEditActivity(int position) {
        editPosition = position;
        Word word = wordList.get(position);
        Intent intent = new Intent(MainActivity.this, AddEditActivity.class);
        intent.putExtra(EXTRA_WORD_TEXT, word.getWord());
        intent.putExtra(EXTRA_MEANING_TEXT, word.getMeaning());
        startActivityForResult(intent, REQUEST_CODE);
    }

    private void deleteWord(int position) {
        wordList.remove(position);
        adapter.notifyItemRemoved(position);
        Toast.makeText(this, "Word deleted", Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == REQUEST_CODE && resultCode == RESULT_OK && data != null) {
            String newWord = data.getStringExtra(EXTRA_WORD_TEXT);
            String newMeaning = data.getStringExtra(EXTRA_MEANING_TEXT);

            if (editPosition == -1) {
                wordList.add(new Word(newWord, newMeaning));
                adapter.notifyItemInserted(wordList.size() - 1);
                Toast.makeText(this, "Word added", Toast.LENGTH_SHORT).show();
            } else {
                Word word = wordList.get(editPosition);
                word.setWord(newWord);
                word.setMeaning(newMeaning);
                adapter.notifyItemChanged(editPosition);
                Toast.makeText(this, "Word updated", Toast.LENGTH_SHORT).show();
            }
        }
    }
}