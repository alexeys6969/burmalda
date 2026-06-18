package com.example.uikit.button;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.Button;

import androidx.appcompat.widget.AppCompatButton;
import androidx.constraintlayout.widget.ConstraintLayout;

import com.example.uikit.R;

public class BthCustom extends AppCompatButton {
    public enum TypeButton {
        OFF, ON
    }
    public BthCustom(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }
    public void init() {
        setBackgroundResource(R.drawable.auth_button);
        setEnabled(false);
    }
}
