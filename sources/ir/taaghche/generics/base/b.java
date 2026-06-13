package ir.taaghche.generics.base;

import android.os.Process;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import defpackage.cz2;
import defpackage.pa;
import defpackage.t42;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class b {
    public t42[] a;
    public int b;
    public int c;
    public int d;
    public int e = 1;
    public FragmentManager f;
    public int g;
    public cz2 h;
    public C0153b<t42>[] i;
    public C0153b<Integer> j;
    public ArrayList<a> k;

    public interface a {
        void a(t42 t42Var, boolean z);

        void b();
    }

    /* JADX INFO: renamed from: ir.taaghche.generics.base.b$b, reason: collision with other inner class name */
    public class C0153b<T> {
        public ArrayList<T> a = new ArrayList<>();

        public final void a(int i) {
            while (this.a.size() > i) {
                this.a.remove(r0.size() - 1);
            }
        }

        public final T b() {
            return this.a.get(r0.size() - 1);
        }

        public final T c() {
            T t = this.a.get(r0.size() - 1);
            this.a.remove(r1.size() - 1);
            return t;
        }

        public final void d(T t) {
            this.a.add(t);
        }

        public final int e() {
            return this.a.size();
        }
    }

    public b(AppCompatActivity appCompatActivity, cz2 cz2Var, int i) {
        int i2 = 0;
        this.b = 0;
        this.c = 0;
        this.d = 2;
        this.f = appCompatActivity.getSupportFragmentManager();
        this.b = i;
        this.c = i;
        this.d = 2;
        this.h = cz2Var;
        if (cz2Var == null) {
            this.a = null;
        } else {
            this.a = new t42[5];
        }
        this.k = new ArrayList<>();
        this.j = new C0153b<>();
        this.g = R.id.flSlideUpContentFragment;
        cz2Var.getClass();
        this.i = new C0153b[5];
        while (true) {
            C0153b<t42>[] c0153bArr = this.i;
            if (i2 >= c0153bArr.length) {
                break;
            }
            c0153bArr[i2] = new C0153b<>();
            i2++;
        }
        this.j.d(Integer.valueOf(i));
        if (cz2Var != null) {
            this.a[i] = (t42) ((MainActivity.i) cz2Var).a(i);
        }
        h(this.a[i]);
    }

    public final boolean a() {
        String tag;
        int i = this.b;
        if (i == this.c && this.i[i].e() == 1) {
            for (C0153b<t42> c0153b : this.i) {
                c0153b.a(0);
            }
            if (this.f.getFragments() != null) {
                this.f.getFragments().clear();
                int backStackEntryCount = this.f.getBackStackEntryCount();
                for (int i2 = 0; i2 < backStackEntryCount; i2++) {
                    this.f.popBackStack();
                }
            }
            this.j.a(0);
            this.j = null;
            this.a = null;
            this.i = null;
            this.f = null;
            return false;
        }
        if (this.i[this.b].b().u2()) {
            return true;
        }
        if (this.i[this.b].e() == 1 && this.d == 3) {
            return false;
        }
        int i3 = this.b;
        boolean z = this.i[i3].e() == 1;
        FragmentTransaction fragmentTransactionBeginTransaction = this.f.beginTransaction();
        if (z) {
            this.j.c();
            this.b = this.j.b().intValue();
            if (this.d == 1) {
                this.b = this.c;
                this.j.a(1);
            }
            tag = this.i[i3].c().getTag();
            this.a[i3] = null;
            this.i[i3] = new C0153b<>();
        } else {
            tag = this.i[this.b].c().getTag();
        }
        g();
        fragmentTransactionBeginTransaction.remove(this.f.findFragmentByTag(tag));
        fragmentTransactionBeginTransaction.attach(this.i[this.b].b());
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        if (z) {
            c(i3);
        } else {
            b(true);
        }
        return true;
    }

    public final void b(boolean z) {
        this.f.executePendingTransactions();
        Iterator<a> it = this.k.iterator();
        while (it.hasNext()) {
            it.next().a(e(), z);
        }
    }

    public final void c(int i) {
        this.f.executePendingTransactions();
        for (a aVar : this.k) {
            aVar.b();
            aVar.a(e(), false);
        }
    }

    public final void d(FragmentTransaction fragmentTransaction) {
        if (this.i[this.b].e() == 0) {
            return;
        }
        Fragment fragmentFindFragmentByTag = this.f.findFragmentByTag(this.i[this.b].b().getTag());
        if (fragmentFindFragmentByTag != null) {
            fragmentTransaction.detach(fragmentFindFragmentByTag);
        }
    }

    public final t42 e() {
        try {
            return this.i[this.b].b();
        } catch (Exception unused) {
            pa.c("close application");
            Process.killProcess(Process.myPid());
            System.exit(10);
            return null;
        }
    }

    public final boolean f() {
        return this.i == null || this.f == null || this.a == null || this.j == null;
    }

    public final void g() {
        if (this.i[this.b].e() == 0) {
            return;
        }
        e().getClass();
    }

    public final void h(t42 t42Var) {
        FragmentTransaction fragmentTransactionBeginTransaction = this.f.beginTransaction();
        g();
        if (this.i[this.b].e() <= 0 || !this.i[this.b].b().H2()) {
            d(fragmentTransactionBeginTransaction);
        } else {
            fragmentTransactionBeginTransaction.remove(this.f.findFragmentByTag(this.i[this.b].c().getTag()));
        }
        this.i[this.b].d(t42Var);
        int i = this.g;
        t42 t42VarB = this.i[this.b].b();
        int i2 = this.e;
        this.e = i2 + 1;
        fragmentTransactionBeginTransaction.add(i, t42VarB, String.valueOf(i2));
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        b(false);
    }
}
