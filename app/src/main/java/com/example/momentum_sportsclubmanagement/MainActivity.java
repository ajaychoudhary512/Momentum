package com.example.momentum_sportsclubmanagement;

import android.animation.ValueAnimator;
import android.animation.ArgbEvaluator;
import android.graphics.drawable.GradientDrawable;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.Button;
import android.widget.ImageView;
import android.view.View;


import androidx.appcompat.app.AppCompatActivity;


public class MainActivity extends AppCompatActivity {
    Button myButton;
    ImageView bgImage;
    ImageView logo;
    View shimmerView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        bgImage = findViewById(R.id.bgImage);
        logo = findViewById(R.id.logo);

        myButton = findViewById(R.id.myButton);



        myButton.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SecondActivity.class);
            startActivity(intent);
        });
    }


    private void startButtonGradientAnimation() {
        GradientDrawable gradient = (GradientDrawable) myButton.getBackground().mutate();

        ValueAnimator animator = ValueAnimator.ofFloat(0f, 1f);
        animator.setDuration(3500);
        animator.setRepeatCount(ValueAnimator.INFINITE);
        animator.setRepeatMode(ValueAnimator.REVERSE);

        int c1 = 0xFF7A00F5;
        int c2 = 0xFF4300A0;

        ArgbEvaluator evaluator = new ArgbEvaluator();

        animator.addUpdateListener(a -> {
            float v = (float) a.getAnimatedValue();
            int colorA = (int) evaluator.evaluate(v, c1, c2);
            int colorB = (int) evaluator.evaluate(1f - v, c2, c1);

            gradient.setColors(new int[]{colorA, colorB});
            myButton.invalidate();

        });

        animator.start();
    }
}

