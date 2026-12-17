
package com.example.courseslist;

import android.os.Bundle;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.GridLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private GridLayout coursesGrid;

    private final String[] courseNames = {
            "Android Development",
            "Web Development",
            "UI/UX Design",
            "Programming",
            "Data Science",
            "Cybersecurity"
    };

    private final String[] courseIcons = {
            "📱", "🌐", "🎨", "💻", "📊", "🔒"
    };

    private final String[] courseCounts = {
            "12 Lessons",
            "18 Lessons",
            "10 Lessons",
            "15 Lessons",
            "8 Lessons",
            "9 Lessons"
    };

    private final int[] courseColors = {
            Color.rgb(220, 235, 250),
            Color.rgb(220, 245, 235),
            Color.rgb(250, 230, 240),
            Color.rgb(245, 235, 215),
            Color.rgb(225, 230, 250),
            Color.rgb(235, 230, 220)
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        coursesGrid = findViewById(R.id.coursesGrid);

        createCourses();
    }

    private int dp(int value) {
        return (int) (value *
                getResources().getDisplayMetrics().density);
    }

    private boolean isDarkMode() {
        int mode = getResources().getConfiguration().uiMode
                & Configuration.UI_MODE_NIGHT_MASK;

        return mode == Configuration.UI_MODE_NIGHT_YES;
    }

    private GradientDrawable roundedBackground(int color) {
        GradientDrawable drawable = new GradientDrawable();
        drawable.setColor(color);
        drawable.setCornerRadius(dp(18));
        return drawable;
    }

    private TextView makeText(
            String value, int size, int color, boolean bold) {

        TextView text = new TextView(this);
        text.setText(value);
        text.setTextSize(size);
        text.setTextColor(color);

        if (bold) {
            text.setTypeface(null, Typeface.BOLD);
        }

        return text;
    }

    private void createCourses() {

        boolean dark = isDarkMode();

        int cardColor = dark
                ? Color.rgb(55, 55, 55)
                : Color.rgb(255, 255, 255);

        int textColor = dark
                ? Color.WHITE
                : Color.rgb(45, 45, 45);

        int secondaryColor = dark
                ? Color.LTGRAY
                : Color.DKGRAY;

        for (int i = 0; i < courseNames.length; i++) {

            // Main card
            LinearLayout card = new LinearLayout(this);
            card.setOrientation(LinearLayout.VERTICAL);
            card.setBackground(roundedBackground(cardColor));
            card.setClipToOutline(true);
            card.setElevation(dp(3));

            // Course illustration
            TextView picture = makeText(
                    courseIcons[i], 58, Color.BLACK, false);

            picture.setGravity(Gravity.CENTER);
            picture.setBackground(
                    roundedBackground(courseColors[i]));

            LinearLayout.LayoutParams pictureParams =
                    new LinearLayout.LayoutParams(
                            ViewGroup.LayoutParams.MATCH_PARENT,
                            dp(125)
                    );

            card.addView(picture, pictureParams);

            // Course information
            LinearLayout info = new LinearLayout(this);
            info.setOrientation(LinearLayout.VERTICAL);
            info.setPadding(dp(12), dp(12), dp(12), dp(16));

            TextView name = makeText(
                    courseNames[i], 16, textColor, true);

            name.setMinHeight(dp(48));

            TextView count = makeText(
                    "📚  " + courseCounts[i],
                    13,
                    secondaryColor,
                    false
            );

            LinearLayout.LayoutParams countParams =
                    new LinearLayout.LayoutParams(
                            ViewGroup.LayoutParams.WRAP_CONTENT,
                            ViewGroup.LayoutParams.WRAP_CONTENT
                    );

            countParams.topMargin = dp(8);

            info.addView(name);
            info.addView(count, countParams);

            card.addView(info);

            // Grid position
            GridLayout.LayoutParams params =
                    new GridLayout.LayoutParams(
                            GridLayout.spec(i / 2),
                            GridLayout.spec(i % 2, 1f)
                    );

            params.width = 0;
            params.height = ViewGroup.LayoutParams.WRAP_CONTENT;
            params.setMargins(dp(6), dp(6), dp(6), dp(12));

            coursesGrid.addView(card, params);
        }
    }
}
