package defpackage;

import android.os.Bundle;
import android.view.View;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class ek0 extends za1 {
    public static final /* synthetic */ int D0 = 0;
    public um1 B0;
    public Map<Integer, View> C0 = new LinkedHashMap();

    @Override // defpackage.es1, defpackage.xq0, defpackage.t42, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.B0 = this.w0.b(qe.class).a(new dk0(this));
    }

    @Override // defpackage.es1, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        um1 um1Var = this.B0;
        if (um1Var != null) {
            st0.a(um1Var);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.LinkedHashMap, java.util.Map<java.lang.Integer, android.view.View>] */
    @Override // defpackage.es1, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.C0.clear();
    }

    @Override // defpackage.es1
    public final hq0 w3() {
        return new uj0();
    }
}
