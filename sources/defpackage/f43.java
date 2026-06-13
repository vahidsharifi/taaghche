package defpackage;

import android.view.View;
import ir.mservices.mybook.core.MainActivity;
import ir.taaghche.features.search.ui.SearchHistoryView;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f43 extends z41 implements m41<View, Integer, jq3> {
    public f43(Object obj) {
        super(2, obj, SearchHistoryView.class, "configOnSuggestionClickListener", "configOnSuggestionClickListener(Landroid/view/View;I)V");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.m41
    /* JADX INFO: renamed from: invoke */
    public final jq3 mo4invoke(View view, Integer num) {
        b33 b33Var;
        b33 b33Var2;
        View view2 = view;
        int iIntValue = num.intValue();
        kb.f(view2, "p0");
        SearchHistoryView searchHistoryView = (SearchHistoryView) this.b;
        y31<? super View, jq3> y31Var = searchHistoryView.o;
        if (y31Var != null) {
            y31Var.invoke(view2);
        }
        if (wv2.m()) {
            List<l32> list = searchHistoryView.q;
            if (!(list == null || list.isEmpty())) {
                List<l32> list2 = searchHistoryView.q;
                kb.c(list2);
                l32 l32Var = list2.get(iIntValue);
                int searchId = l32Var.getSearchId();
                String searchValue = l32Var.getSearchValue();
                String searchType = l32Var.getSearchType();
                switch (searchType.hashCode()) {
                    case -2103341121:
                        if (searchType.equals(n43.AUDIO_BOOK_TYPE) && (b33Var = searchHistoryView.r) != null) {
                            ((MainActivity) b33Var).J0(searchId, null, 0);
                        }
                        break;
                    case -843595300:
                        if (searchType.equals(n43.PUBLISHER_TYPE)) {
                            searchHistoryView.d(searchHistoryView.a(3, searchId, searchValue));
                        }
                        break;
                    case 2076425:
                        if (searchType.equals(n43.BOOK_TYPE) && (b33Var2 = searchHistoryView.r) != null) {
                            ((MainActivity) b33Var2).J0(searchId, null, 0);
                        }
                        break;
                    case 73174740:
                        if (searchType.equals(n43.LABEL_TYPE)) {
                            searchHistoryView.d(searchHistoryView.a(4, searchId, searchValue));
                        }
                        break;
                    case 115155230:
                        if (searchType.equals(n43.CATEGORY_TYPE)) {
                            searchHistoryView.d(searchHistoryView.a(1, searchId, searchValue));
                        }
                        break;
                    case 1972506027:
                        if (searchType.equals(n43.AUTHOR_TYPE)) {
                            searchHistoryView.d(searchHistoryView.a(2, searchId, searchValue));
                        }
                        break;
                }
            }
        }
        return jq3.a;
    }
}
