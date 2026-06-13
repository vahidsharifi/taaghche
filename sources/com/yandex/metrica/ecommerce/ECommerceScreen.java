package com.yandex.metrica.ecommerce;

import androidx.annotation.Nullable;
import defpackage.p12;
import defpackage.s31;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class ECommerceScreen {

    @Nullable
    public String a;

    @Nullable
    public List<String> b;

    @Nullable
    public String c;

    @Nullable
    public Map<String, String> d;

    @Nullable
    public List<String> getCategoriesPath() {
        return this.b;
    }

    @Nullable
    public String getName() {
        return this.a;
    }

    @Nullable
    public Map<String, String> getPayload() {
        return this.d;
    }

    @Nullable
    public String getSearchQuery() {
        return this.c;
    }

    public ECommerceScreen setCategoriesPath(@Nullable List<String> list) {
        this.b = list;
        return this;
    }

    public ECommerceScreen setName(@Nullable String str) {
        this.a = str;
        return this;
    }

    public ECommerceScreen setPayload(@Nullable Map<String, String> map) {
        this.d = map;
        return this;
    }

    public ECommerceScreen setSearchQuery(@Nullable String str) {
        this.c = str;
        return this;
    }

    public String toString() {
        StringBuilder sbA = p12.a("ECommerceScreen{name='");
        s31.b(sbA, this.a, '\'', ", categoriesPath=");
        sbA.append(this.b);
        sbA.append(", searchQuery='");
        s31.b(sbA, this.c, '\'', ", payload=");
        sbA.append(this.d);
        sbA.append('}');
        return sbA.toString();
    }
}
