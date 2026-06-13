package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import java.io.File;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.b7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class RunnableC0270b7<Output> implements Runnable {

    @NonNull
    private final File a;

    @NonNull
    private final Ym<File, Output> b;

    @NonNull
    private final Xm<File> c;

    @NonNull
    private final Xm<Output> d;

    public RunnableC0270b7(@NonNull File file, @NonNull Ym<File, Output> ym, @NonNull Xm<File> xm, @NonNull Xm<Output> xm2) {
        this.a = file;
        this.b = ym;
        this.c = xm;
        this.d = xm2;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.a.exists()) {
            try {
                Output outputA = this.b.a(this.a);
                if (outputA != null) {
                    this.d.b(outputA);
                }
            } catch (Throwable unused) {
            }
            this.c.b(this.a);
        }
    }
}
