package ir.taaghche.repository.model.api;

import defpackage.a61;
import defpackage.ad;
import defpackage.ap2;
import defpackage.ax3;
import defpackage.b61;
import defpackage.b72;
import defpackage.bo1;
import defpackage.cm2;
import defpackage.dk2;
import defpackage.eo2;
import defpackage.er3;
import defpackage.fo;
import defpackage.gh3;
import defpackage.h73;
import defpackage.iv2;
import defpackage.kh3;
import defpackage.kr3;
import defpackage.l91;
import defpackage.ly2;
import defpackage.n10;
import defpackage.n91;
import defpackage.nb0;
import defpackage.nm2;
import defpackage.o91;
import defpackage.ob0;
import defpackage.po2;
import defpackage.r73;
import defpackage.rd3;
import defpackage.s10;
import defpackage.sd3;
import defpackage.sl0;
import defpackage.sx;
import defpackage.t10;
import defpackage.tc2;
import defpackage.tj1;
import defpackage.tl3;
import defpackage.tm2;
import defpackage.uc2;
import defpackage.um2;
import defpackage.um3;
import defpackage.v10;
import defpackage.vm3;
import defpackage.vr1;
import defpackage.x51;
import defpackage.xr3;
import defpackage.y51;
import defpackage.yj1;
import ir.taaghche.dataprovider.data.response.CoreUrlResponse;
import java.util.List;
import retrofit.Callback;
import retrofit.http.Body;

/* JADX INFO: loaded from: classes.dex */
public interface IApiRepository {
    void A(b72<vr1> b72Var);

    void B(int i, Callback callback);

    void C(int i, dk2 dk2Var);

    void D(int i, dk2 dk2Var);

    void E(tm2 tm2Var, Callback<um2> callback);

    void F(er3 er3Var, dk2 dk2Var);

    void G(String str, dk2 dk2Var);

    void H(int i, int i2, Callback callback);

    void I(int i, dk2 dk2Var);

    void J(int i, b72<ly2> b72Var);

    void K(b72<b61> b72Var);

    void L(String str, dk2 dk2Var);

    void M(gh3 gh3Var);

    void N(String str, int i, String str2, Callback<kh3> callback);

    void O(int i, dk2 dk2Var);

    void P(String str, String str2, dk2 dk2Var);

    void Q(Callback<yj1> callback);

    void R(Callback<tl3> callback);

    void S(String str, dk2 dk2Var);

    void T(int i, b72<ap2> b72Var);

    void U(x51 x51Var, dk2 dk2Var);

    void V(int i, int i2, Callback callback);

    void W(String str, b72<ax3> b72Var);

    void X(String str, dk2 dk2Var);

    void Y(int i, Callback<cm2> callback);

    void Z(int i, Callback<a61> callback);

    void a(Callback<v10> callback);

    void a0(String str, String str2, String str3, String str4, dk2 dk2Var);

    void b(int i, String str, String str2, dk2 dk2Var);

    void b0(Callback callback);

    void c(String str, dk2 dk2Var);

    void c0(int i, int i2, Callback callback);

    void d(dk2 dk2Var);

    void d0(h73 h73Var, b72<ly2> b72Var);

    void dumpDB(@Body um3 um3Var, Callback<vm3> callback);

    void e(List<String> list, dk2 dk2Var);

    tj1 e0(String str, tj1 tj1Var);

    void f(String str, int i, Callback<fo> callback);

    void f0(String str, String str2, dk2 dk2Var);

    void g(Callback<CoreUrlResponse> callback);

    void g0(nm2 nm2Var, boolean z, b72<xr3> b72Var);

    void h(String str, String str2, Callback callback);

    void h0(rd3 rd3Var, b72<sd3> b72Var);

    void i(int i, String str, float f, int i2, List<po2> list, dk2 dk2Var);

    void i0(r73 r73Var, b72<ly2> b72Var);

    void j(n91 n91Var, Callback<o91> callback);

    sl0 j0(tc2 tc2Var, boolean z, b72<uc2> b72Var);

    void k(String str, int i, String str2, Callback<kh3> callback);

    void k0(int i, String str, Callback<l91> callback);

    void l(String str, dk2 dk2Var);

    void l0(String str, Callback callback);

    void m(int i, dk2 dk2Var);

    void m0(bo1 bo1Var, dk2 dk2Var);

    void n(int i, dk2 dk2Var);

    void n0(String str, String str2, Callback callback);

    void o(String str, dk2 dk2Var);

    void o0(s10 s10Var, b72<t10> b72Var);

    void p(int i, String str, Callback callback);

    void p0(dk2 dk2Var);

    void q(Callback<sx> callback);

    void q0(int i, String str, Callback callback);

    void r(int i, dk2 dk2Var);

    void r0(int i, String str, float f, dk2 dk2Var);

    void s(int i, dk2 dk2Var);

    void s0(String str, dk2 dk2Var);

    void t(String str, dk2 dk2Var);

    void t0(nb0 nb0Var, Callback<ob0> callback);

    void u(int i, dk2 dk2Var);

    void u0(int i, kr3 kr3Var, dk2 dk2Var);

    void v(eo2 eo2Var, dk2 dk2Var);

    void v0(iv2 iv2Var, dk2 dk2Var);

    void w(n10 n10Var, Callback<ad> callback);

    void w0(int i, String str, dk2 dk2Var);

    void x(Callback<y51> callback);

    void y(int i, dk2 dk2Var);

    void z(String str, b72 b72Var);
}
