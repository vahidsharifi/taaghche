package defpackage;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import androidx.core.view.ViewCompat;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import defpackage.n43;
import ir.mservices.mybook.R;
import ir.mservices.presentation.databinding.RowLoadingBigDarkBinding;
import ir.taaghche.features.search.databinding.ItemSearchHeaderBinding;
import ir.taaghche.features.search.databinding.ItemSearchValueBinding;
import ir.taaghche.features.search.databinding.ItemTextBinding;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class d43 extends BaseAdapter implements Filterable {
    public static final /* synthetic */ int i = 0;
    public Activity b;
    public LayoutInflater c;
    public i53 d;
    public String f;
    public ArrayList<n43> g;
    public ArrayList<n43> h;
    public int a = 0;
    public List<n43> e = new ArrayList();

    public class a implements View.OnClickListener {
        public final /* synthetic */ int a;

        public a(int i) {
            this.a = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            String str = d43.this.e.get(this.a).data.type;
            i53 i53Var = d43.this.d;
            if (i53Var != null) {
                i53Var.dismiss();
            }
            if (str.equalsIgnoreCase(n43.BOOK_TYPE) || str.equalsIgnoreCase(n43.AUDIO_BOOK_TYPE)) {
                d43.this.getClass();
                return;
            }
            if (str.equalsIgnoreCase(n43.AUTHOR_TYPE)) {
                d43.this.getClass();
                return;
            }
            if (str.equalsIgnoreCase(n43.PUBLISHER_TYPE)) {
                d43.this.getClass();
            } else if (str.equalsIgnoreCase(n43.CATEGORY_TYPE)) {
                d43.this.getClass();
            } else if (str.equalsIgnoreCase(n43.LABEL_TYPE)) {
                d43.this.getClass();
            }
        }
    }

    public class b extends Filter {
        public b() {
        }

        @Override // android.widget.Filter
        public final CharSequence convertResultToString(Object obj) {
            n43 n43Var;
            n43.a aVar;
            int i;
            if (obj == null || (aVar = (n43Var = (n43) obj).data) == null || (i = aVar.id) == -2 || i == -1) {
                return null;
            }
            return n43Var.value;
        }

        @Override // android.widget.Filter
        public final Filter.FilterResults performFiltering(CharSequence charSequence) {
            Filter.FilterResults filterResults = new Filter.FilterResults();
            if (d43.this.b.getResources().getString(R.string.orientation).equals("landscape")) {
                ArrayList arrayList = new ArrayList();
                for (n43 n43Var : d43.this.e) {
                    if (n43Var.data != null) {
                        arrayList.add(n43Var);
                    }
                }
                filterResults.values = arrayList;
                filterResults.count = arrayList.size();
            } else {
                List<n43> list = d43.this.e;
                filterResults.values = list;
                filterResults.count = list.size();
            }
            return filterResults;
        }

        @Override // android.widget.Filter
        public final void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
            if (filterResults == null || filterResults.count <= 0) {
                d43.this.notifyDataSetInvalidated();
            } else {
                d43.this.notifyDataSetChanged();
            }
        }
    }

    public d43(Activity activity, i53 i53Var) {
        this.b = activity;
        this.c = LayoutInflater.from(activity);
        this.d = i53Var;
        new ArrayList();
        this.g = new ArrayList<>();
        this.g.add(0, new n43(new n43.a(-1, "", "", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE), ""));
        this.h = new ArrayList<>();
        this.h.add(0, new n43(new n43.a(-2, "", "", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE), ""));
    }

    public final void c(List<n43> list, String str) {
        this.f = str;
        int size = list.size();
        String str2 = "";
        int i2 = 0;
        while (i2 < size) {
            n43 n43Var = list.get(i2);
            if (!n43Var.isSupportedType()) {
                list.remove(i2);
                i2--;
                size--;
            } else if (!n43Var.data.type.equalsIgnoreCase(str2)) {
                n43 n43Var2 = new n43(null, n43Var.data.category);
                String str3 = n43Var.data.type;
                list.add(i2, n43Var2);
                size++;
                i2++;
                str2 = str3;
            }
            i2++;
        }
        this.e = list;
        this.a = 0;
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return this.e.size();
    }

    @Override // android.widget.Filterable
    public final Filter getFilter() {
        return new b();
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i2) {
        return this.e.get(i2);
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i2) {
        return i2;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final int getItemViewType(int i2) {
        if (this.e.get(i2).data == null) {
            return 2;
        }
        if (this.e.get(i2).data.id == -1) {
            return 0;
        }
        return this.e.get(i2).data.id == -2 ? 3 : 1;
    }

    @Override // android.widget.Adapter
    @SuppressLint({"ResourceAsColor"})
    public final View getView(int i2, View view, ViewGroup viewGroup) {
        View root;
        ItemSearchValueBinding itemSearchValueBindingInflate;
        ItemSearchHeaderBinding itemSearchHeaderBindingInflate;
        if (getItemViewType(i2) == 2) {
            if (view == null) {
                itemSearchHeaderBindingInflate = ItemSearchHeaderBinding.inflate(this.c, viewGroup, false);
                root = itemSearchHeaderBindingInflate.getRoot();
                root.setTag(itemSearchHeaderBindingInflate);
            } else {
                root = view;
                itemSearchHeaderBindingInflate = (ItemSearchHeaderBinding) view.getTag();
            }
            itemSearchHeaderBindingInflate.txtSearchHeader.setText(this.e.get(i2).value);
            root.setOnClickListener(new View.OnClickListener() { // from class: c43
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    int i3 = d43.i;
                }
            });
        } else {
            if (getItemViewType(i2) != 1) {
                if (getItemViewType(i2) == 3) {
                    if (view != null) {
                        return view;
                    }
                    View root2 = ItemTextBinding.inflate(this.c, viewGroup, false).getRoot();
                    root2.setPadding(0, (int) this.b.getResources().getDimension(R.dimen.large_padding), 0, 0);
                    root2.setLayoutParams(new AbsListView.LayoutParams(-1, (int) (qk2.g(this.b) - this.b.getResources().getDimension(R.dimen.tab_bar_height))));
                    return root2;
                }
                if (view != null) {
                    return view;
                }
                View root3 = RowLoadingBigDarkBinding.inflate(this.c, viewGroup, false).getRoot();
                root3.setPadding(0, (int) this.b.getResources().getDimension(R.dimen.large_padding), 0, 0);
                root3.setLayoutParams(new AbsListView.LayoutParams(-1, (int) (qk2.g(this.b) - this.b.getResources().getDimension(R.dimen.tab_bar_height))));
                return root3;
            }
            if (view == null) {
                itemSearchValueBindingInflate = ItemSearchValueBinding.inflate(this.c, viewGroup, false);
                root = itemSearchValueBindingInflate.getRoot();
                root.setTag(itemSearchValueBindingInflate);
            } else {
                root = view;
                itemSearchValueBindingInflate = (ItemSearchValueBinding) view.getTag();
            }
            String str = this.e.get(i2).value;
            int iIndexOf = str.indexOf(this.f);
            if (iIndexOf != -1) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                spannableStringBuilder.setSpan(new ForegroundColorSpan(ViewCompat.MEASURED_STATE_MASK), iIndexOf, this.f.length() + iIndexOf, 18);
                itemSearchValueBindingInflate.txtSearchValue.setSpannableStringBuilder(spannableStringBuilder);
            } else {
                itemSearchValueBindingInflate.txtSearchValue.setText(str);
            }
            itemSearchValueBindingInflate.checkbox.setVisibility(8);
            root.setOnClickListener(new a(i2));
        }
        return root;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final int getViewTypeCount() {
        return 4;
    }
}
