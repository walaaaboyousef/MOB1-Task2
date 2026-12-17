
package com.example.affirmations;

import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private LinearLayout affirmationsContainer;

    private final int[] images = {
            R.drawable.affirmation_1,
            R.drawable.affirmation_2,
            R.drawable.affirmation_3,
            R.drawable.affirmation_4,
            R.drawable.affirmation_5
    };

    private final String[] affirmations = {
            "I am strong.",
            "I believe in myself.",
            "Each day is a new opportunity.",
            "I am capable of achieving great things.",
            "I choose to be happy."
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        affirmationsContainer =
                findViewById(R.id.affirmationsContainer);

        displayAffirmations();
    }

    private int dp(int value) {
        return (int) (value *
                getResources().getDisplayMetrics().density);
    }

    private void displayAffirmations() {

        int cardColor = getColor(R.color.card_background);
        int textColor = getColor(R.color.card_text);

        for (int i = 0; i < images.length; i++) {

            // Card container
            LinearLayout card = new LinearLayout(this);
            card.setOrientation(LinearLayout.VERTICAL);
            card.setClipToOutline(true);

            GradientDrawable cardBackground =
                    new GradientDrawable();

            cardBackground.setColor(cardColor);
            cardBackground.setCornerRadius(dp(18));

            card.setBackground(cardBackground);

            // Image
            ImageView image = new ImageView(this);
            image.setImageResource(images[i]);
            image.setScaleType(ImageView.ScaleType.CENTER_CROP);

            LinearLayout.LayoutParams imageParams =
                    new LinearLayout.LayoutParams(
                            LinearLayout.LayoutParams.MATCH_PARENT,
                            dp(190)
                    );

            card.addView(image, imageParams);

            // Affirmation text
            TextView text = new TextView(this);
            text.setText(affirmations[i]);
            text.setTextSize(24);
            text.setTextColor(textColor);
            text.setTypeface(null, Typeface.NORMAL);
            text.setPadding(dp(20), dp(18), dp(20), dp(22));
            text.setGravity(View.TEXT_ALIGNMENT_VIEW_START);

            card.addView(text);

            // Space between cards
            LinearLayout.LayoutParams cardParams =
                    new LinearLayout.LayoutParams(
                            LinearLayout.LayoutParams.MATCH_PARENT,
                            LinearLayout.LayoutParams.WRAP_CONTENT
                    );

            cardParams.bottomMargin = dp(18);

            affirmationsContainer.addView(card, cardParams);
        }
    }
}
