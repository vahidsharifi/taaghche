package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class ho {
    private jp[] books;
    public int booksType;
    public boolean changeViewTypeAbility;
    public int currentSpinnerPosition;
    private ArrayList<md3> spinnerItems;
    private boolean tabSeparated;

    public jp[] getBooks() {
        if (this.books == null) {
            this.books = new jp[0];
        }
        return this.books;
    }

    public ArrayList<md3> getSpinnerItems() {
        if (this.spinnerItems == null) {
            this.spinnerItems = new ArrayList<>();
        }
        return this.spinnerItems;
    }

    public boolean isTabSeparated() {
        return this.tabSeparated;
    }
}
