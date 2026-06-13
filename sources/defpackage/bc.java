package defpackage;

import com.facebook.c;
import defpackage.mx0;
import java.util.HashSet;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes.dex */
public final class bc implements mx0.a {
    @Override // mx0.a
    public final void a(boolean z) {
        if (z) {
            ConcurrentMap<String, o32> concurrentMap = z32.a;
            HashSet<uv1> hashSet = c.a;
            at3.d();
            z32.b = c.i.getSharedPreferences("com.facebook.internal.MODEL_STORE", 0);
            us3.u(new w32());
        }
    }
}
