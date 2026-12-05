package com.doyoyknow.androidPRO;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

import com.doyoyknow.androidPRO.adapters.ResultAdapter;
import com.doyoyknow.androidPRO.code.PrefMange;
import com.doyoyknow.androidPRO.models.QuestionModel;
import com.doyoyknow.androidPRO.models.ResultModel;
import com.google.android.material.progressindicator.CircularProgressIndicator;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class AskMeActivity extends AppCompatActivity implements ResultAdapter.ItemClickListener {
    LinearLayout mainView;

    ArrayList<ResultModel> answers = new ArrayList<>();

    int p = 0;
    ArrayList<QuestionModel> data = new ArrayList<>();

    int timer = 0;
    TextView timerTextView, q, resultTextView;
    Button option1, option2, option3, option4;
    RecyclerView rec;
    ResultAdapter adapter;

    CircularProgressIndicator timerProgress;
    Handler handler;
    PrefMange prefMange;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ask_me);


        mainView = findViewById(R.id.mainView2);

        prefMange = new PrefMange(this);

        handler = new Handler();

        timerProgress = findViewById(R.id.timerProgress);
        timerTextView = findViewById(R.id.timerTextView);
        q = findViewById(R.id.q);
        resultTextView = findViewById(R.id.resultTextView);
        option1 = findViewById(R.id.option1);
        option2 = findViewById(R.id.option2);
        option3 = findViewById(R.id.option3);
        option4 = findViewById(R.id.option4);

        rec = findViewById(R.id.resultRec);

        getData();

        q.setText(data.get(p).question);
        option1.setText(data.get(p).option1);
        option2.setText(data.get(p).option2);
        option3.setText(data.get(p).option3);
        option4.setText(data.get(p).option4);

        option1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handler.removeMessages(0);
                MediaPlayer mediaPlayer;
                option1.setEnabled(false);
                option2.setEnabled(false);
                option3.setEnabled(false);
                option4.setEnabled(false);
                if (data.get(p).option1.equals(data.get(p).trueAnswer)) {
                    answers.add(new ResultModel(p + 1, false, true, data.get(p).question, data.get(p).option1, data.get(p).trueAnswer));
                    mediaPlayer = MediaPlayer.create(AskMeActivity.this, R.raw.correct);
                } else {
                    vib();
                    changeColor();
                    answers.add(new ResultModel(p + 1, false, false, data.get(p).question, data.get(p).option1, data.get(p).trueAnswer));
                    mediaPlayer = MediaPlayer.create(AskMeActivity.this, R.raw.wrong);
                }
                mediaPlayer.start();
                mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
                    @Override
                    public void onCompletion(MediaPlayer mp) {
                        next();
                    }
                });
                mediaPlayer.setOnErrorListener(new MediaPlayer.OnErrorListener() {
                    public boolean onError(MediaPlayer paramMediaPlayer, int paramInt1, int paramInt2) {
                        next();
                        return true;
                    }
                });
            }
        });

        option2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handler.removeMessages(0);
                MediaPlayer mediaPlayer;
                option1.setEnabled(false);
                option2.setEnabled(false);
                option3.setEnabled(false);
                option4.setEnabled(false);
                if (data.get(p).option2.equals(data.get(p).trueAnswer)) {
                    answers.add(new ResultModel(p + 1, false, true, data.get(p).question, data.get(p).option2, data.get(p).trueAnswer));
                    mediaPlayer = MediaPlayer.create(AskMeActivity.this, R.raw.correct);
                } else {
                    vib();
                    changeColor();
                    answers.add(new ResultModel(p + 1, false, false, data.get(p).question, data.get(p).option2, data.get(p).trueAnswer));
                    mediaPlayer = MediaPlayer.create(AskMeActivity.this, R.raw.wrong);
                }
                mediaPlayer.start();
                mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
                    @Override
                    public void onCompletion(MediaPlayer mp) {
                        next();
                    }
                });
                mediaPlayer.setOnErrorListener(new MediaPlayer.OnErrorListener() {
                    public boolean onError(MediaPlayer paramMediaPlayer, int paramInt1, int paramInt2) {
                        next();
                        return true;
                    }
                });
            }
        });

        option3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handler.removeMessages(0);
                MediaPlayer mediaPlayer;
                option1.setEnabled(false);
                option2.setEnabled(false);
                option3.setEnabled(false);
                option4.setEnabled(false);
                if (data.get(p).option3.equals(data.get(p).trueAnswer)) {
                    answers.add(new ResultModel(p + 1, false, true, data.get(p).question, data.get(p).option3, data.get(p).trueAnswer));
                    mediaPlayer = MediaPlayer.create(AskMeActivity.this, R.raw.correct);
                } else {
                    vib();
                    changeColor();
                    answers.add(new ResultModel(p + 1, false, false, data.get(p).question, data.get(p).option3, data.get(p).trueAnswer));
                    mediaPlayer = MediaPlayer.create(AskMeActivity.this, R.raw.wrong);
                }
                mediaPlayer.start();
                mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
                    @Override
                    public void onCompletion(MediaPlayer mp) {
                        next();
                    }
                });
                mediaPlayer.setOnErrorListener(new MediaPlayer.OnErrorListener() {
                    public boolean onError(MediaPlayer paramMediaPlayer, int paramInt1, int paramInt2) {
                        next();
                        return true;
                    }
                });
            }
        });

        option4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handler.removeMessages(0);
                MediaPlayer mediaPlayer;
                option1.setEnabled(false);
                option2.setEnabled(false);
                option3.setEnabled(false);
                option4.setEnabled(false);
                if (data.get(p).option4.equals(data.get(p).trueAnswer)) {
                    answers.add(new ResultModel(p + 1, false, true, data.get(p).question, data.get(p).option4, data.get(p).trueAnswer));
                    mediaPlayer = MediaPlayer.create(AskMeActivity.this, R.raw.correct);
                } else {
                    vib();
                    changeColor();
                    answers.add(new ResultModel(p + 1, false, false, data.get(p).question, data.get(p).option4, data.get(p).trueAnswer));
                    mediaPlayer = MediaPlayer.create(AskMeActivity.this, R.raw.wrong);
                }
                mediaPlayer.start();
                mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
                    @Override
                    public void onCompletion(MediaPlayer mp) {
                        next();
                    }
                });
                mediaPlayer.setOnErrorListener(new MediaPlayer.OnErrorListener() {
                    public boolean onError(MediaPlayer paramMediaPlayer, int paramInt1, int paramInt2) {
                        next();
                        return true;
                    }
                });
            }
        });

        findViewById(R.id.startView).setVisibility(View.VISIBLE);
        findViewById(R.id.gameLinear).setVisibility(View.GONE);
        findViewById(R.id.resultView).setVisibility(View.GONE);

        findViewById(R.id.start).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                findViewById(R.id.startView).setVisibility(View.GONE);
                findViewById(R.id.resultView).setVisibility(View.GONE);
                findViewById(R.id.gameLinear).setVisibility(View.VISIBLE);
                timerTextView.setText(String.valueOf(0));

                q.setText(data.get(p).question);
                option1.setEnabled(true);
                option2.setEnabled(true);
                option3.setEnabled(true);
                option4.setEnabled(true);
                option1.setText(data.get(p).option1);
                option2.setText(data.get(p).option2);
                option3.setText(data.get(p).option3);
                option4.setText(data.get(p).option4);

                handler = new Handler();
                handler.postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        if (timer >= 9) {
                            timer = 0;
                            timerTextView.setText(String.valueOf(0));
                            timerProgress.setProgress(timer);
                            answers.add(new ResultModel(p + 1, true, false, data.get(p).question, data.get(p).option1, data.get(p).trueAnswer));
                            next();
                        } else {
                            timer++;
                            timerTextView.setText(String.valueOf(timer));
                            timerProgress.setProgress(timer);
                            handler.postDelayed(this, 1000);
                        }
                    }
                }, 1000);
            }
        });

        findViewById(R.id.playAgain).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = getIntent();
                finish();
                startActivity(i);
            }
        });

    }

    private boolean getData() {
        try {
            InputStream is = getResources().openRawResource(getRawDataFile(prefMange.getLang()));
            int size = is.available();
            byte[] buffer = new byte[size];
            is.read(buffer);
            is.close();
            JSONObject jsonObject = new JSONObject(new String(buffer, StandardCharsets.UTF_8));
            JSONArray array = jsonObject.getJSONArray("questions");
            for (int i = 0; i < array.length(); i++) {
                JSONObject object = array.getJSONObject(i);
                data.add(new QuestionModel(object.getString("question"), object.getString("option1"), object.getString("option2"), object.getString("option3"), object.getString("option4"), object.getString("trueAnswer")));
            }
            Collections.shuffle(data);
            return true;
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    int getRawDataFile(String code) {
        switch (code) {
            case "af":
                return R.raw.af;
            case "am":
                return R.raw.am;
            case "ar":
                return R.raw.ar;
            case "be":
                return R.raw.be;
            case "bg":
                return R.raw.bg;
            case "bn":
                return R.raw.bn;
            case "ca":
                return R.raw.ca;
            case "cs":
                return R.raw.cs;
            case "da":
                return R.raw.da;
            case "de":
                return R.raw.de;
            case "el":
                return R.raw.el;
            case "es":
                return R.raw.es;
            case "et":
                return R.raw.et;
            case "eu":
                return R.raw.eu;
            case "fa":
                return R.raw.fa;
            case "fr":
                return R.raw.fr;
            case "gl":
                return R.raw.gl;
            case "gu":
                return R.raw.gu;
            case "hi":
                return R.raw.hi;
            case "hr":
                return R.raw.hr;
            case "hu":
                return R.raw.hu;
            case "hy":
                return R.raw.hy;
            case "id":
                return R.raw.id;
            case "is":
                return R.raw.is;
            case "it":
                return R.raw.it;
            case "ja":
                return R.raw.ja;
            case "ko":
                return R.raw.ko;
            case "ln":
                return R.raw.ln;
            case "lo":
                return R.raw.lo;
            case "lv":
                return R.raw.lv;
            case "ml":
                return R.raw.ml;
            case "mr":
                return R.raw.mr;
            case "ms":
                return R.raw.ms;
            case "nl":
                return R.raw.nl;
            case "no":
                return R.raw.no;
            case "pt":
                return R.raw.pt;
            case "ro":
                return R.raw.ro;
            case "ru":
                return R.raw.ru;
            case "sk":
                return R.raw.sk;
            case "sl":
                return R.raw.sl;
            case "sq":
                return R.raw.sq;
            case "sr":
                return R.raw.sr;
            case "sv":
                return R.raw.sv;
            case "sw":
                return R.raw.sw;
            case "ta":
                return R.raw.ta;
            case "th":
                return R.raw.th;
            case "tr":
                return R.raw.tr;
            case "uk":
                return R.raw.uk;
            case "ur":
                return R.raw.ur;
            case "vi":
                return R.raw.vi;
            case "zh":
                return R.raw.zh;
            case "zu":
                return R.raw.zu;
            default:
                return R.raw.data;
        }
    }

    void next() {
        timer = 0;
        timerTextView.setText(String.valueOf(timer));
        timerProgress.setProgress(timer);
        p++;
        if (p >= 20) {
            findViewById(R.id.gameLinear).setVisibility(View.GONE);
            findViewById(R.id.resultView).setVisibility(View.GONE);
            findViewById(R.id.resultView).setVisibility(View.VISIBLE);

            rec.setLayoutManager(new StaggeredGridLayoutManager(5, RecyclerView.VERTICAL));
            adapter = new ResultAdapter(this, answers);
            adapter.setClickListener(this);
            rec.setAdapter(adapter);

            int r = 0;
            for (ResultModel model : answers) {
                if (model.result) r++;
            }

            CircularProgressIndicator resultProgress = findViewById(R.id.resultProgress);
            resultProgress.setProgress(r);
            resultTextView.setText(String.valueOf(r));

            handler.removeMessages(0);
            return;
        }
        q.setText(data.get(p).question);
        option1.setEnabled(true);
        option2.setEnabled(true);
        option3.setEnabled(true);
        option4.setEnabled(true);
        option1.setText(data.get(p).option1);
        option2.setText(data.get(p).option2);
        option3.setText(data.get(p).option3);
        option4.setText(data.get(p).option4);

        handler.removeMessages(0);
        handler = new Handler();
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                if (timer >= 9) {
                    timer = 0;
                    timerTextView.setText(String.valueOf(0));
                    timerProgress.setProgress(timer);
                    answers.add(new ResultModel(p + 1, true, false, data.get(p).question, data.get(p).option1, data.get(p).trueAnswer));
                    next();
                } else {
                    timer++;
                    timerTextView.setText(String.valueOf(timer));
                    timerProgress.setProgress(timer);
                    handler.postDelayed(this, 1000);
                }
            }
        }, 1000);
    }

    void changeColor() {
        final int[] i = {0};
        final boolean[] c = {true};
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                if (i[0] >= 20) return;
                if (c[0]) mainView.setBackgroundColor(Color.RED);
                else mainView.setBackgroundColor(Color.parseColor("#202020"));
                new Handler().postDelayed(this, 100);
                i[0]++;
                c[0] = !c[0];
            }
        }, 0);
    }

    void vib() {
        Vibrator v = (Vibrator) getSystemService(Context.VIBRATOR_SERVICE);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            v.vibrate(VibrationEffect.createOneShot(500, VibrationEffect.DEFAULT_AMPLITUDE));
        } else {
            v.vibrate(500);
        }
    }

    @Override
    public void onItemClick(int p) {
        Dialog dialog = new Dialog(this, R.style.WideDialog);
        dialog.setContentView(R.layout.result_dialog);
        dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        TextView Q = dialog.findViewById(R.id.Q);
        TextView youChose = dialog.findViewById(R.id.youChose);
        TextView correct = dialog.findViewById(R.id.correct);

        Q.setText(answers.get(p).q);
        youChose.append(" " + answers.get(p).falseOption);
        correct.append(" " + answers.get(p).trueOption);
        dialog.show();
    }

    @Override
    public void onBackPressed() {
        try {
            final Dialog dialog = new Dialog(this, R.style.WideDialog);
            dialog.setContentView(R.layout.exit_dialog);
            dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
            int i = new Random().nextInt(6);
            ArrayList<Bitmap> bitmapArrayList = new ArrayList<>();
            bitmapArrayList.add(BitmapFactory.decodeResource(getResources(), R.drawable.easy));
            bitmapArrayList.add(BitmapFactory.decodeResource(getResources(), R.drawable.flap));
            bitmapArrayList.add(BitmapFactory.decodeResource(getResources(), R.drawable.notify));
            bitmapArrayList.add(BitmapFactory.decodeResource(getResources(), R.drawable.sim_wall));
            bitmapArrayList.add(BitmapFactory.decodeResource(getResources(), R.drawable.k9));
            bitmapArrayList.add(BitmapFactory.decodeResource(getResources(), R.drawable.mo));
            ArrayList<String> titles = new ArrayList<>();
            titles.add("Easy Moji - emoji symbols");
            titles.add("Flap to up - Arcade game");
            titles.add("Notifications tones & remixes");
            titles.add("Simple wallpapers");
            titles.add("2023 Karim Benzema Wallpapers");
            titles.add("2023 Mohamed Salah Wallpapers");
            ArrayList<String> urls = new ArrayList<>();
            urls.add("com.easy_moji.android");
            urls.add("com.Flaptoup.android");
            urls.add("com.elqaisernotification.android");
            urls.add("com.simWall.android");
            urls.add("com.leowall.android");
            urls.add("com.cr7wall.android");
            ImageView appImg = dialog.findViewById(R.id.appImg);
            appImg.setImageBitmap(bitmapArrayList.get(i));
            TextView appTitle = dialog.findViewById(R.id.appTitle);
            appTitle.setText(titles.get(i));
            dialog.findViewById(R.id.openApp).setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    final String appPackageName = urls.get(i);
                    try {
                        startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("market://details?id=" + appPackageName)));
                    } catch (android.content.ActivityNotFoundException e) {
                        startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://play.google.com/store/apps/details?id=" + appPackageName)));
                    }
                }
            });
            dialog.findViewById(R.id.exit).setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    finish();
                }
            });
            dialog.show();
        } catch (Exception e) {
            Toast.makeText(this, e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        handler.removeMessages(0);
    }
}
