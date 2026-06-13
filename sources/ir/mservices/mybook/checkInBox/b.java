package ir.mservices.mybook.checkInBox;

import android.app.Activity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.maps.model.LatLng;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import defpackage.i10;
import defpackage.j10;
import defpackage.k00;
import defpackage.m10;
import defpackage.ma0;
import defpackage.zc;
import defpackage.zc3;
import ir.mservices.mybook.checkInBox.a;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements a.InterfaceC0145a {
    public RecyclerView a;
    public List<zc> b = new ArrayList();
    public k00 c;
    public zc3 d;
    public i10 e;
    public j10 f;

    public b(Activity activity, RecyclerView recyclerView) {
        a.a().c(this);
        this.a = recyclerView;
        this.d = new zc3();
        this.e = new i10(this);
        this.f = new j10(this);
        recyclerView.setBackgroundColor(ma0.o("#f0f0f1"));
        recyclerView.setLayoutManager(new LinearLayoutManager(activity, 1, false));
        recyclerView.addItemDecoration(new m10(activity));
        k00 k00Var = new k00(activity, false);
        this.c = k00Var;
        recyclerView.setAdapter(k00Var);
    }

    public static LatLng a(b bVar, zc.a aVar) {
        bVar.getClass();
        return (ma0.m(aVar.lat) || ma0.m(aVar.lng)) ? new LatLng(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) : new LatLng(aVar.lat(), aVar.lng());
    }

    @Override // ir.mservices.mybook.checkInBox.a.InterfaceC0145a
    public final void V(zc zcVar) {
        int iIndexOf = this.b.indexOf(zcVar);
        RecyclerView recyclerView = this.a;
        if (recyclerView == null || iIndexOf == -1) {
            return;
        }
        recyclerView.smoothScrollToPosition(iIndexOf);
    }

    @Override // ir.mservices.mybook.checkInBox.a.InterfaceC0145a
    public final void Y0(int i) {
    }

    @Override // ir.mservices.mybook.checkInBox.a.InterfaceC0145a
    public final void k2(LatLng latLng) {
    }

    @Override // ir.mservices.mybook.checkInBox.a.InterfaceC0145a
    public final void m2(LatLng latLng) {
    }

    @Override // ir.mservices.mybook.checkInBox.a.InterfaceC0145a
    public final void x(LatLng latLng, int i) {
        RecyclerView recyclerView = this.a;
        if (recyclerView != null) {
            recyclerView.smoothScrollToPosition(i);
        }
    }
}
