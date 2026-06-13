package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public class bx3 extends lr2 implements Serializable, dx3 {
    public static final String COL_BOOK_ID = "bookId";
    public static final String WISHLIST_CLASS = "Wishlist";
    private int bookId;

    /* JADX WARN: Multi-variable type inference failed */
    public bx3() {
        if (this instanceof nr2) {
            ((nr2) this).a();
        }
    }

    public int getBookId() {
        return realmGet$bookId();
    }

    @Override // defpackage.dx3
    public int realmGet$bookId() {
        return this.bookId;
    }

    @Override // defpackage.dx3
    public void realmSet$bookId(int i) {
        this.bookId = i;
    }

    public void setBookId(int i) {
        realmSet$bookId(i);
    }
}
