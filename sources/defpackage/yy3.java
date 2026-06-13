package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class yy3 {
    private ho bookList;
    private ArrayList<iq> boxes;
    public boolean hasMore;
    public String nextOffset;
    public String title;

    public ho getBookList() {
        if (this.bookList == null) {
            this.bookList = new ho();
        }
        return this.bookList;
    }

    public ArrayList<iq> getBoxes() {
        if (this.boxes == null) {
            this.boxes = new ArrayList<>();
        }
        return this.boxes;
    }
}
