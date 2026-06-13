package ir.mservices.mybook.reader.epub.ui;

import android.app.Activity;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import butterknife.ButterKnife;
import butterknife.InjectView;
import butterknife.Optional;
import defpackage.am1;
import defpackage.ij3;
import defpackage.pr0;
import defpackage.qk2;
import defpackage.qs0;
import defpackage.tf3;
import ir.mservices.mybook.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Stack;

/* JADX INFO: loaded from: classes2.dex */
public final class TOCAdapter extends BaseAdapter {
    public Activity a;
    public ArrayList<qs0> b;
    public final ArrayList<qs0> c = new ArrayList<>();
    public final qs0 d;
    public LayoutInflater e;
    public Typeface f;
    public am1<qs0> g;
    public pr0 h;
    public ij3 i;
    public boolean j;
    public boolean k;

    public class ViewHolder {
        public ViewGroup.LayoutParams a;
        public RelativeLayout.LayoutParams b;

        @Optional
        @InjectView(R.id.tableOfContentDivider)
        public View divider;

        @Optional
        @InjectView(R.id.imgExpand)
        public ImageView imgExpand;

        @Optional
        @InjectView(R.id.linearTocTitle)
        public LinearLayout linearTitle;

        @Optional
        @InjectView(R.id.tableOfContentPageNo)
        public TextView pageNo;

        @Optional
        @InjectView(R.id.tableOfContentSelected)
        public ImageView selectedLabel;

        @Optional
        @InjectView(R.id.tableOfContentTitle)
        public TextView title;

        @Optional
        @InjectView(R.id.viewPadding)
        public View viewPadding;

        public class a implements View.OnClickListener {
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
            }
        }

        public ViewHolder(View view) {
            ButterKnife.inject(this, view);
            this.title.setTextColor(TOCAdapter.this.i.n());
            this.pageNo.setTextColor(TOCAdapter.this.i.b(TOCAdapter.this.a));
            view.setBackgroundDrawable(TOCAdapter.this.i.M(TOCAdapter.this.a));
            this.a = this.viewPadding.getLayoutParams();
            this.b = (RelativeLayout.LayoutParams) this.selectedLabel.getLayoutParams();
            this.imgExpand.setBackgroundDrawable(TOCAdapter.this.i.i(TOCAdapter.this.a));
            this.divider.setBackgroundColor(TOCAdapter.this.i.R(TOCAdapter.this.a));
            if (TOCAdapter.this.j) {
                this.imgExpand.setRotationY(0.0f);
            } else {
                this.imgExpand.setRotationY(180.0f);
            }
            this.viewPadding.setOnClickListener(new a());
        }
    }

    public class a implements View.OnClickListener {
        public final /* synthetic */ qs0 a;

        public a(qs0 qs0Var) {
            this.a = qs0Var;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            TOCAdapter.this.g.a(this.a);
        }
    }

    public class b implements View.OnClickListener {
        public final /* synthetic */ qs0 a;
        public final /* synthetic */ int b;

        public b(qs0 qs0Var, int i) {
            this.a = qs0Var;
            this.b = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ArrayList<qs0> arrayList = this.a.f;
            if (arrayList == null || arrayList.size() <= 0) {
                return;
            }
            if (TOCAdapter.this.g(this.a, this.b)) {
                TOCAdapter.this.c(this.a, this.b);
            } else {
                TOCAdapter.this.d(this.a, this.b);
            }
            TOCAdapter.this.notifyDataSetChanged();
        }
    }

    public TOCAdapter(Activity activity, ArrayList<qs0> arrayList, qs0 qs0Var, Typeface typeface, am1<qs0> am1Var, pr0 pr0Var, ij3 ij3Var, boolean z) {
        this.j = true;
        this.a = activity;
        this.d = qs0Var;
        this.h = pr0Var;
        this.g = am1Var;
        this.i = ij3Var;
        this.j = z;
        this.b = arrayList;
        this.k = true;
        for (qs0 qs0Var2 : arrayList) {
            h(qs0Var2);
            this.c.add(qs0Var2);
            if (qs0Var2.f.size() > 0) {
                this.k = false;
            }
        }
        qs0 qs0Var3 = this.d;
        if (qs0Var3 != null) {
            int iE = e(qs0Var3);
            Stack stack = new Stack();
            qs0 qs0Var4 = this.d;
            while (iE == -1 && qs0Var4 != null) {
                qs0Var4 = qs0Var4.e;
                stack.push(qs0Var4);
                iE = e((qs0) stack.peek());
            }
            while (!stack.isEmpty()) {
                qs0 qs0Var5 = (qs0) stack.pop();
                d(qs0Var5, e(qs0Var5));
            }
        }
        this.e = LayoutInflater.from(this.a);
        this.f = typeface;
    }

    public final void c(qs0 qs0Var, int i) {
        if (i == -1) {
            return;
        }
        int i2 = i + 1;
        while (i2 < this.c.size() && this.c.get(i2).c > qs0Var.c) {
            qs0 qs0Var2 = this.c.get(i2);
            c(qs0Var2, e(qs0Var2));
            this.c.remove(i2);
        }
    }

    public final void d(qs0 qs0Var, int i) {
        if (i == -1) {
            return;
        }
        int i2 = i + 1;
        ArrayList<qs0> arrayList = qs0Var.f;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            this.c.add(i2, arrayList.get(i3));
            i2++;
        }
    }

    public final int e(qs0 qs0Var) {
        for (int i = 0; i < this.c.size(); i++) {
            if (this.c.get(i).b.equals(qs0Var.b) && this.c.get(i).c == qs0Var.c) {
                return i;
            }
        }
        return -1;
    }

    public final int f() {
        if (this.d == null) {
            return -1;
        }
        for (int i = 0; i < this.c.size(); i++) {
            if (this.c.get(i).b.equals(this.d.b)) {
                return i;
            }
        }
        return -1;
    }

    public final boolean g(qs0 qs0Var, int i) {
        return (i == -1 || i == this.c.size() - 1 || this.c.get(i + 1).c <= qs0Var.c) ? false : true;
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return this.c.size();
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i) {
        return this.c.get(i);
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        ViewHolder viewHolder;
        pr0 pr0Var;
        if (view != null) {
            viewHolder = (ViewHolder) view.getTag();
        } else {
            view = this.j ? this.e.inflate(R.layout.item_table_of_content, viewGroup, false) : this.e.inflate(R.layout.item_table_of_content_ltr, viewGroup, false);
            viewHolder = new ViewHolder(view);
            viewHolder.title.setTypeface(this.f);
            viewHolder.pageNo.setTypeface(this.f);
            viewHolder.pageNo.setTypeface(this.f);
            view.setTag(viewHolder);
        }
        qs0 qs0Var = (qs0) getItem(i);
        if (qs0Var.c == -1) {
            view.setPadding(0, 0, 0, 0);
            viewHolder.linearTitle.setPadding(qk2.c(20.0f, this.a), 0, qk2.c(20.0f, this.a), 0);
            viewHolder.a.width = 0;
            viewHolder.b.setMargins(qk2.c(20.0f, this.a), 0, qk2.c(20.0f, this.a), 0);
        } else {
            viewHolder.a.width = (qk2.c(20.0f, this.a) * qs0Var.c) + qk2.c(5.0f, this.a);
            viewHolder.linearTitle.setPadding(0, 0, 0, 0);
            viewHolder.b.setMargins(0, 0, 0, 0);
        }
        viewHolder.viewPadding.requestLayout();
        if (i == f()) {
            viewHolder.selectedLabel.setVisibility(0);
        } else {
            viewHolder.selectedLabel.setVisibility(8);
        }
        view.setOnClickListener(new a(qs0Var));
        viewHolder.imgExpand.setOnClickListener(new b(qs0Var, i));
        ArrayList<qs0> arrayList = qs0Var.f;
        if (arrayList == null || arrayList.size() <= 0) {
            viewHolder.viewPadding.setVisibility(4);
            if (this.k) {
                viewHolder.imgExpand.setVisibility(8);
            } else {
                viewHolder.imgExpand.setVisibility(4);
            }
        } else {
            if (g(qs0Var, i)) {
                viewHolder.imgExpand.setRotation(270.0f);
            } else {
                viewHolder.imgExpand.setRotation(0.0f);
            }
            viewHolder.viewPadding.setVisibility(0);
            viewHolder.imgExpand.setVisibility(0);
        }
        viewHolder.title.setText(qs0Var.a);
        if (qs0Var.d == 0 && (pr0Var = this.h) != null) {
            qs0Var.d = pr0Var.a(qs0Var);
        }
        if (qs0Var.b.equalsIgnoreCase("not_purchased_sections.xhtml")) {
            viewHolder.pageNo.setVisibility(4);
            viewHolder.title.setTextColor(this.i.Q(this.a));
        } else {
            viewHolder.pageNo.setVisibility(0);
            viewHolder.title.setTextColor(this.i.n());
            int i2 = qs0Var.d;
            if (TOCAdapter.this.j) {
                viewHolder.pageNo.setText(tf3.a(i2));
            } else {
                viewHolder.pageNo.setText(String.valueOf(i2));
            }
        }
        return view;
    }

    public final void h(qs0 qs0Var) {
        qs0Var.d = 0;
        Iterator<qs0> it = qs0Var.f.iterator();
        while (it.hasNext()) {
            h(it.next());
        }
    }
}
