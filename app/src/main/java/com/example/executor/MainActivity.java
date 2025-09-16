package com.example.executor;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainActivity extends AppCompatActivity {

    private ImageView ivHornetIdle, ivHornetAtk, ivHornetStrong, ivEnemy, ivEnemyDead;
    private Button btnNormal, btnStrong;
    private ProgressBar pbEnemy;

    private ExecutorService executor;
    private Handler handler;

    private int enemyHp = 100; // Vida inicial concreta

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        ivHornetIdle = findViewById(R.id.ivHornetIdle);
        ivHornetAtk = findViewById(R.id.ivHornetAtk);
        ivHornetStrong = findViewById(R.id.ivHornetStrong);
        ivEnemy = findViewById(R.id.ivEnemy);
        ivEnemyDead = findViewById(R.id.ivEnemyDead);

        btnNormal = findViewById(R.id.btnNormal);
        btnStrong = findViewById(R.id.btnStrong);
        pbEnemy = findViewById(R.id.pbEnemy);

        executor = Executors.newSingleThreadExecutor();
        handler = new Handler(Looper.getMainLooper());


        //ataque normal
        btnNormal.setOnClickListener(new Button.OnClickListener() {
            @Override
            public void onClick(final android.view.View v) {
                executor.execute(new Runnable() {
                    @Override
                    public void run() {
                        handler.post(new Runnable() {
                            @Override
                            public void run() {
                                ivHornetIdle.setVisibility(ImageView.GONE);
                                ivHornetAtk.setVisibility(ImageView.VISIBLE);
                            }
                        });

                        try
                        {
                            Thread.sleep(400);
                        }
                        catch (InterruptedException e)
                        {
                            e.printStackTrace();
                        }

                        enemyHp -= 20;
                        if (enemyHp < 0) enemyHp = 0;

                        handler.post(new Runnable() {
                            @Override
                            public void run() {
                                pbEnemy.setProgress(enemyHp);
                                ivHornetAtk.setVisibility(ImageView.GONE);
                                ivHornetIdle.setVisibility(ImageView.VISIBLE);

                                if (enemyHp == 0) {
                                    ivEnemy.setVisibility(ImageView.GONE);
                                    ivEnemyDead.setVisibility(ImageView.VISIBLE);
                                }
                            }
                        });
                    }
                });
            }
        });

        //boton ataque fuerte

        btnStrong.setOnClickListener(new Button.OnClickListener() {
            @Override
            public void onClick(android.view.View v) {
                executor.execute(new Runnable() {
                    @Override
                    public void run() {
                        handler.post(new Runnable() {
                            @Override
                            public void run() {
                                ivHornetIdle.setVisibility(ImageView.GONE);
                                ivHornetStrong.setVisibility(ImageView.VISIBLE);
                            }
                        });

                        try
                        {
                            Thread.sleep(1000);
                        }
                        catch (InterruptedException e)
                        {
                            throw new RuntimeException(e);
                        }

                        enemyHp -= 40; //daño que recibe
                        if (enemyHp < 0) enemyHp = 0;

                        handler.post(new Runnable() {
                            @Override
                            public void run() {
                                pbEnemy.setProgress(enemyHp);
                                ivHornetStrong.setVisibility(ImageView.GONE);
                                ivHornetIdle.setVisibility(ImageView.VISIBLE);

                                if (enemyHp == 0) {
                                    ivEnemy.setVisibility(ImageView.GONE);
                                    ivEnemyDead.setVisibility(ImageView.VISIBLE);
                                }
                            }
                        });
                    }
                });
            }
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        executor.shutdownNow();
    }



}
