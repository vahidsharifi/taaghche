package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.io.File;
import java.io.FileOutputStream;

/* JADX INFO: loaded from: classes2.dex */
class Jj {

    @NonNull
    private final Context a;

    @NonNull
    private final L0 b;

    @NonNull
    private final Um c;

    @VisibleForTesting
    public Jj(@NonNull Context context, @NonNull L0 l0, @NonNull Um um) {
        this.a = context;
        this.b = l0;
        this.c = um;
    }

    @Nullable
    public String a() {
        return V0.a(this.b.a(this.a, "uuid.dat"));
    }

    @Nullable
    public String a(@Nullable String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                str = this.c.a();
            }
            File fileA = this.b.a(this.a, "uuid.dat");
            if (fileA != null) {
                V0.a(str, "uuid.dat", new FileOutputStream(fileA));
            }
            return str;
        } catch (Throwable unused) {
            return null;
        }
    }
}
