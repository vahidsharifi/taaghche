package defpackage;

import android.content.Context;
import android.util.AttributeSet;
import ir.mservices.presentation.components.stickyListHeaders.StickyListHeadersListView;

/* JADX INFO: loaded from: classes3.dex */
public class bw0 extends StickyListHeadersListView {
    public aw0 F;

    public interface a {
    }

    public bw0(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // ir.mservices.presentation.components.stickyListHeaders.StickyListHeadersListView
    public void setAdapter(ff3 ff3Var) {
        aw0 aw0Var = new aw0(ff3Var);
        this.F = aw0Var;
        super.setAdapter(aw0Var);
    }

    public void setAnimExecutor(a aVar) {
    }

    public bw0(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // ir.mservices.presentation.components.stickyListHeaders.StickyListHeadersListView
    public aw0 getAdapter() {
        return this.F;
    }
}
