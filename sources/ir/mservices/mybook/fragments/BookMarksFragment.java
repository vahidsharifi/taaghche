package ir.mservices.mybook.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import butterknife.ButterKnife;
import butterknife.InjectView;
import butterknife.Optional;
import defpackage.da1;
import defpackage.oi3;
import defpackage.zn;
import ir.mservices.mybook.R;
import ir.mservices.mybook.adapters.BookMarkAdapter;

/* JADX INFO: loaded from: classes2.dex */
public class BookMarksFragment extends da1 {
    public oi3 f;
    public BookMarkAdapter g;

    @Optional
    @InjectView(R.id.bookMarkFragmentList)
    public ListView list;

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.g = new BookMarkAdapter(getActivity(), this.f, zn.deserialize(getArguments()));
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_book_mark, viewGroup, false);
        ButterKnife.inject(this, viewInflate);
        this.list.setAdapter((ListAdapter) this.g);
        return viewInflate;
    }
}
