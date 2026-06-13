package defpackage;

import com.google.android.gms.common.api.internal.a;

/* JADX INFO: loaded from: classes.dex */
public final class e24 implements Runnable {
    public final /* synthetic */ a a;

    public e24(a aVar) {
        this.a = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.m.lock();
        try {
            a.f(this.a);
        } finally {
            this.a.m.unlock();
        }
    }
}
