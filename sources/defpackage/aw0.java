package defpackage;

import android.database.DataSetObserver;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import defpackage.zl0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class aw0 extends BaseAdapter implements ff3 {
    public final ff3 a;
    public cq4 b = new cq4(2);
    public zl0<Integer, View> c = new zl0<>();
    public List<Long> d = new ArrayList();

    public aw0(ff3 ff3Var) {
        this.a = ff3Var;
    }

    @Override // defpackage.ff3
    public final View a(int i, View view, ViewGroup viewGroup) {
        return this.a.a(i, view, viewGroup);
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public final boolean areAllItemsEnabled() {
        return this.a.areAllItemsEnabled();
    }

    @Override // defpackage.ff3
    public final long b(int i) {
        return this.a.b(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return this.a.getCount();
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i) {
        return this.a.getItem(i);
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return this.a.getItemId(i);
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final int getItemViewType(int i) {
        return this.a.getItemViewType(i);
    }

    /* JADX WARN: Type inference failed for: r8v5, types: [java.util.ArrayList, java.util.List<java.lang.Long>] */
    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        boolean z;
        View view2 = this.a.getView(i, view, viewGroup);
        cq4 cq4Var = this.b;
        Long lValueOf = Long.valueOf(getItemId(i));
        if (((HashMap) cq4Var.a).get(view2) != null) {
            ((HashMap) cq4Var.b).remove(((HashMap) cq4Var.a).get(view2));
        }
        ((HashMap) cq4Var.a).remove(view2);
        if (((HashMap) cq4Var.b).get(lValueOf) != null) {
            ((HashMap) cq4Var.a).remove(((HashMap) cq4Var.b).get(lValueOf));
        }
        ((HashMap) cq4Var.b).remove(lValueOf);
        ((HashMap) cq4Var.a).put(view2, lValueOf);
        ((HashMap) cq4Var.b).put(lValueOf, view2);
        zl0<Integer, View> zl0Var = this.c;
        Integer numValueOf = Integer.valueOf((int) b(i));
        ((zl0.a) zl0Var.a).getClass();
        if (zl0Var.b.get(numValueOf) == null) {
            zl0Var.b.put(numValueOf, new ArrayList());
        }
        LinkedHashMap<Object, Integer> linkedHashMap = zl0Var.c;
        ((zl0.a) zl0Var.a).getClass();
        Integer num = linkedHashMap.get(view2);
        if (num != null) {
            LinkedHashMap<Object, List<View>> linkedHashMap2 = zl0Var.b;
            ((zl0.a) zl0Var.a).getClass();
            linkedHashMap2.get(num).remove(view2);
        }
        LinkedHashMap<Object, Integer> linkedHashMap3 = zl0Var.c;
        ((zl0.a) zl0Var.a).getClass();
        linkedHashMap3.put(view2, numValueOf);
        LinkedHashMap<Object, List<View>> linkedHashMap4 = zl0Var.b;
        ((zl0.a) zl0Var.a).getClass();
        Iterator<View> it = linkedHashMap4.get(numValueOf).iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            View next = it.next();
            ((zl0.a) zl0Var.a).getClass();
            ((zl0.a) zl0Var.a).getClass();
            if (next.equals(view2)) {
                z = true;
                break;
            }
        }
        if (!z) {
            LinkedHashMap<Object, List<View>> linkedHashMap5 = zl0Var.b;
            ((zl0.a) zl0Var.a).getClass();
            linkedHashMap5.get(numValueOf).add(view2);
        }
        if (this.d.contains(Long.valueOf(b(i)))) {
            view2.setVisibility(8);
        } else {
            view2.setVisibility(0);
        }
        return view2;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final int getViewTypeCount() {
        return this.a.getViewTypeCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final boolean hasStableIds() {
        return this.a.hasStableIds();
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final boolean isEmpty() {
        return this.a.isEmpty();
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public final boolean isEnabled(int i) {
        return this.a.isEnabled(i);
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final void registerDataSetObserver(DataSetObserver dataSetObserver) {
        this.a.registerDataSetObserver(dataSetObserver);
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
        this.a.unregisterDataSetObserver(dataSetObserver);
    }
}
