package defpackage;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.mybook.databinding.ItemLibraryBookFooterBinding;
import ir.taaghche.generics.base.d;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"ViewConstructor"})
public final class jr1 extends FrameLayout {
    public final ItemLibraryBookFooterBinding a;
    public final b b;
    public final a c;
    public final p62<nm> d;
    public final pq1 e;
    public final MainActivity f;
    public final LinearLayout g;
    public final om h;
    public final g60 i;
    public final rm0 j;
    public final pk2 k;
    public final int l;
    public final int m;
    public jp n;
    public boolean o;

    public class a extends nm {
        public a(Context context) {
            super(context);
        }

        @Override // defpackage.nm
        public final void A() {
            jr1.this.d.f();
        }

        @Override // defpackage.nm
        public final void B() {
            jr1.this.d.i();
        }
    }

    public class b extends te {
        public b(Context context) {
            super(context);
        }

        @Override // defpackage.te
        public final void H() {
            jr1.this.e.l();
        }

        @Override // defpackage.te
        public final void I() {
            jr1.this.e.q();
        }
    }

    public jr1(MainActivity mainActivity, int i, int i2) {
        super(mainActivity);
        this.f = mainActivity;
        this.m = i;
        this.l = i2;
        oi3 oi3Var = mainActivity.a;
        this.i = mainActivity.e;
        this.h = mainActivity.b;
        this.j = mainActivity.c;
        pk2 pk2Var = mainActivity.f;
        this.k = pk2Var;
        ItemLibraryBookFooterBinding itemLibraryBookFooterBindingInflate = ItemLibraryBookFooterBinding.inflate(LayoutInflater.from(mainActivity));
        this.a = itemLibraryBookFooterBindingInflate;
        int iC = qk2.c(32.0f, mainActivity);
        setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
        setClipToPadding(false);
        a aVar = new a(mainActivity);
        this.c = aVar;
        this.d = new p62<>(mainActivity, mainActivity.a, mainActivity.c, mainActivity.f, aVar, i);
        int i3 = ap.i();
        cp cpVar = ap.g;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i3, cpVar == null ? 0 : cpVar.j);
        layoutParams.setMargins(mainActivity.getResources().getDimensionPixelSize(R.dimen.new_half_large_padding), mainActivity.getResources().getDimensionPixelSize(R.dimen.new_half_large_padding), mainActivity.getResources().getDimensionPixelSize(R.dimen.new_half_large_padding), mainActivity.getResources().getDimensionPixelSize(R.dimen.new_half_large_padding) + iC);
        layoutParams.gravity = 49;
        aVar.setLayoutParams(layoutParams);
        addView(aVar, 0);
        b bVar = new b(getContext());
        this.b = bVar;
        this.e = new pq1(mainActivity, oi3Var, pk2Var, bVar, i, 0);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(ap.i(), ap.i());
        layoutParams2.setMargins(mainActivity.getResources().getDimensionPixelSize(R.dimen.new_half_large_padding), mainActivity.getResources().getDimensionPixelSize(R.dimen.new_half_large_padding), mainActivity.getResources().getDimensionPixelSize(R.dimen.new_half_large_padding), mainActivity.getResources().getDimensionPixelSize(R.dimen.new_half_large_padding) + iC);
        layoutParams2.gravity = 49;
        bVar.setLayoutParams(layoutParams2);
        addView(bVar, 0);
        LinearLayout linearLayout = (LinearLayout) itemLibraryBookFooterBindingInflate.getRoot();
        this.g = linearLayout;
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(layoutParams2.width, iC);
        layoutParams3.gravity = 81;
        layoutParams3.setMargins((int) mainActivity.getResources().getDimension(R.dimen.new_half_large_padding), 0, (int) mainActivity.getResources().getDimension(R.dimen.new_half_large_padding), (int) mainActivity.getResources().getDimension(R.dimen.new_half_large_padding));
        linearLayout.setLayoutParams(layoutParams3);
        addView(linearLayout, 0);
        mc mcVarB = qk3.b();
        itemLibraryBookFooterBindingInflate.getRoot().setBackgroundColor(mcVarB.S1(mainActivity));
        itemLibraryBookFooterBindingInflate.libraryBookMoreImage.setColorFilter(mcVarB.c0(mainActivity));
        itemLibraryBookFooterBindingInflate.libraryBookCloudImage.setColorFilter(mcVarB.T0(mainActivity));
        itemLibraryBookFooterBindingInflate.libraryBookDes.setTextColor(mcVarB.Q1(mainActivity));
        itemLibraryBookFooterBindingInflate.libraryBookBuyBtn.setTextColor(mcVarB.A(mainActivity));
        itemLibraryBookFooterBindingInflate.libraryBookBuyBtn.setBackground(mcVarB.N0(mainActivity));
    }

    public final void a() {
        kr1 kr1Var;
        if (this.m == 5 && (kr1Var = ic.b) != null) {
            kr1Var.c("lb_click_bookmore", null);
        }
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new d.c(R.drawable.bottom_navigation_unlimited, this.f.getString(R.string.extend_subscription_hamegani), new kg3(this, 10)));
            arrayList.add(new d.c(R.drawable.ic_buy, this.f.getString(R.string.buy_this_book), new x10(this, 6)));
            this.f.P(arrayList);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void b(jp jpVar, boolean z) {
        this.o = jpVar.matchWithFilter(2);
        this.n = jpVar;
        if (ma0.m(jpVar.getRefId())) {
            jpVar.setRefId("Library");
        }
        final boolean z2 = wv2.l() && this.i.d().subscriptionRemainingTime > 0;
        boolean zAreAudioFilesDownloaded = jpVar.isAudioBook() ? jpVar.areAudioFilesDownloaded() : jpVar.matchWithFilter(1);
        if (jpVar.isAudioBook()) {
            this.c.setVisibility(8);
            this.b.setVisibility(0);
            b bVar = this.b;
            StringBuilder sbA = p12.a("کتاب صوتی ");
            sbA.append(jpVar.getTitle());
            bVar.setContentDescription(sbA.toString());
            this.b.y(this.h.b(jpVar.isAudioBook(), jpVar.getId(), jpVar.getCoverUri()), jpVar.isShowOverlay());
        } else {
            this.c.setVisibility(0);
            this.b.setVisibility(8);
            a aVar = this.c;
            StringBuilder sbA2 = p12.a("کتاب متنی ");
            sbA2.append(jpVar.getTitle());
            aVar.setContentDescription(sbA2.toString());
            this.c.W.y(this.h.b(jpVar.isAudioBook(), jpVar.getId(), jpVar.getCoverUri()), jpVar.isShowOverlay());
        }
        this.b.s();
        this.c.W.s();
        this.e.r(jpVar, null);
        this.d.g(jpVar, this.o, jpVar.isBorrowed());
        if (z) {
            this.g.setVisibility(8);
        } else {
            this.g.setVisibility(0);
        }
        if (zAreAudioFilesDownloaded) {
            this.a.libraryBookCloudImage.setVisibility(8);
        } else {
            this.a.libraryBookCloudImage.setVisibility(0);
        }
        if (jpVar.isRead()) {
            this.a.libraryBookDes.setVisibility(0);
            this.a.libraryBookDes.setText(getResources().getString(R.string.read_book));
        } else if (!zAreAudioFilesDownloaded || jpVar.getReadPortion() < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            this.a.libraryBookDes.setVisibility(8);
        } else {
            this.a.libraryBookDes.setVisibility(0);
            this.a.libraryBookDes.setText(String.format("%s٪", tf3.a((int) (jpVar.getReadPortion() * 100.0d))));
        }
        boolean z3 = this.k.d() == jpVar.getId();
        int i = 6;
        if (jpVar.isAudioBook()) {
            if (!jpVar.isBorrowed()) {
                this.b.w();
            } else if (this.m == 6) {
                this.b.F(z2, z3 && jpVar.hasAudioFileOnLocal());
            } else {
                this.b.D(z2, z3 && jpVar.hasAudioFileOnLocal());
            }
        } else if (!jpVar.isBorrowed()) {
            this.c.z();
        } else if (this.m == 6) {
            this.c.W.F(z2, z3 && zAreAudioFilesDownloaded);
        } else {
            this.c.W.D(z2, z3 && zAreAudioFilesDownloaded);
        }
        if (jpVar.isAudioBook()) {
            this.b.setOnClickListener(new View.OnClickListener() { // from class: hr1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    jr1 jr1Var = this.a;
                    boolean z4 = z2;
                    jr1Var.getClass();
                    if (wv2.m()) {
                        if (!jr1Var.n.isBorrowed()) {
                            jr1Var.e.j();
                            return;
                        } else if (z4) {
                            jr1Var.e.j();
                            return;
                        } else {
                            jr1Var.a();
                            return;
                        }
                    }
                    boolean z5 = wv2.l() && jr1Var.n.isMine();
                    boolean z6 = jr1Var.n.getCurrentPrice(jr1Var.f.g.e()) == 0.0f;
                    boolean z7 = jr1Var.k.d() == jr1Var.n.getId();
                    if (((jr1Var.n.isBorrowed() && z4 && z7) || z5 || z6) && jr1Var.j.k(jr1Var.n)) {
                        jr1Var.f.s(jr1Var.n);
                    } else {
                        jr1Var.f.U(null, jr1Var.getResources().getString(R.string.network_error), null, null);
                    }
                }
            });
        } else {
            this.c.setOnClickListener(new View.OnClickListener() { // from class: ir1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    jr1 jr1Var = this.a;
                    boolean z4 = z2;
                    jr1Var.getClass();
                    if (wv2.m()) {
                        if (!jr1Var.n.isBorrowed()) {
                            jr1Var.d.c();
                            return;
                        } else if (z4) {
                            jr1Var.d.c();
                            return;
                        } else {
                            jr1Var.a();
                            return;
                        }
                    }
                    boolean z5 = false;
                    boolean z6 = wv2.l() && jr1Var.n.isMine();
                    boolean z7 = jr1Var.k.d() == jr1Var.n.getId();
                    boolean zMatchWithFilter = jr1Var.n.matchWithFilter(1);
                    boolean z8 = jr1Var.n.getCurrentPrice(jr1Var.f.g.e()) == 0.0f;
                    if ((jr1Var.n.isBorrowed() && z4 && z7) || z8 || (z6 && zMatchWithFilter)) {
                        wm0 wm0VarF = jr1Var.j.f(jr1Var.n.getDownloadId(false));
                        if (wm0VarF != null && ((xm0) wm0VarF).f == 140) {
                            z5 = true;
                        }
                        if (z5) {
                            jr1Var.d.c();
                            return;
                        }
                    } else if (jr1Var.o && jr1Var.n.isSample()) {
                        jr1Var.d.c();
                        return;
                    }
                    jr1Var.f.U(null, jr1Var.getResources().getString(R.string.network_error), null, null);
                }
            });
        }
        if (this.o) {
            this.a.libraryBookCloudImage.setVisibility(8);
            this.a.libraryBookDes.setVisibility(8);
            this.a.libraryBookBuyBtn.setVisibility(0);
            this.a.libraryBookBuyBtn.setOnClickListener(new ro(this, jpVar, 3));
        } else {
            this.a.libraryBookBuyBtn.setVisibility(8);
        }
        this.a.libraryBookMoreImage.setContentDescription(getResources().getString(R.string.book_details_more_menu_hint));
        this.a.libraryBookMoreImage.setOnClickListener(new xx(this, i));
    }

    public ItemLibraryBookFooterBinding getBinding() {
        return this.a;
    }

    public View getView() {
        return this;
    }

    public void setBook(jp jpVar) {
        b(jpVar, false);
    }
}
