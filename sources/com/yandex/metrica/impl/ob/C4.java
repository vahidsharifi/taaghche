package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.CounterConfiguration;
import defpackage.p12;
import defpackage.s31;

/* JADX INFO: loaded from: classes2.dex */
public class C4 {

    @Nullable
    private final String a;

    @NonNull
    private final String b;

    @Nullable
    private final Integer c;

    @Nullable
    private final String d;

    @NonNull
    private final CounterConfiguration.b e;

    public C4(@Nullable String str, @NonNull String str2, @Nullable Integer num, @Nullable String str3, @NonNull CounterConfiguration.b bVar) {
        this.a = str;
        this.b = str2;
        this.c = num;
        this.d = str3;
        this.e = bVar;
    }

    @Nullable
    public String a() {
        return this.a;
    }

    @NonNull
    public String b() {
        return this.b;
    }

    @Nullable
    public Integer c() {
        return this.c;
    }

    @Nullable
    public String d() {
        return this.d;
    }

    @NonNull
    public CounterConfiguration.b e() {
        return this.e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4.class != obj.getClass()) {
            return false;
        }
        C4 c4 = (C4) obj;
        String str = this.a;
        if (str == null ? c4.a != null : !str.equals(c4.a)) {
            return false;
        }
        if (!this.b.equals(c4.b)) {
            return false;
        }
        Integer num = this.c;
        if (num == null ? c4.c != null : !num.equals(c4.c)) {
            return false;
        }
        String str2 = this.d;
        if (str2 == null ? c4.d == null : str2.equals(c4.d)) {
            return this.e == c4.e;
        }
        return false;
    }

    public int hashCode() {
        String str = this.a;
        int iA = defpackage.i0.a(this.b, (str != null ? str.hashCode() : 0) * 31, 31);
        Integer num = this.c;
        int iHashCode = (iA + (num != null ? num.hashCode() : 0)) * 31;
        String str2 = this.d;
        return this.e.hashCode() + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public String toString() {
        StringBuilder sbA = p12.a("ClientDescription{mApiKey='");
        s31.b(sbA, this.a, '\'', ", mPackageName='");
        s31.b(sbA, this.b, '\'', ", mProcessID=");
        sbA.append(this.c);
        sbA.append(", mProcessSessionID='");
        s31.b(sbA, this.d, '\'', ", mReporterType=");
        sbA.append(this.e);
        sbA.append('}');
        return sbA.toString();
    }

    @NonNull
    public static C4 a(@NonNull T3 t3) {
        return new C4(t3.b().a(), t3.a().f(), t3.a().g(), t3.a().h(), CounterConfiguration.b.a(t3.b().a.getAsString("CFG_REPORTER_TYPE")));
    }
}
