package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.io.File;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.c7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class RunnableC0296c7 implements Runnable {

    @NonNull
    private final File a;

    @NonNull
    private final Xm<File> b;

    @NonNull
    private final C0388fn c;

    public RunnableC0296c7(@NonNull Context context, @NonNull File file, @NonNull Xm<File> xm) {
        this(file, xm, C0388fn.a(context));
    }

    @Override // java.lang.Runnable
    public void run() {
        File[] fileArrListFiles;
        if (this.a.exists() && this.a.isDirectory() && (fileArrListFiles = this.a.listFiles()) != null) {
            for (File file : fileArrListFiles) {
                C0338dn c0338dnA = this.c.a(file.getName());
                try {
                    c0338dnA.a();
                    this.b.b(file);
                } catch (Throwable unused) {
                }
                c0338dnA.c();
            }
        }
    }

    @VisibleForTesting
    public RunnableC0296c7(@NonNull File file, @NonNull Xm<File> xm, @NonNull C0388fn c0388fn) {
        this.a = file;
        this.b = xm;
        this.c = c0388fn;
    }
}
