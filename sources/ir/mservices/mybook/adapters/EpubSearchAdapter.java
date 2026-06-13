package ir.mservices.mybook.adapters;

import android.content.Context;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import butterknife.ButterKnife;
import butterknife.InjectView;
import butterknife.Optional;
import defpackage.ak2;
import defpackage.am1;
import defpackage.ff3;
import defpackage.fm1;
import defpackage.fr0;
import defpackage.ij3;
import defpackage.ma0;
import defpackage.pr0;
import defpackage.qk2;
import defpackage.qs0;
import defpackage.tf3;
import ir.mservices.mybook.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class EpubSearchAdapter extends BaseAdapter implements ff3, Filterable {
    public LayoutInflater a;
    public Context b;
    public ij3 e;
    public Typeface f;
    public pr0 g;
    public am1<fr0.a> h;
    public boolean i;
    public List<fr0.a> c = new ArrayList();
    public List<fr0.a> d = new ArrayList();
    public b j = new b();

    public class SearchHeaderViewHolder {

        @Optional
        @InjectView(R.id.txtSearchHeader)
        public TextView txtName;

        public SearchHeaderViewHolder(EpubSearchAdapter epubSearchAdapter, View view) {
            ButterKnife.inject(this, view);
            this.txtName.setTypeface(epubSearchAdapter.f);
            this.txtName.setTextColor(epubSearchAdapter.e.b(view.getContext()));
            this.txtName.setBackgroundColor(qk2.t(epubSearchAdapter.e.k(view.getContext())) ? qk2.w(epubSearchAdapter.e.k(view.getContext()), 1.45f) : qk2.w(epubSearchAdapter.e.k(view.getContext()), 0.85f));
        }
    }

    public class SearchItemViewHolder {

        @Optional
        @InjectView(R.id.divider)
        public View divider;

        @Optional
        @InjectView(R.id.txtSearchValue)
        public TextView txtName;

        @Optional
        @InjectView(R.id.txtSearchPageNo)
        public TextView txtPageNo;

        public SearchItemViewHolder(EpubSearchAdapter epubSearchAdapter, View view) {
            ButterKnife.inject(this, view);
            view.setBackgroundColor(epubSearchAdapter.e.k(epubSearchAdapter.b));
            view.setBackgroundDrawable(epubSearchAdapter.e.M(epubSearchAdapter.b));
            this.txtName.setTypeface(epubSearchAdapter.f);
            this.txtPageNo.setTypeface(epubSearchAdapter.f);
            this.txtName.setTextColor(epubSearchAdapter.e.n());
            this.txtPageNo.setTextColor(epubSearchAdapter.e.b(epubSearchAdapter.b));
            this.divider.setBackgroundColor(epubSearchAdapter.e.R(epubSearchAdapter.b));
        }
    }

    public class a implements View.OnClickListener {
        public final /* synthetic */ fr0.a a;

        public a(fr0.a aVar) {
            this.a = aVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            EpubSearchAdapter.this.h.a(this.a);
        }
    }

    public class b extends Filter {
        public b() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:34:0x0100  */
        /* JADX WARN: Removed duplicated region for block: B:59:0x0193  */
        /* JADX WARN: Removed duplicated region for block: B:62:0x019b  */
        /* JADX WARN: Removed duplicated region for block: B:64:0x019e  */
        /* JADX WARN: Removed duplicated region for block: B:65:0x01a8  */
        /* JADX WARN: Type inference failed for: r2v2, types: [java.util.ArrayList] */
        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // android.widget.Filter
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final android.widget.Filter.FilterResults performFiltering(java.lang.CharSequence r22) {
            /*
                Method dump skipped, instruction units count: 632
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: ir.mservices.mybook.adapters.EpubSearchAdapter.b.performFiltering(java.lang.CharSequence):android.widget.Filter$FilterResults");
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // android.widget.Filter
        public final void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
            if (filterResults.values == null || filterResults.count <= 0) {
                EpubSearchAdapter.this.c.clear();
                EpubSearchAdapter.this.c.add(new fr0.a(0));
                EpubSearchAdapter.this.notifyDataSetChanged();
            } else {
                EpubSearchAdapter.this.c.clear();
                EpubSearchAdapter.this.c.addAll((List) filterResults.values);
                EpubSearchAdapter.this.notifyDataSetChanged();
            }
        }
    }

    public EpubSearchAdapter(Context context, ij3 ij3Var, Typeface typeface, boolean z, am1 am1Var, pr0 pr0Var) {
        this.e = ij3Var;
        this.b = context;
        this.f = typeface;
        this.g = pr0Var;
        this.h = am1Var;
        this.i = z;
        this.a = LayoutInflater.from(context);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.ArrayList, java.util.List<fr0$a>] */
    @Override // defpackage.ff3
    public final View a(int i, View view, ViewGroup viewGroup) {
        SearchHeaderViewHolder searchHeaderViewHolder;
        if (getItemViewType(i) != 1) {
            if (getItemViewType(i) == 0) {
                View viewInflate = this.a.inflate(R.layout.item_empty, viewGroup, false);
                viewInflate.setPadding(0, 0, 0, 0);
                viewInflate.setLayoutParams(new FrameLayout.LayoutParams(0, 0));
                return viewInflate;
            }
            if (getItemViewType(i) != -1) {
                return view;
            }
            View viewInflate2 = this.a.inflate(R.layout.item_empty, viewGroup, false);
            viewInflate2.setPadding(0, 0, 0, 0);
            viewInflate2.setLayoutParams(new FrameLayout.LayoutParams(0, 0));
            return viewInflate2;
        }
        qs0 qs0VarG = fm1.g(((fr0.a) this.c.get(i)).a());
        if (qs0VarG == null) {
            View viewInflate3 = this.a.inflate(R.layout.item_empty, viewGroup, false);
            viewInflate3.setPadding(0, 0, 0, 0);
            viewInflate3.setLayoutParams(new FrameLayout.LayoutParams(0, 0));
            return viewInflate3;
        }
        if (view == null || view.getTag() == null) {
            view = this.i ? this.a.inflate(R.layout.item_epub_search_header, (ViewGroup) null, false) : this.a.inflate(R.layout.item_epub_search_header_ltr, (ViewGroup) null, false);
            searchHeaderViewHolder = new SearchHeaderViewHolder(this, view);
            view.setTag(searchHeaderViewHolder);
        } else {
            searchHeaderViewHolder = (SearchHeaderViewHolder) view.getTag();
        }
        searchHeaderViewHolder.txtName.setText(qs0VarG.a);
        return view;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<fr0$a>] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.ArrayList, java.util.List<fr0$a>] */
    @Override // defpackage.ff3
    public final long b(int i) {
        if (((fr0.a) this.c.get(i)).e == 1) {
            return ((fr0.a) this.c.get(i)).b;
        }
        return -1L;
    }

    public final void c(int i) {
        if (i == 1) {
            this.d.clear();
            this.d.add(new fr0.a(this.b.getString(R.string.search_too_short)));
        } else if (i == 2) {
            this.d.clear();
            this.d.add(new fr0.a(this.b.getString(R.string.search_too_long)));
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<fr0$a>] */
    @Override // android.widget.Adapter
    public final int getCount() {
        return this.c.size();
    }

    @Override // android.widget.Filterable
    public final Filter getFilter() {
        return this.j;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<fr0$a>] */
    @Override // android.widget.Adapter
    public final Object getItem(int i) {
        return this.c.get(i);
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<fr0$a>] */
    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final int getItemViewType(int i) {
        return ((fr0.a) this.c.get(i)).e;
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [java.util.ArrayList, java.util.List<fr0$a>] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.ArrayList, java.util.List<fr0$a>] */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.util.ArrayList, java.util.List<fr0$a>] */
    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        SearchItemViewHolder searchItemViewHolder;
        if (getItemViewType(i) == 1) {
            fr0.a aVar = (fr0.a) this.c.get(i);
            if (view != null) {
                searchItemViewHolder = (SearchItemViewHolder) view.getTag();
            } else {
                view = this.i ? this.a.inflate(R.layout.item_epub_search_value, (ViewGroup) null, false) : this.a.inflate(R.layout.item_epub_search_value_ltr, (ViewGroup) null, false);
                searchItemViewHolder = new SearchItemViewHolder(this, view);
                view.setTag(searchItemViewHolder);
            }
            searchItemViewHolder.txtName.setText(aVar.a().a, TextView.BufferType.SPANNABLE);
            if (this.i) {
                searchItemViewHolder.txtPageNo.setText(tf3.a(this.g.b(new ak2(aVar.b, aVar.a().b.b, aVar.a().b.c))));
            } else {
                searchItemViewHolder.txtPageNo.setText(String.valueOf(this.g.b(new ak2(aVar.b, aVar.a().b.b, aVar.a().b.c))));
            }
            view.setOnClickListener(new a(aVar));
            return view;
        }
        if (getItemViewType(i) != 0) {
            if (getItemViewType(i) != -1) {
                return view;
            }
            View viewInflate = qk2.t(this.e.k(this.b)) ? this.a.inflate(R.layout.row_loading_big_light, viewGroup, false) : this.a.inflate(R.layout.row_loading_big_dark, viewGroup, false);
            viewInflate.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            return viewInflate;
        }
        View viewInflate2 = this.a.inflate(R.layout.item_text, viewGroup, false);
        TextView textView = (TextView) viewInflate2;
        textView.setTextColor(this.e.n());
        if (!ma0.m(((fr0.a) this.c.get(i)).f)) {
            textView.setText(((fr0.a) this.c.get(i)).f);
        }
        viewInflate2.setBackgroundColor(ContextCompat.getColor(this.b, R.color.transparent));
        viewInflate2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        return viewInflate2;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final int getViewTypeCount() {
        return 3;
    }
}
