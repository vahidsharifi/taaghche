package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public final class cm0 extends RecyclerView.ItemDecoration {
    public Drawable a;
    public int b;
    public a c;
    public a d;

    public interface a {
        boolean b(int i);
    }

    public cm0(Drawable drawable, int i) {
        this.a = drawable;
        this.b = i;
    }

    public final int a(RecyclerView recyclerView) {
        if (recyclerView.getLayoutManager() instanceof LinearLayoutManager) {
            return ((LinearLayoutManager) recyclerView.getLayoutManager()).getOrientation();
        }
        throw new IllegalStateException("DividerItemDecoration can only be used with a LinearLayoutManager.");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        int childAdapterPosition;
        super.getItemOffsets(rect, view, recyclerView, state);
        if (this.a == null || (childAdapterPosition = recyclerView.getChildAdapterPosition(view)) == -1) {
            return;
        }
        a aVar = this.d;
        if (aVar != null && aVar.b(childAdapterPosition)) {
            if (a(recyclerView) == 1) {
                rect.bottom = this.b;
            } else {
                rect.right = this.b;
            }
        }
        a aVar2 = this.c;
        if ((aVar2 == null || !aVar2.b(childAdapterPosition)) && !(this.d == null && this.c == null && childAdapterPosition > 0)) {
            return;
        }
        if (a(recyclerView) == 1) {
            rect.top = this.b;
        } else {
            rect.left = this.b;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        int height;
        int translationX;
        int translationY;
        int translationX2;
        if (this.a == null) {
            super.onDrawOver(canvas, recyclerView, state);
            return;
        }
        int iA = a(recyclerView);
        int childCount = recyclerView.getChildCount();
        if (iA == 1) {
            translationX2 = recyclerView.getPaddingLeft();
            translationX = recyclerView.getWidth() - recyclerView.getPaddingRight();
            translationY = 0;
            height = 0;
        } else {
            int paddingTop = recyclerView.getPaddingTop();
            height = recyclerView.getHeight() - recyclerView.getPaddingBottom();
            translationX = 0;
            translationY = paddingTop;
            translationX2 = 0;
        }
        for (int i = 0; i < childCount; i++) {
            int childAdapterPosition = recyclerView.getChildAdapterPosition(recyclerView.getChildAt(i));
            if (childAdapterPosition != -1) {
                a aVar = this.d;
                if (aVar != null && aVar.b(childAdapterPosition)) {
                    View childAt = recyclerView.getChildAt(i);
                    if (iA == 1) {
                        translationY = (int) (childAt.getTranslationY() + childAt.getBottom());
                        height = this.b + translationY;
                    } else {
                        translationX2 = (int) (childAt.getTranslationX() + childAt.getRight());
                        translationX = this.b + translationX2;
                    }
                    canvas.save();
                    canvas.clipRect(translationX2, translationY, translationX, height);
                    this.a.setAlpha((int) (childAt.getAlpha() * 255.0f));
                    this.a.setBounds(translationX2, translationY, translationX, height);
                    this.a.draw(canvas);
                    canvas.restore();
                }
                a aVar2 = this.c;
                if ((aVar2 != null && aVar2.b(childAdapterPosition)) || (this.d == null && this.c == null && childAdapterPosition > 0)) {
                    View childAt2 = recyclerView.getChildAt(i);
                    if (iA == 1) {
                        height = (int) (childAt2.getTranslationY() + childAt2.getTop());
                        translationY = height - this.b;
                    } else {
                        translationX = (int) (childAt2.getTranslationX() + childAt2.getLeft());
                        translationX2 = translationX - this.b;
                    }
                    canvas.save();
                    canvas.clipRect(translationX2, translationY, translationX, height);
                    this.a.setAlpha((int) (childAt2.getAlpha() * 255.0f));
                    this.a.setBounds(translationX2, translationY, translationX, height);
                    this.a.draw(canvas);
                    canvas.restore();
                }
            }
        }
    }
}
