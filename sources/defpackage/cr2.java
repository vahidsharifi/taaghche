package defpackage;

import android.content.Context;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public final class cr2 {
    public static volatile boolean a;

    static {
        String str = File.separator;
        String str2 = File.pathSeparator;
        a = false;
    }

    public static synchronized void a(Context context) {
        if (a) {
            return;
        }
        new xo2().b(context, "4.1.1");
        a = true;
    }
}
