package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import defpackage.p12;
import defpackage.s31;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class Hi {
    public final long a;

    @NonNull
    public final String b;

    @NonNull
    public final List<Integer> c;

    @NonNull
    public final List<Integer> d;
    public final long e;
    public final int f;
    public final long g;
    public final long h;
    public final long i;
    public final long j;

    public Hi(long j, @NonNull String str, @NonNull List<Integer> list, @NonNull List<Integer> list2, long j2, int i, long j3, long j4, long j5, long j6) {
        this.a = j;
        this.b = str;
        this.c = Collections.unmodifiableList(list);
        this.d = Collections.unmodifiableList(list2);
        this.e = j2;
        this.f = i;
        this.g = j3;
        this.h = j4;
        this.i = j5;
        this.j = j6;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Hi.class != obj.getClass()) {
            return false;
        }
        Hi hi = (Hi) obj;
        if (this.a == hi.a && this.e == hi.e && this.f == hi.f && this.g == hi.g && this.h == hi.h && this.i == hi.i && this.j == hi.j && this.b.equals(hi.b) && this.c.equals(hi.c)) {
            return this.d.equals(hi.d);
        }
        return false;
    }

    public int hashCode() {
        long j = this.a;
        int iHashCode = (this.d.hashCode() + ((this.c.hashCode() + defpackage.i0.a(this.b, ((int) (j ^ (j >>> 32))) * 31, 31)) * 31)) * 31;
        long j2 = this.e;
        int i = (((iHashCode + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.f) * 31;
        long j3 = this.g;
        int i2 = (i + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.h;
        int i3 = (i2 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.i;
        int i4 = (i3 + ((int) (j5 ^ (j5 >>> 32)))) * 31;
        long j6 = this.j;
        return i4 + ((int) ((j6 >>> 32) ^ j6));
    }

    public String toString() {
        StringBuilder sbA = p12.a("SocketConfig{secondsToLive=");
        sbA.append(this.a);
        sbA.append(", token='");
        s31.b(sbA, this.b, '\'', ", ports=");
        sbA.append(this.c);
        sbA.append(", portsHttp=");
        sbA.append(this.d);
        sbA.append(", firstDelaySeconds=");
        sbA.append(this.e);
        sbA.append(", launchDelaySeconds=");
        sbA.append(this.f);
        sbA.append(", openEventIntervalSeconds=");
        sbA.append(this.g);
        sbA.append(", minFailedRequestIntervalSeconds=");
        sbA.append(this.h);
        sbA.append(", minSuccessfulRequestIntervalSeconds=");
        sbA.append(this.i);
        sbA.append(", openRetryIntervalSeconds=");
        sbA.append(this.j);
        sbA.append('}');
        return sbA.toString();
    }
}
