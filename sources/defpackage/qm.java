package defpackage;

import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
public final class qm {
    public static final int BOOK_LAYOUT_CLASSIC = 1;
    public static final int BOOK_LAYOUT_FEATURED = 3;
    public static final int BOOK_LAYOUT_RANKED = 4;
    public static final int BOOK_LAYOUT_SHORT_ROW = 6;
    public static final int BOOK_LAYOUT_TOW_ROW = 2;
    public static final int BOOK_LAYOUT_VITRIN = 5;
    private jp[] books;
    public boolean hasOffInFirstRow;
    public boolean hasOffInSecondRow;
    public boolean hasTextbook;
    public boolean hasTextbookInSecondRow;
    public int layout;
    public qd2 overlayContentConfig;
    private String[] rankTitles;
    public Parcelable scrollValue;
    private jp[] secondRowbooks;
    public boolean showPrice;
    public boolean showTitle;

    public jp[] getBooks() {
        if (this.books == null) {
            this.books = new jp[0];
        }
        return this.books;
    }

    public String[] getRankTitles() {
        if (this.rankTitles == null) {
            this.rankTitles = new String[0];
        }
        return this.rankTitles;
    }

    public jp[] getSecondRowbooks() {
        if (this.secondRowbooks == null) {
            this.secondRowbooks = new jp[0];
        }
        return this.secondRowbooks;
    }

    public void handleSecondRowBooks() {
        jp[] jpVarArr = this.books;
        if (jpVarArr == null || this.layout != 2 || this.secondRowbooks != null) {
            return;
        }
        this.secondRowbooks = new jp[jpVarArr.length / 2];
        jp[] jpVarArr2 = new jp[jpVarArr.length - (jpVarArr.length / 2)];
        int i = 0;
        while (true) {
            jp[] jpVarArr3 = this.books;
            if (i >= jpVarArr3.length) {
                this.books = jpVarArr2;
                return;
            }
            if (i % 2 == 1) {
                this.secondRowbooks[i / 2] = jpVarArr3[i];
            } else {
                jpVarArr2[i / 2] = jpVarArr3[i];
            }
            i++;
        }
    }
}
