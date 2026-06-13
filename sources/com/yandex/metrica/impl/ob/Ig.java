package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.os.EnvironmentCompat;
import defpackage.p12;
import defpackage.s31;

/* JADX INFO: loaded from: classes2.dex */
public final class Ig {

    @NonNull
    public final String a;
    public final long b;
    public final long c;

    @NonNull
    public final a d;

    public enum a {
        UNKNOWN(EnvironmentCompat.MEDIA_UNKNOWN),
        GP("gpl"),
        HMS("hms-content-provider");

        public final String a;

        a(String str) {
            this.a = str;
        }
    }

    private Ig(@NonNull byte[] bArr) {
        C0279bg c0279bgA = C0279bg.a(bArr);
        this.a = c0279bgA.b;
        this.b = c0279bgA.d;
        this.c = c0279bgA.c;
        this.d = a(c0279bgA.e);
    }

    @Nullable
    public static Ig a(@NonNull byte[] bArr) {
        if (U2.a(bArr)) {
            return null;
        }
        return new Ig(bArr);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Ig.class != obj.getClass()) {
            return false;
        }
        Ig ig = (Ig) obj;
        return this.b == ig.b && this.c == ig.c && this.a.equals(ig.a) && this.d == ig.d;
    }

    public int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        long j = this.b;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.c;
        return this.d.hashCode() + ((i + ((int) (j2 ^ (j2 >>> 32)))) * 31);
    }

    public String toString() {
        StringBuilder sbA = p12.a("ReferrerInfo{installReferrer='");
        s31.b(sbA, this.a, '\'', ", referrerClickTimestampSeconds=");
        sbA.append(this.b);
        sbA.append(", installBeginTimestampSeconds=");
        sbA.append(this.c);
        sbA.append(", source=");
        sbA.append(this.d);
        sbA.append('}');
        return sbA.toString();
    }

    public byte[] a() {
        C0279bg c0279bg = new C0279bg();
        c0279bg.b = this.a;
        c0279bg.d = this.b;
        c0279bg.c = this.c;
        int iOrdinal = this.d.ordinal();
        int i = 2;
        if (iOrdinal == 1) {
            i = 1;
        } else if (iOrdinal != 2) {
            i = 0;
        }
        c0279bg.e = i;
        return AbstractC0339e.a(c0279bg);
    }

    public Ig(@NonNull String str, long j, long j2, @NonNull a aVar) {
        this.a = str;
        this.b = j;
        this.c = j2;
        this.d = aVar;
    }

    @NonNull
    private a a(int i) {
        if (i == 1) {
            return a.GP;
        }
        if (i != 2) {
            return a.UNKNOWN;
        }
        return a.HMS;
    }
}
