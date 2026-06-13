package androidx.viewpager2.widget;

import androidx.viewpager2.widget.ViewPager2;

/* JADX INFO: loaded from: classes.dex */
public final class d extends ViewPager2.g {
    public final /* synthetic */ ViewPager2.i a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(ViewPager2.i iVar) {
        super(null);
        this.a = iVar;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.g, androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
    public final void onChanged() {
        this.a.s();
    }
}
