package defpackage;

import android.os.Looper;

/* JADX INFO: loaded from: classes3.dex */
public final class p5 implements kz1 {
    @Override // defpackage.kz1
    public final jz1 a() {
        Looper mainLooper = Looper.getMainLooper();
        if (mainLooper != null) {
            return new i81(k81.a(mainLooper), null, false);
        }
        throw new IllegalStateException("The main looper is not available");
    }

    @Override // defpackage.kz1
    public final void b() {
    }

    @Override // defpackage.kz1
    public final void c() {
    }
}
