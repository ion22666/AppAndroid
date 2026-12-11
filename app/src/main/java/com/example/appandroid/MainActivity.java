package com.example.appandroid;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends Activity {
    private static final int REQUEST_CHILD = 1;
    private EditText messageInput;
    private TextView resultText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        messageInput = findViewById(R.id.messageInput);
        resultText = findViewById(R.id.resultText);
        Button openButton = findViewById(R.id.openButton);

        openButton.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ChildActivity.class);
            intent.putExtra("message", messageInput.getText().toString());
            startActivityForResult(intent, REQUEST_CHILD);
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == REQUEST_CHILD && resultCode == RESULT_OK && data != null) {
            String response = data.getStringExtra("response");
            resultText.setText("Răspuns primit: " + response);
        }
    }
}
