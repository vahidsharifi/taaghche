package androidx.transition;

import android.os.IBinder;

/* JADX INFO: loaded from: classes.dex */
public final class n implements WindowIdImpl {
    public final IBinder a;

    public n(IBinder iBinder) {
        this.a = iBinder;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof n) && ((n) obj).a.equals(this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
