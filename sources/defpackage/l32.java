package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class l32 {
    private final int searchId;
    private final String searchType;
    private final String searchValue;

    public l32(int i, String str, String str2) {
        kb.f(str, h43.COL_SEARCH_TYPE);
        kb.f(str2, h43.COL_SEARCH_VALUE);
        this.searchId = i;
        this.searchType = str;
        this.searchValue = str2;
    }

    public static /* synthetic */ l32 copy$default(l32 l32Var, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = l32Var.searchId;
        }
        if ((i2 & 2) != 0) {
            str = l32Var.searchType;
        }
        if ((i2 & 4) != 0) {
            str2 = l32Var.searchValue;
        }
        return l32Var.copy(i, str, str2);
    }

    public final int component1() {
        return this.searchId;
    }

    public final String component2() {
        return this.searchType;
    }

    public final String component3() {
        return this.searchValue;
    }

    public final l32 copy(int i, String str, String str2) {
        kb.f(str, h43.COL_SEARCH_TYPE);
        kb.f(str2, h43.COL_SEARCH_VALUE);
        return new l32(i, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l32)) {
            return false;
        }
        l32 l32Var = (l32) obj;
        return this.searchId == l32Var.searchId && kb.a(this.searchType, l32Var.searchType) && kb.a(this.searchValue, l32Var.searchValue);
    }

    public final int getSearchId() {
        return this.searchId;
    }

    public final String getSearchType() {
        return this.searchType;
    }

    public final String getSearchValue() {
        return this.searchValue;
    }

    public int hashCode() {
        return this.searchValue.hashCode() + i0.a(this.searchType, this.searchId * 31, 31);
    }

    public String toString() {
        StringBuilder sbA = p12.a("MiniSearchItem(searchId=");
        sbA.append(this.searchId);
        sbA.append(", searchType=");
        sbA.append(this.searchType);
        sbA.append(", searchValue=");
        return b7.a(sbA, this.searchValue, ')');
    }
}
