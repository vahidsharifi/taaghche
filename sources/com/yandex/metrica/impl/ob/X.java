package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.Q1;

/* JADX INFO: loaded from: classes2.dex */
public class X extends Q1 {
    private final I9 a;

    public class a extends SparseArray<Q1.a> {
        public a() {
            put(47, new c(X.this.a));
            put(66, new d(X.this, X.this.a));
            put(89, new b(X.this.a));
            put(99, new e(X.this.a));
            put(105, new f(X.this.a));
        }
    }

    public class d implements Q1.a {
        private final I9 a;

        public d(X x, I9 i9) {
            this.a = i9;
        }

        @Override // com.yandex.metrica.impl.ob.Q1.a
        public void a(Context context) {
            this.a.f(new Be("COOKIE_BROWSERS", null).a());
            this.a.f(new Be("BIND_ID_URL", null).a());
            V0.a(context, "b_meta.dat");
            V0.a(context, "browsers.dat");
        }
    }

    public static class e implements Q1.a {
        private final I9 a;

        public e(@NonNull I9 i9) {
            this.a = i9;
        }

        @Override // com.yandex.metrica.impl.ob.Q1.a
        public void a(Context context) {
            this.a.f(new Be("DEVICE_ID_POSSIBLE", null).a()).d();
        }
    }

    public static class f implements Q1.a {
        private final I9 a;

        public f(@NonNull I9 i9) {
            this.a = i9;
        }

        @Override // com.yandex.metrica.impl.ob.Q1.a
        public void a(Context context) {
            this.a.f(new Be("STARTUP_REQUEST_TIME", null).a()).d();
        }
    }

    public X(@NonNull Context context) {
        this(new I9(Ta.a(context).d()));
    }

    @Override // com.yandex.metrica.impl.ob.Q1
    public SparseArray<Q1.a> a() {
        return new a();
    }

    @Override // com.yandex.metrica.impl.ob.Q1
    public int a(C0827xe c0827xe) {
        return (int) this.a.b(-1L);
    }

    @VisibleForTesting
    public X(I9 i9) {
        this.a = i9;
    }

    @Override // com.yandex.metrica.impl.ob.Q1
    public void a(C0827xe c0827xe, int i) {
        this.a.e(i);
        c0827xe.g().b();
    }

    public static class b implements Q1.a {
        private final I9 a;

        public b(I9 i9) {
            this.a = i9;
        }

        @Override // com.yandex.metrica.impl.ob.Q1.a
        public void a(Context context) {
            String strL = this.a.l(null);
            String strN = this.a.n(null);
            String strM = this.a.m(null);
            String strG = this.a.g((String) null);
            String strH = this.a.h((String) null);
            String strJ = this.a.j((String) null);
            this.a.e(a(strL));
            this.a.i(a(strN));
            this.a.d(a(strM));
            this.a.a(a(strG));
            this.a.b(a(strH));
            this.a.h(a(strJ));
        }

        @NonNull
        private C0391g1 a(@Nullable String str) {
            boolean zIsEmpty = TextUtils.isEmpty(str);
            return new C0391g1(str, zIsEmpty ? EnumC0341e1.UNKNOWN : EnumC0341e1.OK, zIsEmpty ? "no identifier saved in previous version" : null);
        }
    }

    public static class c implements Q1.a {
        private I9 a;

        public c(I9 i9) {
            this.a = i9;
        }

        @Override // com.yandex.metrica.impl.ob.Q1.a
        public void a(Context context) {
            C0777ve c0777ve = new C0777ve(context);
            if (U2.b(c0777ve.g())) {
                return;
            }
            if (this.a.n(null) == null || this.a.l(null) == null) {
                String strE = c0777ve.e(null);
                if (a(strE, this.a.l(null))) {
                    this.a.s(strE);
                }
                String strF = c0777ve.f(null);
                if (a(strF, this.a.n(null))) {
                    this.a.t(strF);
                }
                String strB = c0777ve.b(null);
                if (a(strB, this.a.g((String) null))) {
                    this.a.o(strB);
                }
                String strC = c0777ve.c(null);
                if (a(strC, this.a.h((String) null))) {
                    this.a.p(strC);
                }
                String strD = c0777ve.d(null);
                if (a(strD, this.a.j((String) null))) {
                    this.a.q(strD);
                }
                long jA = c0777ve.a(-1L);
                if (jA != -1 && this.a.d(-1L) == -1) {
                    this.a.h(jA);
                }
                this.a.d();
                c0777ve.f().b();
            }
        }

        private boolean a(String str, String str2) {
            return !TextUtils.isEmpty(str) && TextUtils.isEmpty(str2);
        }
    }
}
