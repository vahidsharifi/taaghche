package defpackage;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.fragment.app.FragmentActivity;
import defpackage.bj;
import io.realm.l;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;
import ir.taaghche.core.utils.StorageNotFoundException;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class p62<T extends bj> implements nm0 {
    public final FragmentActivity a;
    public final oi3 b;
    public final rm0 c;
    public final pk2 d;
    public final g60 e;
    public final T f;
    public final int g;
    public jp h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;
    public boolean m;
    public Runnable n;
    public int o = -1;

    public class a implements vv1 {
        public a() {
        }

        @Override // defpackage.vv1
        public final void m() {
            Runnable runnable = p62.this.n;
            if (runnable != null) {
                runnable.run();
            }
            p62.this.e();
        }

        @Override // defpackage.vv1
        public final void o() {
        }
    }

    public class b extends b72<uc2> {
        public final /* synthetic */ tc2 a;

        public b(tc2 tc2Var) {
            this.a = tc2Var;
        }

        @Override // defpackage.b72
        public final void a(String str) {
            p62.this.f.w();
            if (ma0.m(str)) {
                return;
            }
            ((pi3) p62.this.a).a(str, null);
        }

        @Override // defpackage.b72
        public final void b(uc2 uc2Var) {
            uc2 uc2Var2 = uc2Var;
            p62 p62Var = p62.this;
            tc2 tc2Var = this.a;
            p62Var.getClass();
            if (ma0.m(uc2Var2.paymentUrl)) {
                p62Var.b(uc2Var2);
                return;
            }
            p62Var.f.w();
            ((pi3) p62Var.a).j(new q62(p62Var, uc2Var2, tc2Var));
        }

        @Override // defpackage.b72
        public final void c(fh3 fh3Var) {
            p62.this.e.o(fh3Var);
            List<em1> list = fh3Var.itemsOnDesk;
            if (list != null && list.size() > 0) {
                p62.this.d.h(fh3Var.itemsOnDesk.get(0).bookId);
            }
            ((he0) p62.this.b.c).C(fh3Var.itemsOnDesk);
        }
    }

    public class c implements View.OnClickListener {
        public final /* synthetic */ Dialog a;

        public c(Dialog dialog) {
            this.a = dialog;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.dismiss();
            System.exit(0);
        }
    }

    public interface d<Type> {
        void b(Type type);
    }

    public p62(FragmentActivity fragmentActivity, oi3 oi3Var, rm0 rm0Var, pk2 pk2Var, T t, int i) {
        this.a = fragmentActivity;
        this.b = oi3Var;
        this.e = oi3Var.g;
        this.c = rm0Var;
        this.f = t;
        this.g = i;
        this.d = pk2Var;
    }

    @Override // defpackage.nm0
    public final void G0(wm0 wm0Var) {
        if (!this.k && this.o == ((xm0) wm0Var).a) {
            xm0 xm0Var = (xm0) wm0Var;
            this.f.setProgress(Math.round((xm0Var.i / xm0Var.h) * 100.0f));
        }
    }

    public final boolean a(wm0 wm0Var) {
        return wm0Var != null && (((xm0) wm0Var).f == 140 || this.o == -2);
    }

    public final void b(uc2 uc2Var) {
        if (uc2Var == null) {
            this.f.v();
            ((pi3) this.a).a(this.f.getResources().getString(R.string.server_error), null);
            return;
        }
        if (this.g == 1 && (this.j || this.k)) {
            da.f("Text", this.h.getId(), this.e.e());
        }
        this.h.setLastPosition(uc2Var.lastReadingPosition, uc2Var.type);
        boolean z = this.h.isSubscriptionAvailable() && (wv2.l() && (this.b.g.d().subscriptionRemainingTime > 0L ? 1 : (this.b.g.d().subscriptionRemainingTime == 0L ? 0 : -1)) > 0);
        wm0 wm0VarF = this.c.f(this.o);
        if (a(wm0VarF)) {
            if (!uc2Var.isSubscription && this.h.isBorrowed()) {
                this.h.setOwnershipState(10);
                dg1 dg1Var = this.b.c;
                jp jpVar = this.h;
                he0 he0Var = (he0) dg1Var;
                synchronized (he0Var) {
                    l lVarB = he0Var.a.b();
                    try {
                        try {
                            jp jpVarR = he0Var.r(lVarB, jpVar.getId());
                            if (jpVarR != null) {
                                lVarB.beginTransaction();
                                jpVarR.setOwnershipState(10);
                                lVarB.k0(jpVarR);
                                lVarB.g();
                                he0Var.F(jpVar.getId(), 1);
                            }
                        } catch (Exception e) {
                            pa.d(e);
                            pa.i(e);
                            lVarB.a();
                        }
                        lVarB.close();
                    } finally {
                        lVarB.close();
                    }
                }
            } else if (z && (this.l || this.m)) {
                d();
            }
            this.f.t();
            return;
        }
        if (this.g == 1 && (this.l || this.m)) {
            da.e("Text", this.h.getId(), this.e.e());
        }
        if (wm0VarF == null || ((xm0) wm0VarF).f == 130) {
            this.o = -1;
        }
        if (ma0.m(uc2Var.downloadUrl)) {
            this.f.v();
            ((pi3) this.a).a(this.f.getResources().getString(R.string.server_error), null);
            return;
        }
        this.f.u();
        try {
            int i = this.o;
            if (i != -1) {
                rm0 rm0Var = this.c;
                if (rm0Var.f(i) != null) {
                    rm0Var.b.h(i, 202);
                }
            } else {
                this.o = this.c.a(this.h, uc2Var.downloadUrl, uc2Var.type, uc2Var.key, uc2Var.isSubscription);
            }
            Runnable runnable = this.n;
            if (runnable != null) {
                runnable.run();
            }
        } catch (StorageNotFoundException unused) {
            this.f.v();
            Dialog dialog = new Dialog(this.a, android.R.style.Theme.Translucent.NoTitleBar);
            View viewInflate = LayoutInflater.from(this.a).inflate(R.layout.dialog_msg, (ViewGroup) null);
            ((TextView) viewInflate.findViewById(R.id.msgDialogTitle)).setText(this.a.getResources().getString(R.string.error));
            ((TextView) viewInflate.findViewById(R.id.msgDialogDes)).setText(this.a.getResources().getString(R.string.storage_not_found_message));
            ((Button) viewInflate.findViewById(R.id.msgDialogBtn)).setText(this.a.getResources().getString(R.string.close));
            viewInflate.findViewById(R.id.msgDialogBtn).setOnClickListener(new c(dialog));
            dialog.requestWindowFeature(1);
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(0));
            dialog.setContentView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
            dialog.setCancelable(true);
            dialog.show();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c() {
        /*
            Method dump skipped, instruction units count: 310
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p62.c():void");
    }

    public final boolean d() {
        g51 g51Var = l.g;
        if (g51Var != null) {
            g51Var.c("tg_book_open", null);
            g51Var.c("tg_textbook_open", null);
        }
        if ((this.i && this.h.getPresentFileFilter() == 2) || (!this.i && this.h.getPresentFileFilter() == 1)) {
            try {
                zn localFile = this.h.getLocalFile(this.i);
                if (!new File(localFile.getStoragePath()).exists()) {
                    this.c.r(this.o);
                    return false;
                }
                if (localFile.getType() == 3 || localFile.getType() == 4) {
                    ((pi3) this.a).u(localFile.getId());
                    qk2.x(-this.h.getId(), this.a);
                } else if (localFile.getType() == 1 || localFile.getType() == 2) {
                    ((pi3) this.a).v(localFile.getId());
                    qk2.x(-this.h.getId(), this.a);
                }
                return true;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return false;
    }

    public final void e() {
        int i;
        a aVar = new a();
        if (!this.i && !wv2.l()) {
            ((pi3) this.a).w(aVar);
            return;
        }
        boolean zIsSubscriptionAvailable = this.h.isSubscriptionAvailable();
        boolean z = zIsSubscriptionAvailable && (wv2.l() && (this.b.g.d().subscriptionRemainingTime > 0L ? 1 : (this.b.g.d().subscriptionRemainingTime == 0L ? 0 : -1)) > 0);
        this.f.x();
        if (this.i) {
            if (this.g == 1) {
                int id = this.h.getId();
                int iE = this.e.e();
                xm xmVar = da.e;
                if (xmVar != null) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("book_id", id);
                    bundle.putLong("user_id", iE);
                    xmVar.c("bd_open_text_sample", bundle);
                }
            }
            i = 0;
        } else if ((z && this.l) || (zIsSubscriptionAvailable && this.m)) {
            if (this.m && this.d.a() == 0) {
                this.d.e(1);
            }
            i = 2;
        } else {
            i = 1;
        }
        tc2 tc2Var = new tc2("", i, this.h.getId(), this.h.getRefId(), !((pi3) this.a).b(), this.b.i.e(), qk3.b().id());
        this.b.b.j0(tc2Var, true, new b(tc2Var));
    }

    public final void f() {
        this.c.q(this);
    }

    public final void g(jp jpVar, boolean z, boolean z2) {
        h(jpVar, z, z2, false, false, false, null);
    }

    public final void h(jp jpVar, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, Runnable runnable) {
        this.h = jpVar;
        this.i = z;
        this.l = z2;
        this.m = z3;
        this.k = z4;
        this.j = z5;
        this.n = runnable;
        if (jpVar != null && !z4) {
            this.o = jpVar.getDownloadId(z);
        }
        int i = this.o;
        rm0 rm0Var = this.c;
        if (i == -2) {
            j(140, 100);
            return;
        }
        if (i == -1) {
            j(190, 0);
            return;
        }
        wm0 wm0VarF = rm0Var.f(i);
        zn localFile = jpVar.getLocalFile(z);
        if (wm0VarF == null || localFile == null) {
            return;
        }
        xm0 xm0Var = (xm0) wm0VarF;
        if (xm0Var.f == 140 && !new File(localFile.getStoragePath()).exists()) {
            g60 g60Var = this.b.g;
            int id = jpVar.getId();
            if (g60Var.a.getBoolean("CORRUPTED" + id, false)) {
                g60 g60Var2 = this.b.g;
                int id2 = jpVar.getId();
                g60Var2.a.edit().remove("CORRUPTED" + id2).apply();
                this.c.r(this.o);
                if (wv2.m()) {
                    e();
                    return;
                } else {
                    ((pi3) this.a).a(this.f.getResources().getString(R.string.network_error_for_open_book), null);
                    return;
                }
            }
        }
        j(xm0Var.f, this.c.g(wm0VarF));
    }

    public final void i() {
        this.c.u(this);
    }

    public final void j(int i, int i2) {
        if (i == 100) {
            this.f.u();
            this.f.setProgress(i2);
            return;
        }
        if (i == 110 || i == 120) {
            this.f.setProgress(i2);
            this.f.c();
            return;
        }
        if (i != 130) {
            if (i == 140) {
                this.f.t();
                return;
            } else if (i != 150) {
                if (i != 190) {
                    return;
                }
                this.f.q();
                return;
            }
        }
        this.f.setProgress(i2);
        this.f.v();
    }

    @Override // defpackage.nm0
    public final void n0(wm0 wm0Var, int i) {
        if (!this.k && this.o == wm0Var.getId()) {
            j(wm0Var.getStatus(), this.c.g(wm0Var));
        }
    }
}
