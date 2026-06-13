package defpackage;

import com.facebook.c;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class sv1 {
    public static final HashMap<String, String> c = new HashMap<>();
    public final uv1 a;
    public StringBuilder b;

    public sv1() {
        uv1 uv1Var = uv1.REQUESTS;
        at3.c("Request", w61.COL_TAG);
        this.a = uv1Var;
        this.b = new StringBuilder();
    }

    public static synchronized void a(String str) {
        c.g();
        synchronized (sv1.class) {
            c.put(str, "ACCESS_TOKEN_REMOVED");
        }
    }
}
