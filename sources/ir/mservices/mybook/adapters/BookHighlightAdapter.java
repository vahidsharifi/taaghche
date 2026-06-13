package ir.mservices.mybook.adapters;

import android.content.Context;
import android.graphics.Typeface;
import android.text.Spannable;
import android.text.format.DateFormat;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import butterknife.ButterKnife;
import butterknife.InjectView;
import butterknife.Optional;
import defpackage.Cdo;
import defpackage.ak2;
import defpackage.am1;
import defpackage.au;
import defpackage.he0;
import defpackage.hr0;
import defpackage.ij3;
import defpackage.ma0;
import defpackage.oi3;
import defpackage.pr0;
import defpackage.tf3;
import defpackage.yd2;
import ir.mservices.mybook.R;
import ir.mservices.mybook.reader.epub.EpubReaderActivity;
import java.util.Calendar;

/* JADX INFO: loaded from: classes2.dex */
public final class BookHighlightAdapter extends BaseAdapter {
    public LayoutInflater a;
    public Context b;
    public Cdo[] c;
    public int[] d;
    public String[] e;
    public ij3 f;
    public Typeface g;
    public pr0 h;
    public hr0 i;
    public am1<Cdo> j;
    public boolean k;
    public int l;
    public String m;
    public String n;

    public class ViewHolder {

        @Optional
        @InjectView(R.id.itemBookHighlightColor)
        public View color;

        @Optional
        @InjectView(R.id.itemBookHighlightDate)
        public TextView date;

        @Optional
        @InjectView(R.id.itemBookHighlightDivider)
        public View divider;

        @Optional
        @InjectView(R.id.itemBookHighlightText)
        public TextView highlightText;

        @Optional
        @InjectView(R.id.itemBookHighlightNoteContent)
        public TextView note;

        @Optional
        @InjectView(R.id.itemBookHighlightPageNo)
        public TextView pageNo;

        public ViewHolder(BookHighlightAdapter bookHighlightAdapter, View view) {
            ButterKnife.inject(this, view);
            view.setBackgroundDrawable(bookHighlightAdapter.f.M(bookHighlightAdapter.b));
            this.highlightText.setTypeface(bookHighlightAdapter.g);
            this.note.setTypeface(bookHighlightAdapter.g);
            this.pageNo.setTypeface(bookHighlightAdapter.g);
            this.date.setTypeface(bookHighlightAdapter.g);
            this.pageNo.setTextColor(bookHighlightAdapter.f.b(bookHighlightAdapter.b));
            this.date.setTextColor(bookHighlightAdapter.f.b(bookHighlightAdapter.b));
            this.highlightText.setTextColor(bookHighlightAdapter.f.n());
            this.note.setTextColor(bookHighlightAdapter.f.b(bookHighlightAdapter.b));
            this.divider.setBackgroundColor(bookHighlightAdapter.f.R(bookHighlightAdapter.b));
        }
    }

    public class a implements View.OnClickListener {
        public final /* synthetic */ Cdo a;

        public a(Cdo cdo) {
            this.a = cdo;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            BookHighlightAdapter.this.j.a(this.a);
        }
    }

    public BookHighlightAdapter(Context context, oi3 oi3Var, int i, ij3 ij3Var, Typeface typeface, boolean z, am1<Cdo> am1Var, yd2 yd2Var, pr0 pr0Var, hr0 hr0Var) {
        int i2 = 0;
        this.l = 0;
        this.f = ij3Var;
        this.b = context;
        this.g = typeface;
        this.h = pr0Var;
        this.i = hr0Var;
        this.j = am1Var;
        this.k = z;
        Cdo[] cdoArrU = ((he0) oi3Var.c).u(i);
        this.c = cdoArrU;
        this.d = new int[cdoArrU.length];
        this.e = new String[cdoArrU.length];
        Calendar calendar = Calendar.getInstance();
        this.m = DateFormat.format("yyyy/MM/dd", calendar.getTime()).toString();
        calendar.add(6, -1);
        this.n = DateFormat.format("yyyy/MM/dd", calendar.getTime()).toString();
        this.a = LayoutInflater.from(context);
        ak2 ak2Var = yd2Var.b;
        this.l = this.c.length - 1;
        while (true) {
            Cdo[] cdoArr = this.c;
            if (i2 >= cdoArr.length) {
                return;
            }
            if (ak2Var.a(cdoArr[i2].getChapterIndex(), this.c[i2].getEndAtomId(), this.c[i2].getEndOffset()) <= 0) {
                if (i2 <= 0 || yd2Var.c.a(this.c[i2].getChapterIndex(), this.c[i2].getStartAtomId(), this.c[i2].getStartOffset()) >= 0) {
                    this.l = i2;
                    return;
                } else {
                    this.l = i2 - 1;
                    return;
                }
            }
            i2++;
        }
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return this.c.length;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i) {
        return this.c[i];
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        View viewInflate;
        ViewHolder viewHolder;
        Context context;
        int i2;
        Context context2;
        int i3;
        Cdo cdo = this.c[i];
        String string = null;
        if (view != null) {
            viewHolder = (ViewHolder) view.getTag();
            viewInflate = view;
        } else {
            viewInflate = this.k ? this.a.inflate(R.layout.item_book_highlight, (ViewGroup) null, false) : this.a.inflate(R.layout.item_book_highlight_ltr, (ViewGroup) null, false);
            viewHolder = new ViewHolder(this, viewInflate);
            viewInflate.setTag(viewHolder);
        }
        viewHolder.color.setBackgroundColor(this.f.j()[cdo.getColorIndex()]);
        String[] strArr = this.e;
        if (strArr[i] == null) {
            EpubReaderActivity.d dVar = (EpubReaderActivity.d) this.i;
            strArr[i] = EpubReaderActivity.this.e0((Spannable) EpubReaderActivity.this.D.n(cdo.getChapterIndex(), cdo.getStartAtomId(), cdo.getStartOffset(), cdo.getEndAtomId(), cdo.getEndOffset()));
        }
        viewHolder.highlightText.setText(this.e[i]);
        if (ma0.m(cdo.getNote())) {
            viewHolder.note.setVisibility(8);
        } else {
            viewHolder.note.setText(cdo.getNote());
            viewHolder.note.setVisibility(0);
        }
        try {
            Calendar.getInstance().getTime();
            string = DateFormat.format("yyyy/MM/dd", cdo.getCreationDate()).toString();
        } catch (Exception unused) {
        }
        if (string.equals(this.m)) {
            TextView textView = viewHolder.date;
            if (this.k) {
                context2 = this.b;
                i3 = R.string.today;
            } else {
                context2 = this.b;
                i3 = R.string.today_en;
            }
            textView.setText(context2.getString(i3));
        } else if (string.equals(this.n)) {
            TextView textView2 = viewHolder.date;
            if (this.k) {
                context = this.b;
                i2 = R.string.yesterday;
            } else {
                context = this.b;
                i2 = R.string.yesterday_en;
            }
            textView2.setText(context.getString(i2));
        } else {
            au auVar = new au(string);
            if (this.k) {
                viewHolder.date.setText(tf3.b(auVar.c()));
            } else {
                viewHolder.date.setText(auVar.b());
            }
        }
        int[] iArr = this.d;
        if (iArr[i] == 0) {
            iArr[i] = this.h.b(new ak2(cdo.getChapterIndex(), cdo.getStartAtomId(), cdo.getStartOffset()));
        }
        if (this.k) {
            viewHolder.pageNo.setText(tf3.a(this.d[i]));
        } else {
            viewHolder.pageNo.setText(String.valueOf(this.d[i]));
        }
        viewInflate.setOnClickListener(new a(cdo));
        return viewInflate;
    }
}
