package defpackage;

import android.text.Spannable;
import android.text.StaticLayout;

/* JADX INFO: loaded from: classes3.dex */
public final class cm {
    public long a;
    public xd b;
    public StaticLayout c;
    public Spannable d;

    public cm(xd xdVar, StaticLayout staticLayout, Spannable spannable) {
        this.b = xdVar;
        this.c = staticLayout;
        this.a = xdVar.h();
        this.d = spannable;
    }

    public final boolean a() {
        return this.b.j();
    }
}
