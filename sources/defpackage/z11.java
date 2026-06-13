package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
public final class z11 extends BaseAdapter {
    public static final /* synthetic */ int e = 0;
    public Context a;
    public ij3 b;
    public String[] c;
    public LayoutInflater d;

    public static class a {
        public final TextView a;

        public a(TextView textView) {
            this.a = textView;
        }
    }

    public z11(Context context, ij3 ij3Var) {
        this.a = context;
        this.b = ij3Var;
        this.d = LayoutInflater.from(context);
        this.c = new String[]{context.getString(R.string.font_nazanintar), context.getString(R.string.font_iranyekan), context.getString(R.string.font_zar), context.getString(R.string.font_badr), context.getString(R.string.font_mitra), context.getString(R.string.font_roya), context.getString(R.string.font_terafik), context.getString(R.string.font_yaqout), context.getString(R.string.font_adobe_arabic)};
    }

    public static int c(String str) {
        str.getClass();
        switch (str) {
            case "AdobeArabic":
                return 8;
            case "Yaqout":
                return 7;
            case "Nazanintar":
                return 1;
            case "Zar":
                return 2;
            case "Badr":
                return 3;
            case "Roya":
                return 5;
            case "Mitra":
                return 4;
            case "Traffic":
                return 6;
            default:
                return 0;
        }
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return this.c.length;
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public final View getDropDownView(int i, View view, ViewGroup viewGroup) {
        a aVar;
        if (view == null) {
            view = this.d.inflate(R.layout.epub_font_spinner_items_sepia, (ViewGroup) null);
            aVar = new a((TextView) view.findViewById(R.id.text));
            view.setTag(aVar);
        } else {
            aVar = (a) view.getTag();
        }
        aVar.a.setText(this.c[i]);
        aVar.a.setTextColor(this.b.B(this.a));
        return view;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i) {
        return null;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        a aVar;
        if (view == null) {
            view = this.d.inflate(R.layout.epub_font_spinner_root_sepia, (ViewGroup) null);
            aVar = new a((TextView) view);
            view.setTag(aVar);
        } else {
            aVar = (a) view.getTag();
        }
        aVar.a.setText(this.c[i]);
        aVar.a.setTextColor(this.b.h(this.a));
        return view;
    }
}
