package defpackage;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import io.realm.l;
import ir.mservices.mybook.R;
import ir.taaghche.generics.base.MservicesActivity;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class pp extends ea1<jp> {
    public static final /* synthetic */ int R = 0;
    public uq0<jp> O;
    public a P;
    public um1 Q;

    public class a extends ap {
        public a(String str, pk2 pk2Var) {
            super(4, str, pk2Var);
        }
    }

    public class b implements uq0<jp> {
        public String a = "";

        public class a extends b72<ax3> {
            public a() {
            }

            @Override // defpackage.b72
            public final void a(String str) {
                pp ppVar = pp.this;
                int i = pp.R;
                ppVar.Q2(null);
                pp.this.p3();
            }

            @Override // defpackage.b72
            public final void b(ax3 ax3Var) {
                ArrayList<jp> arrayList;
                ax3 ax3Var2 = ax3Var;
                if (ax3Var2 == null || (arrayList = ax3Var2.books) == null || arrayList.size() == 0) {
                    pp ppVar = pp.this;
                    int i = pp.R;
                    ppVar.p3();
                    if (je0.u(b.this.a)) {
                        pp ppVar2 = pp.this;
                        ep epVar = new ep();
                        epVar.a(ppVar2.h);
                        epVar.b(ppVar2.h, qk3.b());
                        ppVar2.O2(epVar.a);
                        return;
                    }
                    return;
                }
                int[] iArr = new int[ax3Var2.books.size()];
                for (int i2 = 0; i2 < ax3Var2.books.size(); i2++) {
                    iArr[i2] = ax3Var2.books.get(i2).getId();
                }
                dg1 dg1Var = pp.this.a.c;
                int i3 = 2;
                mu1 mu1Var = new mu1(this, ax3Var2, i3);
                nu1 nu1Var = new nu1(this, ax3Var2, i3);
                he0 he0Var = (he0) dg1Var;
                synchronized (he0Var) {
                    if (wv2.l()) {
                        l lVarB = he0Var.a.b();
                        lVarB.f0(new eg0(he0Var, iArr, i3), new ag0(lVarB, mu1Var), new zf0(lVarB, nu1Var, i3));
                    }
                }
            }
        }

        public b() {
        }

        public static void c(b bVar, ax3 ax3Var) {
            bVar.getClass();
            bVar.a = ax3Var.nextOffset;
            pp ppVar = pp.this;
            ArrayList<jp> arrayList = ax3Var.books;
            int i = pp.R;
            ppVar.Q2(arrayList);
            if (ax3Var.hasMore) {
                return;
            }
            pp.this.Q2(null);
            pp.this.p3();
        }

        @Override // defpackage.uq0
        public final void a() {
            pp.this.a.b.W(this.a, new a());
        }

        @Override // defpackage.uq0
        public final List<jp> b() {
            return null;
        }

        @Override // defpackage.uq0
        public final void reset() {
            this.a = "";
        }
    }

    @Override // defpackage.t42
    public final int A2() {
        return 17;
    }

    @Override // defpackage.t42
    public final void N2(mc mcVar) {
    }

    @Override // defpackage.xq0
    public final int S2() {
        return 0;
    }

    @Override // defpackage.xq0
    public final View V2(Object obj, View view, int i, int i2, ViewGroup viewGroup) {
        jp jpVar = (jp) obj;
        if (view == null) {
            eu3 eu3VarS = this.P.s(viewGroup, 15);
            View viewA = eu3VarS.a();
            viewA.setTag(eu3VarS);
            view = viewA;
        }
        vt1 vt1Var = new vt1();
        vt1Var.a = jpVar;
        this.P.r((eu3) view.getTag(), i, 15, vt1Var, null, null, null);
        return view;
    }

    @Override // defpackage.xq0
    public final uq0<jp> Z2() {
        if (this.O == null) {
            this.O = new b();
        }
        return this.O;
    }

    @Override // defpackage.xq0
    public final boolean e3() {
        return false;
    }

    @Override // defpackage.xq0
    public final List<gv3> h3() {
        ArrayList arrayList = new ArrayList();
        MservicesActivity mservicesActivity = this.h;
        cp cpVar = ap.g;
        arrayList.add(new gv3(mservicesActivity, 0, cpVar == null ? 0 : cpVar.j() ? 2 : 1, 0));
        return arrayList;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
    }

    @Override // defpackage.xq0, defpackage.t42, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.P = new a((String) z2(), this.f);
    }

    @Override // defpackage.xq0, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ot0 ot0VarC = this.g.c(dp.class);
        ot0VarC.b.f = true;
        this.Q = ot0VarC.a(new zy1(this, 1));
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        this.g.a(this.Q);
        super.onDestroyView();
    }

    @Override // defpackage.t42
    public final CharSequence y2() {
        return getString(R.string.my_library_page) + " " + getString(R.string.bookmarked);
    }

    @Override // defpackage.t42
    public final CharSequence z2() {
        return getString(R.string.bookmarks);
    }
}
