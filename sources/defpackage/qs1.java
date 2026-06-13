package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public class qs1 extends lr2 implements Serializable, rs1 {
    public static final String CLASS_NAME = "LibraryUserCategory";
    public static final String COL_BOOKS = "books";
    public static final String COL_ID = "id";
    public static final String COL_TITLE = "title";
    private int bookCount;
    private final wr2<jp> books;
    private int id;
    private boolean isChecked;
    private String title;

    /* JADX WARN: Multi-variable type inference failed */
    public qs1() {
        if (this instanceof nr2) {
            ((nr2) this).a();
        }
        realmSet$books(null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && realmGet$id() == ((qs1) obj).realmGet$id();
    }

    public int getBookCount() {
        return this.bookCount;
    }

    public wr2<jp> getBooks() {
        return realmGet$books();
    }

    public int getId() {
        return realmGet$id();
    }

    public String getTitle() {
        return realmGet$title();
    }

    public boolean isChecked() {
        return this.isChecked;
    }

    public wr2 realmGet$books() {
        return this.books;
    }

    public int realmGet$id() {
        return this.id;
    }

    public String realmGet$title() {
        return this.title;
    }

    public void realmSet$books(wr2 wr2Var) {
        this.books = wr2Var;
    }

    public void realmSet$id(int i) {
        this.id = i;
    }

    public void realmSet$title(String str) {
        this.title = str;
    }

    public void setBookCount(int i) {
        this.bookCount = i;
    }

    public void setChecked(boolean z) {
        this.isChecked = z;
    }

    public void setId(int i) {
        realmSet$id(i);
    }

    public void setTitle(String str) {
        realmSet$title(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public qs1(int i, String str) {
        if (this instanceof nr2) {
            ((nr2) this).a();
        }
        realmSet$books(null);
        realmSet$id(i);
        realmSet$title(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public qs1(int i, String str, boolean z) {
        if (this instanceof nr2) {
            ((nr2) this).a();
        }
        realmSet$books(null);
        realmSet$id(i);
        realmSet$title(str);
        this.isChecked = z;
    }
}
