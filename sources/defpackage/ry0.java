package defpackage;

import android.content.Context;
import ir.mservices.mybook.R;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class ry0 implements Serializable {
    public static final int AUDIO_TYPE = 1;
    public static final int FILTER_AUTHOR = 2;
    public static final int FILTER_BOOK_TYPE = 21;
    public static final int FILTER_CATEGORY = 1;
    public static final int FILTER_COLLECTION = 20;
    public static final int FILTER_CUSTOM = 9;
    public static final int FILTER_LABEL = 4;
    public static final int FILTER_OWNER = 11;
    public static final int FILTER_PRICE = 6;
    public static final int FILTER_PUBLISHER = 3;
    public static final int FILTER_SUBSCRIPTION = 17;
    public static final int FILTER_TARGET = 50;
    public static final int TEXT_TYPE = 0;
    private static final long serialVersionUID = 189346576546528L;
    public ArrayList<qy0> list;
    public String refId;

    public ry0() {
        this.list = new ArrayList<>(0);
    }

    public void addAll(ry0 ry0Var) {
        ArrayList<qy0> arrayList;
        if (ry0Var == null || (arrayList = ry0Var.list) == null || arrayList.size() == 0) {
            return;
        }
        this.list.addAll(ry0Var.list);
    }

    public boolean addItem(int i, int i2, String str) {
        return this.list.add(new qy0(i, i2, str));
    }

    public String getFilterTag(int i, Context context) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 6 ? i != 9 ? i != 11 ? i != 17 ? i != 50 ? i != 20 ? i != 21 ? context.getResources().getString(R.string.filter_unkown) : context.getResources().getString(R.string.filter_book_type) : context.getResources().getString(R.string.filter_collection) : context.getResources().getString(R.string.filter_target) : context.getResources().getString(R.string.filter_store_subscription) : context.getResources().getString(R.string.filter_owner) : context.getResources().getString(R.string.filter_unkown) : context.getResources().getString(R.string.filter_price) : context.getResources().getString(R.string.filter_label) : context.getResources().getString(R.string.filter_publisher) : context.getResources().getString(R.string.filter_athor) : context.getResources().getString(R.string.filter_category);
    }

    public String getFiltersString() {
        String strA = "";
        for (qy0 qy0Var : this.list) {
            String str = qy0Var.tag;
            if (str != null && !str.equals("")) {
                strA = h0.a(p12.a(strA), qy0Var.tag, " / ");
            }
        }
        return strA.equalsIgnoreCase("") ? "" : strA.substring(0, strA.length() - 3);
    }

    public boolean isFilterAvailable(int i) {
        ArrayList<qy0> arrayList = this.list;
        if (arrayList != null) {
            Iterator<qy0> it = arrayList.iterator();
            if (it.hasNext() && it.next().type == i) {
                return true;
            }
        }
        return false;
    }

    public ry0(ArrayList<qy0> arrayList) {
        new ArrayList(0);
        this.list = arrayList;
    }

    public ry0(qy0 qy0Var) {
        this.list = new ArrayList<>(0);
        addItem(qy0Var.type, qy0Var.value, qy0Var.tag);
    }
}
