package ir.mservices.mybook.adapters;

import android.app.Activity;
import android.text.format.DateFormat;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import butterknife.ButterKnife;
import butterknife.InjectView;
import butterknife.Optional;
import defpackage.au;
import defpackage.he0;
import defpackage.np;
import defpackage.oi3;
import defpackage.p12;
import defpackage.tf3;
import defpackage.vr2;
import defpackage.zn;
import io.realm.l;
import ir.mservices.mybook.R;
import ir.mservices.mybook.reader.pdf.NewPDFReaderActivity;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class BookMarkAdapter extends BaseAdapter {
    public Activity a;
    public List<np> b;
    public LayoutInflater c;

    public static class ViewHolder {

        @Optional
        @InjectView(R.id.itemBookMarkDate)
        public TextView date;

        @Optional
        @InjectView(R.id.itemBookMarkNote)
        public TextView note;

        @Optional
        @InjectView(R.id.itemBookMarkPageNum)
        public TextView pageNum;

        public ViewHolder(View view) {
            ButterKnife.inject(this, view);
        }
    }

    public class a implements View.OnClickListener {
        public final /* synthetic */ int a;

        public a(int i) {
            this.a = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            BookMarkAdapter bookMarkAdapter = BookMarkAdapter.this;
            NewPDFReaderActivity newPDFReaderActivity = (NewPDFReaderActivity) bookMarkAdapter.a;
            newPDFReaderActivity.p.c(bookMarkAdapter.b.get(this.a).getPageNo());
            NewPDFReaderActivity newPDFReaderActivity2 = (NewPDFReaderActivity) BookMarkAdapter.this.a;
            newPDFReaderActivity2.o.dismiss();
            newPDFReaderActivity2.K(true);
        }
    }

    public BookMarkAdapter(Activity activity, oi3 oi3Var, zn znVar) {
        List listA0;
        this.a = activity;
        he0 he0Var = (he0) oi3Var.c;
        synchronized (he0Var) {
            l lVarB = he0Var.a.b();
            try {
                vr2 vr2VarM0 = lVarB.m0(np.class);
                vr2VarM0.h("file.id", Integer.valueOf(znVar.getId()));
                listA0 = lVarB.a0(vr2VarM0.m());
            } finally {
                lVarB.close();
            }
        }
        this.b = (ArrayList) listA0;
        this.c = LayoutInflater.from(activity);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return this.b.size();
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i) {
        return this.b.get(i);
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        ViewHolder viewHolder;
        if (view != null) {
            viewHolder = (ViewHolder) view.getTag();
        } else {
            view = this.c.inflate(R.layout.item_book_mark, (ViewGroup) null, false);
            viewHolder = new ViewHolder(view);
            view.setTag(viewHolder);
        }
        viewHolder.date.setText(tf3.b(new au(DateFormat.format("yyyy/MM/dd", this.b.get(i).getCreationDate())).c()));
        if (this.b.get(i).getPageNo() != 0) {
            TextView textView = viewHolder.note;
            StringBuilder sbA = p12.a("صفحه\u200cی ");
            sbA.append(this.b.get(i).getPageNo());
            textView.setText(tf3.b(sbA.toString()));
        } else {
            viewHolder.note.setText("");
        }
        view.setOnClickListener(new a(i));
        return view;
    }
}
