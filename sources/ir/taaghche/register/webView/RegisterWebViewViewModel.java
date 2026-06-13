package ir.taaghche.register.webView;

import android.app.Application;
import android.view.View;
import androidx.databinding.ObservableField;
import androidx.lifecycle.MutableLiveData;
import defpackage.c92;
import defpackage.fm1;
import defpackage.g60;
import defpackage.ht0;
import defpackage.kb;
import defpackage.kx3;
import defpackage.qa3;
import defpackage.s51;
import defpackage.v9;
import defpackage.w8;
import defpackage.w83;
import defpackage.zx2;

/* JADX INFO: loaded from: classes3.dex */
public final class RegisterWebViewViewModel extends qa3 {
    public final Application f;
    public final w8 g;
    public final g60 h;
    public final kx3 i;
    public final v9 j;
    public ObservableField<View> k;
    public MutableLiveData<ht0<zx2<c92>>> l;

    public final class a extends w83 {
        public a() {
            super(RegisterWebViewViewModel.this.f, RegisterWebViewViewModel.this.g, RegisterWebViewViewModel.this.h, RegisterWebViewViewModel.this.i, null, true);
        }

        @Override // defpackage.t51
        public final void a() {
            RegisterWebViewViewModel.this.l.setValue(new ht0<>(new zx2.b("handleBodyOrResponseIsNull")));
        }

        @Override // defpackage.t51
        public final void b(s51 s51Var) {
            RegisterWebViewViewModel.this.l.setValue(new ht0<>(new zx2.b("handleErrorResponse")));
        }

        @Override // defpackage.w83
        public final void f(c92 c92Var) {
            RegisterWebViewViewModel.this.l.setValue(new ht0<>(new zx2.c(c92Var)));
            RegisterWebViewViewModel.this.j.M(new fm1());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RegisterWebViewViewModel(Application application, w8 w8Var, g60 g60Var, kx3 kx3Var, v9 v9Var) {
        super(application);
        kb.f(g60Var, "commonServiceProxy");
        kb.f(kx3Var, "workerManager");
        this.f = application;
        this.g = w8Var;
        this.h = g60Var;
        this.i = kx3Var;
        this.j = v9Var;
        this.l = new MutableLiveData<>();
    }
}
