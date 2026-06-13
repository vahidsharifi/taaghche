package defpackage;

import android.view.View;
import ir.taaghche.features.search.ui.SearchHistoryView;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class e43 extends fp1 implements m41<View, Integer, jq3> {
    public final /* synthetic */ SearchHistoryView a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e43(SearchHistoryView searchHistoryView) {
        super(2);
        this.a = searchHistoryView;
    }

    @Override // defpackage.m41
    /* JADX INFO: renamed from: invoke */
    public final jq3 mo4invoke(View view, Integer num) {
        m41<View, jp, jq3> onBookHistoryItemClickListener;
        View view2 = view;
        int iIntValue = num.intValue();
        kb.f(view2, "v");
        List<jp> bookItems = this.a.getBookItems();
        if (bookItems != null && (onBookHistoryItemClickListener = this.a.getOnBookHistoryItemClickListener()) != null) {
            onBookHistoryItemClickListener.mo4invoke(view2, bookItems.get(iIntValue));
        }
        return jq3.a;
    }
}
