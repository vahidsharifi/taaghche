package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class S extends C0489k0 {
    private HashMap<a, Integer> q;
    private Sn<String> r;
    private Sn<String> s;
    private Sn<String> t;
    private Sn<byte[]> u;
    private Sn<String> v;
    private Sn<String> w;

    public enum a {
        NAME,
        VALUE,
        USER_INFO
    }

    @VisibleForTesting
    public S(@NonNull Lm lm) {
        this.q = new HashMap<>();
        a(lm);
    }

    private String g(@Nullable String str) {
        String strA = this.r.a(str);
        a(str, strA, a.NAME);
        return strA;
    }

    private String h(String str) {
        String strA = this.s.a(str);
        a(str, strA, a.VALUE);
        return strA;
    }

    public static C0489k0 r() {
        C0489k0 c0489k0 = new C0489k0();
        c0489k0.e = EnumC0490k1.EVENT_TYPE_SEND_USER_PROFILE.b();
        return c0489k0;
    }

    private void t() {
        this.h = 0;
        for (Integer num : this.q.values()) {
            this.h = num.intValue() + this.h;
        }
    }

    public S a(@NonNull HashMap<a, Integer> map) {
        this.q = map;
        return this;
    }

    @Override // com.yandex.metrica.impl.ob.C0489k0
    public C0489k0 b(String str) {
        String strA = this.r.a(str);
        a(str, strA, a.NAME);
        this.a = strA;
        return this;
    }

    @Override // com.yandex.metrica.impl.ob.C0489k0
    @NonNull
    public C0489k0 d(@Nullable String str) {
        return super.d(this.v.a(str));
    }

    @Override // com.yandex.metrica.impl.ob.C0489k0
    public C0489k0 e(String str) {
        String strA = this.w.a(str);
        a(str, strA, a.USER_INFO);
        return super.e(strA);
    }

    @Override // com.yandex.metrica.impl.ob.C0489k0
    public C0489k0 f(String str) {
        String strA = this.s.a(str);
        a(str, strA, a.VALUE);
        this.b = strA;
        return this;
    }

    public S i(@NonNull String str) {
        String strA = this.t.a(str);
        a(str, strA, a.VALUE);
        this.b = strA;
        return this;
    }

    @NonNull
    public HashMap<a, Integer> s() {
        return this.q;
    }

    private void a(@NonNull Lm lm) {
        this.r = new Qn(1000, "event name", lm);
        this.s = new Pn(245760, "event value", lm);
        this.t = new Pn(1024000, "event extended value", lm);
        this.u = new Gn(245760, "event value bytes", lm);
        this.v = new Qn(200, "user profile id", lm);
        this.w = new Qn(10000, "UserInfo", lm);
    }

    public S(String str, String str2, int i, @NonNull Lm lm) {
        this(str, str2, i, 0, lm);
    }

    public S(String str, String str2, int i, int i2, @NonNull Lm lm) {
        this.q = new HashMap<>();
        a(lm);
        this.b = h(str);
        this.a = g(str2);
        this.e = i;
        this.f = i2;
    }

    private void a(@Nullable String str, @Nullable String str2, a aVar) {
        if (C0439i.a(str, str2)) {
            this.q.put(aVar, Integer.valueOf(O2.c(str).length - O2.c(str2).length));
        } else {
            this.q.remove(aVar);
        }
        t();
    }

    public S(byte[] bArr, @Nullable String str, int i, @NonNull Lm lm) {
        this.q = new HashMap<>();
        a(lm);
        a(bArr);
        this.a = g(str);
        this.e = i;
    }

    @Override // com.yandex.metrica.impl.ob.C0489k0
    public final C0489k0 a(@Nullable byte[] bArr) {
        byte[] bArrA = this.u.a(bArr);
        a aVar = a.VALUE;
        if (bArr.length != bArrA.length) {
            this.q.put(aVar, Integer.valueOf(bArr.length - bArrA.length));
        } else {
            this.q.remove(aVar);
        }
        t();
        return super.a(bArrA);
    }

    @NonNull
    public static C0489k0 a(@Nullable String str, @NonNull Lm lm) {
        S s = new S(lm);
        s.e = EnumC0490k1.EVENT_TYPE_SET_USER_PROFILE_ID.b();
        return super.d(s.v.a(str));
    }
}
