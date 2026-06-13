package defpackage;

import android.app.Application;
import android.content.Context;
import android.widget.Toast;
import defpackage.g13;
import defpackage.un2;
import defpackage.vn2;
import defpackage.w50;
import defpackage.wn2;
import ir.mservices.mybook.R;
import ir.mservices.mybook.dialogfragments.AddEmailDialogFragment;
import ir.mservices.mybook.dialogfragments.AddPhoneDialogFragment;
import ir.mservices.mybook.reader.epub.ui.SendQuoteFragment;
import ir.mservices.mybook.selectgenre.SelectGenreViewModel;
import ir.mservices.mybook.viewholder.CommentViewHolder;
import ir.taaghche.dataprovider.data.response.CoreUrlResponse;
import ir.taaghche.repository.model.api.IApiRepository;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.List;
import java.util.concurrent.TimeUnit;
import retrofit.Callback;

/* JADX INFO: loaded from: classes3.dex */
public final class v9 implements IApiRepository {
    public final Application a;
    public final w8 b;
    public final rx2 c;
    public final g60 d;
    public final rt0 e;

    public class a extends q51<ly2> {
        public final /* synthetic */ b72 k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(rx2 rx2Var, Context context, b72 b72Var) {
            super(rx2Var, context, false);
            this.k = b72Var;
        }

        @Override // defpackage.q51, defpackage.lb2
        /* JADX INFO: renamed from: c */
        public final void b(ox2<ly2> ox2Var) {
            super.b(ox2Var);
            if (this.b) {
                this.k.b(ox2Var.b);
            } else {
                this.k.a(this.f);
            }
        }

        @Override // defpackage.q51, defpackage.lb2
        public final void onError(Throwable th) {
            super.onError(th);
            this.k.a(this.f);
        }
    }

    public class b extends q51<ly2> {
        public final /* synthetic */ b72 k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(rx2 rx2Var, Context context, b72 b72Var) {
            super(rx2Var, context, false);
            this.k = b72Var;
        }

        @Override // defpackage.q51, defpackage.lb2
        /* JADX INFO: renamed from: c */
        public final void b(ox2<ly2> ox2Var) {
            super.b(ox2Var);
            if (this.b) {
                this.k.b(ox2Var.b);
            } else {
                this.k.a(this.f);
            }
        }

        @Override // defpackage.q51, defpackage.lb2
        public final void onError(Throwable th) {
            super.onError(th);
            this.k.a(this.f);
        }
    }

    public class c extends q51<ly2> {
        public final /* synthetic */ b72 k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(rx2 rx2Var, Context context, b72 b72Var) {
            super(rx2Var, context, false);
            this.k = b72Var;
        }

        @Override // defpackage.q51, defpackage.lb2
        /* JADX INFO: renamed from: c */
        public final void b(ox2<ly2> ox2Var) {
            super.b(ox2Var);
            if (!ma0.m(this.f)) {
                Toast.makeText(this.a, this.f, 0).show();
            }
            if (this.b) {
                this.k.b(ox2Var.b);
            } else {
                this.k.a(this.f);
            }
        }

        @Override // defpackage.q51, defpackage.lb2
        public final void onError(Throwable th) {
            super.onError(th);
            this.k.a(this.f);
        }
    }

    public class d extends q51<t10> {
        public final /* synthetic */ b72 k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(rx2 rx2Var, Context context, b72 b72Var) {
            super(rx2Var, context);
            this.k = b72Var;
        }

        @Override // defpackage.q51, defpackage.lb2
        /* JADX INFO: renamed from: c */
        public final void b(ox2<t10> ox2Var) {
            super.b(ox2Var);
            if (this.b) {
                this.k.b(ox2Var.b);
            } else {
                this.k.a(this.f);
            }
        }

        @Override // defpackage.q51, defpackage.lb2
        public final void onError(Throwable th) {
            super.onError(th);
            this.k.a(this.f);
        }
    }

    public class e extends q51<xr3> {
        public final /* synthetic */ b72 k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(rx2 rx2Var, Context context, boolean z, b72 b72Var) {
            super(rx2Var, context, z);
            this.k = b72Var;
        }

        @Override // defpackage.q51, defpackage.lb2
        /* JADX INFO: renamed from: c */
        public final void b(ox2<xr3> ox2Var) {
            super.b(ox2Var);
            if (this.b) {
                this.k.b(ox2Var.b);
            } else {
                this.k.a(this.f);
            }
        }

        @Override // defpackage.q51, defpackage.lb2
        public final void onError(Throwable th) {
            super.onError(th);
            this.k.a(this.f);
        }
    }

    public class f extends m62<pk0> {
        public final /* synthetic */ tj1 c;

        public f(tj1 tj1Var) {
            this.c = tj1Var;
        }

        @Override // defpackage.m62
        public final void e(String str) {
            this.c.c(str);
        }

        @Override // defpackage.m62
        public final void f(pk0 pk0Var) {
            pk0 pk0Var2 = pk0Var;
            if (pk0Var2 == null) {
                this.c.c(v9.this.a.getResources().getString(R.string.server_error));
            } else {
                this.c.f(pk0Var2);
            }
        }
    }

    public class g extends tj1 {
    }

    public class h extends q51<ap2> {
        public final /* synthetic */ b72 k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(rx2 rx2Var, Context context, b72 b72Var) {
            super(rx2Var, context, false);
            this.k = b72Var;
        }

        @Override // defpackage.q51, defpackage.lb2
        /* JADX INFO: renamed from: c */
        public final void b(ox2<ap2> ox2Var) {
            super.b(ox2Var);
            if (this.b) {
                this.k.b(ox2Var.b);
            } else {
                this.k.a(this.f);
            }
        }

        @Override // defpackage.q51, defpackage.lb2
        public final void onError(Throwable th) {
            super.onError(th);
            this.k.a(this.f);
        }
    }

    public class i extends q51<vr1> {
        public final /* synthetic */ b72 k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(rx2 rx2Var, Context context, b72 b72Var) {
            super(rx2Var, context, false);
            this.k = b72Var;
        }

        @Override // defpackage.q51, defpackage.lb2
        /* JADX INFO: renamed from: c */
        public final void b(ox2<vr1> ox2Var) {
            vr1 vr1Var;
            super.b(ox2Var);
            if (ox2Var == null || (vr1Var = ox2Var.b) == null || vr1Var.libDiff == null) {
                this.k.a(this.f);
            } else if (this.b) {
                this.k.b(vr1Var);
            } else {
                this.k.a(this.f);
            }
        }

        @Override // defpackage.q51, defpackage.lb2
        public final void onError(Throwable th) {
            super.onError(th);
            this.k.a(this.f);
        }
    }

    public class j extends q51<ax3> {
        public final /* synthetic */ b72 k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(rx2 rx2Var, Context context, b72 b72Var) {
            super(rx2Var, context);
            this.k = b72Var;
        }

        @Override // defpackage.q51, defpackage.lb2
        /* JADX INFO: renamed from: c */
        public final void b(ox2<ax3> ox2Var) {
            ax3 ax3Var;
            super.b(ox2Var);
            if (ox2Var == null || (ax3Var = ox2Var.b) == null) {
                this.k.a(this.f);
            } else if (this.b) {
                this.k.b(ax3Var);
            } else {
                this.k.a(this.f);
            }
        }

        @Override // defpackage.q51, defpackage.lb2
        public final void onError(Throwable th) {
            super.onError(th);
            this.k.a(this.f);
        }
    }

    public class k extends q51<co1> {
        public final /* synthetic */ dk2 k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(rx2 rx2Var, Context context, dk2 dk2Var) {
            super(rx2Var, context);
            this.k = dk2Var;
        }

        @Override // defpackage.q51, defpackage.lb2
        /* JADX INFO: renamed from: c */
        public final void b(ox2<co1> ox2Var) {
            super.b(ox2Var);
            if (this.b) {
                co1 co1Var = ox2Var.b;
                g60 g60Var = v9.this.d;
                li3 li3Var = co1Var.systemParams;
                synchronized (g60Var) {
                    pa.c("CommonServiceProxy:handleSystemParamResponse");
                    if (li3Var != null) {
                        g60Var.v(li3Var.trackingData);
                        g60Var.u(li3Var);
                    }
                }
            }
            v9.x0(v9.this, this, this.k);
        }

        @Override // defpackage.q51, defpackage.lb2
        public final void onError(Throwable th) {
            super.onError(th);
            this.k.b(this.f);
        }
    }

    public class l extends q51<l91> {
        public final /* synthetic */ Callback k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(rx2 rx2Var, Context context, Callback callback) {
            super(rx2Var, context);
            this.k = callback;
        }

        @Override // defpackage.q51, defpackage.lb2
        /* JADX INFO: renamed from: c */
        public final void b(ox2<l91> ox2Var) {
            super.b(ox2Var);
            if (this.b) {
                this.k.success(ox2Var.b, null);
            } else {
                this.k.success(null, null);
            }
        }

        @Override // defpackage.q51, defpackage.lb2
        public final void onError(Throwable th) {
            super.onError(th);
            this.k.failure(null);
        }
    }

    public class m extends q51<o91> {
        public final /* synthetic */ Callback k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(rx2 rx2Var, Context context, Callback callback) {
            super(rx2Var, context, false);
            this.k = callback;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.q51, defpackage.lb2
        public final void b(Object obj) {
            ox2 ox2Var = (ox2) obj;
            super.b(ox2Var);
            if (this.b) {
                this.k.success((o91) ox2Var.b, null);
            }
        }

        @Override // defpackage.q51
        /* JADX INFO: renamed from: c */
        public final void b(ox2<o91> ox2Var) {
            super.b(ox2Var);
            if (this.b) {
                this.k.success(ox2Var.b, null);
            }
        }

        @Override // defpackage.q51, defpackage.lb2
        public final void onError(Throwable th) {
            super.onError(th);
            Callback callback = this.k;
            if (callback != null) {
                callback.failure(null);
            }
        }
    }

    public class n extends q51<ob0> {
        public final /* synthetic */ Callback k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(rx2 rx2Var, Context context, Callback callback) {
            super(rx2Var, context, false);
            this.k = callback;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.q51, defpackage.lb2
        public final void b(Object obj) {
            ox2 ox2Var = (ox2) obj;
            super.b(ox2Var);
            if (this.b) {
                this.k.success((ob0) ox2Var.b, null);
            }
        }

        @Override // defpackage.q51
        /* JADX INFO: renamed from: c */
        public final void b(ox2<ob0> ox2Var) {
            super.b(ox2Var);
            if (this.b) {
                this.k.success(ox2Var.b, null);
            }
        }

        @Override // defpackage.q51, defpackage.lb2
        public final void onError(Throwable th) {
            super.onError(th);
            Callback callback = this.k;
            if (callback != null) {
                callback.failure(null);
            }
        }
    }

    public class o extends q51<a61> {
        public final /* synthetic */ Callback k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(rx2 rx2Var, Context context, Callback callback) {
            super(rx2Var, context, false);
            this.k = callback;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.q51, defpackage.lb2
        public final void b(Object obj) {
            ox2 ox2Var = (ox2) obj;
            super.b(ox2Var);
            if (this.b) {
                this.k.success((a61) ox2Var.b, null);
            }
        }

        @Override // defpackage.q51
        /* JADX INFO: renamed from: c */
        public final void b(ox2<a61> ox2Var) {
            super.b(ox2Var);
            if (this.b) {
                this.k.success(ox2Var.b, null);
            }
        }

        @Override // defpackage.q51, defpackage.lb2
        public final void onError(Throwable th) {
            super.onError(th);
            Callback callback = this.k;
            if (callback != null) {
                callback.failure(null);
            }
        }
    }

    public class p extends q51<b61> {
        public final /* synthetic */ b72 k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(rx2 rx2Var, Context context, b72 b72Var) {
            super(rx2Var, context, false);
            this.k = b72Var;
        }

        @Override // defpackage.q51, defpackage.lb2
        /* JADX INFO: renamed from: c */
        public final void b(ox2<b61> ox2Var) {
            super.b(ox2Var);
            if (this.b) {
                this.k.b(ox2Var.b);
            } else {
                this.k.a(this.f);
            }
        }

        @Override // defpackage.q51, defpackage.lb2
        public final void onError(Throwable th) {
            super.onError(th);
            this.k.a(this.f);
        }
    }

    public class q extends q51<y51> {
        public final /* synthetic */ Callback k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(rx2 rx2Var, Context context, Callback callback) {
            super(rx2Var, context, false);
            this.k = callback;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.q51, defpackage.lb2
        public final void b(Object obj) {
            ox2 ox2Var = (ox2) obj;
            super.b(ox2Var);
            if (this.b) {
                this.k.success((y51) ox2Var.b, null);
            }
        }

        @Override // defpackage.q51
        /* JADX INFO: renamed from: c */
        public final void b(ox2<y51> ox2Var) {
            super.b(ox2Var);
            if (this.b) {
                this.k.success(ox2Var.b, null);
            }
        }

        @Override // defpackage.q51, defpackage.lb2
        public final void onError(Throwable th) {
            super.onError(th);
            Callback callback = this.k;
            if (callback != null) {
                callback.failure(null);
            }
        }
    }

    public class r extends q51<sd3> {
        public final /* synthetic */ b72 k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(rx2 rx2Var, Context context, b72 b72Var) {
            super(rx2Var, context, false);
            this.k = b72Var;
        }

        @Override // defpackage.q51, defpackage.lb2
        /* JADX INFO: renamed from: c */
        public final void b(ox2<sd3> ox2Var) {
            super.b(ox2Var);
            if (this.b) {
                this.k.b(ox2Var.b);
            } else {
                this.k.a(this.f);
            }
        }

        @Override // defpackage.q51, defpackage.lb2
        public final void onError(Throwable th) {
            super.onError(th);
            this.k.a(this.f);
        }
    }

    public class s extends q51<ow1> {
        public final /* synthetic */ gh3 k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(rx2 rx2Var, Context context, gh3 gh3Var) {
            super(rx2Var, context);
            this.k = gh3Var;
        }

        @Override // defpackage.q51, defpackage.lb2
        /* JADX INFO: renamed from: c */
        public final void b(ox2<ow1> ox2Var) {
            super.b(ox2Var);
            if (this.b) {
                ow1 ow1Var = ox2Var.b;
                fh3 fh3Var = this.e;
                if (fh3Var != null) {
                    this.k.a(fh3Var);
                }
                if (this.c) {
                    v9.this.d.m(ow1Var.account);
                }
            }
            v9.x0(v9.this, this, this.k);
        }

        @Override // defpackage.q51, defpackage.lb2
        public final void onError(Throwable th) {
            super.onError(th);
            this.k.b(this.f);
        }
    }

    public v9(Application application, w8 w8Var, rx2 rx2Var, g60 g60Var, rt0 rt0Var) {
        this.b = w8Var;
        this.c = rx2Var;
        this.a = application;
        this.d = g60Var;
        this.e = rt0Var;
    }

    public static void x0(v9 v9Var, q51 q51Var, dk2 dk2Var) {
        v9Var.getClass();
        if (dk2Var == null) {
            return;
        }
        if (q51Var.b) {
            dk2Var.c(q51Var.f);
        } else {
            dk2Var.b(q51Var.f);
        }
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void A(b72<vr1> b72Var) {
        xa2<ox2<vr1>> xa2VarC = this.b.d().c(new nq1(this.d.i(), this.d.d().lastLibraryVersion));
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        xa2VarC.i().d(v5.a()).h(c23.c).f(new i(this.c, this.a.getApplicationContext(), b72Var));
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void B(int i2, Callback callback) {
        xa2<ox2<e60>> xa2VarF = this.b.a().f(this.d.j(), i2, 18);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        xa2VarF.i().d(v5.a()).h(c23.c).f(new gp1(new f9(callback, 1), new y8(callback, 1)));
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void C(int i2, dk2 dk2Var) {
        if (!wv2.m()) {
            ((y50) dk2Var).b(this.a.getResources().getString(R.string.network_error));
        } else {
            xa2<ox2<p51>> xa2VarG = this.b.j().g("", i2);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            xa2VarG.i().d(v5.a()).h(c23.c).f(new q51(this.c, this.a, dk2Var));
        }
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void D(int i2, dk2 dk2Var) {
        if (!wv2.m()) {
            dk2Var.b(this.a.getResources().getString(R.string.network_error));
            return;
        }
        xa2<ox2<p51>> xa2VarA = this.b.j().a("", i2);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        xa2VarA.i().d(v5.a()).h(c23.c).f(new q51(this.c, this.a, dk2Var));
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void E(tm2 tm2Var, Callback<um2> callback) {
        tm2Var.session = this.d.i();
        xa2<ox2<um2>> xa2VarB = this.b.e().b(tm2Var);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        xa2VarB.i().d(v5.a()).h(c23.c).f(new gp1(new c9(callback, 1), new p9(callback, 1)));
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void F(er3 er3Var, dk2 dk2Var) {
        if (!wv2.m()) {
            ((bs3) dk2Var).b(this.a.getResources().getString(R.string.network_error));
        } else {
            xa2<ox2<p51>> xa2VarG = this.b.d().g(er3Var);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            xa2VarG.i().d(v5.a()).h(c23.c).f(new q51(this.c, this.a, dk2Var));
        }
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void G(String str, dk2 dk2Var) {
        if (!wv2.m()) {
            ((ao2) dk2Var).b(this.a.getResources().getString(R.string.network_error));
        } else {
            xa2<ox2<p51>> xa2VarH = this.b.h().h(str, new r51(this.d.i()));
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            xa2VarH.i().d(v5.a()).h(c23.c).f(new q51(this.c, this.a, dk2Var));
        }
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void H(int i2, int i3, Callback callback) {
        xa2<ox2<e60>> xa2VarE = this.b.a().e(i2, this.d.j(), i3, 18);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        int i4 = 1;
        xa2VarE.i().d(v5.a()).h(c23.c).f(new gp1(new nd2(callback, i4), new n9(callback, i4)));
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void I(int i2, dk2 dk2Var) {
        if (!wv2.m()) {
            ((dr1) dk2Var).b(this.a.getResources().getString(R.string.network_error));
        } else {
            xa2<ox2<p51>> xa2VarD = this.b.e().d(new yc(this.d.i(), i2));
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            xa2VarD.i().d(v5.a()).h(c23.c).f(new q51(this.c, this.a, dk2Var));
        }
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void J(int i2, b72<ly2> b72Var) {
        if (!wv2.m()) {
            b72Var.a(this.a.getResources().getString(R.string.network_error));
            return;
        }
        xa2<ox2<ly2>> xa2VarC = this.b.j().c(i2);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        xa2VarC.i().d(v5.a()).h(c23.c).f(new b(this.c, this.a, b72Var));
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void K(b72<b61> b72Var) {
        if (!wv2.m()) {
            this.a.getResources().getString(R.string.network_error);
            return;
        }
        xa2<ox2<b61>> xa2VarL = this.b.g().l(new r51(this.d.i()));
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        xa2VarL.i().d(v5.a()).h(c23.c).f(new p(this.c, this.a.getApplicationContext(), b72Var));
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void L(String str, dk2 dk2Var) {
        if (!wv2.m()) {
            ((wn2.a.C0198a) dk2Var).b(this.a.getResources().getString(R.string.network_error));
        } else {
            xa2<ox2<p51>> xa2VarA = this.b.h().a(str, new r51(this.d.i()));
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            xa2VarA.i().d(v5.a()).h(c23.c).f(new q51(this.c, this.a, dk2Var));
        }
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void M(gh3 gh3Var) {
        if (!wv2.m()) {
            gh3Var.b(this.a.getResources().getString(R.string.network_error));
            return;
        }
        xa2<ox2<ow1>> xa2VarG = this.b.g().g(new nw1(this.d.i(), null, null, null, this.d.h(), true));
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        xa2VarG.i().d(v5.a()).h(c23.c).f(new s(this.c, this.a, gh3Var));
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void N(String str, int i2, String str2, Callback<kh3> callback) {
        xa2<ox2<kh3>> xa2VarG = this.b.a().g(this.d.j(), str, i2, str2);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        xa2VarG.i().d(v5.a()).h(c23.c).f(new gp1(new t9(callback, 0), new x8(callback, 0)));
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void O(int i2, dk2 dk2Var) {
        if (!wv2.m()) {
            ((kp0) dk2Var).b(this.a.getResources().getString(R.string.network_error));
        } else {
            xa2<ox2<p51>> xa2VarE = this.b.d().e(i2);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            xa2VarE.i().d(v5.a()).h(c23.c).f(new q51(this.c, this.a, dk2Var));
        }
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void P(String str, String str2, dk2 dk2Var) {
        if (!wv2.m()) {
            ((AddEmailDialogFragment.c) dk2Var).b(this.a.getResources().getString(R.string.network_error));
        } else {
            xa2<ox2<p51>> xa2VarO = this.b.g().o(new ft3(this.d.i(), new hb3(str, null, null, null, null), str2.trim(), this.d.h()));
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            xa2VarO.i().d(v5.a()).h(c23.c).f(new q51(this.c, this.a, dk2Var));
        }
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void Q(Callback<yj1> callback) {
        xa2<ox2<yj1>> xa2VarC = this.b.b().c();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        xa2VarC.i().d(v5.a()).h(c23.c).f(new gp1(new x8(callback, 1), new q9(callback, 1)));
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void R(Callback<tl3> callback) {
        xa2<ox2<tl3>> token = this.b.b().getToken();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        token.i().d(v5.a()).h(c23.c).f(new gp1(new a9(callback, 2), new o9(callback, 1)));
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void S(String str, dk2 dk2Var) {
        if (!wv2.m()) {
            dk2Var.b(this.a.getResources().getString(R.string.network_error));
            return;
        }
        xa2<ox2<p51>> xa2VarK = this.b.g().k(new dr3(this.d.i(), null, str.trim(), wv2.a("")));
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        xa2VarK.i().d(v5.a()).h(c23.c).f(new q51(this.c, this.a, dk2Var));
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void T(int i2, b72<ap2> b72Var) {
        if (!wv2.m()) {
            b72Var.a(this.a.getResources().getString(R.string.network_error));
            return;
        }
        xa2<ox2<ap2>> xa2VarA = this.b.e().a(new yc(this.d.i(), i2));
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        xa2VarA.i().d(v5.a()).h(c23.c).f(new h(this.c, this.a.getApplicationContext(), b72Var));
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void U(x51 x51Var, dk2 dk2Var) {
        if (!wv2.m()) {
            ((SelectGenreViewModel.a) dk2Var).b(this.a.getResources().getString(R.string.network_error));
            return;
        }
        xa2<ox2<p51>> xa2VarD = this.b.g().d(x51Var);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        xa2 xa2VarH = xa2VarD.i().d(v5.a()).h(c23.c);
        q51 q51Var = new q51(this.c, this.a);
        q51Var.g = dk2Var;
        q51Var.h = true;
        q51Var.i = false;
        xa2VarH.f(q51Var);
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void V(int i2, int i3, Callback callback) {
        xa2<ox2<e60>> xa2VarA = this.b.a().a(i2, this.d.j(), i3, 18);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        xa2VarA.i().d(v5.a()).h(c23.c).f(new gp1(new z8(callback, 0), new f9(callback, 0)));
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void W(String str, b72<ax3> b72Var) {
        xa2<ox2<ax3>> xa2VarG = this.b.e().g(new zw3(this.d.i(), str));
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        xa2VarG.i().d(v5.a()).h(c23.c).f(new j(this.c, this.a.getApplicationContext(), b72Var));
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void X(String str, dk2 dk2Var) {
        if (!wv2.m()) {
            ((un2.a.C0194a) dk2Var).b(this.a.getResources().getString(R.string.network_error));
        } else {
            xa2<ox2<p51>> xa2VarB = this.b.h().b(str);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            xa2VarB.i().d(v5.a()).h(c23.c).f(new q51(this.c, this.a, dk2Var));
        }
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void Y(int i2, Callback<cm2> callback) {
        xa2<ox2<cm2>> xa2VarC = this.b.e().c(new bm2(this.d.i(), i2));
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        xa2VarC.i().d(v5.a()).h(c23.c).f(new gp1(new n9(callback, 0), new g9(callback, 0)));
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void Z(int i2, Callback<a61> callback) {
        xa2<ox2<a61>> xa2VarB = this.b.d().b(i2);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        xa2VarB.i().d(v5.a()).h(c23.c).f(new o(this.c, this.a.getApplicationContext(), callback));
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void a(Callback<v10> callback) {
        xa2<ox2<v10>> state = this.b.b().getState();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        state.i().d(v5.a()).h(c23.c).f(new gp1(new g9(callback, 1), new s9(callback, 1)));
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void a0(String str, String str2, String str3, String str4, dk2 dk2Var) {
        if (!wv2.m()) {
            ((g13.a) dk2Var).b(this.a.getResources().getString(R.string.network_error));
        } else {
            xa2<ox2<p51>> xa2VarF = this.b.g().f(new o73(this.d.i(), "", 2, 0, str, str2, str3, str4));
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            xa2VarF.i().d(v5.a()).h(c23.c).f(new q51(this.c, this.a, dk2Var));
        }
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void b(int i2, String str, String str2, dk2 dk2Var) {
        String str3;
        if (!wv2.m()) {
            ((g13.a) dk2Var).b(this.a.getResources().getString(R.string.network_error));
            return;
        }
        if (wv2.l()) {
            g1 g1VarD = this.d.d();
            str3 = !ma0.m(g1VarD.email) ? g1VarD.email : g1VarD.phone;
        } else {
            str3 = "";
        }
        xa2<ox2<p51>> xa2VarF = this.b.g().f(new o73(this.d.i(), str3, 4, i2, str, null, null, str2));
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        xa2VarF.i().d(v5.a()).h(c23.c).f(new q51(this.c, this.a, dk2Var));
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void b0(Callback callback) {
        a33 a33Var = this.b.w.get();
        kb.e(a33Var, "defaultService.get()");
        xa2<ox2<List<n43>>> xa2VarA = a33Var.a();
        h9 h9Var = new h9(callback, 1);
        r9 r9Var = new r9(callback, 1);
        xa2VarA.getClass();
        xa2VarA.f(new gp1(h9Var, r9Var));
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void c(String str, dk2 dk2Var) {
        if (!wv2.m()) {
            ((zn2) dk2Var).b(this.a.getResources().getString(R.string.network_error));
        } else {
            xa2<ox2<p51>> xa2VarI = this.b.h().i(str);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            xa2VarI.i().d(v5.a()).h(c23.c).f(new q51(this.c, this.a, dk2Var));
        }
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void c0(int i2, int i3, Callback callback) {
        xa2<ox2<e60>> xa2VarD = this.b.a().d(i2, this.d.j(), i3, 18);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        xa2VarD.i().d(v5.a()).h(c23.c).f(new gp1(new y8(callback, 0), new e9(callback, 0)));
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void d(dk2 dk2Var) {
        if (!wv2.m()) {
            ((g3) dk2Var).b(this.a.getResources().getString(R.string.network_error));
        } else {
            xa2<ox2<p51>> xa2VarM = this.b.g().m(new dr3(this.d.i(), null, null, wv2.a("")));
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            xa2VarM.i().d(v5.a()).h(c23.c).f(new q51(this.c, this.a, dk2Var));
        }
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void d0(h73 h73Var, b72<ly2> b72Var) {
        if (!wv2.m()) {
            b72Var.a(this.a.getResources().getString(R.string.network_error));
            return;
        }
        xa2<ox2<ly2>> xa2VarE = this.b.j().e(h73Var.parentId, h73Var);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        xa2VarE.i().d(v5.a()).h(c23.c).f(new c(this.c, this.a, b72Var));
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void dumpDB(um3 um3Var, Callback<vm3> callback) {
        wm3 wm3Var = this.b.o.get();
        kb.e(wm3Var, "traceService.get()");
        xa2<ox2<vm3>> xa2VarA = wm3Var.a(um3Var);
        r9 r9Var = new r9(callback, 0);
        b9 b9Var = new b9(callback, 0);
        xa2VarA.getClass();
        xa2VarA.f(new gp1(r9Var, b9Var));
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void e(List<String> list, dk2 dk2Var) {
        if (!wv2.m()) {
            dk2Var.b(this.a.getResources().getString(R.string.network_error));
            return;
        }
        xa2<ox2<p51>> xa2VarP = this.b.g().p(new y10(this.d.i(), wv2.e(this.a), list));
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        xa2VarP.i().d(v5.a()).h(c23.c).f(new q51(this.c, this.a, dk2Var));
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final tj1 e0(String str, tj1 tj1Var) {
        if (!wv2.m()) {
            tj1Var.c(this.a.getResources().getString(R.string.network_error));
            return null;
        }
        try {
            String strEncode = URLEncoder.encode(URLDecoder.decode(str, "UTF-8"), "UTF-8");
            final f fVar = new f(tj1Var);
            qi3 qi3Var = this.b.n.get();
            kb.e(qi3Var, "taaghcheService.get()");
            xa2<ox2<pk0>> xa2VarA = qi3Var.a(strEncode);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            xa2VarA.i().d(v5.a()).h(c23.c).f(new gp1(new r80() { // from class: k9
                /* JADX WARN: Multi-variable type inference failed */
                @Override // defpackage.r80
                public final void accept(Object obj) {
                    v9 v9Var = this.a;
                    m62 m62Var = fVar;
                    ox2 ox2Var = (ox2) obj;
                    v9Var.getClass();
                    if (ox2Var.b == 0 || !ox2Var.b()) {
                        m62Var.e(v9Var.a.getResources().getString(R.string.server_error));
                    } else {
                        m62Var.b((pk0) ox2Var.b);
                    }
                }
            }, new r80() { // from class: j9
                @Override // defpackage.r80
                public final void accept(Object obj) {
                    fVar.e(this.a.a.getResources().getString(R.string.server_error));
                }
            }));
            return new g();
        } catch (UnsupportedEncodingException unused) {
            tj1Var.c("");
            return null;
        }
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void f(String str, int i2, Callback<fo> callback) {
        xa2<ox2<fo>> xa2VarB = this.b.a().b(i2, this.d.j(), str);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        xa2VarB.i().d(v5.a()).h(c23.c).f(new gp1(new s9(callback, 0), new c9(callback, 0)));
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void f0(String str, String str2, dk2 dk2Var) {
        if (!wv2.m()) {
            ((g13.a) dk2Var).b(this.a.getResources().getString(R.string.network_error));
        } else {
            xa2<ox2<p51>> xa2VarF = this.b.g().f(new o73(this.d.i(), str.trim(), 1, 0, null, null, null, str2.trim()));
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            xa2VarF.i().d(v5.a()).h(c23.c).f(new q51(this.c, this.a, dk2Var));
        }
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void g(Callback<CoreUrlResponse> callback) {
        la0 la0Var = this.b.d.get();
        kb.e(la0Var, "coreService.get()");
        xa2<ox2<CoreUrlResponse>> xa2VarB = la0Var.b();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        xa2VarB.i().d(v5.a()).h(c23.c).f(new gp1(new sk1(callback, 2), new i9(callback, 0)));
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void g0(nm2 nm2Var, boolean z, b72<xr3> b72Var) {
        if (!wv2.m()) {
            b72Var.a(this.a.getResources().getString(R.string.network_error));
            return;
        }
        nm2Var.session = this.d.i();
        vc2 vc2Var = this.b.h.get();
        kb.e(vc2Var, "orderService.get()");
        xa2<ox2<xr3>> xa2VarA = vc2Var.a(nm2Var);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        xa2VarA.i().d(v5.a()).h(c23.c).f(new e(this.c, this.a.getApplicationContext(), z, b72Var));
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void h(String str, String str2, Callback callback) {
        xa2<ox2<in2>> xa2VarK = this.b.h().k(str, this.d.j(), str2, 5);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        xa2VarK.i().d(v5.a()).h(c23.c).f(new gp1(new a9(callback, 0), new o9(callback, 0)));
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void h0(rd3 rd3Var, b72<sd3> b72Var) {
        if (!wv2.m()) {
            b72Var.a(this.a.getResources().getString(R.string.network_error));
            return;
        }
        xa2<ox2<sd3>> xa2VarB = this.b.g().b(rd3Var);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        xa2VarB.i().d(v5.a()).h(c23.c).f(new r(this.c, this.a, b72Var));
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void i(int i2, String str, float f2, int i3, List<po2> list, dk2 dk2Var) {
        if (!wv2.m()) {
            ((g13.a) dk2Var).b(this.a.getResources().getString(R.string.network_error));
        } else {
            xa2<ox2<p51>> xa2VarF = this.b.j().f(new h73(this.d.i(), i2, str.trim(), f2, i3, list));
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            xa2VarF.i().d(v5.a()).h(c23.c).f(new q51(this.c, this.a, dk2Var));
        }
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void i0(r73 r73Var, b72<ly2> b72Var) {
        if (!wv2.m()) {
            b72Var.a(this.a.getResources().getString(R.string.network_error));
            return;
        }
        xa2<ox2<ly2>> xa2VarE = this.b.h().e(r73Var);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        xa2VarE.i().d(v5.a()).h(c23.c).f(new a(this.c, this.a, b72Var));
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void j(n91 n91Var, Callback<o91> callback) {
        p91 p91Var = this.b.e.get();
        kb.e(p91Var, "highlightService.get()");
        xa2<ox2<o91>> xa2VarA = p91Var.a(n91Var);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        xa2VarA.i().d(v5.a()).h(c23.c).f(new m(this.c, this.a.getApplicationContext(), callback));
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final sl0 j0(tc2 tc2Var, final boolean z, final b72<uc2> b72Var) {
        if (!wv2.m()) {
            b72Var.a(this.a.getResources().getString(R.string.network_error));
            return null;
        }
        final Context applicationContext = this.a.getApplicationContext();
        final String string = applicationContext.getResources().getString(R.string.server_error);
        vc2 vc2Var = this.b.h.get();
        kb.e(vc2Var, "orderService.get()");
        xa2<ox2<uc2>> xa2VarB = vc2Var.b(tc2Var);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        xa2 xa2VarH = xa2VarB.i().d(v5.a()).h(c23.c);
        gp1 gp1Var = new gp1(new r80() { // from class: l9
            /* JADX WARN: Multi-variable type inference failed */
            @Override // defpackage.r80
            public final void accept(Object obj) {
                v9 v9Var = this.a;
                Context context = applicationContext;
                boolean z2 = z;
                b72 b72Var2 = b72Var;
                ox2 ox2Var = (ox2) obj;
                v9Var.getClass();
                if (ox2Var == null || ox2Var.b == 0 || !ox2Var.b()) {
                    return;
                }
                ji3 ji3VarB = v9Var.c.b(context, (p51) ox2Var.b, z2, false);
                if (ji3VarB.state != 0) {
                    b72Var2.a(ji3VarB.message);
                    return;
                }
                fh3 fh3Var = ji3VarB.subscriptionInfo;
                if (fh3Var != null) {
                    b72Var2.c(fh3Var);
                }
                b72Var2.b((uc2) ox2Var.b);
            }
        }, new r80() { // from class: m9
            @Override // defpackage.r80
            public final void accept(Object obj) {
                b72 b72Var2 = b72Var;
                String str = string;
                if (b72Var2 != null) {
                    b72Var2.a(str);
                }
            }
        });
        xa2VarH.f(gp1Var);
        return gp1Var;
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void k(String str, int i2, String str2, Callback<kh3> callback) {
        xa2<ox2<kh3>> xa2VarC = this.b.a().c(this.d.j(), str, i2, str2);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        xa2VarC.i().d(v5.a()).h(c23.c).f(new gp1(new u9(callback, 0), new d9(callback, 0)));
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void k0(int i2, String str, Callback<l91> callback) {
        int i3 = this.d.d().id;
        p91 p91Var = this.b.e.get();
        kb.e(p91Var, "highlightService.get()");
        xa2<ox2<l91>> xa2VarB = p91Var.b(i2, i3, str);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        xa2VarB.i().d(v5.a()).h(c23.c).f(new l(this.c, this.a.getApplicationContext(), callback));
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void l(String str, dk2 dk2Var) {
        if (!wv2.m()) {
            ((vn2.a.C0197a) dk2Var).b(this.a.getResources().getString(R.string.network_error));
        } else {
            xa2<ox2<p51>> xa2VarD = this.b.h().d(str, new r51(this.d.i()));
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            xa2VarD.i().d(v5.a()).h(c23.c).f(new q51(this.c, this.a, dk2Var));
        }
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void l0(String str, Callback callback) {
        xa2<ox2<qn2>> xa2VarL = this.b.h().l(this.d.j(), str, 10);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        xa2VarL.i().d(v5.a()).h(c23.c).f(new gp1(new e9(callback, 1), new u9(callback, 1)));
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void m(int i2, dk2 dk2Var) {
        if (!wv2.m()) {
            ((w50.b) dk2Var).b(this.a.getResources().getString(R.string.network_error));
        } else {
            xa2<ox2<p51>> xa2VarG = this.b.h().g(i2);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            xa2VarG.i().d(v5.a()).h(c23.c).f(new q51(this.c, this.a, dk2Var));
        }
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void m0(bo1 bo1Var, dk2 dk2Var) {
        pa.c("Communicator:keepUpdate");
        xa2<ox2<co1>> xa2VarN = this.b.g().n(bo1Var);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        xa2VarN.i().d(v5.a()).h(c23.c).f(new k(this.c, this.a.getApplicationContext(), dk2Var));
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void n(int i2, dk2 dk2Var) {
        if (!wv2.m()) {
            ((CommentViewHolder.b.a) dk2Var).b(this.a.getResources().getString(R.string.network_error));
        } else {
            xa2<ox2<p51>> xa2VarB = this.b.j().b("", i2);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            xa2VarB.i().d(v5.a()).h(c23.c).f(new q51(this.c, this.a, dk2Var));
        }
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void n0(String str, String str2, Callback callback) {
        xa2<ox2<qn2>> xa2VarC = this.b.h().c(this.d.j(), str, 10, str2);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        xa2VarC.i().d(v5.a()).h(c23.c).f(new gp1(new p9(callback, 0), new h9(callback, 0)));
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void o(String str, dk2 dk2Var) {
        if (!wv2.m()) {
            dk2Var.b(this.a.getResources().getString(R.string.network_error));
            return;
        }
        xa2<ox2<ow1>> xa2VarA = this.b.g().a(new nw1(this.d.i(), (String) null, (String) null, (String) null, this.d.h(), str, true));
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        xa2VarA.i().d(v5.a()).h(c23.c).f(new z9(this, this.c, this.a, dk2Var));
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void o0(s10 s10Var, b72<t10> b72Var) {
        if (!wv2.m()) {
            b72Var.a(this.a.getResources().getString(R.string.network_error));
            return;
        }
        xa2<ox2<t10>> xa2VarB = this.b.b().b(s10Var);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        xa2VarB.i().d(v5.a()).h(c23.c).f(new d(this.c, this.a, b72Var));
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void p(int i2, String str, Callback callback) {
        xa2<ox2<qn2>> xa2VarJ = this.b.h().j(this.d.j(), i2, str, 10);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        xa2VarJ.i().d(v5.a()).h(c23.c).f(new gp1(new d9(callback, 1), new od2(callback, 1)));
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void p0(dk2 dk2Var) {
        if (!wv2.m()) {
            ((b4) dk2Var).b(this.a.getResources().getString(R.string.network_error));
        } else {
            xa2<ox2<p51>> xa2VarC = this.b.g().c(new dr3(this.d.i(), null, null, wv2.a("")));
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            xa2VarC.i().d(v5.a()).h(c23.c).f(new q51(this.c, this.a, dk2Var));
        }
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void q(Callback<sx> callback) {
        xa2<ox2<sx>> xa2VarH = this.b.a().h(this.d.j());
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        xa2VarH.i().d(v5.a()).h(c23.c).f(new gp1(new b9(callback, 1), new t9(callback, 1)));
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void q0(int i2, String str, Callback callback) {
        xa2<ox2<qn2>> xa2VarF = this.b.h().f(this.d.j(), i2, str, 10);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        xa2VarF.i().d(v5.a()).h(c23.c).f(new gp1(new i9(callback, 1), new z8(callback, 1)));
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void r(int i2, dk2 dk2Var) {
        if (!wv2.m()) {
            dk2Var.b(this.a.getResources().getString(R.string.network_error));
            return;
        }
        xa2<ox2<p51>> xa2VarE = this.b.e().e(new yc(this.d.i(), i2));
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        xa2VarE.i().d(v5.a()).h(c23.c).f(new q51(this.c, this.a, dk2Var));
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void r0(int i2, String str, float f2, dk2 dk2Var) {
        if (!wv2.m()) {
            dk2Var.b(this.a.getResources().getString(R.string.network_error));
            return;
        }
        xa2<ox2<p51>> xa2VarF = this.b.j().f(new h73(this.d.i(), i2, str.trim(), f2));
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        xa2VarF.i().d(v5.a()).h(c23.c).f(new q51(this.c, this.a, dk2Var));
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void s(int i2, dk2 dk2Var) {
        if (!wv2.m()) {
            ((a60) dk2Var).b(this.a.getResources().getString(R.string.network_error));
        } else {
            xa2<ox2<p51>> xa2VarH = this.b.j().h("", i2);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            xa2VarH.i().d(v5.a()).h(c23.c).f(new q51(this.c, this.a, dk2Var));
        }
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void s0(String str, dk2 dk2Var) {
        if (!wv2.m()) {
            ((AddPhoneDialogFragment.a) dk2Var).b(this.a.getResources().getString(R.string.network_error));
        } else {
            xa2<ox2<p51>> xa2VarJ = this.b.g().j(new gt3(this.d.i(), new hb3(null, null, null, "", null), str.trim(), this.d.h()));
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            xa2VarJ.i().d(v5.a()).h(c23.c).f(new q51(this.c, this.a, dk2Var));
        }
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void t(String str, dk2 dk2Var) {
        if (!wv2.m()) {
            dk2Var.b(this.a.getResources().getString(R.string.network_error));
            return;
        }
        xa2<ox2<p51>> xa2VarH = this.b.g().h(new dr3(this.d.i(), str.trim(), null, wv2.a("")));
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        xa2VarH.i().d(v5.a()).h(c23.c).f(new q51(this.c, this.a, dk2Var));
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void t0(nb0 nb0Var, Callback<ob0> callback) {
        xa2<ox2<ob0>> xa2VarF = this.b.d().f(nb0Var);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        xa2VarF.i().d(v5.a()).h(c23.c).f(new n(this.c, this.a.getApplicationContext(), callback));
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void u(int i2, dk2 dk2Var) {
        if (!wv2.m()) {
            dk2Var.b(this.a.getResources().getString(R.string.network_error));
            return;
        }
        xa2<ox2<p51>> xa2VarH = this.b.e().h(new yc(this.d.i(), i2));
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        xa2VarH.i().d(v5.a()).h(c23.c).f(new q51(this.c, this.a, dk2Var));
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void u0(int i2, kr3 kr3Var, dk2 dk2Var) {
        if (!wv2.m()) {
            ((sb0) dk2Var).b(this.a.getResources().getString(R.string.network_error));
        } else {
            xa2<ox2<p51>> xa2VarA = this.b.d().a(i2, kr3Var);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            xa2VarA.i().d(v5.a()).h(c23.c).f(new q51(this.c, this.a, dk2Var));
        }
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void v(eo2 eo2Var, dk2 dk2Var) {
        if (!wv2.m()) {
            ((SendQuoteFragment.a) dk2Var).b(this.a.getResources().getString(R.string.network_error));
        } else {
            xa2<ox2<p51>> xa2VarM = this.b.h().m(eo2Var);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            xa2VarM.i().d(v5.a()).h(c23.c).f(new q51(this.c, this.a, dk2Var));
        }
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void v0(iv2 iv2Var, dk2 dk2Var) {
        if (!wv2.m()) {
            ((yq1) dk2Var).b(this.a.getResources().getString(R.string.network_error));
        } else {
            xa2<ox2<p51>> xa2VarD = this.b.d().d(iv2Var);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            xa2VarD.i().d(v5.a()).h(c23.c).f(new q51(this.c, this.a, dk2Var));
        }
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void w(n10 n10Var, Callback<ad> callback) {
        xa2<ox2<ad>> xa2VarA = this.b.b().a(n10Var);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        xa2VarA.i().d(v5.a()).h(c23.c).f(new gp1(new q9(callback, 0), new a9(callback, 1)));
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void w0(int i2, String str, dk2 dk2Var) {
        if (!wv2.m()) {
            dk2Var.b(this.a.getResources().getString(R.string.network_error));
            return;
        }
        xa2<ox2<p51>> xa2VarF = this.b.e().f(new yc(this.d.i(), i2, str));
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        xa2VarF.i().d(v5.a()).h(c23.c).f(new q51(this.c, this.a, dk2Var));
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void x(Callback<y51> callback) {
        xa2<ox2<y51>> xa2VarE = this.b.g().e();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        xa2VarE.i().d(v5.a()).h(c23.c).f(new q(this.c, this.a.getApplicationContext(), callback));
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void y(int i2, dk2 dk2Var) {
        if (!wv2.m()) {
            ((CommentViewHolder.c) dk2Var).b(this.a.getResources().getString(R.string.network_error));
        } else {
            xa2<ox2<p51>> xa2VarD = this.b.j().d("", i2);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            xa2VarD.i().d(v5.a()).h(c23.c).f(new q51(this.c, this.a, dk2Var));
        }
    }

    @Override // ir.taaghche.repository.model.api.IApiRepository
    public final void z(String str, b72 b72Var) {
        if (!wv2.m()) {
            b72Var.a(this.a.getResources().getString(R.string.network_error));
            return;
        }
        xa2<ox2<yk0>> xa2VarI = this.b.g().i(new ez(this.d.i(), str.trim()));
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        xa2VarI.i().d(v5.a()).h(c23.c).f(new y9(this.c, this.a, b72Var));
    }
}
