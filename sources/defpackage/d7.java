package defpackage;

import android.animation.Animator;
import android.net.Uri;
import android.os.Bundle;
import android.view.ViewGroup;
import androidx.interpolator.view.animation.FastOutLinearInInterpolator;
import carbon.widget.DropDown;
import carbon.widget.a;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.DeviceInfo;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.model.Marker;
import defpackage.q6;
import ir.mservices.mybook.checkInBox.a;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d7 implements q6.e, sz2, DropDown.f, s80, Bundleable.Creator, ExtractorsFactory, GoogleMap.OnMarkerClickListener {
    public static final /* synthetic */ d7 b = new d7(0);
    public static final /* synthetic */ d7 c = new d7(1);
    public static final /* synthetic */ d7 d = new d7(2);
    public static final /* synthetic */ d7 e = new d7(4);
    public static final /* synthetic */ d7 f = new d7(6);
    public static final /* synthetic */ d7 g = new d7(7);
    public static final /* synthetic */ d7 h = new d7(8);
    public static final /* synthetic */ d7 i = new d7(9);
    public static final /* synthetic */ d7 j = new d7(10);
    public final /* synthetic */ int a;

    public /* synthetic */ d7(int i2) {
        this.a = i2;
    }

    @Override // carbon.widget.DropDown.f
    public final Object a(String str) {
        int i2 = DropDown.H0;
        return str;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    public final Extractor[] createExtractors() {
        return PsExtractor.lambda$static$0();
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    public final /* synthetic */ Extractor[] createExtractors(Uri uri, Map map) {
        return tw0.a(this, uri, map);
    }

    @Override // defpackage.sz2
    public final a70 d(ViewGroup viewGroup) {
        switch (this.a) {
            case 1:
                return new a.C0058a(viewGroup);
            default:
                return new dm0(viewGroup);
        }
    }

    @Override // com.google.android.exoplayer2.Bundleable.Creator
    public final Bundleable fromBundle(Bundle bundle) {
        switch (this.a) {
            case 6:
                return DeviceInfo.lambda$static$0(bundle);
            case 7:
                return MediaItem.fromBundle(bundle);
            default:
                return DefaultTrackSelector.SelectionOverride.lambda$static$0(bundle);
        }
    }

    @Override // q6.e
    public final Animator getAnimator() {
        vt3 vt3Var = new vt3();
        vt3Var.setInterpolator(new FastOutLinearInInterpolator());
        vt3Var.b = new ni1(vt3Var);
        vt3Var.addUpdateListener(new gv(vt3Var, 1));
        return vt3Var;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.ArrayList, java.util.List<ir.mservices.mybook.checkInBox.a$a>] */
    @Override // com.google.android.gms.maps.GoogleMap.OnMarkerClickListener
    public final boolean onMarkerClick(Marker marker) {
        int i2 = w00.a0;
        zc zcVar = (zc) marker.getTag();
        if (zcVar == null) {
            return false;
        }
        ir.mservices.mybook.checkInBox.a.a().getClass();
        Iterator it = ir.mservices.mybook.checkInBox.a.b.iterator();
        while (it.hasNext()) {
            ((a.InterfaceC0145a) it.next()).V(zcVar);
        }
        return false;
    }
}
