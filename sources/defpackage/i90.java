package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class i90 {
    public static final int TYPE_GENERAL = 2;
    public static final int TYPE_HEADER = 0;
    public static final int TYPE_SINGLE_BOOK = 1;
    private jp[] books;
    public String content;
    public boolean isCollapsed = true;
    public String isHtml;
    public int type;

    public jp[] getBooks() {
        if (this.books == null) {
            this.books = new jp[0];
        }
        return this.books;
    }
}
