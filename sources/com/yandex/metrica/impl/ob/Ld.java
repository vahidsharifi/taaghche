package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.impl.ob.Xf;

/* JADX INFO: loaded from: classes2.dex */
public class Ld {

    @NonNull
    private final Fc a;

    @NonNull
    private final Kd b;

    public Ld(@NonNull Fc fc, @NonNull Kd kd) {
        this.a = fc;
        this.b = kd;
    }

    @Nullable
    public Xf.a a(long j, @Nullable String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                Wc wcA = this.a.a(j, str);
                if (wcA != null) {
                    return this.b.a(wcA);
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }
}
