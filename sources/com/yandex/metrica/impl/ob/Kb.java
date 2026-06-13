package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.ecommerce.ECommerceScreen;
import defpackage.p12;
import defpackage.s31;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class Kb {

    @Nullable
    public final String a;

    @Nullable
    public final List<String> b;

    @Nullable
    public final String c;

    @Nullable
    public final Map<String, String> d;

    public Kb(@NonNull ECommerceScreen eCommerceScreen) {
        this(eCommerceScreen.getName(), U2.a((Collection) eCommerceScreen.getCategoriesPath()), eCommerceScreen.getSearchQuery(), U2.c(eCommerceScreen.getPayload()));
    }

    @NonNull
    public String toString() {
        StringBuilder sbA = p12.a("ScreenWrapper{name='");
        s31.b(sbA, this.a, '\'', ", categoriesPath=");
        sbA.append(this.b);
        sbA.append(", searchQuery='");
        s31.b(sbA, this.c, '\'', ", payload=");
        sbA.append(this.d);
        sbA.append('}');
        return sbA.toString();
    }

    @VisibleForTesting
    public Kb(@Nullable String str, @Nullable List<String> list, @Nullable String str2, @Nullable Map<String, String> map) {
        this.a = str;
        this.b = list;
        this.c = str2;
        this.d = map;
    }
}
