package com.example.mohamed241;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private TextView tvWelcome;
    private EditText etName, etLast;
    private Button btn;
    private SeekBar sekFont;
    private RadioButton rbLeft, rbRight;
    private ImageView img;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etName = findViewById(R.id.editText);
        etLast = findViewById(R.id.editText2);
        tvWelcome = findViewById(R.id.textView);
        btn = findViewById(R.id.button);
        img = findViewById(R.id.imageView);
        rbLeft = findViewById(R.id.leftRadioButton);
        rbRight = findViewById(R.id.rightRadioButton);
        sekFont = findViewById(R.id.fontSeekBar);

        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = etName.getText().toString();
                String last = etLast.getText().toString();
                if (!name.isBlank() && !last.isBlank()) {
                    String newLabel = "Welcome " + name + " " + last;
                    tvWelcome.setText(newLabel);
                } else {
                    Toast.makeText(MainActivity.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                }
            }
        });

        rbLeft.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                img.setImageResource(R.drawable.ic_launcher_foreground);
            }
        });

        rbRight.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                img.setImageResource(R.drawable.ic_launcher_background);
            }
        });

        sekFont.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                tvWelcome.setTextSize(progress);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });
    }
}