package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.p12;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ec, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0352ec {

    @Nullable
    public final C0327dc a;

    @NonNull
    public final EnumC0341e1 b;

    @Nullable
    public final String c;

    public C0352ec() {
        this(null, EnumC0341e1.UNKNOWN, "identifier info has never been updated");
    }

    public boolean a() {
        C0327dc c0327dc = this.a;
        return (c0327dc == null || TextUtils.isEmpty(c0327dc.b)) ? false : true;
    }

    public String toString() {
        StringBuilder sbA = p12.a("AdTrackingInfoResult{mAdTrackingInfo=");
        sbA.append(this.a);
        sbA.append(", mStatus=");
        sbA.append(this.b);
        sbA.append(", mErrorExplanation='");
        sbA.append(this.c);
        sbA.append('\'');
        sbA.append('}');
        return sbA.toString();
    }

    public C0352ec(@Nullable C0327dc c0327dc, @NonNull EnumC0341e1 enumC0341e1, @Nullable String str) {
        this.a = c0327dc;
        this.b = enumC0341e1;
        this.c = str;
    }
}
