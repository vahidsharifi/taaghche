package ir.mservices.presentation;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import defpackage.z6;
import ir.mservices.mybook.R;
import ir.mservices.presentation.databinding.DialogCancelableBindingImpl;
import ir.mservices.presentation.databinding.DialogMsgBindingImpl;
import ir.mservices.presentation.databinding.FragmentInnerPageNoConnectionBindingImpl;
import ir.mservices.presentation.databinding.FragmentInnerPageNoConnectionBindingLandImpl;
import ir.mservices.presentation.databinding.NoConnectionLayoutBindingImpl;
import ir.mservices.presentation.databinding.NoConnectionLayoutBindingLandImpl;
import ir.mservices.presentation.databinding.NoItemPaginationBindingImpl;
import ir.mservices.presentation.databinding.NoItemPaginationBindingLandImpl;
import ir.mservices.presentation.databinding.NoItemPaginationBindingSw600dpImpl;
import ir.mservices.presentation.databinding.NoItemPaginationBindingSw720dpImpl;
import ir.mservices.presentation.databinding.RowLoadingBigDarkBindingImpl;
import ir.mservices.presentation.databinding.RowLoadingBigLightBindingImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class DataBinderMapperImpl extends DataBinderMapper {
    private static final SparseIntArray INTERNAL_LAYOUT_ID_LOOKUP;
    private static final int LAYOUT_DIALOGCANCELABLE = 1;
    private static final int LAYOUT_DIALOGMSG = 2;
    private static final int LAYOUT_FRAGMENTINNERPAGENOCONNECTION = 3;
    private static final int LAYOUT_NOCONNECTIONLAYOUT = 4;
    private static final int LAYOUT_NOITEMPAGINATION = 5;
    private static final int LAYOUT_ROWLOADINGBIGDARK = 6;
    private static final int LAYOUT_ROWLOADINGBIGLIGHT = 7;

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
            HashMap<String, Integer> map = new HashMap<>(12);
            a = map;
            map.put("layout/dialog_cancelable_0", Integer.valueOf(R.layout.dialog_cancelable));
            map.put("layout/dialog_msg_0", Integer.valueOf(R.layout.dialog_msg));
            Integer numValueOf = Integer.valueOf(R.layout.fragment_inner_page_no_connection);
            map.put("layout-land/fragment_inner_page_no_connection_0", numValueOf);
            map.put("layout/fragment_inner_page_no_connection_0", numValueOf);
            Integer numValueOf2 = Integer.valueOf(R.layout.no_connection_layout);
            map.put("layout-land/no_connection_layout_0", numValueOf2);
            map.put("layout/no_connection_layout_0", numValueOf2);
            Integer numValueOf3 = Integer.valueOf(R.layout.no_item_pagination);
            map.put("layout-sw600dp/no_item_pagination_0", numValueOf3);
            map.put("layout-sw720dp/no_item_pagination_0", numValueOf3);
            map.put("layout/no_item_pagination_0", numValueOf3);
            map.put("layout-land/no_item_pagination_0", numValueOf3);
            map.put("layout/row_loading_big_dark_0", Integer.valueOf(R.layout.row_loading_big_dark));
            map.put("layout/row_loading_big_light_0", Integer.valueOf(R.layout.row_loading_big_light));
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(7);
        INTERNAL_LAYOUT_ID_LOOKUP = sparseIntArray;
        sparseIntArray.put(R.layout.dialog_cancelable, 1);
        sparseIntArray.put(R.layout.dialog_msg, 2);
        sparseIntArray.put(R.layout.fragment_inner_page_no_connection, 3);
        sparseIntArray.put(R.layout.no_connection_layout, 4);
        sparseIntArray.put(R.layout.no_item_pagination, 5);
        sparseIntArray.put(R.layout.row_loading_big_dark, 6);
        sparseIntArray.put(R.layout.row_loading_big_light, 7);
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
        switch (i2) {
            case 1:
                if ("layout/dialog_cancelable_0".equals(tag)) {
                    return new DialogCancelableBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException(z6.a("The tag for dialog_cancelable is invalid. Received: ", tag));
            case 2:
                if ("layout/dialog_msg_0".equals(tag)) {
                    return new DialogMsgBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException(z6.a("The tag for dialog_msg is invalid. Received: ", tag));
            case 3:
                if ("layout-land/fragment_inner_page_no_connection_0".equals(tag)) {
                    return new FragmentInnerPageNoConnectionBindingLandImpl(dataBindingComponent, view);
                }
                if ("layout/fragment_inner_page_no_connection_0".equals(tag)) {
                    return new FragmentInnerPageNoConnectionBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException(z6.a("The tag for fragment_inner_page_no_connection is invalid. Received: ", tag));
            case 4:
                if ("layout-land/no_connection_layout_0".equals(tag)) {
                    return new NoConnectionLayoutBindingLandImpl(dataBindingComponent, view);
                }
                if ("layout/no_connection_layout_0".equals(tag)) {
                    return new NoConnectionLayoutBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException(z6.a("The tag for no_connection_layout is invalid. Received: ", tag));
            case 5:
                if ("layout-sw600dp/no_item_pagination_0".equals(tag)) {
                    return new NoItemPaginationBindingSw600dpImpl(dataBindingComponent, view);
                }
                if ("layout-sw720dp/no_item_pagination_0".equals(tag)) {
                    return new NoItemPaginationBindingSw720dpImpl(dataBindingComponent, view);
                }
                if ("layout/no_item_pagination_0".equals(tag)) {
                    return new NoItemPaginationBindingImpl(dataBindingComponent, view);
                }
                if ("layout-land/no_item_pagination_0".equals(tag)) {
                    return new NoItemPaginationBindingLandImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException(z6.a("The tag for no_item_pagination is invalid. Received: ", tag));
            case 6:
                if ("layout/row_loading_big_dark_0".equals(tag)) {
                    return new RowLoadingBigDarkBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException(z6.a("The tag for row_loading_big_dark is invalid. Received: ", tag));
            case 7:
                if ("layout/row_loading_big_light_0".equals(tag)) {
                    return new RowLoadingBigLightBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException(z6.a("The tag for row_loading_big_light is invalid. Received: ", tag));
            default:
                return null;
        }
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
