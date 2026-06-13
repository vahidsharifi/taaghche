package com.yandex.metrica.impl.ob;

import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.A;
import com.yandex.metrica.impl.ob.T1;
import com.yandex.metrica.impl.ob.Yf;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.j2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class C0466j2 extends U1<C0730th> {
    private final Sn<byte[]> A;
    private final Lm B;

    @Nullable
    private C0556mh C;

    @NonNull
    private final J8 D;

    @NonNull
    private final W0 E;
    private int F;

    @NonNull
    private final C0369f4 r;
    private final Map<String, String> s;
    private C0506kh t;
    public Yf u;
    public C0721t8 v;
    public List<Long> w;
    public int x;
    public int y;
    private b z;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.j2$a */
    public static final class a {
        public final Yf.d a;
        public final A.a b;
        public final boolean c;

        public a(Yf.d dVar, A.a aVar, boolean z) {
            this.a = dVar;
            this.b = aVar;
            this.c = z;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.j2$b */
    public static final class b {
        public final List<Yf.d> a;
        public final List<Long> b;
        public final JSONObject c;

        public b(List<Yf.d> list, List<Long> list2, JSONObject jSONObject) {
            this.a = list;
            this.b = list2;
            this.c = jSONObject;
        }
    }

    public C0466j2(C0369f4 c0369f4) {
        this(c0369f4, c0369f4.i(), c0369f4.q(), c0369f4.w());
    }

    @Override // com.yandex.metrica.impl.ob.T1
    public boolean A() {
        return super.A() & (!m());
    }

    @Override // com.yandex.metrica.impl.ob.U1
    public void C() {
        a(false);
    }

    @Override // com.yandex.metrica.impl.ob.U1
    public void D() {
        a(true);
    }

    @Override // com.yandex.metrica.impl.ob.T1
    public void a(@NonNull Uri.Builder builder) {
        ((C0730th) this.j).a(builder, this.C);
    }

    @Override // com.yandex.metrica.impl.ob.T1
    @Nullable
    public T1.a b() {
        return T1.a.REPORT;
    }

    @Override // com.yandex.metrica.impl.ob.T1
    public void b(@Nullable Throwable th) {
    }

    @Override // com.yandex.metrica.impl.ob.T1
    @Nullable
    public Fi j() {
        return this.r.m().r();
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x01e4 A[LOOP:2: B:87:0x01de->B:89:0x01e4, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01fd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01ff  */
    @Override // com.yandex.metrica.impl.ob.T1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean o() throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 681
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yandex.metrica.impl.ob.C0466j2.o():boolean");
    }

    @Override // com.yandex.metrica.impl.ob.U1, com.yandex.metrica.impl.ob.T1
    public boolean r() {
        boolean zR = super.r();
        if (zR && this.B.c()) {
            for (int i = 0; i < this.z.a.size(); i++) {
                this.B.a(this.z.a.get(i), "Event sent");
            }
        }
        return zR;
    }

    @Override // com.yandex.metrica.impl.ob.T1
    public void t() {
        this.r.l().c();
    }

    @Override // com.yandex.metrica.impl.ob.T1
    public boolean v() {
        this.r.l().a();
        return true;
    }

    @Override // com.yandex.metrica.impl.ob.T1
    public void w() {
        this.r.i().a();
        this.r.l().b();
        super.w();
    }

    @Override // com.yandex.metrica.impl.ob.T1
    public void x() {
        this.r.l().b();
        super.x();
    }

    private Yf.a[] a(JSONObject jSONObject) {
        int length = jSONObject.length();
        if (length <= 0) {
            return null;
        }
        Yf.a[] aVarArr = new Yf.a[length];
        Iterator<String> itKeys = jSONObject.keys();
        int i = 0;
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                Yf.a aVar = new Yf.a();
                aVar.b = next;
                aVar.c = jSONObject.getString(next);
                aVarArr[i] = aVar;
            } catch (Throwable unused) {
            }
            i++;
        }
        return aVarArr;
    }

    private C0466j2(@NonNull C0369f4 c0369f4, @NonNull C0721t8 c0721t8, @NonNull Lm lm, @NonNull J8 j8) {
        this(c0369f4, lm, c0721t8, new C0730th(), j8, new Gn(1024000, "event value in ReportTask", lm), Rh.a());
    }

    @VisibleForTesting
    public C0466j2(@NonNull C0369f4 c0369f4, @NonNull Lm lm, @NonNull C0721t8 c0721t8, @NonNull C0730th c0730th, @NonNull J8 j8, @NonNull Gn gn, @NonNull W0 w0) {
        super(c0730th);
        this.s = new LinkedHashMap();
        this.x = 0;
        this.y = -1;
        this.r = c0369f4;
        this.v = c0721t8;
        this.B = lm;
        this.A = gn;
        this.D = j8;
        this.E = w0;
    }

    private void a(boolean z) {
        this.D.c(this.F);
        Yf.d[] dVarArr = this.u.b;
        for (int i = 0; i < dVarArr.length; i++) {
            try {
                Yf.d dVar = dVarArr[i];
                this.v.a(this.w.get(i).longValue(), C0317d2.a(dVar.c.d).a(), dVar.d.length, z);
                int i2 = C0317d2.e;
            } catch (Throwable unused) {
            }
        }
        this.v.a(this.r.u().a());
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x00f1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x00f2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ee  */
    @androidx.annotation.Nullable
    @androidx.annotation.VisibleForTesting
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.yandex.metrica.impl.ob.C0466j2.a a(long r17, com.yandex.metrica.impl.ob.Yf.d.b r19, @androidx.annotation.NonNull com.yandex.metrica.impl.ob.C0556mh r20, @androidx.annotation.NonNull java.util.List<java.lang.Throwable> r21, int r22) {
        /*
            Method dump skipped, instruction units count: 324
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yandex.metrica.impl.ob.C0466j2.a(long, com.yandex.metrica.impl.ob.Yf$d$b, com.yandex.metrica.impl.ob.mh, java.util.List, int):com.yandex.metrica.impl.ob.j2$a");
    }

    @Override // com.yandex.metrica.impl.ob.T1
    @NonNull
    public String a() {
        return C0466j2.class.getName() + "_" + this.r.e().a();
    }
}
