package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.impl.ob.Xf;

/* JADX INFO: loaded from: classes2.dex */
public class Nd {

    @NonNull
    private final Fc a;

    @NonNull
    private final Md b;

    public Nd(@NonNull Fc fc, @NonNull Md md) {
        this.a = fc;
        this.b = md;
    }

    @Nullable
    public Xf.b a(long j, @Nullable String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                C0701sd c0701sdB = this.a.b(j, str);
                if (c0701sdB != null) {
                    return this.b.a(c0701sdB);
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }
}
