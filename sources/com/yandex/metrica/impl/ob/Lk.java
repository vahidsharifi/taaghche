package com.yandex.metrica.impl.ob;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes2.dex */
class Lk {

    @NonNull
    private final Hk a;

    @NonNull
    private final Fk b;

    public Lk(@NonNull Context context) {
        this(new Hk(context), new Fk());
    }

    @NonNull
    public Bl a(@NonNull Activity activity, @Nullable Ll ll) {
        if (ll == null) {
            return Bl.NULL_UI_ACCESS_CONFIG;
        }
        if (!ll.a) {
            return Bl.UI_PARING_FEATURE_DISABLED;
        }
        C0362em c0362em = ll.e;
        return c0362em == null ? Bl.NULL_UI_PARSING_CONFIG : this.a.a(activity, c0362em) ? Bl.FORBIDDEN_FOR_APP : this.b.a(activity, ll.e) ? Bl.FORBIDDEN_FOR_ACTIVITY : Bl.OK;
    }

    @VisibleForTesting
    public Lk(@NonNull Hk hk, @NonNull Fk fk) {
        this.a = hk;
        this.b = fk;
    }
}
