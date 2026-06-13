package defpackage;

import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.location.LocationManagerCompat;
import androidx.core.os.CancellationSignal;
import com.google.android.gms.common.Scopes;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.firebase.analytics.FirebaseAnalytics;
import defpackage.cm0;
import io.realm.l;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class hu1 implements CancellationSignal.OnCancelListener, dc2, cm0.a, BottomNavigationView.b, l.a {
    public final /* synthetic */ Object a;

    public /* synthetic */ hu1(Object obj) {
        this.a = obj;
    }

    @Override // com.google.android.material.navigation.NavigationBarView.c
    public final boolean a(MenuItem menuItem) {
        MainActivity mainActivity = (MainActivity) this.a;
        int i = MainActivity.s0;
        mainActivity.getClass();
        switch (menuItem.getItemId()) {
            case R.id.bottom_navigation_library /* 2131362079 */:
                mainActivity.y0("library");
                mainActivity.L(2);
                return true;
            case R.id.bottom_navigation_profile /* 2131362080 */:
                mainActivity.y0(Scopes.PROFILE);
                mainActivity.L(0);
                return true;
            case R.id.bottom_navigation_search /* 2131362081 */:
                mainActivity.y0(FirebaseAnalytics.Event.SEARCH);
                mainActivity.L(1);
                return true;
            case R.id.bottom_navigation_store /* 2131362082 */:
                mainActivity.y0("store");
                mainActivity.L(4);
                return true;
            case R.id.bottom_navigation_unlimited /* 2131362083 */:
                mainActivity.y0("infinity");
                mainActivity.L(3);
                return true;
            default:
                return false;
        }
    }

    @Override // cm0.a
    public final boolean b(int i) {
        oo0 oo0Var = (oo0) this.a;
        int i2 = oo0.i;
        return oo0Var.c().getItem(i) == oo0Var.h;
    }

    @Override // defpackage.dc2
    public final void c() {
        vt3 vt3Var = (vt3) this.a;
        View view = vt3Var.a;
        vt3Var.setFloatValues(view.getTranslationY(), 0.0f);
        int measuredHeight = view.getMeasuredHeight();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null && (layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            measuredHeight += ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        }
        vt3Var.setDuration((long) (Math.abs(view.getTranslationY() / measuredHeight) * 200.0f));
    }

    @Override // io.realm.l.a
    public final void e(l lVar) {
        o91 o91Var = (o91) this.a;
        int i = he0.f;
        h91[] h91VarArr = o91Var.updatedServerIds;
        if (h91VarArr != null) {
            for (h91 h91Var : h91VarArr) {
                String str = h91Var.localId;
                if (str != null && !str.equals("")) {
                    vr2 vr2VarM0 = lVar.m0(Cdo.class);
                    vr2VarM0.j("localId", h91Var.localId);
                    vr2VarM0.h("bookId", Integer.valueOf(h91Var.bookId));
                    Cdo cdo = (Cdo) vr2VarM0.p();
                    if (cdo != null) {
                        cdo.setServerId(h91Var.serverId);
                        cdo.setChangesCommitted(true);
                    }
                }
            }
        }
        h91[] h91VarArr2 = o91Var.deletedServerIds;
        if (h91VarArr2 != null) {
            for (h91 h91Var2 : h91VarArr2) {
                vr2 vr2VarM02 = lVar.m0(Cdo.class);
                vr2VarM02.j(Cdo.COL_SERVER_ID, h91Var2.serverId);
                vr2VarM02.h("bookId", Integer.valueOf(h91Var2.bookId));
                Cdo cdo2 = (Cdo) vr2VarM02.p();
                if (cdo2 != null) {
                    cdo2.deleteFromRealm();
                }
            }
        }
    }

    @Override // androidx.core.os.CancellationSignal.OnCancelListener
    public final void onCancel() {
        LocationManagerCompat.f fVar = (LocationManagerCompat.f) this.a;
        synchronized (fVar) {
            if (fVar.e) {
                return;
            }
            fVar.e = true;
            fVar.d = null;
            fVar.a.removeUpdates(fVar);
            lu1 lu1Var = fVar.f;
            if (lu1Var != null) {
                fVar.c.removeCallbacks(lu1Var);
                fVar.f = null;
            }
        }
    }
}
