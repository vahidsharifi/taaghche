package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class em1 {
    public int bookId;

    public em1() {
    }

    public static Integer[] getBookIds(List<em1> list) {
        int size = list.size();
        Integer[] numArr = new Integer[size];
        for (int i = 0; i < size; i++) {
            numArr[i] = Integer.valueOf(list.get(i).bookId);
        }
        return numArr;
    }

    public em1(int i) {
        this.bookId = i;
    }
}
