
package com.example.diceroller;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private ImageView diceImage;
    private TextView resultText;
    private Button rollButton;

    private final int[] diceImages = {
            R.drawable.dice_1,
            R.drawable.dice_2,
            R.drawable.dice_3,
            R.drawable.dice_4,
            R.drawable.dice_5,
            R.drawable.dice_6
    };

    private final Random random = new Random();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        diceImage = findViewById(R.id.diceImage);
        resultText = findViewById(R.id.resultText);
        rollButton = findViewById(R.id.rollButton);

        rollButton.setOnClickListener(v -> rollDice());
    }

    private void rollDice() {
        int result = random.nextInt(6) + 1;

        diceImage.setImageResource(diceImages[result - 1]);

        resultText.setText("You rolled: " + result);

        diceImage.setContentDescription("Dice showing " + result);
    }
}
