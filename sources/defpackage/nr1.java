package defpackage;

import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import io.realm.l;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class nr1 extends BaseAdapter {
    public static final /* synthetic */ int h = 0;
    public final MainActivity a;
    public final LayoutInflater b;
    public final ArrayList<or1> c;
    public final d70 d;
    public final lr1 e;
    public oi3 f;
    public Parcelable g;

    public static final class a extends tr1 {
        public a(MainActivity mainActivity, ArrayList<qr1> arrayList) {
            super(mainActivity, arrayList);
        }

        @Override // defpackage.tr1
        public final void b(Parcelable parcelable) {
            nr1.this.g = parcelable;
        }
    }

    public nr1(MainActivity mainActivity) {
        kb.f(mainActivity, "activity");
        this.a = mainActivity;
        Object systemService = mainActivity.getSystemService("layout_inflater");
        kb.d(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        this.b = (LayoutInflater) systemService;
        this.c = new ArrayList<>();
        oi3 oi3Var = mainActivity.a;
        kb.e(oi3Var, "activity.repository");
        this.f = oi3Var;
        this.d = new d70(this, 4);
        this.e = new lr1(this);
        c();
    }

    public final void c() {
        this.c.clear();
        this.c.add(new or1(0));
        this.c.add(new or1(2));
        for (Object obj : (ArrayList) ((he0) this.f.c).v()) {
            kb.e(obj, "repository.dbRepository.libraryUserCategories");
            or1 or1Var = new or1(3);
            or1Var.b = (qs1) obj;
            this.c.add(or1Var);
        }
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return this.c.size();
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i) {
        or1 or1Var = this.c.get(i);
        kb.e(or1Var, "items[position]");
        return or1Var;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final int getItemViewType(int i) {
        return this.c.get(i).a;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) throws Exception {
        int iD;
        long jD;
        kb.f(viewGroup, "viewGroup");
        int itemViewType = getItemViewType(i);
        or1 or1Var = this.c.get(i);
        kb.e(or1Var, "items[position]");
        or1 or1Var2 = or1Var;
        if (view != null) {
            Object tag = view.getTag();
            kb.d(tag, "null cannot be cast to non-null type ir.mservices.mybook.viewholder.ViewHolder");
            eu3 eu3Var = (eu3) tag;
            if (eu3Var instanceof tr1) {
                ((tr1) eu3Var).c(this.g);
                return view;
            }
            if (eu3Var instanceof st1) {
                ((st1) eu3Var).b(or1Var2.a(), this.e);
                return view;
            }
            if (!(eu3Var instanceof lb0)) {
                return view;
            }
            lb0 lb0Var = (lb0) eu3Var;
            if (!ap.q() && !ap.p()) {
                return view;
            }
            lb0Var.e.getLayoutParams().width = qk2.c(360.0f, lb0Var.b);
            return view;
        }
        int iD2 = 0;
        if (itemViewType != 0) {
            if (itemViewType == 2) {
                lb0 lb0Var2 = new lb0(this.a, this.d);
                View view2 = lb0Var2.d;
                view2.setTag(lb0Var2);
                return view2;
            }
            if (itemViewType == 3) {
                st1 st1Var = new st1(this.a);
                View view3 = st1Var.c;
                view3.setTag(st1Var);
                st1Var.b(or1Var2.a(), this.e);
                return view3;
            }
            if (itemViewType != 4) {
                throw new Exception("there is no type");
            }
            View viewInflate = this.b.inflate(R.layout.row_loading_small_dark, viewGroup, false);
            kb.e(viewInflate, "inflater.inflate(R.layou…l_dark, viewGroup, false)");
            viewInflate.setEnabled(false);
            viewInflate.setClickable(true);
            return viewInflate;
        }
        MainActivity mainActivity = this.a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new qr1(8, this.a.getResources().getString(R.string.bookmarked), -1, R.drawable.ds_bookmarked));
        arrayList.add(new qr1(2, this.a.getResources().getString(R.string.ebook), (int) ((he0) this.f.c).m(), R.drawable.ds_ebooks));
        arrayList.add(new qr1(3, this.a.getResources().getString(R.string.audio_book), (int) ((he0) this.f.c).k(), R.drawable.ds_audiobook));
        String string = this.a.getResources().getString(R.string.subscription_category);
        he0 he0Var = (he0) this.f.c;
        synchronized (he0Var) {
            if (wv2.l()) {
                try {
                    vr2 vr2VarM0 = he0Var.a.b().m0(jp.class);
                    vr2VarM0.h(jp.COL_OWNERSHIP_STATE, 11);
                    iD = (int) vr2VarM0.d();
                } catch (Exception e) {
                    pa.d(e);
                    pa.i(e);
                    e.printStackTrace();
                    iD = 0;
                } finally {
                }
            }
            iD = 0;
        }
        arrayList.add(new qr1(7, string, iD, R.drawable.ds_infinity));
        String string2 = this.a.getResources().getString(R.string.ebook_sample);
        he0 he0Var2 = (he0) this.f.c;
        synchronized (he0Var2) {
            try {
                vr2 vr2VarM02 = he0Var2.a.b().m0(jp.class);
                vr2VarM02.h(jp.COL_PRESENT_FILE_FILTER, 2);
                vr2VarM02.j("type", "Text");
                jD = vr2VarM02.d();
            } finally {
            }
        }
        arrayList.add(new qr1(4, string2, (int) jD, R.drawable.ds_sample));
        String string3 = this.a.getResources().getString(R.string.read_book);
        he0 he0Var3 = (he0) this.f.c;
        synchronized (he0Var3) {
            if (wv2.l()) {
                l lVarB = he0Var3.a.b();
                try {
                    try {
                        vr2 vr2VarM03 = lVarB.m0(jp.class);
                        vr2VarM03.g(jp.COL_READ, Boolean.TRUE);
                        iD2 = (int) vr2VarM03.d();
                        lVarB.close();
                    } catch (Exception e2) {
                        pa.d(e2);
                        pa.i(e2);
                        e2.printStackTrace();
                    }
                } finally {
                }
            }
        }
        arrayList.add(new qr1(5, string3, iD2, R.drawable.ds_read));
        a aVar = new a(mainActivity, arrayList);
        View view4 = aVar.d;
        view4.setTag(aVar);
        aVar.c(this.g);
        return view4;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final int getViewTypeCount() {
        return 5;
    }
}
