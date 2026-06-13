package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
public final class m10 extends RecyclerView.ItemDecoration {
    public static int a;

    public m10(Context context) {
        a = context.getResources().getDimensionPixelOffset(R.dimen.new_medium_padding);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        if (childAdapterPosition == -1) {
            return;
        }
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (childAdapterPosition == 0) {
            int i = a;
            rect.top = i / 2;
            rect.bottom = i / 4;
        } else if (childAdapterPosition == adapter.getItemCount() - 1) {
            int i2 = a;
            rect.top = i2 / 4;
            rect.bottom = i2 / 2;
        } else {
            int i3 = a / 4;
            rect.bottom = i3;
            rect.top = i3;
        }
        int i4 = (a * 2) / 3;
        rect.left = i4;
        rect.right = i4;
    }
}
