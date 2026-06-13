package defpackage;

import com.facebook.c;
import defpackage.mx0;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class zb implements mx0.a {
    @Override // mx0.a
    public final void a(boolean z) {
        if (z) {
            AtomicBoolean atomicBoolean = d32.a;
            try {
                c.b().execute(new c32());
            } catch (Exception unused) {
                HashSet<uv1> hashSet = c.a;
            }
        }
    }
}
