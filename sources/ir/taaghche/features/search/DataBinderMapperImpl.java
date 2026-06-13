package ir.taaghche.features.search;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import defpackage.ad0;
import defpackage.z6;
import ir.mservices.mybook.R;
import ir.taaghche.features.search.databinding.DialogFragmentClearSearchHistoryBindingImpl;
import ir.taaghche.features.search.databinding.DialogFragmentSearchViewBindingImpl;
import ir.taaghche.features.search.databinding.FragmentSearchBindingImpl;
import ir.taaghche.features.search.databinding.ItemCategoriesErrorBindingImpl;
import ir.taaghche.features.search.databinding.ItemDefaultSearchBindingImpl;
import ir.taaghche.features.search.databinding.ItemQuickLinksBindingImpl;
import ir.taaghche.features.search.databinding.ItemQuickLinksShimmerBindingImpl;
import ir.taaghche.features.search.databinding.ItemSearchCategoryBindingImpl;
import ir.taaghche.features.search.databinding.ItemSearchCategoryShimmerBindingImpl;
import ir.taaghche.features.search.databinding.ItemSearchHeaderBindingImpl;
import ir.taaghche.features.search.databinding.ItemSearchInputBindingImpl;
import ir.taaghche.features.search.databinding.ItemSearchSuggestionBindingImpl;
import ir.taaghche.features.search.databinding.ItemSearchSuggestionShimmerBindingImpl;
import ir.taaghche.features.search.databinding.ItemSearchValueBindingImpl;
import ir.taaghche.features.search.databinding.ItemTextBindingImpl;
import ir.taaghche.features.search.databinding.SearchPageBindingImpl;
import ir.taaghche.features.search.databinding.SearchResultBindingImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DataBinderMapperImpl extends DataBinderMapper {
    private static final SparseIntArray INTERNAL_LAYOUT_ID_LOOKUP;
    private static final int LAYOUT_DIALOGFRAGMENTCLEARSEARCHHISTORY = 1;
    private static final int LAYOUT_DIALOGFRAGMENTSEARCHVIEW = 2;
    private static final int LAYOUT_FRAGMENTSEARCH = 3;
    private static final int LAYOUT_ITEMCATEGORIESERROR = 4;
    private static final int LAYOUT_ITEMDEFAULTSEARCH = 5;
    private static final int LAYOUT_ITEMQUICKLINKS = 6;
    private static final int LAYOUT_ITEMQUICKLINKSSHIMMER = 7;
    private static final int LAYOUT_ITEMSEARCHCATEGORY = 8;
    private static final int LAYOUT_ITEMSEARCHCATEGORYSHIMMER = 9;
    private static final int LAYOUT_ITEMSEARCHHEADER = 10;
    private static final int LAYOUT_ITEMSEARCHINPUT = 11;
    private static final int LAYOUT_ITEMSEARCHSUGGESTION = 12;
    private static final int LAYOUT_ITEMSEARCHSUGGESTIONSHIMMER = 13;
    private static final int LAYOUT_ITEMSEARCHVALUE = 14;
    private static final int LAYOUT_ITEMTEXT = 15;
    private static final int LAYOUT_SEARCHPAGE = 16;
    private static final int LAYOUT_SEARCHRESULT = 17;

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
            HashMap<String, Integer> map = new HashMap<>(17);
            a = map;
            ad0.e(R.layout.dialog_fragment_clear_search_history, map, "layout/dialog_fragment_clear_search_history_0", R.layout.dialog_fragment_search_view, "layout/dialog_fragment_search_view_0", R.layout.fragment_search, "layout/fragment_search_0", R.layout.item_categories_error, "layout/item_categories_error_0");
            ad0.e(R.layout.item_default_search, map, "layout/item_default_search_0", R.layout.item_quick_links, "layout/item_quick_links_0", R.layout.item_quick_links_shimmer, "layout/item_quick_links_shimmer_0", R.layout.item_search_category, "layout/item_search_category_0");
            ad0.e(R.layout.item_search_category_shimmer, map, "layout/item_search_category_shimmer_0", R.layout.item_search_header, "layout/item_search_header_0", R.layout.item_search_input, "layout/item_search_input_0", R.layout.item_search_suggestion, "layout/item_search_suggestion_0");
            ad0.e(R.layout.item_search_suggestion_shimmer, map, "layout/item_search_suggestion_shimmer_0", R.layout.item_search_value, "layout/item_search_value_0", R.layout.item_text, "layout/item_text_0", R.layout.search_page, "layout/search_page_0");
            map.put("layout/search_result_0", Integer.valueOf(R.layout.search_result));
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(17);
        INTERNAL_LAYOUT_ID_LOOKUP = sparseIntArray;
        sparseIntArray.put(R.layout.dialog_fragment_clear_search_history, 1);
        sparseIntArray.put(R.layout.dialog_fragment_search_view, 2);
        sparseIntArray.put(R.layout.fragment_search, 3);
        sparseIntArray.put(R.layout.item_categories_error, 4);
        sparseIntArray.put(R.layout.item_default_search, 5);
        sparseIntArray.put(R.layout.item_quick_links, 6);
        sparseIntArray.put(R.layout.item_quick_links_shimmer, 7);
        sparseIntArray.put(R.layout.item_search_category, 8);
        sparseIntArray.put(R.layout.item_search_category_shimmer, 9);
        sparseIntArray.put(R.layout.item_search_header, 10);
        sparseIntArray.put(R.layout.item_search_input, 11);
        sparseIntArray.put(R.layout.item_search_suggestion, 12);
        sparseIntArray.put(R.layout.item_search_suggestion_shimmer, 13);
        sparseIntArray.put(R.layout.item_search_value, 14);
        sparseIntArray.put(R.layout.item_text, 15);
        sparseIntArray.put(R.layout.search_page, 16);
        sparseIntArray.put(R.layout.search_result, 17);
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new carbon.DataBinderMapperImpl());
        arrayList.add(new ir.mservices.presentation.DataBinderMapperImpl());
        arrayList.add(new ir.taaghche.generics.DataBinderMapperImpl());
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
                if ("layout/dialog_fragment_clear_search_history_0".equals(tag)) {
                    return new DialogFragmentClearSearchHistoryBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException(z6.a("The tag for dialog_fragment_clear_search_history is invalid. Received: ", tag));
            case 2:
                if ("layout/dialog_fragment_search_view_0".equals(tag)) {
                    return new DialogFragmentSearchViewBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException(z6.a("The tag for dialog_fragment_search_view is invalid. Received: ", tag));
            case 3:
                if ("layout/fragment_search_0".equals(tag)) {
                    return new FragmentSearchBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException(z6.a("The tag for fragment_search is invalid. Received: ", tag));
            case 4:
                if ("layout/item_categories_error_0".equals(tag)) {
                    return new ItemCategoriesErrorBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException(z6.a("The tag for item_categories_error is invalid. Received: ", tag));
            case 5:
                if ("layout/item_default_search_0".equals(tag)) {
                    return new ItemDefaultSearchBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException(z6.a("The tag for item_default_search is invalid. Received: ", tag));
            case 6:
                if ("layout/item_quick_links_0".equals(tag)) {
                    return new ItemQuickLinksBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException(z6.a("The tag for item_quick_links is invalid. Received: ", tag));
            case 7:
                if ("layout/item_quick_links_shimmer_0".equals(tag)) {
                    return new ItemQuickLinksShimmerBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException(z6.a("The tag for item_quick_links_shimmer is invalid. Received: ", tag));
            case 8:
                if ("layout/item_search_category_0".equals(tag)) {
                    return new ItemSearchCategoryBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException(z6.a("The tag for item_search_category is invalid. Received: ", tag));
            case 9:
                if ("layout/item_search_category_shimmer_0".equals(tag)) {
                    return new ItemSearchCategoryShimmerBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException(z6.a("The tag for item_search_category_shimmer is invalid. Received: ", tag));
            case 10:
                if ("layout/item_search_header_0".equals(tag)) {
                    return new ItemSearchHeaderBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException(z6.a("The tag for item_search_header is invalid. Received: ", tag));
            case 11:
                if ("layout/item_search_input_0".equals(tag)) {
                    return new ItemSearchInputBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException(z6.a("The tag for item_search_input is invalid. Received: ", tag));
            case 12:
                if ("layout/item_search_suggestion_0".equals(tag)) {
                    return new ItemSearchSuggestionBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException(z6.a("The tag for item_search_suggestion is invalid. Received: ", tag));
            case 13:
                if ("layout/item_search_suggestion_shimmer_0".equals(tag)) {
                    return new ItemSearchSuggestionShimmerBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException(z6.a("The tag for item_search_suggestion_shimmer is invalid. Received: ", tag));
            case 14:
                if ("layout/item_search_value_0".equals(tag)) {
                    return new ItemSearchValueBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException(z6.a("The tag for item_search_value is invalid. Received: ", tag));
            case 15:
                if ("layout/item_text_0".equals(tag)) {
                    return new ItemTextBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException(z6.a("The tag for item_text is invalid. Received: ", tag));
            case 16:
                if ("layout/search_page_0".equals(tag)) {
                    return new SearchPageBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException(z6.a("The tag for search_page is invalid. Received: ", tag));
            case 17:
                if ("layout/search_result_0".equals(tag)) {
                    return new SearchResultBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException(z6.a("The tag for search_result is invalid. Received: ", tag));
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
