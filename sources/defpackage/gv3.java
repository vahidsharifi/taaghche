package defpackage;

import android.app.Activity;

/* JADX INFO: loaded from: classes3.dex */
public final class gv3 {
    public int a;
    public int b;
    public int c;
    public boolean d;
    public int e;
    public int f;

    public gv3(Activity activity, int i, int i2, int i3, boolean z, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = z;
        this.e = i4;
        this.f = (qk2.j(activity) - (i3 * 2)) / i2;
    }

    public gv3(Activity activity, int i, int i2, int i3) {
        this(activity, i, i2, i3, false, 53);
    }
}
