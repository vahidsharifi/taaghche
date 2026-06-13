package defpackage;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.internal.zzei;
import com.google.android.gms.measurement.internal.zzfs;
import com.google.android.gms.measurement.internal.zzku;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class ii4 {
    public long A;
    public long B;

    @Nullable
    public String C;
    public boolean D;
    public long E;
    public long F;
    public final zzfs a;
    public final String b;

    @Nullable
    public String c;

    @Nullable
    public String d;

    @Nullable
    public String e;

    @Nullable
    public String f;
    public long g;
    public long h;
    public long i;

    @Nullable
    public String j;
    public long k;

    @Nullable
    public String l;
    public long m;
    public long n;
    public boolean o;
    public long p;
    public boolean q;

    @Nullable
    public String r;

    @Nullable
    public Boolean s;
    public long t;

    @Nullable
    public List<String> u;

    @Nullable
    public String v;
    public long w;
    public long x;
    public long y;
    public long z;

    @WorkerThread
    public ii4(zzfs zzfsVar, String str) {
        Preconditions.checkNotNull(zzfsVar);
        Preconditions.checkNotEmpty(str);
        this.a = zzfsVar;
        this.b = str;
        zzfsVar.zzaz().zzg();
    }

    @WorkerThread
    public final boolean A() {
        this.a.zzaz().zzg();
        return this.o;
    }

    @WorkerThread
    public final long B() {
        this.a.zzaz().zzg();
        return this.k;
    }

    @WorkerThread
    public final long C() {
        this.a.zzaz().zzg();
        return this.E;
    }

    @WorkerThread
    public final long D() {
        this.a.zzaz().zzg();
        return this.n;
    }

    @WorkerThread
    public final long E() {
        this.a.zzaz().zzg();
        return this.t;
    }

    @WorkerThread
    public final long F() {
        this.a.zzaz().zzg();
        return this.F;
    }

    @WorkerThread
    public final long G() {
        this.a.zzaz().zzg();
        return this.m;
    }

    @WorkerThread
    public final long H() {
        this.a.zzaz().zzg();
        return this.i;
    }

    @WorkerThread
    public final long I() {
        this.a.zzaz().zzg();
        return this.g;
    }

    @WorkerThread
    public final long J() {
        this.a.zzaz().zzg();
        return this.h;
    }

    @Nullable
    @WorkerThread
    public final String K() {
        this.a.zzaz().zzg();
        return this.r;
    }

    @Nullable
    @WorkerThread
    public final String L() {
        this.a.zzaz().zzg();
        String str = this.C;
        s(null);
        return str;
    }

    @WorkerThread
    public final String M() {
        this.a.zzaz().zzg();
        return this.b;
    }

    @Nullable
    @WorkerThread
    public final String N() {
        this.a.zzaz().zzg();
        return this.c;
    }

    @Nullable
    @WorkerThread
    public final String O() {
        this.a.zzaz().zzg();
        return this.l;
    }

    @Nullable
    @WorkerThread
    public final String P() {
        this.a.zzaz().zzg();
        return this.j;
    }

    @Nullable
    @WorkerThread
    public final String Q() {
        this.a.zzaz().zzg();
        return this.f;
    }

    @Nullable
    @WorkerThread
    public final String R() {
        this.a.zzaz().zzg();
        return this.v;
    }

    @Nullable
    @WorkerThread
    public final String S() {
        this.a.zzaz().zzg();
        return this.d;
    }

    @Nullable
    @WorkerThread
    public final List<String> a() {
        this.a.zzaz().zzg();
        return this.u;
    }

    @WorkerThread
    public final void b() {
        this.a.zzaz().zzg();
        long j = this.g + 1;
        if (j > 2147483647L) {
            this.a.zzay().zzk().zzb("Bundle index overflow. appId", zzei.e(this.b));
            j = 0;
        }
        this.D = true;
        this.g = j;
    }

    @WorkerThread
    public final void c(@Nullable String str) {
        this.a.zzaz().zzg();
        if (true == TextUtils.isEmpty(str)) {
            str = null;
        }
        this.D |= true ^ zzku.E(this.r, str);
        this.r = str;
    }

    @WorkerThread
    public final void d(boolean z) {
        this.a.zzaz().zzg();
        this.D |= this.q != z;
        this.q = z;
    }

    @WorkerThread
    public final void e(long j) {
        this.a.zzaz().zzg();
        this.D |= this.p != j;
        this.p = j;
    }

    @WorkerThread
    public final void f(@Nullable String str) {
        this.a.zzaz().zzg();
        this.D |= !zzku.E(this.c, str);
        this.c = str;
    }

    @WorkerThread
    public final void g(@Nullable String str) {
        this.a.zzaz().zzg();
        this.D |= !zzku.E(this.l, str);
        this.l = str;
    }

    @WorkerThread
    public final void h(@Nullable String str) {
        this.a.zzaz().zzg();
        this.D |= !zzku.E(this.j, str);
        this.j = str;
    }

    @WorkerThread
    public final void i(long j) {
        this.a.zzaz().zzg();
        this.D |= this.k != j;
        this.k = j;
    }

    @WorkerThread
    public final void j(long j) {
        this.a.zzaz().zzg();
        this.D |= this.E != j;
        this.E = j;
    }

    @WorkerThread
    public final void k(long j) {
        this.a.zzaz().zzg();
        this.D |= this.n != j;
        this.n = j;
    }

    @WorkerThread
    public final void l(long j) {
        this.a.zzaz().zzg();
        this.D |= this.t != j;
        this.t = j;
    }

    @WorkerThread
    public final void m(long j) {
        this.a.zzaz().zzg();
        this.D |= this.F != j;
        this.F = j;
    }

    @WorkerThread
    public final void n(@Nullable String str) {
        this.a.zzaz().zzg();
        this.D |= !zzku.E(this.f, str);
        this.f = str;
    }

    @WorkerThread
    public final void o(@Nullable String str) {
        this.a.zzaz().zzg();
        if (true == TextUtils.isEmpty(str)) {
            str = null;
        }
        this.D |= true ^ zzku.E(this.v, str);
        this.v = str;
    }

    @WorkerThread
    public final void p(@Nullable String str) {
        this.a.zzaz().zzg();
        if (true == TextUtils.isEmpty(str)) {
            str = null;
        }
        this.D |= true ^ zzku.E(this.d, str);
        this.d = str;
    }

    @WorkerThread
    public final void q(long j) {
        this.a.zzaz().zzg();
        this.D |= this.m != j;
        this.m = j;
    }

    @WorkerThread
    public final long r() {
        this.a.zzaz().zzg();
        return this.p;
    }

    @WorkerThread
    public final void s(@Nullable String str) {
        this.a.zzaz().zzg();
        this.D |= !zzku.E(this.C, str);
        this.C = str;
    }

    @WorkerThread
    public final void t(long j) {
        this.a.zzaz().zzg();
        this.D |= this.i != j;
        this.i = j;
    }

    @WorkerThread
    public final void u(long j) {
        Preconditions.checkArgument(j >= 0);
        this.a.zzaz().zzg();
        this.D = (this.g != j) | this.D;
        this.g = j;
    }

    @WorkerThread
    public final void v(long j) {
        this.a.zzaz().zzg();
        this.D |= this.h != j;
        this.h = j;
    }

    @WorkerThread
    public final void w(boolean z) {
        this.a.zzaz().zzg();
        this.D |= this.o != z;
        this.o = z;
    }

    @WorkerThread
    public final void x(@Nullable String str) {
        this.a.zzaz().zzg();
        this.D |= !zzku.E(this.e, str);
        this.e = str;
    }

    @WorkerThread
    public final void y(@Nullable List<String> list) {
        this.a.zzaz().zzg();
        List<String> list2 = this.u;
        int i = zzku.zza;
        if (list2 == null && list == null) {
            return;
        }
        if (list2 != null && list2.equals(list)) {
            return;
        }
        this.D = true;
        this.u = list != null ? new ArrayList(list) : null;
    }

    @WorkerThread
    public final boolean z() {
        this.a.zzaz().zzg();
        return this.q;
    }
}
