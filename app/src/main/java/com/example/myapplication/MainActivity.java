package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private EditText numbersEditText;
    private Button processButton;
    private TextView evenNumbersResult;
    private TextView oddNumbersResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        numbersEditText = findViewById(R.id.numbers_edit_text);
        processButton = findViewById(R.id.process_button);
        evenNumbersResult = findViewById(R.id.even_numbers_result);
        oddNumbersResult = findViewById(R.id.odd_numbers_result);

        processButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                processNumbers();
            }
        });
    }

    private void processNumbers() {
        String inputText = numbersEditText.getText().toString();
        if (inputText.isEmpty()) {
            evenNumbersResult.setText("Số chẵn:");
            oddNumbersResult.setText("Số lẻ:");
            return;
        }

        String[] numberStrings = inputText.split(",");
        ArrayList<Integer> numbers = new ArrayList<>();

        for (String str : numberStrings) {
            try {
                numbers.add(Integer.parseInt(str.trim()));
            } catch (NumberFormatException e) {
            }
        }

        StringBuilder evenBuilder = new StringBuilder("Số chẵn: ");
        StringBuilder oddBuilder = new StringBuilder("Số lẻ: ");

        for (int number : numbers) {
            if (number % 2 == 0) {
                evenBuilder.append(number).append(", ");
            } else {
                oddBuilder.append(number).append(", ");
            }
        }

        // Xóa dấu phẩy và dấu cách thừa ở cuối
        if (evenBuilder.length() > "Số chẵn: ".length()) {
            evenBuilder.setLength(evenBuilder.length() - 2);
        }
        if (oddBuilder.length() > "Số lẻ: ".length()) {
            oddBuilder.setLength(oddBuilder.length() - 2);
        }

        evenNumbersResult.setText(evenBuilder.toString());
        oddNumbersResult.setText(oddBuilder.toString());
    }
}
