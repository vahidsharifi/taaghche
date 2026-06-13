package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.analytics.ecommerce.Promotion;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
public final class sr1 extends RecyclerView.ItemDecoration {
    public int a;
    public int b;

    public sr1(Context context) {
        kb.f(context, "context");
        this.a = (int) context.getResources().getDimension(R.dimen.new_micro_padding);
        this.b = (int) context.getResources().getDimension(R.dimen.new_large_padding);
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
            rect.right = this.b;
            rect.left = this.a;
        } else if (adapter != null && childAdapterPosition == adapter.getItemCount() - 1) {
            rect.right = this.a;
            rect.left = this.b;
        } else {
            int i = this.a;
            rect.right = i;
            rect.left = i;
        }
    }
}
