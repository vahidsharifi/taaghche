package defpackage;

import android.util.Log;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public class gt4 {
    public static final gt4 d = new gt4(true, null, null);
    public final boolean a;
    public final String b;
    public final Throwable c;

    public gt4(boolean z, String str, Throwable th) {
        this.a = z;
        this.b = str;
        this.c = th;
    }

    public static gt4 b(@NonNull String str) {
        return new gt4(false, str, null);
    }

    public static gt4 c(@NonNull String str, @NonNull Throwable th) {
        return new gt4(false, str, th);
    }

    public String a() {
        return this.b;
    }

    public final void d() {
        if (this.a || !Log.isLoggable("GoogleCertificatesRslt", 3)) {
            return;
        }
        if (this.c != null) {
            a();
        } else {
            a();
        }
    }
}
