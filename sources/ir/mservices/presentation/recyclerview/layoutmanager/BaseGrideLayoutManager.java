package ir.mservices.presentation.recyclerview.layoutmanager;

import android.content.Context;
import androidx.recyclerview.widget.GridLayoutManager;
import defpackage.s6;
import defpackage.t6;

/* JADX INFO: loaded from: classes3.dex */
public final class BaseGrideLayoutManager extends GridLayoutManager {
    public boolean a;
    public boolean b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseGrideLayoutManager(Context context, int i) {
        super(context, i);
        s6.c(1, "orientation");
        this.a = true;
        this.b = true;
        int iB = t6.b(1);
        if (iB == 0) {
            setOrientation(1);
            this.a = true;
        } else {
            if (iB != 1) {
                return;
            }
            setOrientation(0);
            this.b = true;
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollHorizontally() {
        return this.b && super.canScrollHorizontally();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollVertically() {
        return this.a && super.canScrollVertically();
    }
}
