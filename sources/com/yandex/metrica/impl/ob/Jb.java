package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.ecommerce.ECommerceReferrer;
import defpackage.p12;
import defpackage.s31;

/* JADX INFO: loaded from: classes2.dex */
public class Jb {

    @Nullable
    public final String a;

    @Nullable
    public final String b;

    @Nullable
    public final Kb c;

    public Jb(@NonNull ECommerceReferrer eCommerceReferrer) {
        this(eCommerceReferrer.getType(), eCommerceReferrer.getIdentifier(), eCommerceReferrer.getScreen() == null ? null : new Kb(eCommerceReferrer.getScreen()));
    }

    public String toString() {
        StringBuilder sbA = p12.a("ReferrerWrapper{type='");
        s31.b(sbA, this.a, '\'', ", identifier='");
        s31.b(sbA, this.b, '\'', ", screen=");
        sbA.append(this.c);
        sbA.append('}');
        return sbA.toString();
    }

    @VisibleForTesting
    public Jb(@Nullable String str, @Nullable String str2, @Nullable Kb kb) {
        this.a = str;
        this.b = str2;
        this.c = kb;
    }
}
