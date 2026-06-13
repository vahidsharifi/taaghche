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
import ir.mservices.mybook.reader.epub.EpubReaderActivity;
import ir.mservices.mybook.reader.epub.ui.TOCAdapter;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class rs0 extends kb1 {
    public ListView f;
    public TOCAdapter g;
    public qs0 h;
    public String i;
    public ij3 j;
    public boolean k = true;
    public boolean l = false;
    public boolean m = true;
    public am1<qs0> n;
    public pr0 o;

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TOCAdapter tOCAdapter = this.g;
        Iterator<qs0> it = tOCAdapter.b.iterator();
        while (it.hasNext()) {
            tOCAdapter.h(it.next());
        }
        tOCAdapter.notifyDataSetChanged();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        String string = arguments.getString("CURRENT_THEME");
        this.i = arguments.getString("CURRENT_FONT");
        this.k = arguments.getBoolean("IS_RTL");
        this.l = arguments.getBoolean("USE_TYPEFACE");
        this.j = EpubReaderActivity.V(string);
        this.g = new TOCAdapter(getActivity(), fm1.A.f, this.h, this.l ? Typeface.DEFAULT : a21.a(getActivity(), this.i), this.n, this.o, this.j, this.k);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_list_view, viewGroup, false);
        ListView listView = (ListView) viewInflate.findViewById(R.id.listView);
        this.f = listView;
        listView.setAdapter((ListAdapter) this.g);
        if (this.m) {
            this.m = false;
            this.f.setSelection(this.g.f());
        }
        return viewInflate;
    }
}
