package com.yandex.metrica.impl.ob;

import android.os.FileObserver;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class T6 extends FileObserver {
    private final Xm<File> a;
    private final File b;

    @NonNull
    private final L0 c;

    public T6(@NonNull File file, @NonNull Xm<File> xm) {
        this(file, xm, new L0());
    }

    @Override // android.os.FileObserver
    public void onEvent(int i, @Nullable String str) {
        if (i != 8 || TextUtils.isEmpty(str)) {
            return;
        }
        Xm<File> xm = this.a;
        L0 l0 = this.c;
        File file = this.b;
        l0.getClass();
        xm.b(new File(file, str));
    }

    @VisibleForTesting
    public T6(@NonNull File file, @NonNull Xm<File> xm, @NonNull L0 l0) {
        super(file.getAbsolutePath(), 8);
        this.a = xm;
        this.b = file;
        this.c = l0;
    }
}
