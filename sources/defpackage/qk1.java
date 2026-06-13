package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.analytics.ecommerce.Promotion;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
public final class qk1 extends RecyclerView.ItemDecoration {
    public final int a;
    public int b;
    public int c;

    public qk1(Context context, int i) {
        this.a = i;
        this.b = context.getResources().getDimensionPixelOffset(R.dimen.new_micro_padding);
        this.c = context.getResources().getDimensionPixelOffset(R.dimen.new_small_padding);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        kb.f(rect, "outRect");
        kb.f(view, Promotion.ACTION_VIEW);
        kb.f(recyclerView, "parent");
        kb.f(state, "state");
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        if (childAdapterPosition == -1) {
            return;
        }
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (childAdapterPosition == 0) {
            rect.top = this.b;
            rect.bottom = this.c;
        } else if (adapter == null || childAdapterPosition != adapter.getItemCount() - 1) {
            int i = this.c;
            rect.top = i;
            rect.bottom = i;
        } else {
            int i2 = this.c;
            rect.top = i2;
            rect.bottom = i2;
        }
        int i3 = this.a;
        rect.left = i3;
        rect.right = i3;
    }
}
