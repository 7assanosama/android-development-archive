package com.os.autoclicks;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import android.app.Activity;
import android.app.Dialog;
import android.content.ContentUris;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.util.Scanner;

public class TerminalActivity extends AppCompatActivity {
    EditText editable;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_terminal);
        editable = findViewById(R.id.editable);
        load();
        findViewById(R.id.getfile).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    Intent i = new Intent(Intent.ACTION_OPEN_DOCUMENT);
                    i.setType("text/*");
                    i.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
                    i.addFlags(Intent.FLAG_GRANT_WRITE_URI_PERMISSION);
                    startActivityForResult(i, 7);
                } catch (Exception e) {
                    Toast.makeText(TerminalActivity.this, e.getMessage(), Toast.LENGTH_SHORT).show();
                }
            }
        });
        findViewById(R.id.save).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                check();
            }
        });
    }

    void save(String data) {
        try {
            if (!getFilesDir().exists()) {
                getFilesDir().mkdirs();
            }
            File f = new File(getFilesDir(), "script.txt");
            FileWriter writer = new FileWriter(f);
            writer.append(data);
            writer.flush();
            writer.close();
            Toast.makeText(this, "تم الحفظ بنجاح", Toast.LENGTH_LONG).show();
        } catch (Exception e) {
            Toast.makeText(this, e.getMessage(), Toast.LENGTH_LONG).show();
            finish();
        }
    }

    void load() {
        try {
            boolean start = true;
            FileInputStream fis = new FileInputStream(getFilesDir() + "/" + "script.txt");
            InputStreamReader isr = new InputStreamReader(fis);
            BufferedReader bufferedReader = new BufferedReader(isr);
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                if (start) sb.append(line);
                else sb.append("\n").append(line);
                start = false;
            }
            editable.setText(sb.toString());
        } catch (Exception e) {
            save("");
        }
    }

    void check() {
        boolean error = false;
        String code = editable.getEditableText().toString();
        Scanner scanner = new Scanner(code);
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            if (!line.contains("PasteText")) line = line.replaceAll(" ", "");
            String on_error = line;
            if (line.startsWith("PressOneClick(") && !line.contains("ThenGoTo")) {
                line = line.replace("PressOneClick(", "");
                line = line.replace(")", "");
                String[] pos = line.split(",");
                try {
                    Float.parseFloat(pos[0]);
                    Float.parseFloat(pos[1]);
                } catch (Exception e) {
                    error = true;
                    Toast.makeText(this, "خطأ في السطر > " + on_error, Toast.LENGTH_LONG).show();
                    break;
                }
            } else if (line.startsWith("PressTwoClick(")) {
                line = line.replace("PressTwoClick(", "");
                line = line.replace(")", "");
                String[] pos = line.split(",");
                try {
                    Float.parseFloat(pos[0]);
                    Float.parseFloat(pos[1]);
                } catch (Exception e) {
                    error = true;
                    Toast.makeText(this, "خطأ في السطر > " + on_error, Toast.LENGTH_LONG).show();
                    break;
                }
            } else if (line.startsWith("PressThreeClick(")) {
                line = line.replace("PressThreeClick(", "");
                line = line.replace(")", "");
                String[] pos = line.split(",");
                try {
                    Float.parseFloat(pos[0]);
                    Float.parseFloat(pos[1]);
                } catch (Exception e) {
                    error = true;
                    Toast.makeText(this, "خطأ في السطر > " + on_error, Toast.LENGTH_LONG).show();
                    break;
                }
            } else if (line.startsWith("PressLongClick(") && !line.contains("ThenGoTo")) {
                String lineOne = line.substring(0, line.indexOf(")") + 1);
                lineOne = lineOne.replace("PressLongClick(", "");
                lineOne = lineOne.replace(")", "");
                String[] pos = lineOne.split(",");
                try {
                    Float.parseFloat(pos[0]);
                    Float.parseFloat(pos[1]);
                } catch (Exception e) {
                    error = true;
                    Toast.makeText(this, "خطأ في السطر > " + on_error, Toast.LENGTH_LONG).show();
                    break;
                }
                String lineTwo = line.substring(line.indexOf(")") + 1);
                lineTwo = lineTwo.replace("AndHold(", "");
                lineTwo = lineTwo.replace(")", "");
                try {
                    Float.parseFloat(lineTwo);
                } catch (Exception e) {
                    error = true;
                    Toast.makeText(this, "خطأ في السطر > " + on_error, Toast.LENGTH_LONG).show();
                    break;
                }
            } else if (line.startsWith("PressMovingClickFrom(")) {
                String lineOne = line.substring(0, line.indexOf(")") + 1);
                lineOne = lineOne.replace("PressMovingClickFrom(", "");
                lineOne = lineOne.replace(")", "");
                String[] pos = lineOne.split(",");
                try {
                    Float.parseFloat(pos[0]);
                    Float.parseFloat(pos[1]);
                } catch (Exception e) {
                    error = true;
                    Toast.makeText(this, "خطأ في السطر > " + on_error, Toast.LENGTH_LONG).show();
                    break;
                }
                String lineTwo = line.substring(line.indexOf(")") + 1);
                lineTwo = lineTwo.replace("To(", "");
                lineTwo = lineTwo.replace(")", "");
                String[] pos2 = lineTwo.split(",");
                try {
                    Float.parseFloat(pos2[0]);
                    Float.parseFloat(pos2[1]);
                } catch (Exception e) {
                    error = true;
                    Toast.makeText(this, "خطأ في السطر" + " > " + on_error, Toast.LENGTH_LONG).show();
                    break;
                }
            } else if (line.startsWith("PressLongClick(") && line.contains("ThenGoTo")) {
                String lineOne = line.substring(0, line.indexOf(")") + 1);
                lineOne = lineOne.replace("PressLongClick(", "");
                lineOne = lineOne.replace(")", "");
                String[] pos = lineOne.split(",");
                try {
                    Float.parseFloat(pos[0]);
                    Float.parseFloat(pos[1]);
                } catch (Exception e) {
                    error = true;
                    Toast.makeText(this, "خطأ في السطر > " + on_error, Toast.LENGTH_LONG).show();
                    break;
                }
                line = line.substring(line.indexOf(")") + 1);
                String lineTwo = line.substring(0, line.indexOf(")") + 1);
                lineTwo = lineTwo.replace("AndHold(", "");
                lineTwo = lineTwo.replace(")", "");
                try {
                    Float.parseFloat(lineTwo);
                } catch (Exception e) {
                    error = true;
                    Toast.makeText(this, "خطأ في السطر" + " > " + on_error, Toast.LENGTH_LONG).show();
                    break;
                }
                String lineThere = line.substring(line.indexOf(")") + 1);
                lineThere = lineThere.replace("ThenGoTo(", "");
                lineThere = lineThere.replace(")", "");
                String[] pos2 = lineThere.split(",");
                try {
                    Float.parseFloat(pos2[0]);
                    Float.parseFloat(pos2[1]);
                } catch (Exception e) {
                    error = true;
                    Toast.makeText(this, "خطأ في السطر" + " > " + on_error, Toast.LENGTH_LONG).show();
                    break;
                }
            } else if (line.equals("GoHomePage()")) {
            } else if (line.equals("BackButton()")) {
            } else if (line.equals("WindowsButton()")) {
            } else if (line.startsWith("Wait(")) {
                line = line.replace("Wait(", "");
                line = line.replace(")", "");
                try {
                    Float.parseFloat(line);
                } catch (Exception e) {
                    error = true;
                    Toast.makeText(this, "خطأ في السطر > " + on_error, Toast.LENGTH_LONG).show();
                    break;
                }
            } else if (line.equals("ShutDownButtonOneClick()")) {
            } else if (line.equals("ShutDownButtonTwoClick()")) {
            } else if (line.startsWith("ShutDownButtonLongClick(") && !line.contains("+")) {
                line = line.replace("ShutDownButtonLongClick(", "");
                line = line.replace(")", "");
                try {
                    Float.parseFloat(line);
                } catch (Exception e) {
                    error = true;
                    Toast.makeText(this, "خطأ في السطر > " + on_error, Toast.LENGTH_LONG).show();
                    break;
                }
            } else if (line.equals("SoundUpButtonOneClick()")) {
            } else if (line.startsWith("SoundUpButtonLongClick(")) {
                line = line.replace("SoundUpButtonLongClick(", "");
                line = line.replace(")", "");
                try {
                    Float.parseFloat(line);
                } catch (Exception e) {
                    error = true;
                    Toast.makeText(this, "خطأ في السطر > " + on_error, Toast.LENGTH_LONG).show();
                    break;
                }
            } else if (line.equals("SoundDownButtonOneClick()")) {
            } else if (line.startsWith("SoundDownButtonLongClick(")) {
                line = line.replace("SoundDownButtonLongClick(", "");
                line = line.replace(")", "");
                try {
                    Float.parseFloat(line);
                } catch (Exception e) {
                    error = true;
                    Toast.makeText(this, "خطأ في السطر > " + on_error, Toast.LENGTH_LONG).show();
                    break;
                }
            } else if (line.startsWith("ShutDownButtonLongClick(") && line.contains("+")) {
                if (line.contains("SoundUpButtonLongClick")) {
                    String lineOne = line.substring(0, line.indexOf("+"));
                    String lineTwo = line.substring(line.indexOf("+") + 1);
                    lineOne = lineOne.replace("ShutDownButtonLongClick(", "");
                    lineOne = lineOne.replace(")", "");
                    try {
                        Float.parseFloat(lineOne);
                    } catch (Exception e) {
                        error = true;
                        Toast.makeText(this, "خطأ في السطر > " + on_error, Toast.LENGTH_LONG).show();
                        break;
                    }
                    lineTwo = lineTwo.replace("SoundUpButtonLongClick(", "");
                    lineTwo = lineTwo.replace(")", "");
                    try {
                        Float.parseFloat(lineTwo);
                    } catch (Exception e) {
                        error = true;
                        Toast.makeText(this, "خطأ في السطر > " + on_error, Toast.LENGTH_LONG).show();
                        break;
                    }
                } else if (line.contains("SoundDownButtonLongClick")) {
                    String lineOne = line.substring(0, line.indexOf("+"));
                    String lineTwo = line.substring(line.indexOf("+") + 1);
                    lineOne = lineOne.replace("ShutDownButtonLongClick(", "");
                    lineOne = lineOne.replace(")", "");
                    try {
                        Float.parseFloat(lineOne);
                    } catch (Exception e) {
                        error = true;
                        Toast.makeText(this, "خطأ في السطر > " + on_error, Toast.LENGTH_LONG).show();
                        break;
                    }
                    lineTwo = lineTwo.replace("SoundDownButtonLongClick(", "");
                    lineTwo = lineTwo.replace(")", "");
                    try {
                        Float.parseFloat(lineTwo);
                    } catch (Exception e) {
                        error = true;
                        Toast.makeText(this, "خطأ في السطر > " + on_error, Toast.LENGTH_LONG).show();
                        break;
                    }
                }

            } else if (line.startsWith("PasteText(\"")) {
                try {
                    line = line.replace("PasteText(\"", "");
                    line = line.substring(0, line.indexOf("\")"));
                } catch (Exception e) {
                    error = true;
                    Toast.makeText(this, "خطأ في السطر > " + on_error, Toast.LENGTH_LONG).show();
                    break;
                }
            } else if (line.equals("ActionCopy()")) {
            } else if (line.equals("ActionPaste()")) {
            } else if (line.equals("ActionCut()")) {
            } else if (line.equals("ActionSelectAll()")) {
            } else if (line.equals("ActionDelete()")) {
            } else if (line.equals("ActionGoNextLine()")) {
            } else if (line.startsWith("Repeat(")) {
                line = line.replace("Repeat(", "");
                line = line.replace(")", "");
                try {
                    Integer.parseInt(line);
                } catch (Exception e) {
                    error = true;
                    Toast.makeText(this, "خطأ في السطر > " + on_error, Toast.LENGTH_LONG).show();
                    break;
                }
            } else if (line.equals("End()")) {
            } else if (line.startsWith("Window(")) {
                line = line.replace("Window(", "");
                line = line.replace(")", "");
                try {
                    Integer.parseInt(line);
                } catch (Exception e) {
                    error = true;
                    Toast.makeText(this, "خطأ في السطر > " + on_error, Toast.LENGTH_LONG).show();
                    break;
                }
            } else if (line.equals("ScreenShot()")) {
            } else if (line.startsWith("ScreenRecord(")) {
                line = line.replace("ScreenRecord(", "");
                line = line.replace(")", "");
                try {
                    Float.parseFloat(line);
                } catch (Exception e) {
                    error = true;
                    Toast.makeText(this, "خطأ في السطر > " + on_error, Toast.LENGTH_LONG).show();
                    break;
                }
            } else {
                error = true;
                Toast.makeText(this, "خطأ في السطر" + " > " + on_error, Toast.LENGTH_LONG).show();
                break;
            }
        }
        scanner.close();
        if (!error) {
            save(code);
        }
    }

    @Override
    public void onBackPressed() {
        Dialog dialog = new Dialog(this, R.style.WideDialog);
        dialog.setContentView(R.layout.exit_dialog);
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(android.graphics.Color.TRANSPARENT));
        dialog.findViewById(R.id.exit).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
        dialog.findViewById(R.id.cancel).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
            }
        });
        dialog.show();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 77 || requestCode == 7) {
            if (resultCode == Activity.RESULT_OK) {
                loadFromFile(data);
            }
        }
    }

    void loadFromFile(Intent data) {
        try {
            InputStream imageStream = getContentResolver().openInputStream(data.getData());
            File file = new File(getFilesDir(), "script.txt");
            OutputStream outputStream = new FileOutputStream(file);
            byte[] buffer = new byte[1024];
            int read;
            while ((read = imageStream.read(buffer)) != -1) {
                outputStream.write(buffer, 0, read);
            }
            outputStream.flush();
            outputStream.close();
            imageStream.close();
            load();
            Toast.makeText(this, "تم الاستيراد بنجاح", Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }
}