package com.example.appandroid;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class ChildActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_child);

        String message = getIntent().getStringExtra("message");
        TextView receivedText = findViewById(R.id.receivedText);
        EditText responseInput = findViewById(R.id.responseInput);
        Button sendButton = findViewById(R.id.sendButton);

        receivedText.setText("Mesaj primit: " + message);

        sendButton.setOnClickListener(v -> {
            Intent result = new Intent();
            result.putExtra("response", responseInput.getText().toString());
            setResult(RESULT_OK, result);
            finish();
        });
    }
}
