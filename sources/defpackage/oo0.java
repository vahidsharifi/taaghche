package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import carbon.widget.DropDown;
import carbon.widget.FrameLayout;
import carbon.widget.RecyclerView;
import ir.mservices.mybook.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class oo0<Type> extends PopupWindow {
    public static final /* synthetic */ int i = 0;
    public RecyclerView a;
    public View b;
    public DropDown.g c;
    public qt1<?, Type> d;
    public DropDown.j e;
    public List<Integer> f;
    public RecyclerView.b<Type> g;
    public Type h;

    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            oo0.super.dismiss();
        }
    }

    public oo0(Context context) {
        super(View.inflate(context, R.layout.carbon_popupmenu, null));
        this.f = new ArrayList();
        getContentView().setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -1));
        RecyclerView recyclerView = (RecyclerView) getContentView().findViewById(R.id.recycler);
        this.a = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
        this.a.setOnKeyListener(new View.OnKeyListener() { // from class: no0
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
                oo0 oo0Var = this.a;
                oo0Var.getClass();
                if (keyEvent.getAction() != 1 || (i2 != 82 && i2 != 4)) {
                    return false;
                }
                oo0Var.dismiss();
                return true;
            }
        });
        cm0 cm0Var = new cm0(new LayerDrawable(new Drawable[]{new ColorDrawable(hv.g(context, R.attr.carbon_colorForeground)), new ColorDrawable(hv.g(context, R.attr.carbon_dividerColor))}), context.getResources().getDimensionPixelSize(R.dimen.carbon_dividerHeight));
        cm0Var.d = new hu1(this);
        this.a.addItemDecoration(cm0Var);
        DropDown.c cVar = new DropDown.c();
        this.d = cVar;
        this.a.setAdapter(cVar);
        setBackgroundDrawable(new ColorDrawable(context.getResources().getColor(android.R.color.transparent)));
        setTouchable(true);
        setFocusable(true);
        setOutsideTouchable(true);
        setAnimationStyle(0);
    }

    public final void b() {
        super.dismiss();
    }

    public final qt1<?, Type> c() {
        return (qt1) this.a.getAdapter();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<java.lang.Integer>] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.ArrayList, java.util.List<java.lang.Integer>] */
    public final String d() {
        if (this.f.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        Collections.sort(this.f);
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            sb.append(c().getItem(((Integer) it.next()).intValue()).toString());
            sb.append(", ");
        }
        return sb.substring(0, sb.length() - 2);
    }

    @Override // android.widget.PopupWindow
    public final void dismiss() {
        ((FrameLayout) getContentView().findViewById(R.id.carbon_popupContainer)).h(4).addListener(new a());
    }

    @Override // android.widget.PopupWindow
    public final void update() {
        int i2;
        if (this.b == null) {
            return;
        }
        setClippingEnabled(this.c == DropDown.g.Fit);
        Resources resources = getContentView().getContext().getResources();
        int dimension = (int) resources.getDimension(R.dimen.carbon_margin);
        int dimension2 = (int) resources.getDimension(R.dimen.carbon_listItemHeight);
        int dimension3 = (int) resources.getDimension(R.dimen.carbon_paddingHalf);
        qt1<?, Type> qt1VarC = c();
        View view = this.b;
        if (view instanceof TextView) {
            String string = ((TextView) view).getText().toString();
            i2 = 0;
            while (i2 < qt1VarC.getItemCount()) {
                if (qt1VarC.getItem(i2).toString().equals(string)) {
                    break;
                } else {
                    i2++;
                }
            }
            i2 = 0;
        } else {
            i2 = 0;
        }
        Rect rect = new Rect();
        this.b.getWindowVisibleDisplayFrame(rect);
        int i3 = rect.bottom - rect.top;
        int i4 = rect.right - rect.left;
        int[] iArr = new int[2];
        this.b.getLocationInWindow(iArr);
        if (this.c == DropDown.g.Over) {
            int i5 = iArr[1] - rect.top;
            int i6 = dimension3 * 2;
            int iMin = Math.min(qt1VarC.getItemCount() - i2, Math.max(1, ((i3 - iArr[1]) - i6) / dimension2));
            int iMin2 = Math.min(i2, (i5 - i6) / dimension2);
            int i7 = (iArr[0] - dimension) - dimension3;
            int paddingTop = this.b.getPaddingTop() + (((iArr[1] - i6) - (iMin2 * dimension2)) - ((dimension2 - ((this.b.getHeight() - this.b.getPaddingTop()) - this.b.getPaddingBottom())) / 2));
            int width = ((((dimension * 2) + this.b.getWidth()) + i6) - this.b.getPaddingLeft()) - this.b.getPaddingRight();
            int iMax = (Math.max(1, iMin + iMin2) * dimension2) + (dimension3 * 4);
            int iMin3 = Math.min(width, i4 - i6);
            if (i7 < 0) {
                iMin3 -= Math.min(-i7, dimension);
                i7 = 0;
            }
            int i8 = i7 + iMin3;
            if (i8 > i4) {
                iMin3 -= Math.min(dimension, i8 - i4);
                i7 = i4 - iMin3;
            }
            int i9 = i3 - iMax;
            int i10 = g12.a;
            if (paddingTop < 0) {
                paddingTop = 0;
            } else if (paddingTop > i9) {
                paddingTop = i9;
            }
            ((LinearLayoutManager) this.a.getLayoutManager()).scrollToPositionWithOffset(i2 - iMin2, 0);
            update(i7, paddingTop, iMin3, iMax);
        } else {
            int i11 = dimension3 * 2;
            int i12 = dimension * 2;
            int i13 = (iArr[0] - dimension) - dimension3;
            int paddingTop2 = this.b.getPaddingTop() + ((iArr[1] - i11) - ((dimension2 - ((this.b.getHeight() - this.b.getPaddingTop()) - this.b.getPaddingBottom())) / 2));
            int width2 = (((this.b.getWidth() + i12) + i11) - this.b.getPaddingLeft()) - this.b.getPaddingRight();
            int iMin4 = (Math.min(this.a.getAdapter().getItemCount(), ((i3 - i11) - i12) / dimension2) * dimension2) + (dimension3 * 4);
            ((LinearLayoutManager) this.a.getLayoutManager()).scrollToPosition(i2);
            update(i13, paddingTop2, width2, iMin4);
        }
        super.update();
    }
}
