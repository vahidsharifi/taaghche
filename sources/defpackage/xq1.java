package defpackage;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import io.realm.l;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.presentation.TextView;
import ir.taaghche.generics.base.d;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class xq1 extends sb1 {
    public static final /* synthetic */ int K = 0;
    public View A;
    public jp B;
    public int C = -1;
    public boolean D;
    public TextView E;
    public ImageView F;
    public TextView G;
    public View.OnClickListener H;
    public View I;
    public MainActivity J;
    public oi3 p;
    public om q;
    public g60 r;
    public he0 s;
    public rt0 y;
    public boolean z;

    public class a implements vv1 {
        public a() {
        }

        @Override // defpackage.vv1
        public final void m() {
            xq1 xq1Var = xq1.this;
            int i = xq1.K;
            xq1Var.E2();
        }

        @Override // defpackage.vv1
        public final void o() {
        }
    }

    public class b implements dk2 {
        public b() {
        }

        @Override // defpackage.dk2
        public final void b(String str) {
            xq1.this.J.Y();
            if (ma0.m(str)) {
                return;
            }
            Toast.makeText(xq1.this.J, str, 0).show();
        }

        @Override // defpackage.dk2
        public final void c(String str) {
            xq1.this.J.Y();
            xq1 xq1Var = xq1.this;
            ((he0) xq1Var.p.c).L(xq1Var.B);
            if (!ma0.m(str)) {
                Toast.makeText(xq1.this.J, str, 0).show();
            }
            xq1.this.J2();
        }
    }

    public class c implements dk2 {
        public c() {
        }

        @Override // defpackage.dk2
        public final void b(String str) {
            xq1.this.J.Y();
            if (ma0.m(str)) {
                return;
            }
            Toast.makeText(xq1.this.J, str, 0).show();
        }

        @Override // defpackage.dk2
        public final void c(String str) {
            l lVarB;
            vr2 vr2VarM0;
            xq1.this.J.Y();
            xq1 xq1Var = xq1.this;
            dg1 dg1Var = xq1Var.p.c;
            int id = xq1Var.B.getId();
            he0 he0Var = (he0) dg1Var;
            synchronized (he0Var) {
                try {
                    lVarB = he0Var.a.b();
                    try {
                        lVarB.beginTransaction();
                        vr2VarM0 = lVarB.m0(bx3.class);
                        vr2VarM0.h("bookId", Integer.valueOf(id));
                    } catch (Exception e) {
                        pa.d(e);
                        pa.i(e);
                        e.printStackTrace();
                        lVarB.a();
                    }
                    if (((bx3) vr2VarM0.p()) != null) {
                        lVarB.a();
                        lVarB.close();
                    } else {
                        bx3 bx3Var = new bx3();
                        bx3Var.setBookId(id);
                        lVarB.k0(bx3Var);
                        lVarB.g();
                    }
                } finally {
                    lVarB.close();
                }
            }
            if (!ma0.m(str)) {
                Toast.makeText(xq1.this.J, str, 0).show();
            }
            xq1.this.J2();
        }
    }

    public class d implements vv1 {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ Runnable b;

        public d(boolean z, Runnable runnable) {
            this.a = z;
            this.b = runnable;
        }

        @Override // defpackage.vv1
        public final void m() {
            xq1.this.I2(this.a, this.b);
        }

        @Override // defpackage.vv1
        public final void o() {
        }
    }

    public class e extends b72<ap2> {
        public final /* synthetic */ Runnable a;

        public e(Runnable runnable) {
            this.a = runnable;
        }

        @Override // defpackage.b72
        public final void a(String str) {
            xq1.this.J.Y();
            if (ma0.m(str)) {
                return;
            }
            Toast.makeText(xq1.this.J, str, 0).show();
        }

        @Override // defpackage.b72
        public final void b(ap2 ap2Var) {
            xq1.this.J.Y();
            xq1 xq1Var = xq1.this;
            dg1 dg1Var = xq1Var.p.c;
            he0 he0Var = (he0) dg1Var;
            he0Var.U(xq1Var.B.getId(), true, ap2Var, this.a);
        }
    }

    public class f implements dk2 {
        public f() {
        }

        @Override // defpackage.dk2
        public final void b(String str) {
            xq1.this.J.Y();
            if (ma0.m(str)) {
                return;
            }
            Toast.makeText(xq1.this.J, str, 0).show();
        }

        @Override // defpackage.dk2
        public final void c(String str) {
            xq1.this.J.Y();
            xq1 xq1Var = xq1.this;
            ((he0) xq1Var.p.c).T(xq1Var.B.getId(), false, null);
            xq1 xq1Var2 = xq1.this;
            xq1Var2.y.d(new mv2(xq1Var2.B));
        }
    }

    public class g implements vv1 {
        public g() {
        }

        @Override // defpackage.vv1
        public final void m() {
            xq1.this.G2();
        }

        @Override // defpackage.vv1
        public final void o() {
        }
    }

    public static class h extends tb1 {
        public static final /* synthetic */ int D = 0;
        public TextView A;
        public TextView B;
        public View C;
        public oi3 p;
        public om q;
        public rm0 r;
        public jp s;
        public MainActivity y;
        public View z;

        public class a implements vv1 {
            public a() {
            }

            @Override // defpackage.vv1
            public final void m() {
                h hVar = h.this;
                int i = h.D;
                hVar.C2();
            }

            @Override // defpackage.vv1
            public final void o() {
            }
        }

        @Override // ir.taaghche.generics.base.d
        public final void A2(mc mcVar) {
            this.B.setTextColor(mcVar.I1(this.y));
            this.A.setTextColor(mcVar.I1(this.y));
            this.z.setBackgroundColor(mcVar.u0(this.y));
        }

        public final void C2() {
            if (!wv2.m()) {
                MainActivity mainActivity = this.y;
                if (mainActivity != null) {
                    defpackage.d.c(mainActivity, R.string.remove_from_archive_offline_error, null, null, null);
                    return;
                }
                return;
            }
            a aVar = new a();
            if (wv2.l()) {
                this.y.Q(getResources().getString(R.string.remove_from_library_confirm), getResources().getString(R.string.remove_from_library), getResources().getString(R.string.cancel), new ul3(this, 1));
            } else {
                this.y.w(aVar);
            }
        }

        @Override // ir.taaghche.generics.base.d, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
        public final void onCreate(@Nullable Bundle bundle) {
            this.y = (MainActivity) getActivity();
            jp jpVarDeserialize = jp.deserialize(getArguments());
            this.s = jpVarDeserialize;
            jp jpVarP = ((he0) this.p.c).p(jpVarDeserialize.getId());
            jpVarP.copyServerObject(this.s);
            this.s = jpVarP;
            super.onCreate(bundle);
        }

        @Override // ir.taaghche.generics.base.d
        public final View x2(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup) {
            View viewInflate = requireActivity().getLayoutInflater().inflate(R.layout.layout_library_delete_choices, (ViewGroup) null, false);
            this.C = viewInflate;
            this.z = viewInflate.findViewById(R.id.divider_choices);
            if (!this.s.isAudioBook() && this.s.matchWithFilter(5)) {
                this.C.findViewById(R.id.removeFilePanel).setVisibility(0);
            } else if (this.s.isAudioBook() && this.r.k(this.s)) {
                this.C.findViewById(R.id.removeFilePanel).setVisibility(0);
            } else {
                this.C.findViewById(R.id.removeFilePanel).setVisibility(8);
            }
            this.A = (TextView) this.C.findViewById(R.id.removeFromLibraryDes);
            this.B = (TextView) this.C.findViewById(R.id.removeFileDes);
            if (this.s.isMine()) {
                this.A.setText(getResources().getString(R.string.remove_from_library_des_buy));
                this.B.setText(getResources().getString(R.string.remove_book_files_des_buy));
            } else {
                this.A.setText(getResources().getString(R.string.remove_from_library_des_infinity));
                this.B.setText(getResources().getString(R.string.remove_book_files_des_infinity));
            }
            int i = 2;
            this.C.findViewById(R.id.removeFileBtn).setOnClickListener(new kz0(this, i));
            this.C.findViewById(R.id.removeFromLibraryBtn).setOnClickListener(new lz0(this, i));
            return this.C;
        }
    }

    @Override // ir.taaghche.generics.base.d
    public final void A2(mc mcVar) {
        this.I.setBackgroundColor(mcVar.u0(this.J));
        this.G.setTextColor(mcVar.Q1(this.J));
    }

    public final void D2(boolean z) {
        View viewFindViewById = this.A.findViewById(R.id.libraryBottomSheetHeaderBtnPanel);
        if (!z) {
            viewFindViewById.setVisibility(8);
            this.z = false;
            return;
        }
        viewFindViewById.setVisibility(0);
        View viewFindViewById2 = this.A.findViewById(R.id.libraryBottomSheetHeaderBookmarkBtn);
        this.E = (TextView) this.A.findViewById(R.id.libraryBottomSheetHeaderBookmarkTv);
        this.F = (ImageView) this.A.findViewById(R.id.libraryBottomSheetHeaderBookmarkImg);
        viewFindViewById2.setOnClickListener(new im3(this, 1));
        J2();
        this.A.findViewById(R.id.libraryBottomSheetHeaderFullVersionBtn).setOnClickListener(new hm3(this, 1));
        this.z = true;
    }

    public final void E2() {
        if (!wv2.m()) {
            MainActivity mainActivity = this.J;
            if (mainActivity != null) {
                defpackage.d.c(mainActivity, R.string.network_connection_error, null, null, null);
                return;
            }
            return;
        }
        a aVar = new a();
        if (!wv2.l()) {
            this.J.w(aVar);
            return;
        }
        dismiss();
        this.J.W();
        if (((he0) this.p.c).E(this.B.getId())) {
            this.p.b.u(this.B.getId(), new b());
        } else {
            this.p.b.w0(this.B.getId(), this.B.getRefId(), new c());
        }
    }

    public final void F2() {
        this.J.H0(this.B);
    }

    public final void G2() {
        if (!wv2.m()) {
            defpackage.d.c(this.J, R.string.network_error, null, null, null);
            return;
        }
        g gVar = new g();
        if (!wv2.l()) {
            this.J.w(gVar);
        } else {
            ic.l("review");
            this.J.X0(this.B.getId(), this.B.getCoverUri(), this.B.getType());
        }
    }

    public final void H2(jp jpVar, boolean z, int i) {
        Bundle bundleSerialize = jpVar.serialize(new Bundle());
        bundleSerialize.putSerializable("BUNDLE_IS_PREVIEW", Boolean.valueOf(z));
        bundleSerialize.putInt("BUNDLE_LIBRARY_USER_CATEGORY_ID", i);
        setArguments(bundleSerialize);
    }

    public final void I2(boolean z, @Nullable Runnable runnable) {
        if (!wv2.m()) {
            MainActivity mainActivity = this.J;
            if (mainActivity != null) {
                defpackage.d.c(mainActivity, R.string.remove_from_read_offline_error, null, null, null);
                return;
            }
            return;
        }
        d dVar = new d(z, runnable);
        if (!wv2.l()) {
            this.J.w(dVar);
            return;
        }
        ic.l("addtoread");
        this.J.W();
        if (z) {
            this.p.b.T(this.B.getId(), new e(runnable));
        } else {
            this.p.b.r(this.B.getId(), new f());
        }
    }

    public final void J2() {
        if (((he0) this.p.c).E(this.B.getId())) {
            this.E.setText(this.J.getString(R.string.remove_from_bookmarked));
            this.F.setVisibility(8);
        } else {
            this.E.setText(this.J.getString(R.string.bookmark_book));
            this.F.setVisibility(0);
            qk2.f(this.J).m(Integer.valueOf(R.drawable.ic_bookmark_green)).B(this.F);
        }
    }

    @Override // ir.taaghche.generics.base.d, com.google.android.material.bottomsheet.b, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        this.J = (MainActivity) getActivity();
        Bundle arguments = getArguments();
        this.B = jp.deserialize(arguments);
        this.D = ((Boolean) arguments.getSerializable("BUNDLE_IS_PREVIEW")).booleanValue();
        this.C = arguments.getInt("BUNDLE_LIBRARY_USER_CATEGORY_ID");
        if (this.B.isMine()) {
            jp jpVar = this.B;
            jpVar.setOnDesk(this.s.p(jpVar.getId()).isOnDesk());
        }
        return super.onCreateDialog(bundle);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00a4  */
    @Override // ir.taaghche.generics.base.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View x2(android.view.LayoutInflater r5, @androidx.annotation.Nullable android.view.ViewGroup r6) {
        /*
            r4 = this;
            r0 = 2131558703(0x7f0d012f, float:1.874273E38)
            r1 = 0
            android.view.View r5 = r5.inflate(r0, r6, r1)
            r4.A = r5
            r6 = 2131363194(0x7f0a057a, float:1.834619E38)
            android.view.View r5 = r5.findViewById(r6)
            r4.I = r5
            android.view.View r5 = r4.A
            r6 = 2131363188(0x7f0a0574, float:1.8346178E38)
            android.view.View r5 = r5.findViewById(r6)
            ir.mservices.presentation.TextView r5 = (ir.mservices.presentation.TextView) r5
            r4.G = r5
            jp r6 = r4.B
            java.lang.String r6 = r6.getTitle()
            r5.setText(r6)
            android.view.View r5 = r4.A
            r6 = 2131363185(0x7f0a0571, float:1.8346172E38)
            android.view.View r5 = r5.findViewById(r6)
            ir.mservices.presentation.BookCoverImageView r5 = (ir.mservices.presentation.BookCoverImageView) r5
            om r6 = r4.q
            jp r0 = r4.B
            boolean r0 = r0.isAudioBook()
            jp r2 = r4.B
            int r2 = r2.getId()
            jp r3 = r4.B
            java.lang.String r3 = r3.getCoverUri()
            android.net.Uri r6 = r6.b(r0, r2, r3)
            jp r0 = r4.B
            boolean r0 = r0.isShowOverlay()
            r5.y(r6, r0)
            jp r6 = r4.B
            boolean r6 = r6.isAudioBook()
            r5.setAudioBookCover(r6)
            android.view.View r6 = r4.A
            r0 = 2131363186(0x7f0a0572, float:1.8346174E38)
            android.view.View r6 = r6.findViewById(r0)
            ir.mservices.presentation.TextView r6 = (ir.mservices.presentation.TextView) r6
            ir.mservices.mybook.core.MainActivity r0 = r4.J
            android.content.res.Resources r2 = r4.getResources()
            r3 = 2131952950(0x7f130536, float:1.9542357E38)
            java.lang.String r2 = r2.getString(r3)
            android.text.SpannableString r0 = defpackage.qk2.k(r0, r2)
            r6.setTextNormally(r0)
            boolean r6 = r4.D
            r0 = 1
            if (r6 != 0) goto La4
            jp r6 = r4.B
            boolean r6 = r6.isBorrowed()
            if (r6 != 0) goto La4
            oi3 r6 = r4.p
            dg1 r6 = r6.c
            jp r2 = r4.B
            int r2 = r2.getId()
            he0 r6 = (defpackage.he0) r6
            boolean r6 = r6.E(r2)
            if (r6 == 0) goto La5
            jp r6 = r4.B
            boolean r6 = r6.hasOwner()
            if (r6 != 0) goto La5
        La4:
            r1 = 1
        La5:
            r4.D2(r1)
            android.view.View r6 = r4.A
            ro r1 = new ro
            r1.<init>(r4, r5, r0)
            r6.setOnClickListener(r1)
            android.view.View r5 = r4.A
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xq1.x2(android.view.LayoutInflater, android.view.ViewGroup):android.view.View");
    }

    @Override // ir.taaghche.generics.base.d
    public List<d.a> y2() {
        List arrayList;
        d.e eVar;
        int i = 2;
        d.e eVar2 = new d.e(getString(R.string.share), new xx(this, i));
        d.e eVar3 = new d.e(getString(R.string.write_edit_review), new lg3(this, i));
        d.e eVar4 = new d.e(getString(R.string.add_to_desk), new kg3(this, i));
        int i2 = 1;
        d.e eVar5 = new d.e(getString(R.string.add_to_read), new x10(this, i2));
        d.e eVar6 = new d.e(getString(R.string.remove_from_read), new ty(this, i2));
        d.e eVar7 = new d.e(getString(R.string.remove), new sy(this, i2));
        d.e eVar8 = new d.e(getString(R.string.remove_choices), new yy(this, i2));
        ArrayList arrayList2 = new ArrayList();
        List<qs1> listV = ((he0) this.p.c).v();
        dg1 dg1Var = this.p.c;
        int id = this.B.getId();
        he0 he0Var = (he0) dg1Var;
        synchronized (he0Var) {
            l lVarB = he0Var.a.b();
            try {
                try {
                    jp jpVarR = he0Var.r(lVarB, id);
                    arrayList = jpVarR == null ? new ArrayList() : lVarB.a0(jpVarR.getLibraryUserCategories());
                } catch (Exception e2) {
                    pa.d(e2);
                    e2.printStackTrace();
                    lVarB.close();
                    arrayList = new ArrayList();
                }
            } finally {
                lVarB.close();
            }
        }
        d.e eVar9 = null;
        int i3 = 0;
        if (((ArrayList) listV).size() == 0) {
            eVar = new d.e(getString(R.string.create_user_category_and_add), new uq1(this, i3));
        } else if (arrayList.size() == 0) {
            eVar = new d.e(getString(R.string.add_book_to_userCategory), new xo(this, i2));
        } else if (this.C == -1) {
            eVar = new d.e(getString(R.string.edit_category), new tq1(this, i3));
        } else {
            d.e eVar10 = new d.e(getString(R.string.edit_category), new sq1(this, i3));
            eVar9 = new d.e(getString(R.string.delete_user_from_category), new vq1(this, i3));
            eVar = eVar10;
            i3 = 1;
        }
        arrayList2.add(eVar);
        if (i3 != 0) {
            arrayList2.add(eVar9);
        }
        arrayList2.add(eVar2);
        if (this.B.hasOwner()) {
            arrayList2.add(eVar3);
        }
        if (!this.B.isOnDesk() && this.r.g().readingTimeShow.booleanValue()) {
            arrayList2.add(eVar4);
        }
        if (this.B.hasOwner()) {
            if (this.B.isRead()) {
                arrayList2.add(eVar6);
            } else {
                arrayList2.add(eVar5);
            }
        }
        if (this.D) {
            arrayList2.add(eVar7);
        } else {
            arrayList2.add(eVar8);
        }
        return arrayList2;
    }
}
