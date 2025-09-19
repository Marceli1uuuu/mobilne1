package com.example.radio;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    View constraintLayout;
    TextView txt;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;

        });
        txt=findViewById(R.id.textView);
        constraintLayout = findViewById(R.id.main);
    }
    public void zmienKolor(View view){
        if (view.getId() == R.id.radioButtonPink) {
            constraintLayout.setBackgroundColor(Color.rgb(255,192,202));
            txt.setText("Wybrano: różowy");
        }
        else if(view.getId() == R.id.radioButtonBlue){
            txt.setText("Wybrano: niebieski");
            constraintLayout.setBackgroundColor(Color.rgb(0,100,255));
        }
        else if(view.getId() == R.id.radioButtonOrange){
            txt.setText("Wybrano: pomarańczowy");
            constraintLayout.setBackgroundColor(Color.rgb(250,160,0));
        }
    }
}