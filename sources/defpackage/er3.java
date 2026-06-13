package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class er3 extends fk2 {
    private int bookId;
    private List<Integer> shelves;

    public er3() {
        super("", false, false);
    }

    public int getBookId() {
        return this.bookId;
    }

    public List<Integer> getShelves() {
        return this.shelves;
    }

    public er3(int i, List<Integer> list) {
        super("", false, false);
        this.bookId = i;
        this.shelves = list;
    }
}
