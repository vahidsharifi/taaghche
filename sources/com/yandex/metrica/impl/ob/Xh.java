package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class Xh {

    @NonNull
    private final Context a;

    @NonNull
    private final L0 b;

    @NonNull
    private final InterfaceExecutorC0786vn c;

    @NonNull
    private final Td d;

    @NonNull
    private final Sh e;

    @NonNull
    private final Rm f;

    @NonNull
    private final Xd g;

    @NonNull
    private final C0787w h;
    private boolean i;

    public Xh(@NonNull Context context) {
        this(context, new L0(), new Td(), new Qm(), new Ud(context), P0.i().s().h(), P0.i().u(), P0.i().a());
    }

    public static void c(Xh xh) {
        synchronized (xh) {
            xh.i = false;
        }
    }

    public synchronized void a(@NonNull Ti ti, @NonNull C0433hi c0433hi) {
        Hi hiM = ti.M();
        if (hiM == null) {
            return;
        }
        File fileA = this.b.a(this.a, "certificate.p12");
        boolean z = fileA != null && fileA.exists();
        if (z) {
            c0433hi.a(fileA);
        }
        long jB = this.f.b();
        long jA = this.e.a();
        if ((!z || jB >= jA) && !this.i) {
            String strE = ti.e();
            if (!TextUtils.isEmpty(strE) && this.g.a()) {
                this.i = true;
                this.h.a(C0787w.c, this.c, new Vh(this, strE, fileA, c0433hi, hiM));
            }
        }
    }

    @VisibleForTesting
    public Xh(@NonNull Context context, @NonNull L0 l0, @NonNull Td td, @NonNull Rm rm, @NonNull Xd xd, @NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn, @NonNull Sh sh, @NonNull C0787w c0787w) {
        this.i = false;
        this.a = context;
        this.b = l0;
        this.d = td;
        this.f = rm;
        this.g = xd;
        this.c = interfaceExecutorC0786vn;
        this.e = sh;
        this.h = c0787w;
    }

    public static void a(Xh xh, long j) {
        xh.e.a(xh.f.b() + j);
    }
}
