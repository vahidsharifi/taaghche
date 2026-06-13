package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.Nullable;
import com.yandex.metrica.impl.ob.A;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.we, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class C0802we extends AbstractC0752ue {
    private Be f;
    private Be g;
    private Be h;
    private Be i;
    private Be j;
    private Be k;
    private Be l;
    private Be m;
    private Be n;
    private Be o;
    private Be p;
    private Be q;
    private Be r;
    private Be s;
    private Be t;
    private static final Be u = new Be("SESSION_SLEEP_START_", null);
    private static final Be v = new Be("SESSION_ID_", null);
    private static final Be w = new Be("SESSION_COUNTER_ID_", null);
    private static final Be x = new Be("SESSION_INIT_TIME_", null);
    private static final Be y = new Be("SESSION_ALIVE_TIME_", null);
    private static final Be z = new Be("SESSION_IS_ALIVE_REPORT_NEEDED_", null);
    private static final Be A = new Be("BG_SESSION_ID_", null);
    private static final Be B = new Be("BG_SESSION_SLEEP_START_", null);
    private static final Be C = new Be("BG_SESSION_COUNTER_ID_", null);
    private static final Be D = new Be("BG_SESSION_INIT_TIME_", null);
    private static final Be E = new Be("IDENTITY_SEND_TIME_", null);
    private static final Be F = new Be("USER_INFO_", null);
    private static final Be G = new Be("REFERRER_", null);

    @Deprecated
    public static final Be H = new Be("APP_ENVIRONMENT", null);

    @Deprecated
    public static final Be I = new Be("APP_ENVIRONMENT_REVISION", null);
    private static final Be J = new Be("APP_ENVIRONMENT_", null);
    private static final Be K = new Be("APP_ENVIRONMENT_REVISION_", null);

    public C0802we(Context context, String str) {
        super(context, str);
        this.f = new Be(u.b(), c());
        this.g = new Be(v.b(), c());
        this.h = new Be(w.b(), c());
        this.i = new Be(x.b(), c());
        this.j = new Be(y.b(), c());
        this.k = new Be(z.b(), c());
        this.l = new Be(A.b(), c());
        this.m = new Be(B.b(), c());
        this.n = new Be(C.b(), c());
        this.o = new Be(D.b(), c());
        this.p = new Be(E.b(), c());
        this.q = new Be(F.b(), c());
        this.r = new Be(G.b(), c());
        this.s = new Be(J.b(), c());
        this.t = new Be(K.b(), c());
        a(-1);
        c(0);
        b(0);
    }

    public long a(long j) {
        return this.b.getLong(this.o.a(), j);
    }

    public long b(long j) {
        return this.b.getLong(this.n.a(), j);
    }

    public long c(long j) {
        return this.b.getLong(this.l.a(), j);
    }

    public long d(long j) {
        return this.b.getLong(this.m.a(), j);
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0752ue
    public String d() {
        return "_boundentrypreferences";
    }

    public long e(long j) {
        return this.b.getLong(this.i.a(), j);
    }

    public long f(long j) {
        return this.b.getLong(this.h.a(), j);
    }

    public long g(long j) {
        return this.b.getLong(this.g.a(), j);
    }

    public long h(long j) {
        return this.b.getLong(this.f.a(), j);
    }

    public long i(long j) {
        return this.b.getLong(this.p.a(), j);
    }

    private void c(int i) {
        C0439i.a(this.b, this.f.a(), i);
    }

    public Boolean a(boolean z2) {
        return Boolean.valueOf(this.b.getBoolean(this.k.a(), z2));
    }

    public String b(String str) {
        return this.b.getString(this.q.a(), null);
    }

    @Nullable
    public A.a f() {
        synchronized (this) {
            if (!this.b.contains(this.s.a()) || !this.b.contains(this.t.a())) {
                return null;
            }
            return new A.a(this.b.getString(this.s.a(), "{}"), this.b.getLong(this.t.a(), 0L));
        }
    }

    public boolean g() {
        return this.b.contains(this.i.a()) || this.b.contains(this.j.a()) || this.b.contains(this.k.a()) || this.b.contains(this.f.a()) || this.b.contains(this.g.a()) || this.b.contains(this.h.a()) || this.b.contains(this.o.a()) || this.b.contains(this.m.a()) || this.b.contains(this.l.a()) || this.b.contains(this.n.a()) || this.b.contains(this.s.a()) || this.b.contains(this.q.a()) || this.b.contains(this.r.a()) || this.b.contains(this.p.a());
    }

    public void h() {
        this.b.edit().remove(this.o.a()).remove(this.n.a()).remove(this.l.a()).remove(this.m.a()).remove(this.i.a()).remove(this.h.a()).remove(this.g.a()).remove(this.f.a()).remove(this.k.a()).remove(this.j.a()).remove(this.q.a()).remove(this.s.a()).remove(this.t.a()).remove(this.r.a()).remove(this.p.a()).apply();
    }

    public C0802we i() {
        return (C0802we) a(this.r.a());
    }

    private void b(int i) {
        C0439i.a(this.b, this.h.a(), i);
    }

    public C0802we a(A.a aVar) {
        synchronized (this) {
            a(this.s.a(), aVar.a);
            a(this.t.a(), Long.valueOf(aVar.b));
        }
        return this;
    }

    private void a(int i) {
        C0439i.a(this.b, this.j.a(), i);
    }
}
