package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class m32 {
    public static final h43 map(l32 l32Var) {
        kb.f(l32Var, "<this>");
        h43 h43Var = new h43();
        h43Var.setSearchId(l32Var.getSearchId());
        h43Var.setSearchType(l32Var.getSearchType());
        h43Var.setSearchValue(l32Var.getSearchValue());
        return h43Var;
    }

    public static final l32 mapToMiniItem(h43 h43Var) {
        kb.f(h43Var, "<this>");
        int searchId = h43Var.getSearchId();
        String searchType = h43Var.getSearchType();
        kb.e(searchType, h43.COL_SEARCH_TYPE);
        String searchValue = h43Var.getSearchValue();
        kb.e(searchValue, h43.COL_SEARCH_VALUE);
        return new l32(searchId, searchType, searchValue);
    }
}
