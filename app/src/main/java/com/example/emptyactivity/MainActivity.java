package com.example.emptyactivity;

import android.os.Bundle;
import android.view.MotionEvent;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    int start_x = 0; //координата X при нажатии
    int end_x = 0;   //координата X при отпускании

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        switch (event.getAction()) {
            case MotionEvent.ACTION_DOWN: //нажатие на экран
                start_x = (int) event.getX();
                break;
            case MotionEvent.ACTION_UP: //отпускание пальца
                end_x = (int) event.getX();
                break;
        }

        if (start_x != 0 && end_x != 0) {
            if (start_x > end_x) {
                //свайп влево экран авторизации
                setContentView(R.layout.activity_main);
            } else if (start_x < end_x) {
                //свайп вправо экран регистрации
                setContentView(R.layout.regin);
            }
            start_x = 0;
            end_x = 0;
        }

        return false;
    }
}
