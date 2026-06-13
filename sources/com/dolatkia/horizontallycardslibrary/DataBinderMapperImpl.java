package com.dolatkia.horizontallycardslibrary;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.dolatkia.horizontallycardslibrary.databinding.ActionbarBindingImpl;
import com.dolatkia.horizontallycardslibrary.databinding.ItemCardBindingImpl;
import com.dolatkia.horizontallycardslibrary.databinding.ItemCardLoadingBindingImpl;
import defpackage.z6;
import ir.mservices.mybook.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends DataBinderMapper {
    private static final SparseIntArray INTERNAL_LAYOUT_ID_LOOKUP;
    private static final int LAYOUT_ACTIONBAR = 1;
    private static final int LAYOUT_ITEMCARD = 2;
    private static final int LAYOUT_ITEMCARDLOADING = 3;

    public static class a {
        public static final SparseArray<String> a;

        static {
            SparseArray<String> sparseArray = new SparseArray<>(2);
            a = sparseArray;
            sparseArray.put(0, "_all");
            sparseArray.put(1, "data");
        }
    }

    public static class b {
        public static final HashMap<String, Integer> a;

        static {
            HashMap<String, Integer> map = new HashMap<>(3);
            a = map;
            map.put("layout/actionbar_0", Integer.valueOf(R.layout.actionbar));
            map.put("layout/item_card_0", Integer.valueOf(R.layout.item_card));
            map.put("layout/item_card_loading_0", Integer.valueOf(R.layout.item_card_loading));
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(3);
        INTERNAL_LAYOUT_ID_LOOKUP = sparseIntArray;
        sparseIntArray.put(R.layout.actionbar, 1);
        sparseIntArray.put(R.layout.item_card, 2);
        sparseIntArray.put(R.layout.item_card_loading, 3);
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new carbon.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        return a.a.get(i);
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = INTERNAL_LAYOUT_ID_LOOKUP.get(i);
        if (i2 <= 0) {
            return null;
        }
        Object tag = view.getTag();
        if (tag == null) {
            throw new RuntimeException("view must have a tag");
        }
        if (i2 == 1) {
            if ("layout/actionbar_0".equals(tag)) {
                return new ActionbarBindingImpl(dataBindingComponent, view);
            }
            throw new IllegalArgumentException(z6.a("The tag for actionbar is invalid. Received: ", tag));
        }
        if (i2 == 2) {
            if ("layout/item_card_0".equals(tag)) {
                return new ItemCardBindingImpl(dataBindingComponent, view);
            }
            throw new IllegalArgumentException(z6.a("The tag for item_card is invalid. Received: ", tag));
        }
        if (i2 != 3) {
            return null;
        }
        if ("layout/item_card_loading_0".equals(tag)) {
            return new ItemCardLoadingBindingImpl(dataBindingComponent, view);
        }
        throw new IllegalArgumentException(z6.a("The tag for item_card_loading is invalid. Received: ", tag));
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        Integer num;
        if (str == null || (num = b.a.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        if (viewArr == null || viewArr.length == 0 || INTERNAL_LAYOUT_ID_LOOKUP.get(i) <= 0 || viewArr[0].getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }
}
