package com.example.coinflipgame;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    ImageView coinImage;
    TextView flipResult;
    Button flipButton;
    Random random;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        coinImage = findViewById(R.id.coinImage);
        flipResult = findViewById(R.id.flipResult);
        flipButton = findViewById(R.id.flipButton);
        random = new Random();

        flipButton.setOnClickListener(v -> flipCoin());
    }

    private void flipCoin() {
        boolean isHeads = random.nextBoolean();

        if (isHeads) {
            coinImage.setImageResource(R.drawable.heads);
            flipResult.setText("Result: Heads");
        } else {
            coinImage.setImageResource(R.drawable.tails);
            flipResult.setText("Result: Tails");
        }
    }
}
