package ir.taaghche.register.otp;

import android.app.Application;
import androidx.databinding.ObservableField;
import androidx.lifecycle.MutableLiveData;
import defpackage.c92;
import defpackage.cp3;
import defpackage.e51;
import defpackage.eg3;
import defpackage.g60;
import defpackage.he0;
import defpackage.ht0;
import defpackage.kb;
import defpackage.kx3;
import defpackage.pd2;
import defpackage.pk2;
import defpackage.qa3;
import defpackage.rt0;
import defpackage.s51;
import defpackage.s72;
import defpackage.t51;
import defpackage.tf3;
import defpackage.v9;
import defpackage.w8;
import defpackage.w83;
import defpackage.wc3;
import defpackage.zx2;
import io.adtrace.sdk.AdTrace;
import io.adtrace.sdk.AdTraceEvent;

/* JADX INFO: loaded from: classes3.dex */
public final class OtpViewModel extends qa3 {
    public final Application f;
    public final w8 g;
    public final g60 h;
    public final kx3 i;
    public final v9 j;
    public final he0 k;
    public final pk2 l;
    public final rt0 m;
    public final ObservableField<String> n;
    public final ObservableField<String> o;
    public long p;
    public MutableLiveData<ht0<zx2<c92>>> q;
    public MutableLiveData<ht0<zx2<c92>>> r;
    public MutableLiveData<ht0<zx2<s51>>> s;
    public MutableLiveData<ht0<zx2<s51>>> t;

    public final class a extends t51<s51> {
        public a(String str) {
            super(OtpViewModel.this.g, OtpViewModel.this.h, OtpViewModel.this.i, false);
        }

        @Override // defpackage.t51
        public final void a() {
            OtpViewModel.e(OtpViewModel.this);
            qa3.b(OtpViewModel.this, null, 1, null);
        }

        @Override // defpackage.t51
        public final void b(s51 s51Var) {
            OtpViewModel.e(OtpViewModel.this);
            String message = s51Var.getMessage();
            if (message != null) {
                OtpViewModel.this.s.setValue(new ht0<>(new zx2.b(message)));
            }
        }

        @Override // defpackage.t51
        public final void c(s51 s51Var) {
            OtpViewModel.e(OtpViewModel.this);
            wc3.a().b(0L);
        }

        @Override // defpackage.t51
        public final void d() {
            OtpViewModel.e(OtpViewModel.this);
            qa3.b(OtpViewModel.this, null, 1, null);
        }

        @Override // defpackage.t51
        public final void e() {
            OtpViewModel.e(OtpViewModel.this);
        }
    }

    public final class b extends w83 {
        public b(e51 e51Var) {
            super(OtpViewModel.this.f, OtpViewModel.this.g, OtpViewModel.this.h, OtpViewModel.this.i, e51Var, false);
        }

        @Override // defpackage.t51
        public final void a() {
            OtpViewModel.this.k();
            qa3.b(OtpViewModel.this, null, 1, null);
        }

        @Override // defpackage.t51
        public final void b(s51 s51Var) {
            OtpViewModel.this.k();
            String message = ((c92) s51Var).getMessage();
            if (message != null) {
                OtpViewModel.this.q.setValue(new ht0<>(new zx2.b(message)));
            }
        }

        @Override // defpackage.t51
        public final void d() {
            OtpViewModel.this.k();
            qa3.b(OtpViewModel.this, null, 1, null);
        }

        @Override // defpackage.t51
        public final void e() {
            OtpViewModel.this.k();
        }

        @Override // defpackage.w83
        public final void f(c92 c92Var) {
            OtpViewModel otpViewModel = OtpViewModel.this;
            otpViewModel.getClass();
            otpViewModel.j.M(new pd2(otpViewModel, c92Var));
            AdTrace.trackEvent(new AdTraceEvent("0or3y3"));
        }
    }

    public final class c extends t51<cp3> {
        public c() {
            super(OtpViewModel.this.g, OtpViewModel.this.h, OtpViewModel.this.i, false);
        }

        @Override // defpackage.t51
        public final void a() {
            OtpViewModel.f(OtpViewModel.this);
            qa3.b(OtpViewModel.this, null, 1, null);
        }

        @Override // defpackage.t51
        public final void b(s51 s51Var) {
            OtpViewModel.f(OtpViewModel.this);
            String message = ((cp3) s51Var).getMessage();
            if (message != null) {
                OtpViewModel.this.r.setValue(new ht0<>(new zx2.b(message)));
            }
        }

        @Override // defpackage.t51
        public final void c(s51 s51Var) {
            OtpViewModel.f(OtpViewModel.this);
            wc3.a().b(0L);
        }

        @Override // defpackage.t51
        public final void d() {
            OtpViewModel.f(OtpViewModel.this);
            qa3.b(OtpViewModel.this, null, 1, null);
        }

        @Override // defpackage.t51
        public final void e() {
            OtpViewModel.f(OtpViewModel.this);
        }
    }

    public final class d extends t51<s51> {
        public d() {
            super(OtpViewModel.this.g, OtpViewModel.this.h, OtpViewModel.this.i, false);
        }

        @Override // defpackage.t51
        public final void a() {
            OtpViewModel.g(OtpViewModel.this);
            qa3.b(OtpViewModel.this, null, 1, null);
        }

        @Override // defpackage.t51
        public final void b(s51 s51Var) {
            OtpViewModel.g(OtpViewModel.this);
            String message = s51Var.getMessage();
            if (message != null) {
                OtpViewModel.this.t.setValue(new ht0<>(new zx2.b(message)));
            }
        }

        @Override // defpackage.t51
        public final void c(s51 s51Var) {
            OtpViewModel.g(OtpViewModel.this);
            OtpViewModel.this.t.setValue(new ht0<>(new zx2.c(s51Var)));
        }

        @Override // defpackage.t51
        public final void d() {
            OtpViewModel.g(OtpViewModel.this);
            qa3.b(OtpViewModel.this, null, 1, null);
        }

        @Override // defpackage.t51
        public final void e() {
            OtpViewModel.g(OtpViewModel.this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OtpViewModel(Application application, w8 w8Var, g60 g60Var, kx3 kx3Var, v9 v9Var, he0 he0Var, pk2 pk2Var, v9 v9Var2, rt0 rt0Var) {
        super(application);
        kb.f(g60Var, "commonServiceProxy");
        kb.f(kx3Var, "workerManager");
        kb.f(he0Var, "dbRepository");
        kb.f(pk2Var, "prefs");
        kb.f(rt0Var, "eventFlowBus");
        this.f = application;
        this.g = w8Var;
        this.h = g60Var;
        this.i = kx3Var;
        this.j = v9Var;
        this.k = he0Var;
        this.l = pk2Var;
        this.m = rt0Var;
        this.n = new ObservableField<>("");
        this.o = new ObservableField<>("");
        new ObservableField();
        this.q = new MutableLiveData<>();
        this.r = new MutableLiveData<>();
        this.s = new MutableLiveData<>();
        this.t = new MutableLiveData<>();
    }

    public static final void e(OtpViewModel otpViewModel) {
        otpViewModel.s.setValue(new ht0<>(new zx2.a(false)));
    }

    public static final void f(OtpViewModel otpViewModel) {
        otpViewModel.r.setValue(new ht0<>(new zx2.a(false)));
    }

    public static final void g(OtpViewModel otpViewModel) {
        otpViewModel.t.setValue(new ht0<>(new zx2.a(false)));
    }

    public final e51 h(boolean z) {
        String str = this.n.get();
        String string = str != null ? eg3.M(str).toString() : null;
        e51 e51Var = new e51();
        e51Var.c = z;
        e51Var.b = tf3.g(string) ? "email" : "phone";
        return e51Var;
    }

    public final void i() {
        d(s72.c.a);
    }

    public final void j() {
        d(s72.a.a);
    }

    public final void k() {
        this.q.setValue(new ht0<>(new zx2.a(false)));
    }
}
