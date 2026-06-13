package defpackage;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.maps.model.LatLng;
import ir.mservices.mybook.checkInBox.a;
import ir.mservices.mybook.checkInBox.b;
import ir.mservices.mybook.databinding.FragmentCheckInListBinding;
import ir.mservices.presentation.actionbar.CheckInActionbar;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class k10 extends oa1 implements a.InterfaceC0145a {
    public ad g;
    public FragmentCheckInListBinding h;
    public a i;

    public class a implements CheckInActionbar.a {
        public a() {
        }

        @Override // ir.mservices.presentation.actionbar.CheckInActionbar.a
        public final void a() {
        }

        @Override // ir.mservices.presentation.actionbar.CheckInActionbar.a
        public final void b() {
        }

        @Override // ir.mservices.presentation.actionbar.CheckInActionbar.a
        public final void c() {
            k10.this.dismissAllowingStateLoss();
        }
    }

    @Override // ir.mservices.mybook.checkInBox.a.InterfaceC0145a
    public final void V(zc zcVar) {
    }

    @Override // ir.mservices.mybook.checkInBox.a.InterfaceC0145a
    public final void Y0(int i) {
    }

    @Override // ir.mservices.mybook.checkInBox.a.InterfaceC0145a
    public final void k2(LatLng latLng) {
        dismissAllowingStateLoss();
    }

    @Override // ir.mservices.mybook.checkInBox.a.InterfaceC0145a
    public final void m2(LatLng latLng) {
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.g = (ad) arguments.get("BUNDLE_LOCATION_RESPONSE");
        }
        this.i = new a();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public final View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        FragmentCheckInListBinding fragmentCheckInListBindingInflate = FragmentCheckInListBinding.inflate(layoutInflater);
        this.h = fragmentCheckInListBindingInflate;
        CheckInActionbar checkInActionbar = fragmentCheckInListBindingInflate.actionBar;
        checkInActionbar.V.setText("فهرست کنج\u200cها");
        checkInActionbar.W.setVisibility(8);
        checkInActionbar.a0.setVisibility(8);
        this.h.actionBar.setOnItemListener(this.i);
        if (this.g.areas != null) {
            b bVar = new b(this.a, this.h.recycler);
            List<zc> list = this.g.areas;
            bVar.b = list;
            bVar.c.b(list);
        }
        return this.h.getRoot();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        ir.mservices.mybook.checkInBox.a.a().c(this);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        ir.mservices.mybook.checkInBox.a.a().d(this);
    }

    @Override // defpackage.s42
    public final CharSequence v2() {
        return "";
    }

    @Override // ir.mservices.mybook.checkInBox.a.InterfaceC0145a
    public final void x(LatLng latLng, int i) {
        dismissAllowingStateLoss();
    }
}
