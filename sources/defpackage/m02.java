package defpackage;

import android.graphics.Canvas;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.core.util.Pair;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.datepicker.b;
import com.google.android.material.datepicker.i;
import java.util.Calendar;

/* JADX INFO: loaded from: classes2.dex */
public final class m02 extends RecyclerView.ItemDecoration {
    public final Calendar a = ks3.i(null);
    public final Calendar b = ks3.i(null);
    public final /* synthetic */ b c;

    public m02(b bVar) {
        this.c = bVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDraw(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
        if ((recyclerView.getAdapter() instanceof i) && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
            i iVar = (i) recyclerView.getAdapter();
            GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
            for (Pair<Long, Long> pair : this.c.c.y()) {
                Long l = pair.first;
                if (l != null && pair.second != null) {
                    this.a.setTimeInMillis(l.longValue());
                    this.b.setTimeInMillis(pair.second.longValue());
                    int iB = iVar.b(this.a.get(1));
                    int iB2 = iVar.b(this.b.get(1));
                    View viewFindViewByPosition = gridLayoutManager.findViewByPosition(iB);
                    View viewFindViewByPosition2 = gridLayoutManager.findViewByPosition(iB2);
                    int spanCount = iB / gridLayoutManager.getSpanCount();
                    int spanCount2 = iB2 / gridLayoutManager.getSpanCount();
                    for (int i = spanCount; i <= spanCount2; i++) {
                        View viewFindViewByPosition3 = gridLayoutManager.findViewByPosition(gridLayoutManager.getSpanCount() * i);
                        if (viewFindViewByPosition3 != null) {
                            int top = viewFindViewByPosition3.getTop() + this.c.g.d.a.top;
                            int bottom = viewFindViewByPosition3.getBottom() - this.c.g.d.a.bottom;
                            canvas.drawRect(i == spanCount ? (viewFindViewByPosition.getWidth() / 2) + viewFindViewByPosition.getLeft() : 0, top, i == spanCount2 ? (viewFindViewByPosition2.getWidth() / 2) + viewFindViewByPosition2.getLeft() : recyclerView.getWidth(), bottom, this.c.g.h);
                        }
                    }
                }
            }
        }
    }
}
