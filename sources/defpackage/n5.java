package defpackage;

import android.os.Looper;

/* JADX INFO: loaded from: classes2.dex */
public final class n5 implements bv {
    public final Looper a = Looper.myLooper();
    public final boolean b;

    public n5() {
        String name = Thread.currentThread().getName();
        this.b = name != null && name.startsWith("IntentService[");
    }

    public final boolean a() {
        return (this.a != null) && !this.b;
    }

    public final void b(String str) {
        if (!(this.a != null)) {
            throw new IllegalStateException(str != null ? ze.d(str, " ", "Realm cannot be automatically updated on a thread without a looper.") : "");
        }
        if (this.b) {
            throw new IllegalStateException(str != null ? ze.d(str, " ", "Realm cannot be automatically updated on an IntentService thread.") : "");
        }
    }
}
