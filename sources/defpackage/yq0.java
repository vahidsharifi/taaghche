package defpackage;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import ir.mservices.presentation.components.CustomListView;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class yq0 extends es<Object> {
    public final /* synthetic */ xq0 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yq0(xq0 xq0Var, Activity activity, List list, int i) {
        super(activity, list, i);
        this.i = xq0Var;
    }

    @Override // defpackage.es
    public final int e() {
        return this.i.a3();
    }

    @Override // defpackage.es
    public final View f(Object obj, View view, int i, int i2, ViewGroup viewGroup) {
        return this.i.T2(obj, view);
    }

    @Override // defpackage.es
    public final View g(Object obj, View view, int i, int i2, ViewGroup viewGroup) {
        return this.i.V2(obj, view, i, i2, viewGroup);
    }

    @Override // defpackage.es
    public final int h(Object obj) {
        return this.i.W2(obj);
    }

    public final void n(int i, int i2) {
        CustomListView customListView = this.i.k;
        double firstVisiblePosition = customListView.getFirstVisiblePosition() * i;
        double d = i2;
        Double.isNaN(firstVisiblePosition);
        Double.isNaN(d);
        customListView.setSelection((int) Math.ceil(firstVisiblePosition / d));
    }
}
