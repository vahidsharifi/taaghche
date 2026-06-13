package com.google.android.gms.internal.firebase_messaging;

import defpackage.fr4;
import defpackage.tj1;
import defpackage.xr4;
import java.io.PrintStream;

/* JADX INFO: loaded from: classes2.dex */
public final class zzk {
    public static final tj1 a;

    public static final class a extends tj1 {
        @Override // defpackage.tj1
        public final void h(Throwable th, Throwable th2) {
        }
    }

    static {
        tj1 aVar;
        Integer num = null;
        try {
            try {
                num = (Integer) Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
            } catch (Exception e) {
                System.err.println("Failed to retrieve value from android.os.Build$VERSION.SDK_INT due to the following exception.");
                e.printStackTrace(System.err);
            }
            aVar = (num == null || num.intValue() < 19) ? Boolean.getBoolean("com.google.devtools.build.android.desugar.runtime.twr_disable_mimic") ^ true ? new fr4() : new a() : new xr4();
        } catch (Throwable th) {
            PrintStream printStream = System.err;
            String name = a.class.getName();
            StringBuilder sb = new StringBuilder(name.length() + 133);
            sb.append("An error has occurred when initializing the try-with-resources desuguring strategy. The default strategy ");
            sb.append(name);
            sb.append("will be used. The error is: ");
            printStream.println(sb.toString());
            th.printStackTrace(System.err);
            aVar = new a();
        }
        a = aVar;
        if (num == null) {
            return;
        }
        num.intValue();
    }

    public static void zza(Throwable th, Throwable th2) {
        a.h(th, th2);
    }
}
