package com.easy_moji_pro.android.Activityes;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

import com.easy_moji_pro.android.R;
import com.easy_moji_pro.android.adabters.EmojiAdapter;
import com.google.android.material.textfield.TextInputLayout;

import java.util.ArrayList;
import java.util.Random;

public class ZaghrafaActivity extends AppCompatActivity implements EmojiAdapter.ItemClickListener {
    TextInputLayout inputLayout;
    Button decor;
    RecyclerView decorRec;

    ArrayList<String> decorArray = new ArrayList<>();


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_zaghrafa);

        //  find view by id
        {
            inputLayout = findViewById(R.id.decorInput);
            decor = findViewById(R.id.decor);
            decorRec = findViewById(R.id.decorRec);
        }

        decor.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                decorArray.clear();
                String inp = inputLayout.getEditText().getText().toString();

                //   get values in arrays
                {
                    decorArray.add(t1(inp));
                    decorArray.add(t2(inp));
                    decorArray.add(t3(inp));
                    decorArray.add(t4(inp));
                    decorArray.add(t5(inp));
                    decorArray.add(t6(inp));
                    decorArray.add(t7(inp));
                    decorArray.add(t8(inp));
                    decorArray.add(t9(inp));
                    decorArray.add(t10(inp));
                    decorArray.add(t11(inp));

                    for (int i = 0; i < 89; i++) {
                        decorArray.add(ranDecor(inp));
                    }
                }
                decorRec.setLayoutManager(new StaggeredGridLayoutManager(1, RecyclerView.VERTICAL));
                EmojiAdapter adapter = new EmojiAdapter(ZaghrafaActivity.this, decorArray);
                adapter.setClickListener(ZaghrafaActivity.this);
                decorRec.setAdapter(adapter);
            }
        });
    }

    private void setClipboard(Context context, String text) {
        try {
            ClipboardManager clipboard = (ClipboardManager) context.getSystemService(Context.CLIPBOARD_SERVICE);
            ClipData clip = ClipData.newPlainText(text, text);
            clipboard.setPrimaryClip(clip);
            Toast.makeText(context, context.getString(R.string.copyDone), Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            Toast.makeText(context, e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    private String t1(String input) {
        try {
            StringBuilder out = new StringBuilder();
            String B, k, w, _5, _6, _7, _12, _13, _14, _16, _17, _20, _21, _23, _25, _26;
            char A, C, D, E, F, G, H, I, J, K, L, M, N, O, P, Q, R, S, T, U, V, W, X, Y, Z;
            char a, b, c, d, e, f, g, h, i, j, l, m, n, o, p, q, r, s, t, u, v, x, y, z;
            //  _ = AR
            char _1, _2, _3, _4, _8, _9, _10, _11, _15, _18, _19, _22, _24, _27, _28;

            //  set values
            {

                //  EN
                {
                    A = 'Λ';
                    B = "β❧";
                    C = 'ζ';
                    D = 'D';
                    E = 'Ε';
                    F = 'F';
                    G = 'G';
                    H = '♅';
                    I = 'I';
                    J = 'J';
                    K = 'Κ';
                    L = 'ι';
                    M = 'Μ';
                    N = 'Ν';
                    O = 'Θ';
                    P = 'Ρ';
                    Q = 'Q';
                    R = 'R';
                    S = '§';
                    T = 'τ';
                    U = 'υ';
                    V = 'v';
                    W = 'W';
                    X = 'Χ';
                    Y = 'Y';
                    Z = 'Z';
                }

                //en
                {
                    a = 'α';
                    b = 'b';
                    c = 'ς';
                    d = 'd';
                    e = 'ε';
                    f = 'f';
                    g = 'g';
                    h = 'h';
                    i = 'i';
                    j = 'j';
                    k = "κ";
                    l = 'ι';
                    m = 'm';
                    n = 'η';
                    o = 'σ';
                    p = 'ρ';
                    q = 'q';
                    r = 'r';
                    s = 's';
                    t = 'τ';
                    u = 'υ';
                    v = 'ν';
                    w = "ω";
                    x = 'Χ';
                    y = 'λ';
                    z = 'Z';
                }

                //  ar
                {
                    _1 = 'أ'; //ا
                    _2 = 'ﭔ'; // ب
                    _3 = 'ﭥ'; // ت
                    _4 = 'ﺛ'; // ث
                    _5 = "چـ"; // ج
                    _6 = "ﺢـ"; // ح
                    _7 = "خـ"; // خ
                    _8 = 'ڎ'; // د
                    _9 = 'ذ'; // ذ
                    _10 = 'ړ'; // ر
                    _11 = 'ڒ'; // ز
                    _12 = "سـّ"; // س
                    _13 = "شًـ"; // ش
                    _14 = "ڝـ"; // ص
                    _15 = 'ڞ'; // ض
                    _16 = "طـ"; // ط
                    _17 = "ظـ"; // ظ
                    _18 = 'ﻋ'; // ع
                    _19 = 'ﻏ'; // غ
                    _20 = "ڤـ"; // ف
                    _21 = "قـ"; // ق
                    _22 = 'ﮗ'; // ك
                    _23 = "لْـ"; // ل
                    _24 = 'ﻤ'; // م
                    _25 = "ﮢـ"; // ن
                    _26 = "ھـ"; // ه
                    _27 = 'ۈ'; // و
                    _28 = 'ﭜ'; // ي
                }
            }

            //  loop
            {
                for (int current = 0; current < input.length(); current++) {
                    char word = input.charAt(current);
                    if (word == 'A') out.append(A);
                    else if (word == 'B') out.append(B);
                    else if (word == 'C') out.append(C);
                    else if (word == 'D') out.append(D);
                    else if (word == 'E') out.append(E);
                    else if (word == 'F') out.append(F);
                    else if (word == 'G') out.append(G);
                    else if (word == 'H') out.append(H);
                    else if (word == 'I') out.append(I);
                    else if (word == 'J') out.append(J);
                    else if (word == 'K') out.append(K);
                    else if (word == 'L') out.append(L);
                    else if (word == 'M') out.append(M);
                    else if (word == 'N') out.append(N);
                    else if (word == 'O') out.append(O);
                    else if (word == 'P') out.append(P);
                    else if (word == 'Q') out.append(Q);
                    else if (word == 'R') out.append(R);
                    else if (word == 'S') out.append(S);
                    else if (word == 'T') out.append(T);
                    else if (word == 'U') out.append(U);
                    else if (word == 'V') out.append(V);
                    else if (word == 'W') out.append(W);
                    else if (word == 'X') out.append(X);
                    else if (word == 'Y') out.append(Y);
                    else if (word == 'Z') out.append(Z);
                    else if (word == 'a') out.append(a);
                    else if (word == 'b') out.append(b);
                    else if (word == 'c') out.append(c);
                    else if (word == 'd') out.append(d);
                    else if (word == 'e') out.append(e);
                    else if (word == 'f') out.append(f);
                    else if (word == 'g') out.append(g);
                    else if (word == 'h') out.append(h);
                    else if (word == 'i') out.append(i);
                    else if (word == 'j') out.append(j);
                    else if (word == 'k') out.append(k);
                    else if (word == 'l') out.append(l);
                    else if (word == 'm') out.append(m);
                    else if (word == 'n') out.append(n);
                    else if (word == 'o') out.append(o);
                    else if (word == 'p') out.append(p);
                    else if (word == 'q') out.append(q);
                    else if (word == 'r') out.append(r);
                    else if (word == 's') out.append(s);
                    else if (word == 't') out.append(t);
                    else if (word == 'u') out.append(u);
                    else if (word == 'v') out.append(v);
                    else if (word == 'w') out.append(w);
                    else if (word == 'x') out.append(x);
                    else if (word == 'y') out.append(y);
                    else if (word == 'z') out.append(z);
                    else if (word == 'ا' || word == 'أ' || word == 'ٳ') out.append(_1);
                    else if (word == 'ب') out.append(_2);
                    else if (word == 'ت') out.append(_3);
                    else if (word == 'ث') out.append(_4);
                    else if (word == 'ج') out.append(_5);
                    else if (word == 'ح') out.append(_6);
                    else if (word == 'خ') out.append(_7);
                    else if (word == 'د') out.append(_8);
                    else if (word == 'ذ') out.append(_9);
                    else if (word == 'ر') out.append(_10);
                    else if (word == 'ز') out.append(_11);
                    else if (word == 'س') out.append(_12);
                    else if (word == 'ش') out.append(_13);
                    else if (word == 'ص') out.append(_14);
                    else if (word == 'ض') out.append(_15);
                    else if (word == 'ط') out.append(_16);
                    else if (word == 'ظ') out.append(_17);
                    else if (word == 'ع') out.append(_18);
                    else if (word == 'غ') out.append(_19);
                    else if (word == 'ف') out.append(_20);
                    else if (word == 'ق') out.append(_21);
                    else if (word == 'ك') out.append(_22);
                    else if (word == 'ل') out.append(_23);
                    else if (word == 'م') out.append(_24);
                    else if (word == 'ن') out.append(_25);
                    else if (word == 'ه') out.append(_26);
                    else if (word == 'و') out.append(_27);
                    else if (word == 'ي') out.append(_28);
                    else out.append(word);
                }
            }

            return out.toString();
        } catch (Exception e) {
            return input;
        }
    }

    private String t2(String input) {
        try {
            StringBuilder out = new StringBuilder();
            String A, B, C, D, E, F, G, H, I, J, K, L, M, N, O, P, Q, R, S, T, U, V, W, X, Y, Z;
            String a, b, c, d, e, f, g, h, i, j, k, l, m, n, o, p, q, r, s, t, u, v, w, x, y, z;
            //  _ = AR
            String _1, _2, _3, _4, _5, _6, _7, _8, _9, _10, _11, _12, _13, _14, _15, _16, _17, _18, _19, _20, _21, _22, _23, _24, _25, _26, _27, _28;

            //  set values
            {
                //  EN
                {
                    A = "\uD835\uDD38";
                    B = "\uD835\uDD39";
                    C = "ℂ";
                    D = "\uD835\uDD3B";
                    E = "\uD835\uDD3C";
                    F = "\uD835\uDD3D";
                    G = "\uD835\uDD3E";
                    H = "ℍ";
                    I = "\uD835\uDD40";
                    J = "\uD835\uDD41";
                    K = "\uD835\uDD42";
                    L = "\uD835\uDD43";
                    M = "\uD835\uDD44";
                    N = "ℕ";
                    O = "\uD835\uDD46";
                    P = "ℙ";
                    Q = "Q";
                    R = "ℝ";
                    S = "\uD835\uDD4A";
                    T = "\uD835\uDD4B";
                    U = "\uD835\uDD4C";
                    V = "\uD835\uDD4D";
                    W = "\uD835\uDD4E";
                    X = "\uD835\uDD4F";
                    Y = "\uD835\uDD50";
                    Z = "ℤ";
                }

                //en
                {
                    a = "\uD835\uDD52";
                    b = "\uD835\uDD53";
                    c = "\uD835\uDD54";
                    d = "\uD835\uDD55";
                    e = "\uD835\uDD56";
                    f = "\uD835\uDD57";
                    g = "\uD835\uDD58";
                    h = "\uD835\uDD59";
                    i = "\uD835\uDD5A";
                    j = "\uD835\uDD5B";
                    k = "\uD835\uDD5C";
                    l = "\uD835\uDD5D";
                    m = "\uD835\uDD5E";
                    n = "\uD835\uDD5F";
                    o = "\uD835\uDD60";
                    p = "\uD835\uDD61";
                    q = "\uD835\uDD62";
                    r = "𝕣";
                    s = "𝕤";
                    t = "𝕥";
                    u = "𝕦";
                    v = "𝕧";
                    w = "𝕨";
                    x = "𝕩";
                    y = "𝕪";
                    z = "𝕫";


                }

                //  ar
                {
                    _1 = "أ"; //ا
                    _2 = "بٰٰ"; // ب
                    _3 = "تہٰ"; // ت
                    _4 = "ثہٰـ"; // ث
                    _5 = "ج"; // ج
                    _6 = "حہٰ"; // ح
                    _7 = "خ"; // خ
                    _8 = "د"; // د
                    _9 = "ذ"; // ذ
                    _10 = "ر"; // ر
                    _11 = "ز"; // ز
                    _12 = "سہٰ"; // س
                    _13 = "ش"; // ش
                    _14 = "صہٰ"; // ص
                    _15 = "ض"; // ض
                    _16 = "طہٰ"; // ط
                    _17 = "ظ"; // ظ
                    _18 = "ع"; // ع
                    _19 = "غ"; // غ
                    _20 = "فہٰ"; // ف
                    _21 = "ق"; // ق
                    _22 = "كہٰ"; // ك
                    _23 = "لہٰ"; // ل
                    _24 = "م"; // م
                    _25 = "ن"; // ن
                    _26 = "هـ☬ـ"; // ه
                    _27 = "و"; // و
                    _28 = "❧ـيٰ"; // ي
                }
            }

            //  loop
            {
                for (int current = 0; current < input.length(); current++) {
                    char word = input.charAt(current);
                    if (word == 'A') out.append(A);
                    else if (word == 'B') out.append(B);
                    else if (word == 'C') out.append(C);
                    else if (word == 'D') out.append(D);
                    else if (word == 'E') out.append(E);
                    else if (word == 'F') out.append(F);
                    else if (word == 'G') out.append(G);
                    else if (word == 'H') out.append(H);
                    else if (word == 'I') out.append(I);
                    else if (word == 'J') out.append(J);
                    else if (word == 'K') out.append(K);
                    else if (word == 'L') out.append(L);
                    else if (word == 'M') out.append(M);
                    else if (word == 'N') out.append(N);
                    else if (word == 'O') out.append(O);
                    else if (word == 'P') out.append(P);
                    else if (word == 'Q') out.append(Q);
                    else if (word == 'R') out.append(R);
                    else if (word == 'S') out.append(S);
                    else if (word == 'T') out.append(T);
                    else if (word == 'U') out.append(U);
                    else if (word == 'V') out.append(V);
                    else if (word == 'W') out.append(W);
                    else if (word == 'X') out.append(X);
                    else if (word == 'Y') out.append(Y);
                    else if (word == 'Z') out.append(Z);
                    else if (word == 'a') out.append(a);
                    else if (word == 'b') out.append(b);
                    else if (word == 'c') out.append(c);
                    else if (word == 'd') out.append(d);
                    else if (word == 'e') out.append(e);
                    else if (word == 'f') out.append(f);
                    else if (word == 'g') out.append(g);
                    else if (word == 'h') out.append(h);
                    else if (word == 'i') out.append(i);
                    else if (word == 'j') out.append(j);
                    else if (word == 'k') out.append(k);
                    else if (word == 'l') out.append(l);
                    else if (word == 'm') out.append(m);
                    else if (word == 'n') out.append(n);
                    else if (word == 'o') out.append(o);
                    else if (word == 'p') out.append(p);
                    else if (word == 'q') out.append(q);
                    else if (word == 'r') out.append(r);
                    else if (word == 's') out.append(s);
                    else if (word == 't') out.append(t);
                    else if (word == 'u') out.append(u);
                    else if (word == 'v') out.append(v);
                    else if (word == 'w') out.append(w);
                    else if (word == 'x') out.append(x);
                    else if (word == 'y') out.append(y);
                    else if (word == 'z') out.append(z);
                    else if (word == 'ا' || word == 'أ' || word == 'ٳ') out.append(_1);
                    else if (word == 'ب') out.append(_2);
                    else if (word == 'ت') out.append(_3);
                    else if (word == 'ث') out.append(_4);
                    else if (word == 'ج') out.append(_5);
                    else if (word == 'ح') out.append(_6);
                    else if (word == 'خ') out.append(_7);
                    else if (word == 'د') out.append(_8);
                    else if (word == 'ذ') out.append(_9);
                    else if (word == 'ر') out.append(_10);
                    else if (word == 'ز') out.append(_11);
                    else if (word == 'س') out.append(_12);
                    else if (word == 'ش') out.append(_13);
                    else if (word == 'ص') out.append(_14);
                    else if (word == 'ض') out.append(_15);
                    else if (word == 'ط') out.append(_16);
                    else if (word == 'ظ') out.append(_17);
                    else if (word == 'ع') out.append(_18);
                    else if (word == 'غ') out.append(_19);
                    else if (word == 'ف') out.append(_20);
                    else if (word == 'ق') out.append(_21);
                    else if (word == 'ك') out.append(_22);
                    else if (word == 'ل') out.append(_23);
                    else if (word == 'م') out.append(_24);
                    else if (word == 'ن') out.append(_25);
                    else if (word == 'ه') out.append(_26);
                    else if (word == 'و') out.append(_27);
                    else if (word == 'ي') out.append(_28);
                    else out.append(word);
                }
            }

            return out.toString();
        } catch (Exception e) {
            return input;
        }
    }

    private String t3(String input) {
        try {
            StringBuilder out = new StringBuilder();
            char A, B, D, E, F, G, I, J, K, L, M, N, O, P, Q, S, T, U, V, W, Y;
            char a, b, d, e, f, g, i, j, k, l, m, n, o, p, q, s, t, u, v, w, y;
            String C, c, H, h, R, r, X, x, Z, z;
            //  _ = AR
            String _1, _2, _3, _4, _5, _6, _7, _8, _9, _10, _11, _12, _13, _14, _15, _16, _17, _18, _19, _20, _21, _22, _23, _24, _25, _26, _27, _28;

            //  set values
            {
                //  EN
                {
                    A = 'ᗩ';
                    B = 'ᗷ';
                    C = "ᑕ↬";
                    D = 'ᗪ';
                    E = 'E';
                    F = 'ᖴ';
                    G = 'G';
                    H = "ᕼ";
                    I = 'I';
                    J = 'ᒍ';
                    K = 'K';
                    L = 'ᒪ';
                    M = 'ᗰ';
                    N = 'ᑎ';
                    O = 'O';
                    P = 'ᑭ';
                    Q = 'ᑫ';
                    R = "ᖇ";
                    S = 'S';
                    T = 'T';
                    U = 'ᑌ';
                    V = 'ᐯ';
                    W = 'ᗯ';
                    X = "᙭";
                    Y = 'Y';
                    Z = "ᘔ";
                }

                //en
                {
                    a = A;
                    b = B;
                    c = C;
                    d = D;
                    e = E;
                    f = F;
                    g = G;
                    h = H;
                    j = J;
                    i = I;
                    k = K;
                    l = L;
                    m = M;
                    n = N;
                    o = O;
                    p = P;
                    q = Q;
                    r = R;
                    s = S;
                    t = T;
                    u = U;
                    v = V;
                    w = W;
                    x = X;
                    y = Y;
                    z = Z;
                }

                //  ar
                {
                    _1 = "أ"; //ا
                    _2 = "بّـ"; // ب
                    _3 = "تْ"; // ت
                    _4 = "ثٌ"; // ث
                    _5 = "جِ"; // ج
                    _6 = "حٍ"; // ح
                    _7 = "خً"; // خ
                    _8 = "دّ"; // د
                    _9 = "ذّ"; // ذ
                    _10 = "رُ"; // ر
                    _11 = "زٍ"; // ز
                    _12 = "سُ"; // س
                    _13 = "شْ"; // ش
                    _14 = "صٍـ"; // ص
                    _15 = "ضُ"; // ض
                    _16 = "طً"; // ط
                    _17 = "ظَ"; // ظ
                    _18 = "عٍ"; // ع
                    _19 = "غَ"; // غ
                    _20 = "فّ"; // ف
                    _21 = "قْ"; // ق
                    _22 = "كُ"; // ك
                    _23 = "لِـ"; // ل
                    _24 = "مِـ"; // م
                    _25 = "ﻧَ"; // ن
                    _26 = "هٌـ"; // ه
                    _27 = "وِ"; //و
                    _28 = "يٌـ"; // ي
                }
            }

            //  loop
            {
                for (int current = 0; current < input.length(); current++) {
                    char word = input.charAt(current);
                    if (word == 'A') out.append(A);
                    else if (word == 'B') out.append(B);
                    else if (word == 'C') out.append(C);
                    else if (word == 'D') out.append(D);
                    else if (word == 'E') out.append(E);
                    else if (word == 'F') out.append(F);
                    else if (word == 'G') out.append(G);
                    else if (word == 'H') out.append(H);
                    else if (word == 'I') out.append(I);
                    else if (word == 'J') out.append(J);
                    else if (word == 'K') out.append(K);
                    else if (word == 'L') out.append(L);
                    else if (word == 'M') out.append(M);
                    else if (word == 'N') out.append(N);
                    else if (word == 'O') out.append(O);
                    else if (word == 'P') out.append(P);
                    else if (word == 'Q') out.append(Q);
                    else if (word == 'R') out.append(R);
                    else if (word == 'S') out.append(S);
                    else if (word == 'T') out.append(T);
                    else if (word == 'U') out.append(U);
                    else if (word == 'V') out.append(V);
                    else if (word == 'W') out.append(W);
                    else if (word == 'X') out.append(X);
                    else if (word == 'Y') out.append(Y);
                    else if (word == 'Z') out.append(Z);
                    else if (word == 'a') out.append(a);
                    else if (word == 'b') out.append(b);
                    else if (word == 'c') out.append(c);
                    else if (word == 'd') out.append(d);
                    else if (word == 'e') out.append(e);
                    else if (word == 'f') out.append(f);
                    else if (word == 'g') out.append(g);
                    else if (word == 'h') out.append(h);
                    else if (word == 'i') out.append(i);
                    else if (word == 'j') out.append(j);
                    else if (word == 'k') out.append(k);
                    else if (word == 'l') out.append(l);
                    else if (word == 'm') out.append(m);
                    else if (word == 'n') out.append(n);
                    else if (word == 'o') out.append(o);
                    else if (word == 'p') out.append(p);
                    else if (word == 'q') out.append(q);
                    else if (word == 'r') out.append(r);
                    else if (word == 's') out.append(s);
                    else if (word == 't') out.append(t);
                    else if (word == 'u') out.append(u);
                    else if (word == 'v') out.append(v);
                    else if (word == 'w') out.append(w);
                    else if (word == 'x') out.append(x);
                    else if (word == 'y') out.append(y);
                    else if (word == 'z') out.append(z);
                    else if (word == 'ا' || word == 'أ' || word == 'ٳ') out.append(_1);
                    else if (word == 'ب') out.append(_2);
                    else if (word == 'ت') out.append(_3);
                    else if (word == 'ث') out.append(_4);
                    else if (word == 'ج') out.append(_5);
                    else if (word == 'ح') out.append(_6);
                    else if (word == 'خ') out.append(_7);
                    else if (word == 'د') out.append(_8);
                    else if (word == 'ذ') out.append(_9);
                    else if (word == 'ر') out.append(_10);
                    else if (word == 'ز') out.append(_11);
                    else if (word == 'س') out.append(_12);
                    else if (word == 'ش') out.append(_13);
                    else if (word == 'ص') out.append(_14);
                    else if (word == 'ض') out.append(_15);
                    else if (word == 'ط') out.append(_16);
                    else if (word == 'ظ') out.append(_17);
                    else if (word == 'ع') out.append(_18);
                    else if (word == 'غ') out.append(_19);
                    else if (word == 'ف') out.append(_20);
                    else if (word == 'ق') out.append(_21);
                    else if (word == 'ك') out.append(_22);
                    else if (word == 'ل') out.append(_23);
                    else if (word == 'م') out.append(_24);
                    else if (word == 'ن') out.append(_25);
                    else if (word == 'ه') out.append(_26);
                    else if (word == 'و') out.append(_27);
                    else if (word == 'ي') out.append(_28);
                    else out.append(word);
                }
            }

            return out.toString();
        } catch (Exception e) {
            return input;
        }
    }

    private String t4(String input) {
        try {
            StringBuilder out = new StringBuilder();
            char A, B, C, D, E, F, G, H, I, J, K, L, M, N, O, P, Q, R, S, T, U, V, W, X, Y, Z;
            char a, b, c, d, e, f, g, h, i, j, k, l, m, n, o, p, q, r, s, t, u, v, w, x, y, z;
            //  _ = AR
            String _1, _2, _3, _4, _5, _6, _7, _8, _9, _10, _11, _12, _13, _14, _15, _16, _17, _18, _19, _20, _21, _22, _23, _24, _25, _26, _27, _28;

            //  set values
            {
                //  EN
                {
                    A = 'ᴀ';
                    B = 'ʙ';
                    C = 'ᴄ';
                    D = 'ᴅ';
                    E = 'ᴇ';
                    F = 'ғ';
                    G = 'ɢ';
                    H = 'ʜ';
                    I = 'ɪ';
                    J = 'ᴊ';
                    K = 'ᴋ';
                    L = 'ʟ';
                    M = 'ᴍ';
                    N = 'ɴ';
                    O = 'ᴏ';
                    P = 'ᴘ';
                    Q = 'ǫ';
                    R = 'ʀ';
                    S = 's';
                    T = 'ᴛ';
                    U = 'ᴜ';
                    V = 'ᴠ';
                    W = 'ᴡ';
                    X = 'x';
                    Y = 'ʏ';
                    Z = 'ᴢ';
                }

                //en
                {
                    a = A;
                    b = B;
                    c = C;
                    d = D;
                    e = E;
                    f = F;
                    g = G;
                    h = H;
                    j = J;
                    i = I;
                    k = K;
                    l = L;
                    m = M;
                    n = N;
                    o = O;
                    p = P;
                    q = Q;
                    r = R;
                    s = S;
                    t = T;
                    u = U;
                    v = V;
                    w = W;
                    x = X;
                    y = Y;
                    z = Z;
                }

                //  ar
                {
                    _1 = "أ"; //ا
                    _2 = "بِ"; // ب
                    _3 = "تْ"; // ت
                    _4 = "ثٌ"; // ث
                    _5 = "جَ"; // ج
                    _6 = "حْ"; // ح
                    _7 = "خِ"; // خ
                    _8 = "دِ"; // د
                    _9 = "ڐ"; // ذ
                    _10 = "رَ"; // ر
                    _11 = "زَ"; // ز
                    _12 = "سُ"; // س
                    _13 = "شٌ"; // ش
                    _14 = "صَ"; // ص
                    _15 = "ڞ"; // ض
                    _16 = "طٌ"; // ط
                    _17 = "ظْ"; // ظ
                    _18 = "عَ"; // ع
                    _19 = "غّ"; // غ
                    _20 = "فْ"; // ف
                    _21 = "قِ"; // ق
                    _22 = "ﻛَ"; // ك
                    _23 = "لَ"; // ل
                    _24 = "مـَ"; // م
                    _25 = "نّ"; // ن
                    _26 = "ﮩـه"; // ه
                    _27 = "ۄ"; // و
                    _28 = "يْ"; // ي
                }
            }

            //  loop
            {
                for (int current = 0; current < input.length(); current++) {
                    char word = input.charAt(current);
                    if (word == 'A') out.append(A);
                    else if (word == 'B') out.append(B);
                    else if (word == 'C') out.append(C);
                    else if (word == 'D') out.append(D);
                    else if (word == 'E') out.append(E);
                    else if (word == 'F') out.append(F);
                    else if (word == 'G') out.append(G);
                    else if (word == 'H') out.append(H);
                    else if (word == 'I') out.append(I);
                    else if (word == 'J') out.append(J);
                    else if (word == 'K') out.append(K);
                    else if (word == 'L') out.append(L);
                    else if (word == 'M') out.append(M);
                    else if (word == 'N') out.append(N);
                    else if (word == 'O') out.append(O);
                    else if (word == 'P') out.append(P);
                    else if (word == 'Q') out.append(Q);
                    else if (word == 'R') out.append(R);
                    else if (word == 'S') out.append(S);
                    else if (word == 'T') out.append(T);
                    else if (word == 'U') out.append(U);
                    else if (word == 'V') out.append(V);
                    else if (word == 'W') out.append(W);
                    else if (word == 'X') out.append(X);
                    else if (word == 'Y') out.append(Y);
                    else if (word == 'Z') out.append(Z);
                    else if (word == 'a') out.append(a);
                    else if (word == 'b') out.append(b);
                    else if (word == 'c') out.append(c);
                    else if (word == 'd') out.append(d);
                    else if (word == 'e') out.append(e);
                    else if (word == 'f') out.append(f);
                    else if (word == 'g') out.append(g);
                    else if (word == 'h') out.append(h);
                    else if (word == 'i') out.append(i);
                    else if (word == 'j') out.append(j);
                    else if (word == 'k') out.append(k);
                    else if (word == 'l') out.append(l);
                    else if (word == 'm') out.append(m);
                    else if (word == 'n') out.append(n);
                    else if (word == 'o') out.append(o);
                    else if (word == 'p') out.append(p);
                    else if (word == 'q') out.append(q);
                    else if (word == 'r') out.append(r);
                    else if (word == 's') out.append(s);
                    else if (word == 't') out.append(t);
                    else if (word == 'u') out.append(u);
                    else if (word == 'v') out.append(v);
                    else if (word == 'w') out.append(w);
                    else if (word == 'x') out.append(x);
                    else if (word == 'y') out.append(y);
                    else if (word == 'z') out.append(z);
                    else if (word == 'ا' || word == 'أ' || word == 'ٳ') out.append(_1);
                    else if (word == 'ب') out.append(_2);
                    else if (word == 'ت') out.append(_3);
                    else if (word == 'ث') out.append(_4);
                    else if (word == 'ج') out.append(_5);
                    else if (word == 'ح') out.append(_6);
                    else if (word == 'خ') out.append(_7);
                    else if (word == 'د') out.append(_8);
                    else if (word == 'ذ') out.append(_9);
                    else if (word == 'ر') out.append(_10);
                    else if (word == 'ز') out.append(_11);
                    else if (word == 'س') out.append(_12);
                    else if (word == 'ش') out.append(_13);
                    else if (word == 'ص') out.append(_14);
                    else if (word == 'ض') out.append(_15);
                    else if (word == 'ط') out.append(_16);
                    else if (word == 'ظ') out.append(_17);
                    else if (word == 'ع') out.append(_18);
                    else if (word == 'غ') out.append(_19);
                    else if (word == 'ف') out.append(_20);
                    else if (word == 'ق') out.append(_21);
                    else if (word == 'ك') out.append(_22);
                    else if (word == 'ل') out.append(_23);
                    else if (word == 'م') out.append(_24);
                    else if (word == 'ن') out.append(_25);
                    else if (word == 'ه') out.append(_26);
                    else if (word == 'و') out.append(_27);
                    else if (word == 'ي') out.append(_28);
                    else out.append(word);
                }
            }

            return out.toString();
        } catch (Exception e) {
            return input;
        }
    }

    private String t5(String input) {
        try {
            StringBuilder out = new StringBuilder();
            String A, B, C, D, E, F, G, H, I, J, K, L, M, N, O, P, Q, R, S, T, U, V, W, X, Y, Z;
            String a, b, c, d, e, f, g, h, i, j, k, l, m, n, o, p, q, r, s, t, u, v, w, x, y, z;
            //  _ = AR
            char _1, _2, _3, _4, _11, _12, _14, _15, _18, _19, _21, _24, _25, _26;
            String _5, _6, _7, _8, _9, _10, _13, _16, _17, _20, _22, _23, _27, _28;

            //  set values
            {
                //  EN
                {
                    A = "𝓐";
                    B = "𝓑";
                    C = "𝓒";
                    D = "𝓓";
                    E = "𝓔";
                    F = "𝓕";
                    G = "𝓖";
                    H = "𝓗";
                    I = "𝓘";
                    J = "𝓙";
                    K = "𝓚";
                    L = "𝓛";
                    M = "𝓜";
                    N = "𝓝";
                    O = "𝓞";
                    P = "𝓟";
                    Q = "𝓠";
                    R = "𝓡";
                    S = "𝓢";
                    T = "𝓣";
                    U = "𝓤";
                    V = "𝓥";
                    W = "𝓦";
                    X = "𝓧";
                    Y = "𝓨";
                    Z = "𝓩";
                }

                //en
                {
                    a = "𝓪";
                    b = "𝓫";
                    c = "𝓬";
                    d = "𝓭";
                    e = "𝓮";
                    f = "𝓯";
                    g = "𝓰";
                    h = "𝓱";
                    i = "𝓲";
                    j = "𝓳";
                    k = "𝓴";
                    l = "𝓵";
                    m = "𝓶";
                    n = "𝓷";
                    o = "𝓸";
                    p = "𝓹";
                    q = "𝓺";
                    r = "𝓻";
                    s = "𝓼";
                    t = "𝓽";
                    u = "𝓾";
                    v = "𝓿";
                    w = "𝔀";
                    x = "𝔁";
                    y = "𝔂";
                    z = "𝔃";
                }

                //  ar
                {
                    _1 = 'أ'; //ا
                    _2 = 'ب'; // ب
                    _3 = 'ت'; // ت
                    _4 = 'ث'; // ث
                    _5 = "جٍ"; // ج
                    _6 = "حٍ"; // ح
                    _7 = "خـ"; // خ
                    _8 = "دِ"; // د
                    _9 = "ڌ"; // ذ
                    _10 = "رٍ"; // ر
                    _11 = 'ز'; // ز
                    _12 = 'س'; // س
                    _13 = "شُ"; // ش
                    _14 = 'ص'; // ص
                    _15 = 'ض'; // ض
                    _16 = "طُ"; // ط
                    _17 = "ظً"; // ظ
                    _18 = 'ع'; // ع
                    _19 = 'غ'; // غ
                    _20 = "فَ"; // ف
                    _21 = 'ق'; // ق
                    _22 = "گ"; // ك
                    _23 = "لُ"; // ل
                    _24 = 'م'; // م
                    _25 = 'ن'; // ن
                    _26 = 'ه'; // ه
                    _27 = "ۆ"; // و
                    _28 = "يَ"; // ي
                }
            }

            //  loop
            {
                for (int current = 0; current < input.length(); current++) {
                    char word = input.charAt(current);
                    if (word == 'A') out.append(A);
                    else if (word == 'B') out.append(B);
                    else if (word == 'C') out.append(C);
                    else if (word == 'D') out.append(D);
                    else if (word == 'E') out.append(E);
                    else if (word == 'F') out.append(F);
                    else if (word == 'G') out.append(G);
                    else if (word == 'H') out.append(H);
                    else if (word == 'I') out.append(I);
                    else if (word == 'J') out.append(J);
                    else if (word == 'K') out.append(K);
                    else if (word == 'L') out.append(L);
                    else if (word == 'M') out.append(M);
                    else if (word == 'N') out.append(N);
                    else if (word == 'O') out.append(O);
                    else if (word == 'P') out.append(P);
                    else if (word == 'Q') out.append(Q);
                    else if (word == 'R') out.append(R);
                    else if (word == 'S') out.append(S);
                    else if (word == 'T') out.append(T);
                    else if (word == 'U') out.append(U);
                    else if (word == 'V') out.append(V);
                    else if (word == 'W') out.append(W);
                    else if (word == 'X') out.append(X);
                    else if (word == 'Y') out.append(Y);
                    else if (word == 'Z') out.append(Z);
                    else if (word == 'a') out.append(a);
                    else if (word == 'b') out.append(b);
                    else if (word == 'c') out.append(c);
                    else if (word == 'd') out.append(d);
                    else if (word == 'e') out.append(e);
                    else if (word == 'f') out.append(f);
                    else if (word == 'g') out.append(g);
                    else if (word == 'h') out.append(h);
                    else if (word == 'i') out.append(i);
                    else if (word == 'j') out.append(j);
                    else if (word == 'k') out.append(k);
                    else if (word == 'l') out.append(l);
                    else if (word == 'm') out.append(m);
                    else if (word == 'n') out.append(n);
                    else if (word == 'o') out.append(o);
                    else if (word == 'p') out.append(p);
                    else if (word == 'q') out.append(q);
                    else if (word == 'r') out.append(r);
                    else if (word == 's') out.append(s);
                    else if (word == 't') out.append(t);
                    else if (word == 'u') out.append(u);
                    else if (word == 'v') out.append(v);
                    else if (word == 'w') out.append(w);
                    else if (word == 'x') out.append(x);
                    else if (word == 'y') out.append(y);
                    else if (word == 'z') out.append(z);
                    else if (word == 'ا' || word == 'أ' || word == 'ٳ') out.append(_1);
                    else if (word == 'ب') out.append(_2);
                    else if (word == 'ت') out.append(_3);
                    else if (word == 'ث') out.append(_4);
                    else if (word == 'ج') out.append(_5);
                    else if (word == 'ح') out.append(_6);
                    else if (word == 'خ') out.append(_7);
                    else if (word == 'د') out.append(_8);
                    else if (word == 'ذ') out.append(_9);
                    else if (word == 'ر') out.append(_10);
                    else if (word == 'ز') out.append(_11);
                    else if (word == 'س') out.append(_12);
                    else if (word == 'ش') out.append(_13);
                    else if (word == 'ص') out.append(_14);
                    else if (word == 'ض') out.append(_15);
                    else if (word == 'ط') out.append(_16);
                    else if (word == 'ظ') out.append(_17);
                    else if (word == 'ع') out.append(_18);
                    else if (word == 'غ') out.append(_19);
                    else if (word == 'ف') out.append(_20);
                    else if (word == 'ق') out.append(_21);
                    else if (word == 'ك') out.append(_22);
                    else if (word == 'ل') out.append(_23);
                    else if (word == 'م') out.append(_24);
                    else if (word == 'ن') out.append(_25);
                    else if (word == 'ه') out.append(_26);
                    else if (word == 'و') out.append(_27);
                    else if (word == 'ي') out.append(_28);
                    else out.append(word);
                }
            }

            return out.toString();
        } catch (Exception e) {
            return input;
        }
    }

    private String t6(String input) {
        try {
            StringBuilder out = new StringBuilder();
            char A, B, C, D, E, F, G, H, I, J, K, L, M, N, O, P, Q, R, S, T, U, V, W, X, Y, Z;
            char a, b, c, d, e, f, g, h, i, j, k, l, m, n, o, p, q, r, s, t, u, v, w, x, y, z;
            //  _ = AR
            char _1, _7, _8, _9, _10, _11, _12, _13, _14, _15, _18, _20, _23, _25, _27, _28;
            String _2, _3, _4, _5, _6, _16, _17, _19, _21, _22, _24, _26;

            //  set values
            {
                //  EN
                {
                    A = 'ᴀ';
                    B = 'ʙ';
                    C = 'ᴄ';
                    D = 'ᴅ';
                    E = 'ᴇ';
                    F = 'ғ';
                    G = 'ɢ';
                    H = 'ʜ';
                    I = 'ɪ';
                    J = 'ᴊ';
                    K = 'ᴋ';
                    L = 'ʟ';
                    M = 'ᴍ';
                    N = 'ɴ';
                    O = 'ᴏ';
                    P = 'ᴘ';
                    Q = 'ǫ';
                    R = 'ʀ';
                    S = 's';
                    T = 'ᴛ';
                    U = 'ᴜ';
                    V = 'ᴠ';
                    W = 'ᴡ';
                    X = 'x';
                    Y = 'ʏ';
                    Z = 'ᴢ';
                }

                //en
                {
                    a = A;
                    b = B;
                    c = C;
                    d = D;
                    e = E;
                    f = F;
                    g = G;
                    h = H;
                    j = J;
                    i = I;
                    k = K;
                    l = L;
                    m = M;
                    n = N;
                    o = O;
                    p = P;
                    q = Q;
                    r = R;
                    s = S;
                    t = T;
                    u = U;
                    v = V;
                    w = W;
                    x = X;
                    y = Y;
                    z = Z;
                }

                //  ar
                {
                    _1 = 'أ'; //ا
                    _2 = "بـ♥̨̥̬̩"; // ب
                    _3 = "تـ♥̨̥̬̩"; // ت
                    _4 = "ثـ♥̨̥̬̩"; // ث
                    _5 = "جـ♥̨̥̬̩"; // ج
                    _6 = "حـ♥̨̥̬̩"; // ح
                    _7 = 'خ'; // خ
                    _8 = 'د'; // د
                    _9 = 'ذ'; // ذ
                    _10 = 'ر'; // ر
                    _11 = 'ز'; // ز
                    _12 = 'س'; // س
                    _13 = 'ش'; // ش
                    _14 = 'ص'; // ص
                    _15 = 'ض'; // ض
                    _16 = "ط♥̨̥̬̩"; // ط
                    _17 = "ظ♥̨̥̬̩"; // ظ
                    _18 = 'ع'; // ع
                    _19 = "غ♥̨̥̬̩"; // غ
                    _20 = 'ف'; // ف
                    _21 = "قـ♥̨̥̬̩"; // ق
                    _22 = "گ♥̨̥̬̩"; // ك
                    _23 = 'ل'; // ل
                    _24 = "مـ♥̨̥̬̩"; // م
                    _25 = 'ن'; // ن
                    _26 = "هـ♥̨̥̬̩ـ"; // ه
                    _27 = 'و'; // و
                    _28 = 'ي'; // ي
                }
            }

            //  loop
            {
                for (int current = 0; current < input.length(); current++) {
                    char word = input.charAt(current);
                    if (word == 'A') out.append(A);
                    else if (word == 'B') out.append(B);
                    else if (word == 'C') out.append(C);
                    else if (word == 'D') out.append(D);
                    else if (word == 'E') out.append(E);
                    else if (word == 'F') out.append(F);
                    else if (word == 'G') out.append(G);
                    else if (word == 'H') out.append(H);
                    else if (word == 'I') out.append(I);
                    else if (word == 'J') out.append(J);
                    else if (word == 'K') out.append(K);
                    else if (word == 'L') out.append(L);
                    else if (word == 'M') out.append(M);
                    else if (word == 'N') out.append(N);
                    else if (word == 'O') out.append(O);
                    else if (word == 'P') out.append(P);
                    else if (word == 'Q') out.append(Q);
                    else if (word == 'R') out.append(R);
                    else if (word == 'S') out.append(S);
                    else if (word == 'T') out.append(T);
                    else if (word == 'U') out.append(U);
                    else if (word == 'V') out.append(V);
                    else if (word == 'W') out.append(W);
                    else if (word == 'X') out.append(X);
                    else if (word == 'Y') out.append(Y);
                    else if (word == 'Z') out.append(Z);
                    else if (word == 'a') out.append(a);
                    else if (word == 'b') out.append(b);
                    else if (word == 'c') out.append(c);
                    else if (word == 'd') out.append(d);
                    else if (word == 'e') out.append(e);
                    else if (word == 'f') out.append(f);
                    else if (word == 'g') out.append(g);
                    else if (word == 'h') out.append(h);
                    else if (word == 'i') out.append(i);
                    else if (word == 'j') out.append(j);
                    else if (word == 'k') out.append(k);
                    else if (word == 'l') out.append(l);
                    else if (word == 'm') out.append(m);
                    else if (word == 'n') out.append(n);
                    else if (word == 'o') out.append(o);
                    else if (word == 'p') out.append(p);
                    else if (word == 'q') out.append(q);
                    else if (word == 'r') out.append(r);
                    else if (word == 's') out.append(s);
                    else if (word == 't') out.append(t);
                    else if (word == 'u') out.append(u);
                    else if (word == 'v') out.append(v);
                    else if (word == 'w') out.append(w);
                    else if (word == 'x') out.append(x);
                    else if (word == 'y') out.append(y);
                    else if (word == 'z') out.append(z);
                    else if (word == 'ا' || word == 'أ' || word == 'ٳ') out.append(_1);
                    else if (word == 'ب') out.append(_2);
                    else if (word == 'ت') out.append(_3);
                    else if (word == 'ث') out.append(_4);
                    else if (word == 'ج') out.append(_5);
                    else if (word == 'ح') out.append(_6);
                    else if (word == 'خ') out.append(_7);
                    else if (word == 'د') out.append(_8);
                    else if (word == 'ذ') out.append(_9);
                    else if (word == 'ر') out.append(_10);
                    else if (word == 'ز') out.append(_11);
                    else if (word == 'س') out.append(_12);
                    else if (word == 'ش') out.append(_13);
                    else if (word == 'ص') out.append(_14);
                    else if (word == 'ض') out.append(_15);
                    else if (word == 'ط') out.append(_16);
                    else if (word == 'ظ') out.append(_17);
                    else if (word == 'ع') out.append(_18);
                    else if (word == 'غ') out.append(_19);
                    else if (word == 'ف') out.append(_20);
                    else if (word == 'ق') out.append(_21);
                    else if (word == 'ك') out.append(_22);
                    else if (word == 'ل') out.append(_23);
                    else if (word == 'م') out.append(_24);
                    else if (word == 'ن') out.append(_25);
                    else if (word == 'ه') out.append(_26);
                    else if (word == 'و') out.append(_27);
                    else if (word == 'ي') out.append(_28);
                    else out.append(word);
                }
            }

            return out.toString();
        } catch (Exception e) {
            return input;
        }
    }

    private String t7(String input) {
        try {
            StringBuilder out = new StringBuilder();
            char C, D, E, F, G, H, I, K, L, N, P, Q, R, T, U, V, W, X, Y, Z;
            char c, d, e, f, g, h, i, k, l, n, p, q, r, t, u, v, w, x, y, z;
            String A, B, J, M, O, S;
            String a, b, j, m, o, s;
            //  _ = AR
            String _1, _3, _5, _6, _7, _8, _16, _18, _20, _23, _24, _25, _26, _28;
            char _2, _4, _9, _10, _11, _12, _13, _14, _15, _17, _19, _21, _22, _27;


            //  set values
            {
                //  EN
                {
                    A = "Å";
                    B = "ß";
                    C = 'Ç';
                    D = 'Ð';
                    E = 'Ê';
                    F = 'F';
                    G = 'G';
                    H = 'H';
                    I = 'Î';
                    J = "J";
                    K = 'K';
                    L = 'L';
                    M = "M";
                    N = 'Ñ';
                    O = "Ô";
                    P = 'Þ';
                    Q = 'Q';
                    R = 'R';
                    S = "§";
                    T = 'T';
                    U = 'Ù';
                    V = 'V';
                    W = 'W';
                    X = 'X';
                    Y = 'Ý';
                    Z = 'Z';
                }

                //en
                {
                    a = "à";
                    b = "ß";
                    c = 'ç';
                    d = 'ð';
                    e = 'ê';
                    f = 'f';
                    g = 'g';
                    h = 'h';
                    i = 'î';
                    j = "j";
                    k = 'k';
                    l = 'l';
                    m = "m";
                    n = 'n';
                    o = "ø";
                    p = 'þ';
                    q = 'q';
                    r = 'r';
                    s = "s";
                    t = '৳';
                    u = 'û';
                    v = 'v';
                    w = 'w';
                    x = 'x';
                    y = 'ý';
                    z = 'z';
                }

                //  ar
                {
                    _1 = "أ̍"; //ا
                    _2 = 'ب'; // ب
                    _3 = "ت"; // ت
                    _4 = 'ث'; // ث
                    _5 = "جۚ"; // ج
                    _6 = "حۡ"; // ح
                    _7 = "خۡ"; // خ
                    _8 = "د⍣"; // د
                    _9 = 'ذ'; // ذ
                    _10 = 'ر'; // ر
                    _11 = 'ز'; // ز
                    _12 = 'س'; // س
                    _13 = 'ش'; // ش
                    _14 = 'ص'; // ص
                    _15 = 'ض'; // ض
                    _16 = "ط⅔"; // ط
                    _17 = 'ظ'; // ظ
                    _18 = "↬ع"; // ع
                    _19 = 'غ'; // غ
                    _20 = "ف"; // ف
                    _21 = 'ق'; // ق
                    _22 = 'ك'; // ك
                    _23 = "ل"; // ل
                    _24 = "مۭ"; // م
                    _25 = "نۨ"; // ن
                    _26 = "هـ\uD80C\uDDFBـ"; // ه
                    _27 = 'و'; // و
                    _28 = "☭يۧ"; // ي
                }
            }

            //  loop
            {
                for (int current = 0; current < input.length(); current++) {
                    char word = input.charAt(current);
                    if (word == 'A') out.append(A);
                    else if (word == 'B') out.append(B);
                    else if (word == 'C') out.append(C);
                    else if (word == 'D') out.append(D);
                    else if (word == 'E') out.append(E);
                    else if (word == 'F') out.append(F);
                    else if (word == 'G') out.append(G);
                    else if (word == 'H') out.append(H);
                    else if (word == 'I') out.append(I);
                    else if (word == 'J') out.append(J);
                    else if (word == 'K') out.append(K);
                    else if (word == 'L') out.append(L);
                    else if (word == 'M') out.append(M);
                    else if (word == 'N') out.append(N);
                    else if (word == 'O') out.append(O);
                    else if (word == 'P') out.append(P);
                    else if (word == 'Q') out.append(Q);
                    else if (word == 'R') out.append(R);
                    else if (word == 'S') out.append(S);
                    else if (word == 'T') out.append(T);
                    else if (word == 'U') out.append(U);
                    else if (word == 'V') out.append(V);
                    else if (word == 'W') out.append(W);
                    else if (word == 'X') out.append(X);
                    else if (word == 'Y') out.append(Y);
                    else if (word == 'Z') out.append(Z);
                    else if (word == 'a') out.append(a);
                    else if (word == 'b') out.append(b);
                    else if (word == 'c') out.append(c);
                    else if (word == 'd') out.append(d);
                    else if (word == 'e') out.append(e);
                    else if (word == 'f') out.append(f);
                    else if (word == 'g') out.append(g);
                    else if (word == 'h') out.append(h);
                    else if (word == 'i') out.append(i);
                    else if (word == 'j') out.append(j);
                    else if (word == 'k') out.append(k);
                    else if (word == 'l') out.append(l);
                    else if (word == 'm') out.append(m);
                    else if (word == 'n') out.append(n);
                    else if (word == 'o') out.append(o);
                    else if (word == 'p') out.append(p);
                    else if (word == 'q') out.append(q);
                    else if (word == 'r') out.append(r);
                    else if (word == 's') out.append(s);
                    else if (word == 't') out.append(t);
                    else if (word == 'u') out.append(u);
                    else if (word == 'v') out.append(v);
                    else if (word == 'w') out.append(w);
                    else if (word == 'x') out.append(x);
                    else if (word == 'y') out.append(y);
                    else if (word == 'z') out.append(z);
                    else if (word == 'ا' || word == 'أ' || word == 'ٳ') out.append(_1);
                    else if (word == 'ب') out.append(_2);
                    else if (word == 'ت') out.append(_3);
                    else if (word == 'ث') out.append(_4);
                    else if (word == 'ج') out.append(_5);
                    else if (word == 'ح') out.append(_6);
                    else if (word == 'خ') out.append(_7);
                    else if (word == 'د') out.append(_8);
                    else if (word == 'ذ') out.append(_9);
                    else if (word == 'ر') out.append(_10);
                    else if (word == 'ز') out.append(_11);
                    else if (word == 'س') out.append(_12);
                    else if (word == 'ش') out.append(_13);
                    else if (word == 'ص') out.append(_14);
                    else if (word == 'ض') out.append(_15);
                    else if (word == 'ط') out.append(_16);
                    else if (word == 'ظ') out.append(_17);
                    else if (word == 'ع') out.append(_18);
                    else if (word == 'غ') out.append(_19);
                    else if (word == 'ف') out.append(_20);
                    else if (word == 'ق') out.append(_21);
                    else if (word == 'ك') out.append(_22);
                    else if (word == 'ل') out.append(_23);
                    else if (word == 'م') out.append(_24);
                    else if (word == 'ن') out.append(_25);
                    else if (word == 'ه') out.append(_26);
                    else if (word == 'و') out.append(_27);
                    else if (word == 'ي') out.append(_28);
                    else out.append(word);
                }
            }

            return out.toString();
        } catch (Exception e) {
            return input;
        }
    }

    private String t8(String input) {
        try {
            StringBuilder out = new StringBuilder();
            char A, C, D, E, F, H, I, K, L, M, N, P, Q, R, S, T, V, W, X, Y;
            char a, c, d, e, f, h, i, k, l, m, n, p, q, r, s, t, v, w, x, y;
            String B, b, G, g, J, j, O, o, U, u, Z, z;
            //  _ = AR
            String _1, _2, _3, _4, _5, _6, _7, _8, _9, _10, _11, _12, _13, _14, _15, _16, _17, _18, _19, _20, _21, _22, _23, _24, _25, _26, _27, _28;

            //  set values
            {
                //  EN
                {
                    A = 'å';
                    B = "ß☬";
                    C = '¢';
                    D = 'Ð';
                    E = 'ê';
                    F = '£';
                    G = "g";
                    H = 'h';
                    I = 'ï';
                    J = "✯j";
                    K = 'k';
                    L = 'l';
                    M = 'm';
                    N = 'ñ';
                    O = "ð";
                    P = 'þ';
                    Q = 'q';
                    R = 'r';
                    S = '§';
                    T = 't';
                    U = "µ";
                    V = 'v';
                    W = 'w';
                    X = 'x';
                    Y = '¥';
                    Z = "z";
                }

                //en
                {
                    a = A;
                    b = B;
                    c = C;
                    d = D;
                    e = E;
                    f = F;
                    g = G;
                    h = H;
                    j = J;
                    i = I;
                    k = K;
                    l = L;
                    m = M;
                    n = N;
                    o = O;
                    p = P;
                    q = Q;
                    r = R;
                    s = S;
                    t = T;
                    u = U;
                    v = V;
                    w = W;
                    x = X;
                    y = Y;
                    z = Z;
                }

                //  ar
                {
                    _1 = "أ"; //ا
                    _2 = "̜̌ب"; // ب
                    _3 = "تـ"; // ت
                    _4 = "ثـ"; // ث
                    _5 = "جٍ"; // ج
                    _6 = "ح"; // ح
                    _7 = "خ"; // خ
                    _8 = "ﮃ"; // د
                    _9 = "ذ"; // ذ
                    _10 = "رٍ"; // ر
                    _11 = "زً"; // ز
                    _12 = "سًٌُُ"; // س
                    _13 = "شُ"; // ش
                    _14 = "ص"; // ص
                    _15 = "ض"; // ض
                    _16 = "طُ"; // ط
                    _17 = "ظً"; // ظ
                    _18 = "۶"; // ع
                    _19 = "غ"; // غ
                    _20 = "فَ"; // ف
                    _21 = "ق"; // ق
                    _22 = "گ"; // ك
                    _23 = "لُ"; // ل
                    _24 = "مـ"; // م
                    _25 = "ن"; // ن
                    _26 = "ه̷̸̐ـ"; // ه
                    _27 = "ۈ"; // و
                    _28 = "يَ"; // ي
                }
            }

            //  loop
            {
                for (int current = 0; current < input.length(); current++) {
                    char word = input.charAt(current);
                    if (word == 'A') out.append(A);
                    else if (word == 'B') out.append(B);
                    else if (word == 'C') out.append(C);
                    else if (word == 'D') out.append(D);
                    else if (word == 'E') out.append(E);
                    else if (word == 'F') out.append(F);
                    else if (word == 'G') out.append(G);
                    else if (word == 'H') out.append(H);
                    else if (word == 'I') out.append(I);
                    else if (word == 'J') out.append(J);
                    else if (word == 'K') out.append(K);
                    else if (word == 'L') out.append(L);
                    else if (word == 'M') out.append(M);
                    else if (word == 'N') out.append(N);
                    else if (word == 'O') out.append(O);
                    else if (word == 'P') out.append(P);
                    else if (word == 'Q') out.append(Q);
                    else if (word == 'R') out.append(R);
                    else if (word == 'S') out.append(S);
                    else if (word == 'T') out.append(T);
                    else if (word == 'U') out.append(U);
                    else if (word == 'V') out.append(V);
                    else if (word == 'W') out.append(W);
                    else if (word == 'X') out.append(X);
                    else if (word == 'Y') out.append(Y);
                    else if (word == 'Z') out.append(Z);
                    else if (word == 'a') out.append(a);
                    else if (word == 'b') out.append(b);
                    else if (word == 'c') out.append(c);
                    else if (word == 'd') out.append(d);
                    else if (word == 'e') out.append(e);
                    else if (word == 'f') out.append(f);
                    else if (word == 'g') out.append(g);
                    else if (word == 'h') out.append(h);
                    else if (word == 'i') out.append(i);
                    else if (word == 'j') out.append(j);
                    else if (word == 'k') out.append(k);
                    else if (word == 'l') out.append(l);
                    else if (word == 'm') out.append(m);
                    else if (word == 'n') out.append(n);
                    else if (word == 'o') out.append(o);
                    else if (word == 'p') out.append(p);
                    else if (word == 'q') out.append(q);
                    else if (word == 'r') out.append(r);
                    else if (word == 's') out.append(s);
                    else if (word == 't') out.append(t);
                    else if (word == 'u') out.append(u);
                    else if (word == 'v') out.append(v);
                    else if (word == 'w') out.append(w);
                    else if (word == 'x') out.append(x);
                    else if (word == 'y') out.append(y);
                    else if (word == 'z') out.append(z);
                    else if (word == 'ا' || word == 'أ' || word == 'ٳ') out.append(_1);
                    else if (word == 'ب') out.append(_2);
                    else if (word == 'ت') out.append(_3);
                    else if (word == 'ث') out.append(_4);
                    else if (word == 'ج') out.append(_5);
                    else if (word == 'ح') out.append(_6);
                    else if (word == 'خ') out.append(_7);
                    else if (word == 'د') out.append(_8);
                    else if (word == 'ذ') out.append(_9);
                    else if (word == 'ر') out.append(_10);
                    else if (word == 'ز') out.append(_11);
                    else if (word == 'س') out.append(_12);
                    else if (word == 'ش') out.append(_13);
                    else if (word == 'ص') out.append(_14);
                    else if (word == 'ض') out.append(_15);
                    else if (word == 'ط') out.append(_16);
                    else if (word == 'ظ') out.append(_17);
                    else if (word == 'ع') out.append(_18);
                    else if (word == 'غ') out.append(_19);
                    else if (word == 'ف') out.append(_20);
                    else if (word == 'ق') out.append(_21);
                    else if (word == 'ك') out.append(_22);
                    else if (word == 'ل') out.append(_23);
                    else if (word == 'م') out.append(_24);
                    else if (word == 'ن') out.append(_25);
                    else if (word == 'ه') out.append(_26);
                    else if (word == 'و') out.append(_27);
                    else if (word == 'ي') out.append(_28);
                    else out.append(word);
                }
            }

            return out.toString();
        } catch (Exception e) {
            return input;
        }
    }

    private String t9(String input) {
        try {
            StringBuilder out = new StringBuilder();
            char A, B, C, D, E, F, G, H, I, J, K, L, M, N, O, P, Q, R, S, T, U, V, W, X, Y, Z;
            char a, b, c, d, e, f, g, h, i, j, k, l, m, n, o, p, q, r, s, t, u, v, w, x, y, z;
            //  _ = AR
            String _1, _2, _3, _4, _5, _6, _7, _8, _9, _10, _11, _12, _13, _14, _15, _16, _17, _18, _19, _20, _21, _22, _23, _24, _25, _26, _27, _28;

            //  set values
            {
                //  EN
                {
                    A = 'Ĥ';
                    B = 'B';
                    C = 'Ĉ';
                    D = 'Đ';
                    E = 'Ĕ';
                    F = 'F';
                    G = 'Ğ';
                    H = 'Ħ';
                    I = 'Ĩ';
                    J = 'J';
                    K = 'K';
                    L = 'L';
                    M = 'M';
                    N = 'Ŋ';
                    O = 'Ő';
                    P = 'P';
                    Q = 'Q';
                    R = 'R';
                    S = 'S';
                    T = 'Ţ';
                    U = 'Ŭ';
                    V = 'V';
                    W = 'Ŵ';
                    X = 'X';
                    Y = 'Y';
                    Z = 'Ź';
                }

                //en
                {
                    a = 'ă';
                    b = 'b';
                    c = 'ĉ';
                    d = 'ď';
                    e = 'ĕ';
                    f = 'f';
                    g = 'ĝ';
                    h = 'ħ';
                    i = 'į';
                    j = 'j';
                    k = 'k';
                    l = 'l';
                    m = 'm';
                    n = 'ŋ';
                    o = 'ő';
                    p = 'p';
                    q = 'q';
                    r = 'r';
                    s = 's';
                    t = 'ŧ';
                    u = 'ŭ';
                    v = 'v';
                    w = 'ŵ';
                    x = 'x';
                    y = 'y';
                    z = 'ź';
                }

                //  ar
                {
                    _1 = "ا"; //ا
                    _2 = "بہ"; // ب
                    _3 = "تہ"; // ت
                    _4 = "ثہ"; // ث
                    _5 = "جہ"; // ج
                    _6 = "حہ"; // ح
                    _7 = "خہ"; // خ
                    _8 = "د"; // د
                    _9 = "ذ"; // ذ
                    _10 = "ر"; // ر
                    _11 = "ز"; // ز
                    _12 = "سہ"; // س
                    _13 = "شہ"; // ش
                    _14 = "صہ"; // ص
                    _15 = "ض"; // ض
                    _16 = "طہ"; // ط
                    _17 = "ظہ"; // ظ
                    _18 = "عہ"; // ع
                    _19 = "غہ"; // غ
                    _20 = "فہ"; // ف
                    _21 = "قہ"; // ق
                    _22 = "كہ"; // ك
                    _23 = "ل"; // ل
                    _24 = "مہ"; // م
                    _25 = "نہ"; // ن
                    _26 = "هـ"; // ه
                    _27 = "و"; // و
                    _28 = "يہ"; // ي
                }
            }

            //  loop
            {
                for (int current = 0; current < input.length(); current++) {
                    char word = input.charAt(current);
                    if (word == 'A') out.append(A);
                    else if (word == 'B') out.append(B);
                    else if (word == 'C') out.append(C);
                    else if (word == 'D') out.append(D);
                    else if (word == 'E') out.append(E);
                    else if (word == 'F') out.append(F);
                    else if (word == 'G') out.append(G);
                    else if (word == 'H') out.append(H);
                    else if (word == 'I') out.append(I);
                    else if (word == 'J') out.append(J);
                    else if (word == 'K') out.append(K);
                    else if (word == 'L') out.append(L);
                    else if (word == 'M') out.append(M);
                    else if (word == 'N') out.append(N);
                    else if (word == 'O') out.append(O);
                    else if (word == 'P') out.append(P);
                    else if (word == 'Q') out.append(Q);
                    else if (word == 'R') out.append(R);
                    else if (word == 'S') out.append(S);
                    else if (word == 'T') out.append(T);
                    else if (word == 'U') out.append(U);
                    else if (word == 'V') out.append(V);
                    else if (word == 'W') out.append(W);
                    else if (word == 'X') out.append(X);
                    else if (word == 'Y') out.append(Y);
                    else if (word == 'Z') out.append(Z);
                    else if (word == 'a') out.append(a);
                    else if (word == 'b') out.append(b);
                    else if (word == 'c') out.append(c);
                    else if (word == 'd') out.append(d);
                    else if (word == 'e') out.append(e);
                    else if (word == 'f') out.append(f);
                    else if (word == 'g') out.append(g);
                    else if (word == 'h') out.append(h);
                    else if (word == 'i') out.append(i);
                    else if (word == 'j') out.append(j);
                    else if (word == 'k') out.append(k);
                    else if (word == 'l') out.append(l);
                    else if (word == 'm') out.append(m);
                    else if (word == 'n') out.append(n);
                    else if (word == 'o') out.append(o);
                    else if (word == 'p') out.append(p);
                    else if (word == 'q') out.append(q);
                    else if (word == 'r') out.append(r);
                    else if (word == 's') out.append(s);
                    else if (word == 't') out.append(t);
                    else if (word == 'u') out.append(u);
                    else if (word == 'v') out.append(v);
                    else if (word == 'w') out.append(w);
                    else if (word == 'x') out.append(x);
                    else if (word == 'y') out.append(y);
                    else if (word == 'z') out.append(z);
                    else if (word == 'ا' || word == 'أ' || word == 'ٳ') out.append(_1);
                    else if (word == 'ب') out.append(_2);
                    else if (word == 'ت') out.append(_3);
                    else if (word == 'ث') out.append(_4);
                    else if (word == 'ج') out.append(_5);
                    else if (word == 'ح') out.append(_6);
                    else if (word == 'خ') out.append(_7);
                    else if (word == 'د') out.append(_8);
                    else if (word == 'ذ') out.append(_9);
                    else if (word == 'ر') out.append(_10);
                    else if (word == 'ز') out.append(_11);
                    else if (word == 'س') out.append(_12);
                    else if (word == 'ش') out.append(_13);
                    else if (word == 'ص') out.append(_14);
                    else if (word == 'ض') out.append(_15);
                    else if (word == 'ط') out.append(_16);
                    else if (word == 'ظ') out.append(_17);
                    else if (word == 'ع') out.append(_18);
                    else if (word == 'غ') out.append(_19);
                    else if (word == 'ف') out.append(_20);
                    else if (word == 'ق') out.append(_21);
                    else if (word == 'ك') out.append(_22);
                    else if (word == 'ل') out.append(_23);
                    else if (word == 'م') out.append(_24);
                    else if (word == 'ن') out.append(_25);
                    else if (word == 'ه') out.append(_26);
                    else if (word == 'و') out.append(_27);
                    else if (word == 'ي') out.append(_28);
                    else out.append(word);
                }
            }

            return out.toString();
        } catch (Exception e) {
            return input;
        }
    }

    private String t10(String input) {
        try {
            StringBuilder out = new StringBuilder();
            char B, D, E, F, H, I, J, K, L, M, P, Q, R, S, U, V, W, X, Y;
            char b, d, e, f, h, i, j, k, l, m, p, q, r, s, u, v, w, x, y;
            String A, a, C, c, G, g, N, n, O, o, T, t, Z, z;
            //  _ = AR
            String _1, _2, _3, _4, _5, _6, _7, _8, _9, _10, _11, _12, _13, _14, _15, _16, _17, _18, _19, _20, _21, _22, _23, _24, _25, _26, _27, _28;

            //  set values
            {
                //  EN
                {
                    A = "Ă";
                    B = 'B';
                    C = "Ĉ";
                    D = 'Đ';
                    E = 'Ė';
                    F = 'F';
                    G = "Ģ";
                    H = 'H';
                    I = 'İ';
                    J = 'J';
                    K = 'K';
                    L = 'L';
                    M = 'M';
                    N = "Ŋ";
                    O = "Ő";
                    P = 'P';
                    Q = 'Q';
                    R = 'R';
                    S = 'S';
                    T = "Ţ";
                    U = 'Ŭ';
                    V = 'V';
                    W = 'Ŵ';
                    X = 'X';
                    Y = 'Y';
                    Z = "Ź";
                }

                //en
                {
                    a = "ă";
                    b = 'b';
                    c = "ĉ";
                    d = 'ď';
                    e = 'ė';
                    f = 'f';
                    g = "ģ";
                    h = 'ħ';
                    i = 'į';
                    j = 'j';
                    k = 'k';
                    l = 'l';
                    m = 'm';
                    n = "ŋ";
                    o = "ő";
                    p = 'p';
                    q = 'q';
                    r = 'r';
                    s = 's';
                    t = "ţ";
                    u = 'ŭ';
                    v = 'v';
                    w = 'ŵ';
                    x = 'x';
                    y = 'y';
                    z = "ź";
                }

                //  ar
                {
                    _1 = "أ"; //ا
                    _2 = "بٰٰ"; // ب
                    _3 = "تہٰ"; // ت
                    _4 = "ثہٰـ"; // ث
                    _5 = "ج"; // ج
                    _6 = "حہٰ"; // ح
                    _7 = "خ"; // خ
                    _8 = "د"; // د
                    _9 = "ذ"; // ذ
                    _10 = "ر"; // ر
                    _11 = "ز"; // ز
                    _12 = "سہٰ"; // س
                    _13 = "ش"; // ش
                    _14 = "صہٰ"; // ص
                    _15 = "ض"; // ض
                    _16 = "طہٰ"; // ط
                    _17 = "ظ"; // ظ
                    _18 = "ع"; // ع
                    _19 = "غ"; // غ
                    _20 = "فہٰ"; // ف
                    _21 = "ق"; // ق
                    _22 = "كہٰ"; // ك
                    _23 = "لہٰ"; // ل
                    _24 = "م"; // م
                    _25 = "ن"; // ن
                    _26 = "هـ"; // ه
                    _27 = "و"; // و
                    _28 = "يٰ"; // ي
                }
            }

            //  loop
            {
                for (int current = 0; current < input.length(); current++) {
                    char word = input.charAt(current);
                    if (word == 'A') out.append(A);
                    else if (word == 'B') out.append(B);
                    else if (word == 'C') out.append(C);
                    else if (word == 'D') out.append(D);
                    else if (word == 'E') out.append(E);
                    else if (word == 'F') out.append(F);
                    else if (word == 'G') out.append(G);
                    else if (word == 'H') out.append(H);
                    else if (word == 'I') out.append(I);
                    else if (word == 'J') out.append(J);
                    else if (word == 'K') out.append(K);
                    else if (word == 'L') out.append(L);
                    else if (word == 'M') out.append(M);
                    else if (word == 'N') out.append(N);
                    else if (word == 'O') out.append(O);
                    else if (word == 'P') out.append(P);
                    else if (word == 'Q') out.append(Q);
                    else if (word == 'R') out.append(R);
                    else if (word == 'S') out.append(S);
                    else if (word == 'T') out.append(T);
                    else if (word == 'U') out.append(U);
                    else if (word == 'V') out.append(V);
                    else if (word == 'W') out.append(W);
                    else if (word == 'X') out.append(X);
                    else if (word == 'Y') out.append(Y);
                    else if (word == 'Z') out.append(Z);
                    else if (word == 'a') out.append(a);
                    else if (word == 'b') out.append(b);
                    else if (word == 'c') out.append(c);
                    else if (word == 'd') out.append(d);
                    else if (word == 'e') out.append(e);
                    else if (word == 'f') out.append(f);
                    else if (word == 'g') out.append(g);
                    else if (word == 'h') out.append(h);
                    else if (word == 'i') out.append(i);
                    else if (word == 'j') out.append(j);
                    else if (word == 'k') out.append(k);
                    else if (word == 'l') out.append(l);
                    else if (word == 'm') out.append(m);
                    else if (word == 'n') out.append(n);
                    else if (word == 'o') out.append(o);
                    else if (word == 'p') out.append(p);
                    else if (word == 'q') out.append(q);
                    else if (word == 'r') out.append(r);
                    else if (word == 's') out.append(s);
                    else if (word == 't') out.append(t);
                    else if (word == 'u') out.append(u);
                    else if (word == 'v') out.append(v);
                    else if (word == 'w') out.append(w);
                    else if (word == 'x') out.append(x);
                    else if (word == 'y') out.append(y);
                    else if (word == 'z') out.append(z);
                    else if (word == 'ا' || word == 'أ' || word == 'ٳ') out.append(_1);
                    else if (word == 'ب') out.append(_2);
                    else if (word == 'ت') out.append(_3);
                    else if (word == 'ث') out.append(_4);
                    else if (word == 'ج') out.append(_5);
                    else if (word == 'ح') out.append(_6);
                    else if (word == 'خ') out.append(_7);
                    else if (word == 'د') out.append(_8);
                    else if (word == 'ذ') out.append(_9);
                    else if (word == 'ر') out.append(_10);
                    else if (word == 'ز') out.append(_11);
                    else if (word == 'س') out.append(_12);
                    else if (word == 'ش') out.append(_13);
                    else if (word == 'ص') out.append(_14);
                    else if (word == 'ض') out.append(_15);
                    else if (word == 'ط') out.append(_16);
                    else if (word == 'ظ') out.append(_17);
                    else if (word == 'ع') out.append(_18);
                    else if (word == 'غ') out.append(_19);
                    else if (word == 'ف') out.append(_20);
                    else if (word == 'ق') out.append(_21);
                    else if (word == 'ك') out.append(_22);
                    else if (word == 'ل') out.append(_23);
                    else if (word == 'م') out.append(_24);
                    else if (word == 'ن') out.append(_25);
                    else if (word == 'ه') out.append(_26);
                    else if (word == 'و') out.append(_27);
                    else if (word == 'ي') out.append(_28);
                    else out.append(word);
                }
            }

            return out.toString();
        } catch (Exception e) {
            return input;
        }
    }

    private String t11(String input) {
        try {
            StringBuilder out = new StringBuilder();
            char A, C, D, E, F, G, H, I, J, K, L, M, N, O, P, Q, R, S, T, U, V, W, X, Y, Z;
            char a, b, c, d, e, f, g, h, i, j, k, l, m, n, o, p, q, r, s, t, u, v, w, x, y, z;
            String B;
            //  _ = AR
            String _1, _2, _3, _4, _5, _6, _7, _8, _9, _10, _11, _12, _13, _14, _15, _16, _17, _18, _19, _20, _21, _22, _23, _24, _25, _26, _27, _28;

            //  set values
            {
                //  EN
                {
                    A = 'Λ';
                    B = "β❧";
                    C = 'ζ';
                    D = 'D';
                    E = 'Ε';
                    F = 'F';
                    G = 'G';
                    H = '♅';
                    I = 'I';
                    J = 'ᴊ';
                    K = 'ᴋ';
                    L = 'ʟ';
                    M = 'ᴍ';
                    N = 'ɴ';
                    O = 'ᴏ';
                    P = 'ᴘ';
                    Q = 'ǫ';
                    R = 'ʀ';
                    S = 's';
                    T = 'Ţ';
                    U = 'Ŭ';
                    V = 'V';
                    W = 'Ŵ';
                    X = 'X';
                    Y = 'Y';
                    Z = 'Ź';
                }

                //en
                {
                    a = 'α';
                    b = 'b';
                    c = 'ς';
                    d = 'd';
                    e = 'ε';
                    f = 'f';
                    g = 'g';
                    h = 'h';
                    i = 'i';
                    j = J;
                    i = I;
                    k = K;
                    l = L;
                    m = M;
                    n = N;
                    o = O;
                    p = P;
                    q = Q;
                    r = R;
                    s = S;
                    t = 'ŧ';
                    u = 'ŭ';
                    v = 'v';
                    w = 'ŵ';
                    x = 'x';
                    y = 'y';
                    z = 'ź';
                }

                //  ar
                {
                    _1 = "أ"; //ا
                    _2 = "بِ"; // ب
                    _3 = "تْ"; // ت
                    _4 = "ثٌ"; // ث
                    _5 = "جَ"; // ج
                    _6 = "حْ"; // ح
                    _7 = "خِ"; // خ
                    _8 = "دِ"; // د
                    _9 = "ڐ"; // ذ
                    _10 = "رَ"; // ر
                    _11 = "زَ"; // ز
                    _12 = "سُ"; // س
                    _13 = "شٌ"; // ش
                    _14 = "صَ"; // ص
                    _15 = "ڞ"; // ض
                    _16 = "طٌ"; // ط
                    _17 = "ظْ"; // ظ
                    _18 = "عَ"; // ع
                    _19 = "غّ"; // غ
                    _20 = "فْ"; // ف
                    _21 = "قِ"; // ق
                    _22 = "ﻛَ"; // ك
                    _23 = "لَ"; // ل
                    _24 = "مـَ"; // م
                    _25 = "نّ"; // ن
                    _26 = "ﮩـه"; // ه
                    _27 = "ۄ"; // و
                    _28 = "يْ"; // ي
                }
            }

            //  loop
            {
                for (int current = 0; current < input.length(); current++) {
                    char word = input.charAt(current);
                    if (word == 'A') out.append(A);
                    else if (word == 'B') out.append(B);
                    else if (word == 'C') out.append(C);
                    else if (word == 'D') out.append(D);
                    else if (word == 'E') out.append(E);
                    else if (word == 'F') out.append(F);
                    else if (word == 'G') out.append(G);
                    else if (word == 'H') out.append(H);
                    else if (word == 'I') out.append(I);
                    else if (word == 'J') out.append(J);
                    else if (word == 'K') out.append(K);
                    else if (word == 'L') out.append(L);
                    else if (word == 'M') out.append(M);
                    else if (word == 'N') out.append(N);
                    else if (word == 'O') out.append(O);
                    else if (word == 'P') out.append(P);
                    else if (word == 'Q') out.append(Q);
                    else if (word == 'R') out.append(R);
                    else if (word == 'S') out.append(S);
                    else if (word == 'T') out.append(T);
                    else if (word == 'U') out.append(U);
                    else if (word == 'V') out.append(V);
                    else if (word == 'W') out.append(W);
                    else if (word == 'X') out.append(X);
                    else if (word == 'Y') out.append(Y);
                    else if (word == 'Z') out.append(Z);
                    else if (word == 'a') out.append(a);
                    else if (word == 'b') out.append(b);
                    else if (word == 'c') out.append(c);
                    else if (word == 'd') out.append(d);
                    else if (word == 'e') out.append(e);
                    else if (word == 'f') out.append(f);
                    else if (word == 'g') out.append(g);
                    else if (word == 'h') out.append(h);
                    else if (word == 'i') out.append(i);
                    else if (word == 'j') out.append(j);
                    else if (word == 'k') out.append(k);
                    else if (word == 'l') out.append(l);
                    else if (word == 'm') out.append(m);
                    else if (word == 'n') out.append(n);
                    else if (word == 'o') out.append(o);
                    else if (word == 'p') out.append(p);
                    else if (word == 'q') out.append(q);
                    else if (word == 'r') out.append(r);
                    else if (word == 's') out.append(s);
                    else if (word == 't') out.append(t);
                    else if (word == 'u') out.append(u);
                    else if (word == 'v') out.append(v);
                    else if (word == 'w') out.append(w);
                    else if (word == 'x') out.append(x);
                    else if (word == 'y') out.append(y);
                    else if (word == 'z') out.append(z);
                    else if (word == 'ا' || word == 'أ' || word == 'ٳ') out.append(_1);
                    else if (word == 'ب') out.append(_2);
                    else if (word == 'ت') out.append(_3);
                    else if (word == 'ث') out.append(_4);
                    else if (word == 'ج') out.append(_5);
                    else if (word == 'ح') out.append(_6);
                    else if (word == 'خ') out.append(_7);
                    else if (word == 'د') out.append(_8);
                    else if (word == 'ذ') out.append(_9);
                    else if (word == 'ر') out.append(_10);
                    else if (word == 'ز') out.append(_11);
                    else if (word == 'س') out.append(_12);
                    else if (word == 'ش') out.append(_13);
                    else if (word == 'ص') out.append(_14);
                    else if (word == 'ض') out.append(_15);
                    else if (word == 'ط') out.append(_16);
                    else if (word == 'ظ') out.append(_17);
                    else if (word == 'ع') out.append(_18);
                    else if (word == 'غ') out.append(_19);
                    else if (word == 'ف') out.append(_20);
                    else if (word == 'ق') out.append(_21);
                    else if (word == 'ك') out.append(_22);
                    else if (word == 'ل') out.append(_23);
                    else if (word == 'م') out.append(_24);
                    else if (word == 'ن') out.append(_25);
                    else if (word == 'ه') out.append(_26);
                    else if (word == 'و') out.append(_27);
                    else if (word == 'ي') out.append(_28);
                    else out.append(word);
                }
            }

            return out.toString();
        } catch (Exception e) {
            return input;
        }
    }

    private String ranSymbol() {
        String[] symbols = new String[]{"𝄢", "𓏢", "☇", "〥", "₰", "❧", "𓂀", "¿", "࿏", "↬", "☬", "☫", "☭", "𓆚", "✯", "⍣", "𓇻", "⚘", "֎", "☤", "⅔", "ₔ", "៛", "₪", "৲", "৳", "ꈋ", "۵", "⚜", "™", "✧", "✯", "⎋", "𝄪", "♮", "♯", "༄", "࿓", "྾", "𓁁", "𓀂", "𓀾", "ツ", "ヅ", "☙", "𓃬", "𓆘", "𓆗", "𓆕", "𓆝", "𓆞", "꙳", "⌤", "≬", "◈"

        };

        return symbols[new Random().nextInt(symbols.length)];
    }

    private String ranDecor(String input) {
        StringBuilder out = new StringBuilder();
        int late = new Random().nextInt(4);
        for (int i = 0; i < input.length(); i++) {
            int ran = new Random().nextInt(10);
            switch (ran) {
                case 1:
                    out.append(t2(String.valueOf(input.charAt(i))));
                    break;
                case 2:
                    out.append(t3(String.valueOf(input.charAt(i))));
                    break;
                case 3:
                    out.append(t4(String.valueOf(input.charAt(i))));
                    break;
                case 4:
                    out.append(t5(String.valueOf(input.charAt(i))));
                    break;
                case 5:
                    out.append(t6(String.valueOf(input.charAt(i))));
                    break;
                case 6:
                    out.append(t7(String.valueOf(input.charAt(i))));
                    break;
                case 7:
                    out.append(t8(String.valueOf(input.charAt(i))));
                    break;
                case 8:
                    out.append(t9(String.valueOf(input.charAt(i))));
                    break;
                case 9:
                    out.append(t10(String.valueOf(input.charAt(i))));
                    break;
                case 10:
                    out.append(t11(String.valueOf(input.charAt(i))));
                    break;
                default:
                    out.append(t1(String.valueOf(input.charAt(i))));
                    break;
            }
            if (i == late) {
                out.append(ranSymbol());
                late = i + new Random().nextInt(6) + 3;
                if (late > 7) late = 7;
            }
        }
        return out.toString();
    }

    @Override
    public void onItemClick(int position) {
        setClipboard(ZaghrafaActivity.this, decorArray.get(position));
    }
}