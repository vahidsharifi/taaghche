package defpackage;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;

/* JADX INFO: loaded from: classes2.dex */
public final class ks {
    public final Context a;
    public int i;
    public int j;
    public int l;
    public int o;
    public int r;
    public int w;
    public float b = 0.0f;
    public boolean c = false;
    public boolean d = true;
    public boolean e = false;
    public int f = 2;
    public int g = Color.parseColor("#FF4081");
    public int h = Color.parseColor("#FFFFFF");
    public int k = Color.parseColor("#D7D7D7");
    public int m = Color.parseColor("#FF4081");
    public int n = Color.parseColor("#FF4081");
    public int p = Color.parseColor("#FF4081");
    public int q = Color.parseColor("#FF4081");
    public Typeface s = Typeface.DEFAULT;
    public int t = 0;
    public int u = 0;
    public int v = Color.parseColor("#FF4081");

    public ks(Context context) {
        this.i = 0;
        this.j = 0;
        this.l = 0;
        this.o = 0;
        this.r = 0;
        this.w = 0;
        this.a = context;
        this.i = (int) ((context.getResources().getDisplayMetrics().scaledDensity * 14.0f) + 0.5f);
        this.j = l.d(context, 2.0f);
        this.l = l.d(context, 2.0f);
        this.w = l.d(context, 10.0f);
        this.r = (int) ((context.getResources().getDisplayMetrics().scaledDensity * 13.0f) + 0.5f);
        this.o = l.d(context, 14.0f);
    }

    public final ks a(int i) {
        this.o = l.d(this.a, i);
        return this;
    }

    public final ks b() {
        this.j = l.d(this.a, 3);
        return this;
    }

    public final ks c() {
        this.l = l.d(this.a, 3);
        return this;
    }
}
