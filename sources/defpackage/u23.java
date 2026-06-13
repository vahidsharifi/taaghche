package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public class u23 extends lr2 implements w23 {
    public static final String COL_BOOK = "book";
    public static final String COL_BOOK_ID = "bookId";
    public static final String COL_ID = "id";
    public static final String SEARCH_BOOK_HISTORY_CLASS = "SearchBookHistory";
    private jp book;
    private int bookId;
    private int id;

    /* JADX WARN: Multi-variable type inference failed */
    public u23() {
        if (this instanceof nr2) {
            ((nr2) this).a();
        }
    }

    public jp getBook() {
        return realmGet$book();
    }

    public int getBookId() {
        return realmGet$bookId();
    }

    public int getId() {
        return realmGet$id();
    }

    public jp realmGet$book() {
        return this.book;
    }

    public int realmGet$bookId() {
        return this.bookId;
    }

    public int realmGet$id() {
        return this.id;
    }

    public void realmSet$book(jp jpVar) {
        this.book = jpVar;
    }

    public void realmSet$bookId(int i) {
        this.bookId = i;
    }

    public void realmSet$id(int i) {
        this.id = i;
    }

    public void setBook(jp jpVar) {
        realmSet$book(jpVar);
    }

    public void setBookId(int i) {
        realmSet$bookId(i);
    }

    public void setId(int i) {
        realmSet$id(i);
    }
}
