package ir.mservices.mybook.fragments;

import android.widget.ListView;
import butterknife.ButterKnife;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
public class BookMarksFragment$$ViewInjector {
    public static void inject(ButterKnife.Finder finder, BookMarksFragment bookMarksFragment, Object obj) {
        bookMarksFragment.list = (ListView) finder.findOptionalView(obj, R.id.bookMarkFragmentList);
    }

    public static void reset(BookMarksFragment bookMarksFragment) {
        bookMarksFragment.list = null;
    }
}
