package defpackage;

import android.app.Activity;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.ArrayAdapter;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class es<Item> extends ArrayAdapter<Item> implements oc<Item> {
    public final Activity a;
    public int b;
    public int c;
    public boolean d;
    public int e;
    public LinearLayout.LayoutParams f;
    public final SparseArray<gv3> g;
    public int h;

    public es(Activity activity, List<gv3> list, int i) {
        super(activity, 0);
        this.d = false;
        this.g = new SparseArray<>();
        this.a = activity;
        this.h = i;
        if (list != null) {
            for (gv3 gv3Var : list) {
                this.g.put(gv3Var.a, gv3Var);
            }
        }
        j();
    }

    public final void c(List<Item> list) {
        super.addAll(list);
    }

    public final void d(Item item) {
        super.add(item);
    }

    public abstract int e();

    public abstract View f(Item item, View view, int i, int i2, ViewGroup viewGroup);

    public abstract View g(Item item, View view, int i, int i2, ViewGroup viewGroup);

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final int getCount() {
        int count = super.getCount() - e();
        return e() + (((count + r1) - 1) / this.b);
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final Item getItem(int i) {
        return (Item) super.getItem(i);
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final int getItemViewType(int i) {
        return h(super.getItem(i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        LinearLayout linearLayout;
        View view2;
        LinearLayout linearLayout2;
        LinearLayout linearLayout3;
        int itemViewType = getItemViewType(i);
        int iE = e();
        if (i < iE) {
            return g(super.getItem(i), view, i, itemViewType, viewGroup);
        }
        if (view != null) {
            if (this.d) {
                ViewGroup viewGroup2 = (ViewGroup) view;
                view2 = viewGroup2;
                linearLayout2 = (LinearLayout) viewGroup2.getChildAt(0);
                linearLayout3 = (LinearLayout) viewGroup2.getChildAt(1);
            } else {
                linearLayout = (LinearLayout) view;
                view2 = null;
                linearLayout3 = null;
                linearLayout2 = linearLayout;
            }
        } else if (this.d) {
            LinearLayout linearLayout4 = new LinearLayout(this.a);
            linearLayout4.setOrientation(1);
            int i2 = this.c;
            linearLayout4.setPadding(i2, 0, i2, 0);
            linearLayout4.setClickable(true);
            LinearLayout linearLayout5 = new LinearLayout(this.a);
            linearLayout5.setLayoutParams(new AbsListView.LayoutParams(-1, -2));
            linearLayout5.setOrientation(0);
            linearLayout5.setClickable(true);
            linearLayout5.setGravity(this.e);
            LinearLayout linearLayout6 = new LinearLayout(this.a);
            linearLayout6.setLayoutParams(new AbsListView.LayoutParams(-1, -2));
            linearLayout6.setClickable(true);
            linearLayout6.setGravity(this.e);
            linearLayout4.addView(linearLayout5);
            linearLayout4.addView(linearLayout6);
            view2 = linearLayout4;
            linearLayout2 = linearLayout5;
            linearLayout3 = linearLayout6;
        } else {
            linearLayout = new LinearLayout(this.a);
            linearLayout.setLayoutParams(new AbsListView.LayoutParams(-1, -2));
            int i3 = this.c;
            linearLayout.setPadding(i3, 0, i3, 0);
            linearLayout.setOrientation(0);
            linearLayout.setClickable(true);
            linearLayout.setGravity(this.e);
            view2 = null;
            linearLayout3 = null;
            linearLayout2 = linearLayout;
        }
        int i4 = i - iE;
        int i5 = this.b;
        int i6 = (i4 * i5) + iE;
        int iMin = Math.min(i5 + i6, super.getCount()) - 1;
        int i7 = 0;
        while (iMin >= i6) {
            View childAt = linearLayout2.getChildAt(i7);
            int i8 = i7;
            int i9 = iMin;
            View viewG = g(super.getItem(iMin), childAt, iMin, itemViewType, viewGroup);
            viewG.setLayoutParams(this.f);
            if (childAt == null) {
                linearLayout2.addView(viewG, i8);
            }
            i7 = i8 + 1;
            iMin = i9 - 1;
        }
        int i10 = i7;
        linearLayout2.removeViews(i10, linearLayout2.getChildCount() - i10);
        if (this.d) {
            int i11 = this.b;
            int i12 = (i4 * i11) + iE;
            int i13 = 0;
            for (int iMin2 = Math.min(i11 + i12, super.getCount()) - 1; iMin2 >= i12; iMin2--) {
                View childAt2 = linearLayout3.getChildAt(i13);
                View viewF = f(super.getItem(iMin2), childAt2, iMin2, itemViewType, viewGroup);
                viewF.setLayoutParams(this.f);
                if (childAt2 == null) {
                    linearLayout3.addView(viewF, i13);
                }
                i13++;
            }
            linearLayout3.removeViews(i13, linearLayout3.getChildCount() - i13);
        }
        return this.d ? view2 : linearLayout2;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final int getViewTypeCount() {
        return 22;
    }

    public abstract int h(Item item);

    public final List<Item> i() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < getCount(); i++) {
            arrayList.add(super.getItem(i));
        }
        return arrayList;
    }

    public final void j() {
        gv3 gv3Var = this.g.get(this.h);
        if (gv3Var != null) {
            this.b = gv3Var.b;
            this.c = gv3Var.c;
            this.d = gv3Var.d;
            this.e = gv3Var.e;
            this.f = new LinearLayout.LayoutParams(gv3Var.f, -2);
        }
    }

    public final void k() {
        super.clear();
    }

    public final void l(Item item) {
        int position = super.getPosition(item);
        if (position == -1) {
            return;
        }
        super.remove(item);
        super.insert(item, position);
    }

    public final void m(List<gv3> list) {
        this.g.clear();
        if (list != null) {
            for (gv3 gv3Var : list) {
                this.g.put(gv3Var.a, gv3Var);
            }
        }
    }

    @Override // android.widget.ArrayAdapter
    public final void remove(Item item) {
        super.remove(item);
    }
}
