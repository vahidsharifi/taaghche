package defpackage;

import android.content.IntentFilter;
import ir.mservices.mybook.R;
import ir.taaghche.core.session.ConnectivityMonitor;
import ir.taaghche.generics.base.MservicesActivity;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import retrofit.Callback;
import retrofit.RetrofitError;
import retrofit.client.Response;

/* JADX INFO: loaded from: classes2.dex */
public final class jo implements uq0<vt1>, ConnectivityMonitor.a, Serializable {
    public kh3 a;
    public oi3 b;
    public g60 c;
    public rt0 d;
    public final MservicesActivity e;
    public final boolean g;
    public final ry0 j;
    public int k;
    public String n;
    public ConnectivityMonitor q;
    public boolean f = false;
    public boolean h = false;
    public String i = "";
    public int l = 0;
    public boolean m = false;
    public final ArrayList<vt1> o = new ArrayList<>();
    public final ArrayList<ko> p = new ArrayList<>();

    public class a implements Callback<kh3> {
        public a() {
        }

        @Override // retrofit.Callback
        public final void failure(RetrofitError retrofitError) {
            jo joVar = jo.this;
            joVar.f = false;
            joVar.g(joVar.e.getResources().getString(R.string.network_error), jo.this.m);
        }

        @Override // retrofit.Callback
        public final void success(kh3 kh3Var, Response response) {
            jo joVar = jo.this;
            joVar.d(kh3Var, joVar.m);
        }
    }

    public class b implements Callback<kh3> {
        public b() {
        }

        @Override // retrofit.Callback
        public final void failure(RetrofitError retrofitError) {
            jo joVar = jo.this;
            joVar.f = false;
            joVar.g(joVar.e.getResources().getString(R.string.network_error), jo.this.m);
        }

        @Override // retrofit.Callback
        public final void success(kh3 kh3Var, Response response) {
            jo joVar = jo.this;
            joVar.d(kh3Var, joVar.m);
        }
    }

    public jo(MservicesActivity mservicesActivity, kh3 kh3Var, oi3 oi3Var, rt0 rt0Var, ry0 ry0Var, int i, boolean z) {
        this.e = mservicesActivity;
        this.a = kh3Var;
        this.j = ry0Var;
        this.g = z;
        this.b = oi3Var;
        this.d = rt0Var;
        oi3Var.getClass();
        this.c = oi3Var.g;
        this.q = mservicesActivity.j;
        this.k = i;
    }

    @Override // ir.taaghche.core.session.ConnectivityMonitor.a
    public final void E0() {
        boolean z = this.m;
        Iterator<ko> it = this.p.iterator();
        while (it.hasNext()) {
            it.next().H0(z);
        }
    }

    @Override // defpackage.uq0
    public final void a() {
        kh3 kh3Var = this.a;
        if (kh3Var != null && !this.m) {
            d(kh3Var, false);
            this.a = null;
            return;
        }
        if (this.f) {
            return;
        }
        this.m = !ma0.m(this.i);
        if (!wv2.m()) {
            g(this.e.getResources().getString(R.string.network_error), this.m);
            this.q.a(this);
            this.e.registerReceiver(this.q, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        } else {
            this.f = true;
            if (this.g) {
                this.b.b.k(new y71().h(this.j), this.k, this.i, new a());
            } else {
                this.b.b.N(new y71().h(this.j), this.k, this.i, new b());
            }
        }
    }

    @Override // defpackage.uq0
    public final List<vt1> b() {
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0072, code lost:
    
        if (r4.a.getBoolean("OVERLAY_KEY", false) == false) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.ArrayList<defpackage.vt1> c(boolean r12, java.util.ArrayList<defpackage.iq> r13, defpackage.oi3 r14) {
        /*
            Method dump skipped, instruction units count: 538
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jo.c(boolean, java.util.ArrayList, oi3):java.util.ArrayList");
    }

    public final void d(kh3 kh3Var, boolean z) {
        if (kh3Var == null) {
            g(this.e.getResources().getString(R.string.server_error), z);
            return;
        }
        this.n = kh3Var.title;
        h();
        ArrayList<vt1> arrayListC = c(this.g, kh3Var.getBoxes(), this.b);
        if (this.g && !this.h) {
            g60 g60Var = this.c;
            int i = kh3Var.deskState;
            synchronized (g60Var) {
                g60Var.a.edit().putInt("PREFS_SUBSCRIPTION_DESK_STATE", i).apply();
            }
            vt1 vt1Var = new vt1();
            vt1Var.d = kh3Var;
            arrayListC.add(0, vt1Var);
            this.h = true;
        }
        this.l = arrayListC.size() + this.l;
        ho bookList = kh3Var.getBookList();
        ArrayList arrayList = new ArrayList();
        if (bookList != null && bookList.getBooks() != null) {
            for (int i2 = 0; i2 < bookList.getBooks().length; i2++) {
                vt1 vt1Var2 = new vt1();
                vt1Var2.a = bookList.getBooks()[i2];
                arrayList.add(vt1Var2);
            }
        }
        arrayListC.addAll(arrayList);
        try {
            this.k = kh3Var.getBookList().getSpinnerItems().get(kh3Var.getBookList().currentSpinnerPosition).id;
        } catch (Exception e) {
            e.printStackTrace();
        }
        boolean z2 = this.l == 0 && !z;
        this.o.addAll(arrayListC);
        ut1 ut1Var = new ut1(arrayListC, kh3Var.getBookList().getSpinnerItems(), kh3Var.getBookList().currentSpinnerPosition, z, z2);
        Iterator<ko> it = this.p.iterator();
        while (it.hasNext()) {
            it.next().Y1(ut1Var);
        }
        this.i = kh3Var.nextOffset;
        if (!kh3Var.hasMore) {
            Iterator<ko> it2 = this.p.iterator();
            while (it2.hasNext()) {
                it2.next().P1();
            }
        }
        this.f = false;
    }

    public final void g(String str, boolean z) {
        Iterator<ko> it = this.p.iterator();
        while (it.hasNext()) {
            it.next().I(str, z);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.HashSet, java.util.Set<ir.taaghche.core.session.ConnectivityMonitor$a>] */
    public final void h() {
        ConnectivityMonitor connectivityMonitor = this.q;
        if (connectivityMonitor != null) {
            connectivityMonitor.c.remove(this);
            try {
                this.e.unregisterReceiver(this.q);
            } catch (Exception e) {
                e.printStackTrace();
            }
            this.q = null;
        }
    }

    @Override // defpackage.uq0
    public final void reset() {
        this.l = 0;
        this.i = "";
        this.h = false;
        this.m = false;
    }

    @Override // ir.taaghche.core.session.ConnectivityMonitor.a
    public final void s1() {
    }
}
