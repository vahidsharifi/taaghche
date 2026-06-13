package defpackage;

import android.content.res.Configuration;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import ir.mservices.mybook.R;
import ir.mservices.mybook.adapters.BookHighlightAdapter;
import ir.mservices.mybook.reader.epub.EpubReaderActivity;
import ir.mservices.presentation.TextView;

/* JADX INFO: loaded from: classes2.dex */
public class ir0 extends fb1 {
    public ListView f;
    public BookHighlightAdapter g;
    public String h;
    public ij3 i;
    public int l;
    public pr0 n;
    public yd2 o;
    public hr0 p;
    public am1<Cdo> q;
    public TextView r;
    public oi3 s;
    public boolean j = true;
    public boolean k = false;
    public boolean m = true;

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        BookHighlightAdapter bookHighlightAdapter = this.g;
        bookHighlightAdapter.d = new int[bookHighlightAdapter.c.length];
        bookHighlightAdapter.notifyDataSetChanged();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        String string = arguments.getString("CURRENT_THEME");
        this.l = arguments.getInt("BOOK_ID");
        this.h = arguments.getString("CURRENT_FONT");
        this.j = arguments.getBoolean("IS_RTL");
        this.k = arguments.getBoolean("USE_TYPEFACE");
        this.i = EpubReaderActivity.V(string);
        this.g = new BookHighlightAdapter(getActivity(), this.s, this.l, this.i, this.k ? Typeface.DEFAULT : a21.a(getActivity(), this.h), this.j, this.q, this.o, this.n, this.p);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_epub_highlight_list_view, viewGroup, false);
        this.f = (ListView) viewInflate.findViewById(R.id.listView);
        this.r = (TextView) viewInflate.findViewById(R.id.note_not_exist);
        if (((he0) this.s.c).u(this.l).length == 0) {
            this.r.setVisibility(0);
        }
        this.f.setAdapter((ListAdapter) this.g);
        if (this.m) {
            this.m = false;
            this.f.setSelection(this.g.l);
        }
        return viewInflate;
    }
}
