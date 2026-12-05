package com.doyoyknow.androidPRO;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.doyoyknow.androidPRO.code.PrefMange;

public class LanguageActivity extends AppCompatActivity {

    Button defaultLang, af, am, ar, be, bg, bn, ca, cs, da, de, el, es, et, eu, fa, fr, gl, gu, hi, hr, hu, hy, id, is, it, ja, ko, ln, lo, lv, ml, mr, ms, nl, no, pt, ro, ru, sk, sl, sq, sr, sv, sw, ta, th, tr, uk, ur, vi, zh, zu;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_language);

        PrefMange prefMange = new PrefMange(this);

        defaultLang = findViewById(R.id.defaultLang);
        defaultLang.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                prefMange.setLang("defaultLang");
                finish();
            }
        });

        af = findViewById(R.id.af);
        af.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                prefMange.setLang("af");
                finish();
            }
        });

        am = findViewById(R.id.am);
        am.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                prefMange.setLang("am");
                finish();
            }
        });

        ar = findViewById(R.id.ar);
        ar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                prefMange.setLang("ar");
                finish();
            }
        });

        be = findViewById(R.id.be);
        be.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                prefMange.setLang("be");
                finish();
            }
        });

        bg = findViewById(R.id.bg);
        bg.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                prefMange.setLang("bg");
                finish();
            }
        });

        bn = findViewById(R.id.bn);
        bn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                prefMange.setLang("bn");
                finish();
            }
        });

        ca = findViewById(R.id.ca);
        ca.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                prefMange.setLang("ca");
                finish();
            }
        });

        cs = findViewById(R.id.cs);
        cs.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                prefMange.setLang("cs");
                finish();
            }
        });

        da = findViewById(R.id.da);
        da.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                prefMange.setLang("da");
                finish();
            }
        });

        de = findViewById(R.id.de);
        de.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                prefMange.setLang("de");
                finish();
            }
        });

        el = findViewById(R.id.el);
        el.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                prefMange.setLang("el");
                finish();
            }
        });

        es = findViewById(R.id.es);
        es.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                prefMange.setLang("es");
                finish();
            }
        });

        et = findViewById(R.id.et);
        et.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                prefMange.setLang("et");
                finish();
            }
        });

        eu = findViewById(R.id.eu);
        eu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                prefMange.setLang("eu");
                finish();
            }
        });

        fa = findViewById(R.id.fa);
        fa.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                prefMange.setLang("fa");
                finish();
            }
        });

        fr = findViewById(R.id.fr);
        fr.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                prefMange.setLang("fr");
                finish();
            }
        });

        gl = findViewById(R.id.gl);
        gl.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                prefMange.setLang("gl");
                finish();
            }
        });

        gu = findViewById(R.id.gu);
        gu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                prefMange.setLang("gu");
                finish();
            }
        });

        hi = findViewById(R.id.hi);
        hi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                prefMange.setLang("hi");
                finish();
            }
        });

        hr = findViewById(R.id.hr);
        hr.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                prefMange.setLang("hr");
                finish();
            }
        });

        hu = findViewById(R.id.hu);
        hu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                prefMange.setLang("hu");
                finish();
            }
        });

        hy = findViewById(R.id.hy);
        hy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                prefMange.setLang("hy");
                finish();
            }
        });

        id = findViewById(R.id.id);
        id.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                prefMange.setLang("id");
                finish();
            }
        });

        is = findViewById(R.id.is);
        is.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                prefMange.setLang("is");
                finish();
            }
        });

        it = findViewById(R.id.it);
        it.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                prefMange.setLang("it");
                finish();
            }
        });

        ja = findViewById(R.id.ja);
        ja.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                prefMange.setLang("ja");
                finish();
            }
        });

        ko = findViewById(R.id.ko);
        ko.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                prefMange.setLang("ko");
                finish();
            }
        });

        ln = findViewById(R.id.ln);
        ln.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                prefMange.setLang("ln");
                finish();
            }
        });

        lo = findViewById(R.id.lo);
        lo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                prefMange.setLang("lo");
                finish();
            }
        });

        lv = findViewById(R.id.lv);
        lv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                prefMange.setLang("lv");
                finish();
            }
        });

        ml = findViewById(R.id.ml);
        ml.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                prefMange.setLang("ml");
                finish();
            }
        });

        mr = findViewById(R.id.mr);
        mr.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                prefMange.setLang("mr");
                finish();
            }
        });

        ms = findViewById(R.id.ms);
        ms.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                prefMange.setLang("ms");
                finish();
            }
        });

        nl = findViewById(R.id.nl);
        nl.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                prefMange.setLang("nl");
                finish();
            }
        });

        no = findViewById(R.id.no);
        no.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                prefMange.setLang("no");
                finish();
            }
        });

        pt = findViewById(R.id.pt);
        pt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                prefMange.setLang("pt");
                finish();
            }
        });

        ro = findViewById(R.id.ro);
        ro.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                prefMange.setLang("ro");
                finish();
            }
        });

        ru = findViewById(R.id.ru);
        ru.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                prefMange.setLang("ru");
                finish();
            }
        });

        sk = findViewById(R.id.sk);
        sk.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                prefMange.setLang("sk");
                finish();
            }
        });

        sl = findViewById(R.id.sl);
        sl.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                prefMange.setLang("sl");
                finish();
            }
        });

        sq = findViewById(R.id.sq);
        sq.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                prefMange.setLang("sq");
                finish();
            }
        });

        sr = findViewById(R.id.sr);
        sr.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                prefMange.setLang("sr");
                finish();
            }
        });

        sv = findViewById(R.id.sv);
        sv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                prefMange.setLang("sv");
                finish();
            }
        });

        sw = findViewById(R.id.sw);
        sw.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                prefMange.setLang("sw");
                finish();
            }
        });

        ta = findViewById(R.id.ta);
        ta.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                prefMange.setLang("ta");
                finish();
            }
        });

        th = findViewById(R.id.th);
        th.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                prefMange.setLang("th");
                finish();
            }
        });

        tr = findViewById(R.id.tr);
        tr.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                prefMange.setLang("tr");
                finish();
            }
        });

        uk = findViewById(R.id.uk);
        uk.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                prefMange.setLang("uk");
                finish();
            }
        });

        ur = findViewById(R.id.ur);
        ur.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                prefMange.setLang("ur");
                finish();
            }
        });

        vi = findViewById(R.id.vi);
        vi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                prefMange.setLang("vi");
                finish();
            }
        });

        zh = findViewById(R.id.zh);
        zh.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                prefMange.setLang("zh");
                finish();
            }
        });

        zu = findViewById(R.id.zu);
        zu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                prefMange.setLang("zu");
                finish();
            }
        });
    }
}
