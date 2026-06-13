package ir.mservices.presentation.components.stickyListHeaders;

import android.content.Context;
import android.database.DataSetObserver;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.BaseAdapter;
import android.widget.Checkable;
import defpackage.c20;
import defpackage.ff3;
import defpackage.qx3;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class a extends BaseAdapter implements ff3 {
    public boolean a;
    public ff3 b;
    public final List<View> c;
    public final Context d;
    public Drawable e;
    public int f;
    public b g;
    public C0150a h;

    /* JADX INFO: renamed from: ir.mservices.presentation.components.stickyListHeaders.a$a, reason: collision with other inner class name */
    public class C0150a extends DataSetObserver {
        public C0150a() {
        }

        @Override // android.database.DataSetObserver
        public final void onChanged() {
            a.super.notifyDataSetChanged();
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.util.LinkedList, java.util.List<android.view.View>] */
        @Override // android.database.DataSetObserver
        public final void onInvalidated() {
            a.this.c.clear();
            a.super.notifyDataSetInvalidated();
        }
    }

    public interface b {
    }

    public a(Context context, ff3 ff3Var) {
        this.a = false;
        this.c = new LinkedList();
        C0150a c0150a = new C0150a();
        this.h = c0150a;
        this.d = context;
        this.b = ff3Var;
        ff3Var.registerDataSetObserver(c0150a);
    }

    @Override // defpackage.ff3
    public final View a(int i, View view, ViewGroup viewGroup) {
        return this.b.a(i, view, viewGroup);
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public final boolean areAllItemsEnabled() {
        return this.b.areAllItemsEnabled();
    }

    @Override // defpackage.ff3
    public final long b(int i) {
        return this.b.b(i);
    }

    public final void e(Drawable drawable, int i) {
        this.e = drawable;
        this.f = i;
        notifyDataSetChanged();
    }

    public final boolean equals(Object obj) {
        return this.b.equals(obj);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return this.b.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public final View getDropDownView(int i, View view, ViewGroup viewGroup) {
        return ((BaseAdapter) this.b).getDropDownView(i, view, viewGroup);
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i) {
        return this.b.getItem(i);
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return this.b.getItemId(i);
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final int getItemViewType(int i) {
        return this.b.getItemViewType(i);
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.LinkedList, java.util.List<android.view.View>] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.LinkedList, java.util.List<android.view.View>] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.util.LinkedList, java.util.List<android.view.View>] */
    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        qx3 qx3Var = view == null ? new qx3(this.d) : (qx3) view;
        View view2 = this.b.getView(i, qx3Var.a, viewGroup);
        View viewA = null;
        if (i != 0 && this.b.b(i) == this.b.b(i + (-1))) {
            View view3 = qx3Var.d;
            if (view3 != null) {
                view3.setVisibility(0);
                this.c.add(view3);
            }
        } else {
            View view4 = qx3Var.d;
            if (view4 != null) {
                viewA = view4;
            } else if (this.c.size() > 0) {
                viewA = (View) this.c.remove(0);
            }
            viewA = this.b.a(i, viewA, qx3Var);
            if (viewA == null) {
                throw new NullPointerException("Header view must not be null.");
            }
            viewA.setClickable(true);
            viewA.setOnClickListener(new ir.mservices.presentation.components.stickyListHeaders.b(this, i));
            viewA.setOnLongClickListener(new c(this, i));
            if (!this.a) {
                viewA.setVisibility(8);
            }
        }
        boolean z = view2 instanceof Checkable;
        if (z && !(qx3Var instanceof c20)) {
            qx3Var = new c20(this.d);
        } else if (!z && (qx3Var instanceof c20)) {
            qx3Var = new qx3(this.d);
        }
        Drawable drawable = this.e;
        int i2 = this.f;
        if (view2 == null) {
            throw new NullPointerException("List view item must not be null.");
        }
        View view5 = qx3Var.a;
        if (view5 != view2) {
            qx3Var.removeView(view5);
            qx3Var.a = view2;
            ViewParent parent = view2.getParent();
            if (parent != null && parent != qx3Var && (parent instanceof ViewGroup)) {
                ((ViewGroup) parent).removeView(view2);
            }
            qx3Var.addView(view2);
        }
        View view6 = qx3Var.d;
        if (view6 != viewA) {
            if (view6 != null) {
                qx3Var.removeView(view6);
            }
            qx3Var.d = viewA;
            if (viewA != null) {
                qx3Var.addView(viewA);
            }
        }
        if (qx3Var.b != drawable) {
            qx3Var.b = drawable;
            qx3Var.c = i2;
            qx3Var.invalidate();
        }
        return qx3Var;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final int getViewTypeCount() {
        return this.b.getViewTypeCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final boolean hasStableIds() {
        return this.b.hasStableIds();
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final boolean isEmpty() {
        return this.b.isEmpty();
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public final boolean isEnabled(int i) {
        return this.b.isEnabled(i);
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        ((BaseAdapter) this.b).notifyDataSetChanged();
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetInvalidated() {
        ((BaseAdapter) this.b).notifyDataSetInvalidated();
    }

    public final String toString() {
        return this.b.toString();
    }

    public a(Context context, ff3 ff3Var, boolean z) {
        this.a = false;
        this.c = new LinkedList();
        C0150a c0150a = new C0150a();
        this.h = c0150a;
        this.d = context;
        this.b = ff3Var;
        this.a = z;
        ff3Var.registerDataSetObserver(c0150a);
    }
}
