package defpackage;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes2.dex */
public final class v5 {
    public static final m81 a;

    public static final class a {
        public static final m81 a = new m81(new Handler(Looper.getMainLooper()));
    }

    static {
        try {
            m81 m81Var = a.a;
            if (m81Var == null) {
                throw new NullPointerException("Scheduler Callable returned null");
            }
            a = m81Var;
        } catch (Throwable th) {
            throw ku0.a(th);
        }
    }

    public static v13 a() {
        m81 m81Var = a;
        if (m81Var != null) {
            return m81Var;
        }
        throw new NullPointerException("scheduler == null");
    }
}
