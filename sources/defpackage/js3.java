package defpackage;

import android.text.TextUtils;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class js3 {
    public static js3 c;
    public String a;
    public final Set<a> b = Collections.newSetFromMap(new ConcurrentHashMap());

    public interface a {
        void a();
    }

    public static synchronized js3 a() {
        if (c == null) {
            c = new js3();
        }
        return c;
    }

    public final synchronized String b() {
        return this.a;
    }

    public final void c(String str) {
        boolean z;
        synchronized (this) {
            if (TextUtils.equals(this.a, str)) {
                z = false;
            } else {
                this.a = str;
                z = true;
            }
        }
        if (z) {
            Iterator<a> it = this.b.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
        }
    }
}
