package com.yandex.metrica.ecommerce;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.p12;
import defpackage.s31;

/* JADX INFO: loaded from: classes2.dex */
public class ECommerceReferrer {

    @Nullable
    public String a;

    @Nullable
    public String b;

    @Nullable
    public ECommerceScreen c;

    @Nullable
    public String getIdentifier() {
        return this.b;
    }

    @Nullable
    public ECommerceScreen getScreen() {
        return this.c;
    }

    @Nullable
    public String getType() {
        return this.a;
    }

    @NonNull
    public ECommerceReferrer setIdentifier(@Nullable String str) {
        this.b = str;
        return this;
    }

    @NonNull
    public ECommerceReferrer setScreen(@Nullable ECommerceScreen eCommerceScreen) {
        this.c = eCommerceScreen;
        return this;
    }

    @NonNull
    public ECommerceReferrer setType(@Nullable String str) {
        this.a = str;
        return this;
    }

    public String toString() {
        StringBuilder sbA = p12.a("ECommerceReferrer{type='");
        s31.b(sbA, this.a, '\'', ", identifier='");
        s31.b(sbA, this.b, '\'', ", screen=");
        sbA.append(this.c);
        sbA.append('}');
        return sbA.toString();
    }
}
