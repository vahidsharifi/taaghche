package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes2.dex */
public class I {

    @NonNull
    private final Context a;

    @NonNull
    private final D b;

    public I(@NonNull Context context) {
        this(context, new D());
    }

    @Nullable
    public H a() {
        if (U2.a(28)) {
            return G.a(this.a, this.b);
        }
        return null;
    }

    @VisibleForTesting
    public I(@NonNull Context context, @NonNull D d) {
        this.a = context;
        this.b = d;
    }
}
