package ir.mservices.presentation.recyclerview.layoutmanager;

import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;
import defpackage.kb;
import defpackage.s6;

/* JADX INFO: loaded from: classes3.dex */
public final class BaseLinearLayoutManager extends LinearLayoutManager {
    public boolean a;
    public boolean b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseLinearLayoutManager(Context context, int i, boolean z, boolean z2) {
        super(context);
        kb.f(context, "context");
        s6.c(i, "orientation");
        this.a = true;
        this.b = true;
        if (i == 0) {
            throw null;
        }
        int i2 = i - 1;
        if (i2 == 0) {
            setOrientation(1);
            this.b = z2;
        } else if (i2 == 1) {
            setOrientation(0);
            this.a = z2;
        }
        setReverseLayout(z);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollHorizontally() {
        return this.a && super.canScrollHorizontally();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollVertically() {
        return this.b && super.canScrollVertically();
    }
}
