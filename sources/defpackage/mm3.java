package defpackage;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public abstract class mm3 {
    public boolean a = false;
    public boolean b = false;
    public float c;
    public float d;
    public float e;
    public float f;
    public View g;

    public final void a(View view, float f, float f2) {
        this.g = view;
        this.a = true;
        this.c = f;
        this.d = f2;
        this.e = f;
        this.f = f2;
    }

    public final void b() {
        boolean z = this.b;
        this.b = false;
        this.a = false;
    }

    public abstract boolean c(View view, float f, float f2);

    public boolean d(float f, float f2) {
        this.e = f;
        this.f = f2;
        return this.a;
    }

    public abstract boolean e(float f, float f2);
}
