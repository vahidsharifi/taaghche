package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
public class v02 extends RecyclerView.ItemDecoration {

    @NonNull
    public Drawable a;
    public int b;

    @ColorInt
    public int c;
    public int d;
    public int e;
    public int f;
    public final Rect g = new Rect();

    public v02(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        TypedArray typedArrayD = ok3.d(context, attributeSet, b50.M, R.attr.materialDividerStyle, R.style.Widget_MaterialComponents_MaterialDivider, new int[0]);
        this.c = y02.a(context, typedArrayD, 0).getDefaultColor();
        this.b = typedArrayD.getDimensionPixelSize(3, context.getResources().getDimensionPixelSize(R.dimen.material_divider_thickness));
        this.e = typedArrayD.getDimensionPixelOffset(2, 0);
        this.f = typedArrayD.getDimensionPixelOffset(1, 0);
        typedArrayD.recycle();
        ShapeDrawable shapeDrawable = new ShapeDrawable();
        this.a = shapeDrawable;
        int i2 = this.c;
        this.c = i2;
        Drawable drawableWrap = DrawableCompat.wrap(shapeDrawable);
        this.a = drawableWrap;
        DrawableCompat.setTint(drawableWrap, i2);
        if (i != 0 && i != 1) {
            throw new IllegalArgumentException(it1.a("Invalid orientation: ", i, ". It should be either HORIZONTAL or VERTICAL"));
        }
        this.d = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
        rect.set(0, 0, 0, 0);
        if (this.d == 1) {
            rect.bottom = this.a.getIntrinsicHeight() + this.b;
        } else {
            rect.right = this.a.getIntrinsicWidth() + this.b;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDraw(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
        int height;
        int paddingTop;
        int width;
        int paddingLeft;
        if (recyclerView.getLayoutManager() == null) {
            return;
        }
        int i = 0;
        if (this.d != 1) {
            canvas.save();
            if (recyclerView.getClipToPadding()) {
                paddingTop = recyclerView.getPaddingTop();
                height = recyclerView.getHeight() - recyclerView.getPaddingBottom();
                canvas.clipRect(recyclerView.getPaddingLeft(), paddingTop, recyclerView.getWidth() - recyclerView.getPaddingRight(), height);
            } else {
                height = recyclerView.getHeight();
                paddingTop = 0;
            }
            int i2 = paddingTop + this.e;
            int i3 = height - this.f;
            int childCount = recyclerView.getChildCount();
            while (i < childCount) {
                View childAt = recyclerView.getChildAt(i);
                recyclerView.getLayoutManager().getDecoratedBoundsWithMargins(childAt, this.g);
                int iRound = Math.round(childAt.getTranslationX()) + this.g.right;
                this.a.setBounds((iRound - this.a.getIntrinsicWidth()) - this.b, i2, iRound, i3);
                this.a.draw(canvas);
                i++;
            }
            canvas.restore();
            return;
        }
        canvas.save();
        if (recyclerView.getClipToPadding()) {
            paddingLeft = recyclerView.getPaddingLeft();
            width = recyclerView.getWidth() - recyclerView.getPaddingRight();
            canvas.clipRect(paddingLeft, recyclerView.getPaddingTop(), width, recyclerView.getHeight() - recyclerView.getPaddingBottom());
        } else {
            width = recyclerView.getWidth();
            paddingLeft = 0;
        }
        boolean z = ViewCompat.getLayoutDirection(recyclerView) == 1;
        int i4 = paddingLeft + (z ? this.f : this.e);
        int i5 = width - (z ? this.e : this.f);
        int childCount2 = recyclerView.getChildCount();
        while (i < childCount2) {
            View childAt2 = recyclerView.getChildAt(i);
            recyclerView.getDecoratedBoundsWithMargins(childAt2, this.g);
            int iRound2 = Math.round(childAt2.getTranslationY()) + this.g.bottom;
            this.a.setBounds(i4, (iRound2 - this.a.getIntrinsicHeight()) - this.b, i5, iRound2);
            this.a.draw(canvas);
            i++;
        }
        canvas.restore();
    }
}
