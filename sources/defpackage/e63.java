package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.analytics.ecommerce.Promotion;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
public final class e63 extends RecyclerView.ItemDecoration {
    public final int a;
    public final int b;
    public final int c;

    public e63(Context context, int i) {
        this.a = i;
        this.b = context.getResources().getDimensionPixelSize(R.dimen.new_large_padding);
        this.c = context.getResources().getDimensionPixelSize(R.dimen.new_small_padding);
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
        int i = this.a;
        if (i != 2) {
            int i2 = this.b;
            int i3 = this.c;
            rect.left = (i2 + i3) / 2;
            rect.right = (i2 + i3) / 2;
        } else if (childAdapterPosition % i == 0) {
            int i4 = this.b;
            int i5 = this.c;
            rect.left = (i4 + i5) / 3;
            rect.right = ((i4 + i5) * 2) / 3;
        } else {
            int i6 = this.b;
            int i7 = this.c;
            rect.left = ((i6 + i7) * 2) / 3;
            rect.right = (i6 + i7) / 3;
        }
        int i8 = this.c;
        rect.top = i8;
        rect.bottom = i8;
    }
}
