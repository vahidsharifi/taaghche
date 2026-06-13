package defpackage;

import android.os.Bundle;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import defpackage.dg1;
import io.realm.l;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.mybook.core.MyBookApplication;
import ir.mservices.mybook.databinding.ItemNotificationBinding;
import ir.taaghche.generics.base.MservicesActivity;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class v62 extends ec1<d92> implements dg1.c {
    public static final /* synthetic */ int S = 0;
    public LayoutInflater O;
    public uq0<d92> P;
    public b Q = null;
    public ItemNotificationBinding R;

    public class a implements uq0<d92> {
        public int a = 0;

        public a() {
        }

        @Override // defpackage.uq0
        public final void a() {
        }

        @Override // defpackage.uq0
        public final List<d92> b() {
            int i;
            List<d92> arrayList;
            if (!v62.this.isAdded()) {
                return null;
            }
            v62 v62Var = v62.this;
            dg1 dg1Var = v62Var.a.c;
            int i2 = v62Var.c.d().id;
            int i3 = this.a;
            he0 he0Var = (he0) dg1Var;
            synchronized (he0Var) {
                l lVarB = he0Var.a.b();
                i = 2;
                try {
                    try {
                        vr2 vr2VarM0 = lVarB.m0(d92.class);
                        if (i2 == -1) {
                            vr2VarM0.s(d92.COL_USER_ID, new Integer[]{0, -1});
                        } else {
                            vr2VarM0.s(d92.COL_USER_ID, new Integer[]{0, -1, Integer.valueOf(i2)});
                        }
                        String[] strArr = {d92.COL_SEEN, "creationDate", "id"};
                        cd3 cd3Var = cd3.DESCENDING;
                        wr2 wr2VarO = vr2VarM0.o(strArr, new cd3[]{cd3.ASCENDING, cd3Var, cd3Var});
                        arrayList = i3 >= wr2VarO.size() ? new ArrayList<>() : lVarB.a0(wr2VarO.subList(i3, Math.min(18 + i3, wr2VarO.size())));
                    } catch (Exception e) {
                        pa.d(e);
                        pa.i(e);
                        e.printStackTrace();
                        lVarB.close();
                        arrayList = new ArrayList<>();
                    }
                } finally {
                    lVarB.close();
                }
            }
            if (arrayList.size() > 0) {
                this.a += 18;
            } else if (this.a == 0) {
                MyBookApplication.k(new ry1(this, i));
            }
            return arrayList;
        }

        @Override // defpackage.uq0
        public final void reset() {
            this.a = 0;
        }
    }

    public class b implements f8 {
        public final MservicesActivity a;
        public final ItemNotificationBinding b;

        public b(ItemNotificationBinding itemNotificationBinding, MservicesActivity mservicesActivity) {
            this.b = itemNotificationBinding;
            this.a = mservicesActivity;
        }

        @Override // defpackage.f8
        public final void J0() {
            this.b.itemNotificationBookCover.setVisibility(0);
        }

        @Override // defpackage.f8
        public final void a0() {
            this.b.itemNotificationBookCover.setVisibility(4);
        }
    }

    @Override // defpackage.t42
    public final void N2(mc mcVar) {
    }

    @Override // defpackage.xq0
    public final int R2() {
        return qk3.b().S1(this.h);
    }

    @Override // dg1.c
    public final void S0(d92 d92Var, int i) {
        if (i == 1) {
            q3(((he0) this.a.c).y(d92Var.getId()));
            g3();
        } else if (i == 2) {
            n3();
        }
        ((MainActivity) this.h).c1();
    }

    @Override // defpackage.xq0
    public final int S2() {
        return -1;
    }

    @Override // defpackage.xq0
    public final View U2() {
        View view = new View(this.h);
        view.setLayoutParams(new AbsListView.LayoutParams(-1, qk2.c(8.0f, this.h)));
        return view;
    }

    @Override // defpackage.xq0
    public final View V2(Object obj, View view, int i, int i2, ViewGroup viewGroup) {
        d92 d92Var = (d92) obj;
        if (view != null) {
            this.Q = (b) view.getTag();
        } else {
            ItemNotificationBinding itemNotificationBindingInflate = ItemNotificationBinding.inflate(this.O, viewGroup, false);
            this.R = itemNotificationBindingInflate;
            view = itemNotificationBindingInflate.getRoot();
            b bVar = new b(this.R, this.h);
            this.Q = bVar;
            view.setTag(bVar);
        }
        b bVar2 = this.Q;
        bVar2.getClass();
        mc mcVarB = qk3.b();
        bVar2.b.itemNotificationTitle.setTextColor(mcVarB.Q1(bVar2.a));
        bVar2.b.itemNotificationDate.setTextColor(mcVarB.I1(bVar2.a));
        bVar2.b.itemNotificationDesc.setTextColor(mcVarB.S(bVar2.a));
        bVar2.b.itemNotificationDivider.setBackgroundColor(mcVarB.u0(bVar2.a));
        b bVar3 = this.Q;
        bVar3.getClass();
        int i3 = 3;
        int i4 = 1;
        if (ma0.m(d92Var.getImage())) {
            bVar3.b.itemNotificationBookCover.setVisibility(8);
            bVar3.b.itemNotificationProfileCover.setVisibility(8);
            bVar3.b.itemNotificationDefaultCover.setVisibility(0);
        } else {
            bVar3.b.itemNotificationDefaultCover.setVisibility(8);
            int imageType = d92Var.getImageType();
            if (imageType == 1) {
                bVar3.b.itemNotificationBookCover.setVisibility(8);
                bVar3.b.itemNotificationProfileCover.setVisibility(0);
                qk2.f(bVar3.a).n(ap.k(d92Var.getImage())).B(bVar3.b.itemNotificationProfileCover);
            } else if (imageType == 2) {
                bVar3.b.itemNotificationProfileCover.setVisibility(8);
                bVar3.b.itemNotificationBookCover.setVisibility(0);
                bVar3.b.itemNotificationBookCover.setAudioBookCover(false);
                bVar3.b.itemNotificationBookCover.z(ap.l(false, d92Var.getImage()), true);
            } else if (imageType == 3) {
                bVar3.b.itemNotificationProfileCover.setVisibility(8);
                bVar3.b.itemNotificationBookCover.setVisibility(0);
                bVar3.b.itemNotificationBookCover.setAudioBookCover(true);
                bVar3.b.itemNotificationBookCover.z(ap.l(true, d92Var.getImage()), true);
            }
        }
        if (d92Var.getTitle() != null) {
            bVar3.b.itemNotificationTitle.setHtmlText(Html.fromHtml(d92Var.getTitle()));
        }
        if (d92Var.getDescription() != null) {
            bVar3.b.itemNotificationDesc.setHtmlText(Html.fromHtml(d92Var.getDescription()));
        }
        if (d92Var.getCreationDate() != null) {
            bVar3.b.itemNotificationDate.setText(tf3.b(d92Var.getCreationDate()));
        }
        bVar3.b.itemNotificationActionView.setOnClickListener(new w51(bVar3, d92Var, i3));
        bVar3.b.getRoot().setOnClickListener(new v51(bVar3, d92Var, i4));
        bVar3.b.getRoot().setAlpha(d92Var.isSeen() ? 0.4f : 1.0f);
        return view;
    }

    @Override // defpackage.xq0
    public final uq0<d92> Z2() {
        if (this.P == null) {
            this.P = new a();
        }
        return this.P;
    }

    @Override // defpackage.xq0
    public final boolean e3() {
        return true;
    }

    @Override // defpackage.xq0
    public final boolean f3() {
        return true;
    }

    @Override // defpackage.xq0
    public final List<gv3> h3() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new gv3(this.h, 0, 1, 0));
        return arrayList;
    }

    @Override // defpackage.xq0, defpackage.t42, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.O = LayoutInflater.from(this.h);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        ((he0) this.a.c).a0(this);
    }

    @Override // defpackage.xq0, defpackage.t42, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        ((he0) this.a.c).I(this);
    }

    @Override // defpackage.t42
    public final CharSequence y2() {
        return getResources().getString(R.string.all_my_feeds);
    }

    @Override // defpackage.t42
    public final CharSequence z2() {
        return getResources().getString(R.string.all_my_feeds);
    }
}
