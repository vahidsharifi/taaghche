package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.C0591o2;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes2.dex */
public class V6 {

    @NonNull
    private final L0 a;

    @NonNull
    private final U6 b;

    @NonNull
    private final Context c;

    @NonNull
    private final C0388fn d;

    public V6(@NonNull Context context) {
        this(context, new L0(), new U6(), C0388fn.a(context));
    }

    public void a(@NonNull C0591o2.f fVar) {
        File fileA = this.a.a(this.c, "appmetrica_crashes");
        if (!this.b.a(fileA)) {
            return;
        }
        U3 u3A = fVar.a().a();
        String str = u3A.g() + "-" + u3A.h();
        C0338dn c0338dnA = this.d.a(str);
        PrintWriter printWriter = null;
        try {
            c0338dnA.a();
            this.a.getClass();
            PrintWriter printWriter2 = new PrintWriter(new BufferedOutputStream(new FileOutputStream(new File(fileA, str))));
            try {
                printWriter2.write(new H7(fVar.b(), fVar.a(), fVar.c()).k());
                U2.a((Closeable) printWriter2);
                c0338dnA.c();
            } catch (Throwable unused) {
                printWriter = printWriter2;
                U2.a((Closeable) printWriter);
                c0338dnA.c();
            }
        } catch (Throwable unused2) {
        }
    }

    @VisibleForTesting
    public V6(@NonNull Context context, @NonNull L0 l0, @NonNull U6 u6, @NonNull C0388fn c0388fn) {
        this.c = context;
        this.a = l0;
        this.b = u6;
        this.d = c0388fn;
    }
}
