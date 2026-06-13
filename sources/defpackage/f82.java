package defpackage;

import android.os.Handler;

/* JADX INFO: loaded from: classes3.dex */
public final class f82 {
    public static Handler a;

    public static abstract class a {
        public int a = 1;
        public long b = 750;

        public abstract void a();
    }

    static {
        f72.b("NeneHandler");
        a = new Handler();
    }
}
