package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public class h43 extends lr2 implements l43 {
    public static final String COL_ID = "id";
    public static final String COL_SEARCH_ID = "searchId";
    public static final String COL_SEARCH_TYPE = "searchType";
    public static final String COL_SEARCH_VALUE = "searchValue";
    public static final String SEARCH_INPUT_HISTORY_CLASS = "SearchInputHistory";
    private int id;
    private int searchId;
    private String searchType;
    private String searchValue;

    /* JADX WARN: Multi-variable type inference failed */
    public h43() {
        if (this instanceof nr2) {
            ((nr2) this).a();
        }
    }

    public int getId() {
        return realmGet$id();
    }

    public int getSearchId() {
        return realmGet$searchId();
    }

    public String getSearchType() {
        return realmGet$searchType();
    }

    public String getSearchValue() {
        return realmGet$searchValue();
    }

    @Override // defpackage.l43
    public int realmGet$id() {
        return this.id;
    }

    @Override // defpackage.l43
    public int realmGet$searchId() {
        return this.searchId;
    }

    @Override // defpackage.l43
    public String realmGet$searchType() {
        return this.searchType;
    }

    @Override // defpackage.l43
    public String realmGet$searchValue() {
        return this.searchValue;
    }

    @Override // defpackage.l43
    public void realmSet$id(int i) {
        this.id = i;
    }

    @Override // defpackage.l43
    public void realmSet$searchId(int i) {
        this.searchId = i;
    }

    @Override // defpackage.l43
    public void realmSet$searchType(String str) {
        this.searchType = str;
    }

    @Override // defpackage.l43
    public void realmSet$searchValue(String str) {
        this.searchValue = str;
    }

    public void setId(int i) {
        realmSet$id(i);
    }

    public void setSearchId(int i) {
        realmSet$searchId(i);
    }

    public void setSearchType(String str) {
        realmSet$searchType(str);
    }

    public void setSearchValue(String str) {
        realmSet$searchValue(str);
    }
}
