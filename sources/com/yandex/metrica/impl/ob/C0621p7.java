package com.yandex.metrica.impl.ob;

import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import defpackage.p12;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.p7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0621p7 {

    @Nullable
    public final C0571n7 a;

    @Nullable
    public final C0347e7 b;

    @Nullable
    public final List<C0521l7> c;

    @Nullable
    public final String d;

    @Nullable
    public final String e;

    @Nullable
    public final Map<String, String> f;

    @Nullable
    public final String g;

    @Nullable
    public final Boolean h;

    @VisibleForTesting(otherwise = 3)
    public C0621p7(@Nullable C0571n7 c0571n7, @Nullable C0347e7 c0347e7, @Nullable List<C0521l7> list, @Nullable String str, @Nullable String str2, @Nullable Map<String, String> map, @Nullable String str3, @Nullable Boolean bool) {
        this.a = c0571n7;
        this.b = c0347e7;
        this.c = list;
        this.d = str;
        this.e = str2;
        this.f = map;
        this.g = str3;
        this.h = bool;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        C0571n7 c0571n7 = this.a;
        if (c0571n7 != null) {
            for (C0521l7 c0521l7 : c0571n7.d()) {
                StringBuilder sbA = p12.a("at ");
                sbA.append(c0521l7.a());
                sbA.append(".");
                sbA.append(c0521l7.e());
                sbA.append("(");
                sbA.append(c0521l7.c());
                sbA.append(":");
                sbA.append(c0521l7.d());
                sbA.append(":");
                sbA.append(c0521l7.b());
                sbA.append(")\n");
                sb.append(sbA.toString());
            }
        }
        StringBuilder sbA2 = p12.a("UnhandledException{exception=");
        sbA2.append(this.a);
        sbA2.append("\n");
        sbA2.append(sb.toString());
        sbA2.append('}');
        return sbA2.toString();
    }
}
