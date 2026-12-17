
package com.example.lemonade;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private ImageView lemonImage;
    private TextView instructionText;

    private final Random random = new Random();

    private int currentStage = 0;
    private int squeezeCount = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        lemonImage = findViewById(R.id.lemonImage);
        instructionText = findViewById(R.id.instructionText);

        showTree();

        lemonImage.setOnClickListener(v -> handleLemonClick());
    }

    private void handleLemonClick() {

        switch (currentStage) {

            case 0:
                pickLemon();
                break;

            case 1:
                squeezeLemon();
                break;

            case 2:
                drinkLemonade();
                break;

            case 3:
                restartApp();
                break;
        }
    }

    private void showTree() {
        currentStage = 0;
        lemonImage.setImageResource(R.drawable.lemon_tree);
        lemonImage.setContentDescription("Lemon tree");
        instructionText.setText("Tap the lemon tree to pick a lemon");
    }

    private void pickLemon() {
        currentStage = 1;

        squeezeCount = random.nextInt(3) + 2;

        lemonImage.setImageResource(R.drawable.lemon_squeeze);
        lemonImage.setContentDescription("Squeeze the lemon");

        instructionText.setText("Keep tapping the lemon to squeeze it!");
    }

    private void squeezeLemon() {
        squeezeCount--;

        if (squeezeCount > 0) {
            instructionText.setText(
                    "Keep squeezing! " + squeezeCount + " more times."
            );
        } else {
            currentStage = 2;

            lemonImage.setImageResource(R.drawable.lemon_drink);
            lemonImage.setContentDescription("Glass of lemonade");

            instructionText.setText("Tap the lemonade to drink it!");
        }
    }

    private void drinkLemonade() {
        currentStage = 3;

        lemonImage.setImageResource(R.drawable.lemon_restart);
        lemonImage.setContentDescription("Empty glass");

        instructionText.setText("The glass is empty! Tap to start again.");
    }

    private void restartApp() {
        showTree();
    }
}
