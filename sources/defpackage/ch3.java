package defpackage;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import ir.mservices.mybook.R;
import ir.mservices.mybook.fragments.a;

/* JADX INFO: loaded from: classes2.dex */
public class ch3 extends a {
    public static final /* synthetic */ int q0 = 0;

    public ch3() {
        super(1);
    }

    @Override // defpackage.t42
    public final int A2() {
        return 5;
    }

    @Override // defpackage.t42
    public final boolean D2() {
        return true;
    }

    @Override // defpackage.t42
    public final boolean K2() {
        return false;
    }

    @Override // defpackage.to, defpackage.ko
    public final void P1() {
        Q2(null);
        if (wv2.l()) {
            g60 g60Var = this.c;
            synchronized (g60Var) {
                g60Var.a.getInt("PREFS_SUBSCRIPTION_DESK_STATE", -1);
            }
        }
    }

    @Override // defpackage.to, defpackage.xq0, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i = 1;
        this.R = this.g.b(qv1.class).a(new yy1(this, i));
        this.S = this.g.b(rv1.class).a(new fy1(this, i));
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // defpackage.to, defpackage.xq0, defpackage.t42, androidx.fragment.app.Fragment
    public final void onResume() {
        boolean z;
        super.onResume();
        g60 g60Var = this.c;
        synchronized (g60Var) {
            z = g60Var.a.getBoolean("PREFS_SUBSCRIPTION_LOGIN_FLAG", false);
        }
        if (z) {
            this.c.t(false);
            n3();
        }
    }

    @Override // defpackage.to
    public final void v3() {
        this.j0 = 0;
    }

    @Override // defpackage.to, defpackage.t42
    public final CharSequence y2() {
        return getResources().getString(R.string.subscription_first_page);
    }

    @Override // defpackage.to, defpackage.t42
    public final CharSequence z2() {
        return getResources().getString(R.string.subscription_first_page);
    }
}
