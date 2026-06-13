package defpackage;

import android.content.Context;
import android.text.Html;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.ImageView;
import android.widget.ListView;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.exoplayer2.util.Log;
import com.google.firebase.analytics.FirebaseAnalytics;
import ir.mservices.mybook.R;
import ir.mservices.mybook.adapters.content.ContentBoxBookViewHolder;
import ir.mservices.mybook.adapters.content.ContentBoxGeneralViewHolder;
import ir.mservices.mybook.adapters.content.ContentBoxHeaderViewHolder;
import ir.mservices.mybook.adapters.featuredBox.FeaturedBoxViewHolder;
import ir.mservices.mybook.adapters.showGenreBox.GenreBoxViewHolder;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.mybook.viewholder.BoxHeaderViewHolder;
import ir.mservices.mybook.viewholder.CellViewHolder;
import ir.mservices.mybook.viewholder.GenericItemViewHolder;
import ir.mservices.mybook.viewholder.RowViewHolder;
import ir.mservices.presentation.BookCoverImageView;
import ir.mservices.presentation.TextView;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ap {
    public static FragmentActivity f;
    public static cp g;
    public final LayoutInflater a;
    public final int b;
    public final String c;
    public ListView d;
    public pk2 e;

    public class a implements GenreBoxViewHolder.a {
        public final /* synthetic */ b a;
        public final /* synthetic */ Runnable b;

        public a(b bVar, Runnable runnable) {
            this.a = bVar;
            this.b = runnable;
        }
    }

    public interface b {
    }

    public ap(int i, String str, pk2 pk2Var) {
        this.a = LayoutInflater.from(f);
        this.b = i;
        this.c = str;
        this.e = pk2Var;
    }

    public static int a(boolean z, boolean z2) {
        cp cpVar = g;
        if (cpVar == null) {
            return 0;
        }
        return cpVar.e(z, z2);
    }

    public static int b() {
        cp cpVar = g;
        if (cpVar == null) {
            return 0;
        }
        if (cpVar.d) {
            return qk2.c(85.0f, cpVar.a);
        }
        double dimensionPixelSize = (cpVar.b - cpVar.a.getResources().getDimensionPixelSize(R.dimen.new_large_padding)) - (cpVar.a.getResources().getDimensionPixelSize(R.dimen.new_small_padding) * 6);
        Double.isNaN(dimensionPixelSize);
        Double.isNaN(dimensionPixelSize);
        return (int) (dimensionPixelSize / 3.5d);
    }

    public static int c() {
        cp cpVar = g;
        if (cpVar == null) {
            return 0;
        }
        return cpVar.h;
    }

    public static int d() {
        cp cpVar = g;
        if (cpVar == null) {
            return 0;
        }
        return cpVar.g;
    }

    public static int e(boolean z, boolean z2) {
        cp cpVar = g;
        if (cpVar == null) {
            return 0;
        }
        return (int) (cpVar.a.getResources().getDimension(R.dimen.new_large_padding) + cpVar.a.getResources().getDimension(R.dimen.new_small_padding) + cpVar.a.getResources().getDimension(R.dimen.new_medium_padding) + cpVar.h + (z2 ? cpVar.a.getResources().getDimension(R.dimen.text_size_small_height) * 2 : 0.0f) + (z ? cpVar.a.getResources().getDimension(R.dimen.new_micro_padding) : 0.0f) + (z ? cpVar.a.getResources().getDimension(R.dimen.price_btn_height) : 0.0f));
    }

    public static int f() {
        cp cpVar = g;
        if (cpVar == null) {
            return 0;
        }
        return cpVar.g();
    }

    public static int g() {
        cp cpVar = g;
        if (cpVar == null) {
            return 0;
        }
        return cpVar.m;
    }

    public static int h() {
        cp cpVar = g;
        if (cpVar == null) {
            return 0;
        }
        if (cpVar.j()) {
            int i = cpVar.f;
            if (i == 0) {
                return 5;
            }
            return i;
        }
        int i2 = cpVar.e;
        if (i2 == 0) {
            return 2;
        }
        return i2;
    }

    public static int i() {
        cp cpVar = g;
        if (cpVar == null) {
            return 0;
        }
        return cpVar.i;
    }

    public static int j() {
        cp cpVar = g;
        if (cpVar == null) {
            return 0;
        }
        return (cpVar.b - ((cpVar.a.getResources().getDimensionPixelSize(R.dimen.new_small_padding) * 4) + (cpVar.a.getResources().getDimensionPixelSize(R.dimen.new_large_padding) * 2))) / 5;
    }

    public static String k(String str) {
        return ma0.e(str, qk2.c(50.0f, f), qk2.c(50.0f, f));
    }

    public static String l(boolean z, String str) {
        return z ? ma0.e(str, d(), d()) : ma0.e(str, d(), c());
    }

    public static int m() {
        cp cpVar = g;
        if (cpVar == null) {
            return 0;
        }
        return cpVar.c;
    }

    public static int n() {
        cp cpVar = g;
        if (cpVar == null) {
            return 0;
        }
        return cpVar.n;
    }

    public static int o() {
        cp cpVar = g;
        if (cpVar == null) {
            return 0;
        }
        return cpVar.k;
    }

    public static boolean p() {
        cp cpVar = g;
        if (cpVar == null) {
            return false;
        }
        return cpVar.j();
    }

    public static boolean q() {
        cp cpVar = g;
        if (cpVar == null) {
            return false;
        }
        return cpVar.d;
    }

    public final void r(eu3 eu3Var, final int i, int i2, final vt1 vt1Var, final jo joVar, b bVar, Runnable runnable) {
        jp jpVar;
        jp jpVar2;
        jp jpVar3;
        jp jpVar4;
        boolean z;
        int iE;
        ImageView imageView;
        StringBuilder sb;
        String str;
        int dimension;
        switch (i2) {
            case 0:
                vr vrVar = (vr) eu3Var;
                iq iqVar = vt1Var.c;
                iqVar.applyBoxTheme(vrVar.c, qk3.b());
                qm bookData = iqVar.getBookData();
                vrVar.h = bookData;
                vrVar.d.b(bookData, iqVar.getDestination(), true, iqVar.title, String.valueOf(iqVar.bannerId));
                if (bookData.hasTextbook) {
                    vrVar.c.getLayoutParams().height = e(bookData.showPrice, bookData.showTitle);
                } else {
                    ViewGroup.LayoutParams layoutParams = vrVar.c.getLayoutParams();
                    boolean z2 = bookData.showPrice;
                    boolean z3 = bookData.showTitle;
                    cp cpVar = g;
                    if (cpVar != null) {
                        dimension = (int) (cpVar.a.getResources().getDimension(R.dimen.new_large_padding) + cpVar.a.getResources().getDimension(R.dimen.new_small_padding) + cpVar.a.getResources().getDimension(R.dimen.new_medium_padding) + cpVar.g + (z3 ? cpVar.a.getResources().getDimension(R.dimen.text_size_small_height) * 2 : 0.0f) + (z2 ? cpVar.a.getResources().getDimension(R.dimen.new_micro_padding) : 0.0f) + (z2 ? cpVar.a.getResources().getDimension(R.dimen.price_btn_height) : 0.0f));
                    }
                    layoutParams.height = dimension;
                }
                vrVar.b(bookData.scrollValue);
                return;
            case 1:
                wr wrVar = (wr) eu3Var;
                iq iqVar2 = vt1Var.c;
                iqVar2.applyBoxTheme(wrVar.c, qk3.b());
                qm bookData2 = iqVar2.getBookData();
                wrVar.e = bookData2;
                wrVar.d.b(bookData2, true, iqVar2.getDestination(), String.valueOf(iqVar2.bannerId), iqVar2.title);
                AbsListView.LayoutParams layoutParams2 = (AbsListView.LayoutParams) wrVar.c.getLayoutParams();
                z = bookData2.getRankTitles().length != 0;
                cp cpVar2 = g;
                if (cpVar2 != null) {
                    if (z) {
                        dimension = qk2.c(cpVar2.d ? 50.0f : 35.0f, cpVar2.a);
                    }
                    dimension += cpVar2.i() * 3;
                }
                layoutParams2.height = dimension;
                wrVar.b(wrVar.e.scrollValue);
                return;
            case 2:
                yr yrVar = (yr) eu3Var;
                iq iqVar3 = vt1Var.c;
                iqVar3.applyBoxTheme(yrVar.c, qk3.b());
                qm bookData3 = iqVar3.getBookData();
                yrVar.e = bookData3;
                yrVar.d.b(bookData3, true, iqVar3.getDestination(), String.valueOf(iqVar3.bannerId), iqVar3.title);
                AbsListView.LayoutParams layoutParams3 = (AbsListView.LayoutParams) yrVar.c.getLayoutParams();
                if (layoutParams3 != null) {
                    if (bookData3.hasTextbook) {
                        cp cpVar3 = g;
                        layoutParams3.height = cpVar3 != null ? (int) (cpVar3.a.getResources().getDimension(R.dimen.new_large_padding) + cpVar3.a.getResources().getDimension(R.dimen.new_medium_padding) + (cpVar3.l * 1.48f)) : 0;
                    } else {
                        cp cpVar4 = g;
                        layoutParams3.height = cpVar4 != null ? (int) (cpVar4.a.getResources().getDimension(R.dimen.new_large_padding) + cpVar4.a.getResources().getDimension(R.dimen.new_medium_padding) + cpVar4.l) : 0;
                    }
                }
                yrVar.b(bookData3.scrollValue);
                return;
            case 3:
                xr xrVar = (xr) eu3Var;
                iq iqVar4 = vt1Var.c;
                iqVar4.applyBoxTheme(xrVar.c, qk3.b());
                qm bookData4 = iqVar4.getBookData();
                xrVar.e = bookData4;
                xrVar.d.b(bookData4, true, iqVar4.getDestination(), String.valueOf(iqVar4.bannerId), iqVar4.title);
                AbsListView.LayoutParams layoutParams4 = (AbsListView.LayoutParams) xrVar.c.getLayoutParams();
                if (bookData4.getSecondRowbooks().length == 0) {
                    boolean z4 = bookData4.hasTextbook;
                    boolean z5 = bookData4.showPrice;
                    boolean z6 = bookData4.hasOffInFirstRow;
                    cp cpVar5 = g;
                    if (cpVar5 != null) {
                        int dimensionPixelSize = (z4 ? cpVar5.o : cpVar5.n) + 0;
                        if (z5) {
                            dimensionPixelSize += cpVar5.a.getResources().getDimensionPixelSize(R.dimen.new_small_padding) + cpVar5.a.getResources().getDimensionPixelSize(R.dimen.price_btn_height);
                        }
                        if (z5 && z6) {
                            dimensionPixelSize += cpVar5.a.getResources().getDimensionPixelSize(R.dimen.text_size_small_height);
                        }
                        dimension = cpVar5.a.getResources().getDimensionPixelSize(R.dimen.new_large_padding) + cpVar5.a.getResources().getDimensionPixelSize(R.dimen.new_medium_padding) + dimensionPixelSize;
                    }
                    layoutParams4.height = dimension;
                } else {
                    boolean z7 = bookData4.hasTextbook;
                    boolean z8 = bookData4.hasTextbookInSecondRow;
                    boolean z9 = bookData4.showPrice;
                    boolean z10 = bookData4.hasOffInFirstRow;
                    boolean z11 = bookData4.hasOffInSecondRow;
                    cp cpVar6 = g;
                    if (cpVar6 != null) {
                        int dimensionPixelSize2 = (z7 ? cpVar6.o : cpVar6.n) + 0 + (z8 ? cpVar6.o : cpVar6.n);
                        if (z9) {
                            dimensionPixelSize2 += (cpVar6.a.getResources().getDimensionPixelSize(R.dimen.new_small_padding) + cpVar6.a.getResources().getDimensionPixelSize(R.dimen.price_btn_height)) * 2;
                        }
                        if (z9 && z10) {
                            dimensionPixelSize2 += cpVar6.a.getResources().getDimensionPixelSize(R.dimen.text_size_small_height);
                        }
                        if (z9 && z11) {
                            dimensionPixelSize2 += cpVar6.a.getResources().getDimensionPixelSize(R.dimen.text_size_small_height);
                        }
                        dimension = cpVar6.a.getResources().getDimensionPixelSize(R.dimen.new_large_padding) + cpVar6.a.getResources().getDimensionPixelSize(R.dimen.new_medium_padding) + cpVar6.a.getResources().getDimensionPixelSize(R.dimen.new_medium_padding) + dimensionPixelSize2;
                    }
                    layoutParams4.height = dimension;
                }
                qk3.b();
                xrVar.b(bookData4.scrollValue);
                return;
            case 4:
                jp jpVar5 = null;
                FeaturedBoxViewHolder featuredBoxViewHolder = (FeaturedBoxViewHolder) eu3Var;
                iq iqVar5 = vt1Var.c;
                featuredBoxViewHolder.getClass();
                if (iqVar5 == null) {
                    return;
                }
                mc mcVarB = qk3.b();
                String str2 = iqVar5.backgroundConfig.whiteColor;
                if (qk2.t(iqVar5.getHeaderColor(featuredBoxViewHolder.b, iqVar5, mcVarB))) {
                    TextView textView = featuredBoxViewHolder.title;
                    textView.setTextColor(ContextCompat.getColor(textView.getContext(), R.color.white));
                    featuredBoxViewHolder.subTitle.setTextColor(ContextCompat.getColor(featuredBoxViewHolder.title.getContext(), R.color.text_light_third));
                } else {
                    featuredBoxViewHolder.title.setTextColor(ViewCompat.MEASURED_STATE_MASK);
                    featuredBoxViewHolder.subTitle.setTextColor(ContextCompat.getColor(featuredBoxViewHolder.title.getContext(), R.color.text_third));
                }
                iqVar5.applyBoxTheme(featuredBoxViewHolder.b, qk3.b());
                if (iqVar5.getBookData().hasTextbook) {
                    featuredBoxViewHolder.bookPanel.getLayoutParams().height = (featuredBoxViewHolder.c.getResources().getDimensionPixelSize(R.dimen.new_medium_padding) + (g == null ? 0 : (int) (r12.m * 1.48f))) - qk2.c(8.0f, featuredBoxViewHolder.c);
                } else {
                    featuredBoxViewHolder.bookPanel.getLayoutParams().height = (featuredBoxViewHolder.c.getResources().getDimensionPixelSize(R.dimen.new_medium_padding) + g()) - qk2.c(8.0f, featuredBoxViewHolder.c);
                }
                tw1 tw1Var = iqVar5.logo;
                if (tw1Var == null || ma0.m(tw1Var.imageUrl)) {
                    featuredBoxViewHolder.logo.setVisibility(8);
                    featuredBoxViewHolder.logo.setClickable(false);
                } else {
                    featuredBoxViewHolder.logo.setVisibility(0);
                    qk2.f(featuredBoxViewHolder.c).n(ma0.f(iqVar5.logo.imageUrl, 0, qk2.c(60.0f, featuredBoxViewHolder.c))).B(featuredBoxViewHolder.logo);
                    featuredBoxViewHolder.logo.setOnClickListener(new nx0(featuredBoxViewHolder, iqVar5));
                    featuredBoxViewHolder.logo.setClickable(true);
                }
                if (ma0.m(iqVar5.title)) {
                    featuredBoxViewHolder.title.setVisibility(8);
                    featuredBoxViewHolder.title.setClickable(false);
                } else {
                    featuredBoxViewHolder.title.setText(iqVar5.title);
                    featuredBoxViewHolder.title.setVisibility(0);
                    featuredBoxViewHolder.title.setOnClickListener(new ox0(featuredBoxViewHolder, iqVar5));
                    featuredBoxViewHolder.title.setClickable(true);
                }
                if (ma0.m(iqVar5.subtitle)) {
                    featuredBoxViewHolder.subTitle.setVisibility(8);
                    featuredBoxViewHolder.subTitle.setClickable(false);
                } else {
                    featuredBoxViewHolder.subTitle.setText(iqVar5.subtitle);
                    featuredBoxViewHolder.subTitle.setVisibility(0);
                    featuredBoxViewHolder.subTitle.setOnClickListener(new px0(featuredBoxViewHolder, iqVar5));
                    featuredBoxViewHolder.subTitle.setClickable(true);
                }
                if (ma0.m(iqVar5.getActionConfig().text)) {
                    featuredBoxViewHolder.callToActionPanel.setVisibility(8);
                    featuredBoxViewHolder.b.setOnClickListener(new rx0(featuredBoxViewHolder, iqVar5));
                    featuredBoxViewHolder.callToActionPanel.setClickable(false);
                    featuredBoxViewHolder.b.setClickable(true);
                } else {
                    featuredBoxViewHolder.callToActionPanel.setVisibility(0);
                    featuredBoxViewHolder.callToActionText.setText(iqVar5.getActionConfig().text);
                    featuredBoxViewHolder.callToActionText.setTextColor(ma0.o(iqVar5.getActionConfig().textColor));
                    featuredBoxViewHolder.callToActionPanel.setBackgroundColor(ma0.o(iqVar5.getActionConfig().backgroundColor));
                    featuredBoxViewHolder.callToActionPanel.setOnClickListener(new qx0(featuredBoxViewHolder, iqVar5));
                    featuredBoxViewHolder.callToActionPanel.setClickable(true);
                    featuredBoxViewHolder.b.setClickable(false);
                }
                ArrayList arrayList = new ArrayList();
                if (iqVar5.getBookData().getBooks().length > 3) {
                    jpVar = iqVar5.getBookData().getBooks()[3];
                    arrayList.add(jpVar);
                } else {
                    jpVar = null;
                }
                if (iqVar5.getBookData().getBooks().length > 1) {
                    jpVar2 = iqVar5.getBookData().getBooks()[1];
                    arrayList.add(jpVar2);
                } else {
                    jpVar2 = null;
                }
                if (iqVar5.getBookData().getBooks().length > 0) {
                    jpVar3 = iqVar5.getBookData().getBooks()[0];
                    arrayList.add(jpVar3);
                } else {
                    jpVar3 = null;
                }
                if (iqVar5.getBookData().getBooks().length > 2) {
                    jpVar4 = iqVar5.getBookData().getBooks()[2];
                    arrayList.add(jpVar4);
                } else {
                    jpVar4 = null;
                }
                if (iqVar5.getBookData().getBooks().length > 4) {
                    jpVar5 = iqVar5.getBookData().getBooks()[4];
                    arrayList.add(jpVar5);
                }
                if (jpVar3 != null) {
                    FeaturedBoxViewHolder.a.a(featuredBoxViewHolder.d, arrayList, arrayList.indexOf(jpVar3), iqVar5.getDestination());
                    featuredBoxViewHolder.d.a.setVisibility(0);
                } else {
                    featuredBoxViewHolder.d.a.setVisibility(8);
                }
                if (jpVar2 != null) {
                    FeaturedBoxViewHolder.a.a(featuredBoxViewHolder.e, arrayList, arrayList.indexOf(jpVar2), iqVar5.getDestination());
                    featuredBoxViewHolder.e.a.setVisibility(0);
                } else {
                    featuredBoxViewHolder.e.a.setVisibility(8);
                }
                if (jpVar4 != null) {
                    FeaturedBoxViewHolder.a.a(featuredBoxViewHolder.f, arrayList, arrayList.indexOf(jpVar4), iqVar5.getDestination());
                    featuredBoxViewHolder.f.a.setVisibility(0);
                } else {
                    featuredBoxViewHolder.f.a.setVisibility(8);
                }
                if (jpVar != null) {
                    FeaturedBoxViewHolder.a.a(featuredBoxViewHolder.g, arrayList, arrayList.indexOf(jpVar), iqVar5.getDestination());
                    featuredBoxViewHolder.g.a.setVisibility(0);
                } else {
                    featuredBoxViewHolder.g.a.setVisibility(8);
                }
                if (jpVar5 == null) {
                    featuredBoxViewHolder.h.a.setVisibility(8);
                    return;
                } else {
                    FeaturedBoxViewHolder.a.a(featuredBoxViewHolder.h, arrayList, arrayList.indexOf(jpVar5), iqVar5.getDestination());
                    featuredBoxViewHolder.h.a.setVisibility(0);
                    return;
                }
            case 5:
                ii iiVar = (ii) eu3Var;
                iq iqVar6 = vt1Var.c;
                iqVar6.applyBoxTheme(iiVar.c, qk3.b());
                hi bannerData = iqVar6.getBannerData();
                iiVar.e = bannerData;
                iiVar.d.b(bannerData, true);
                if (bannerData.hasHeaderBeforeThis) {
                    iiVar.c.setPadding(0, 0, 0, 0);
                    z = false;
                } else {
                    iiVar.c.setPadding(0, ii.g, 0, 0);
                    z = true;
                }
                ViewGroup.LayoutParams layoutParams5 = iiVar.c.getLayoutParams();
                z = bannerData.getBanners().length == 1;
                boolean zIsBig = bannerData.isBig();
                boolean z12 = bannerData.showFooter;
                boolean z13 = bannerData.showSubfooter;
                cp cpVar7 = g;
                if (cpVar7 == null) {
                    iE = 0;
                } else {
                    int dimensionPixelSize3 = z12 ? cpVar7.a.getResources().getDimensionPixelSize(R.dimen.text_size_medium_height) : 0;
                    if (z13) {
                        dimensionPixelSize3 += cpVar7.a.getResources().getDimensionPixelSize(R.dimen.text_size_small_height);
                    }
                    iE = cpVar7.e(z, zIsBig) + ((int) (cpVar7.a.getResources().getDimension(R.dimen.new_large_padding) + cpVar7.a.getResources().getDimension(R.dimen.new_small_padding) + cpVar7.a.getResources().getDimension(R.dimen.new_half_large_padding))) + dimensionPixelSize3;
                }
                layoutParams5.height = iE + (z ? ii.g : 0);
                iiVar.b(iiVar.e.scrollValue);
                return;
            case 6:
                u31 u31Var = (u31) eu3Var;
                iq iqVar7 = vt1Var.c;
                u31Var.getClass();
                hi bannerData2 = iqVar7.getBannerData();
                ei eiVar = bannerData2.getBanners().length > 0 ? bannerData2.getBanners()[0] : null;
                if (eiVar == null) {
                    return;
                }
                Log.e("_____", "fullBanner");
                u31Var.b.setBackgroundColor(ma0.o(eiVar.backgroundColor));
                qk2.f(u31Var.c).n(ma0.f(eiVar.imageUrl, 0, a(true, false))).B(u31Var.b);
                if (eiVar.getDestination().type == 0) {
                    u31Var.b.setClickable(false);
                    return;
                } else {
                    u31Var.b.setClickable(true);
                    u31Var.b.setOnClickListener(new t31(u31Var, eiVar, dimension));
                    return;
                }
            case 7:
                BoxHeaderViewHolder boxHeaderViewHolder = (BoxHeaderViewHolder) eu3Var;
                iq iqVar8 = vt1Var.b;
                boxHeaderViewHolder.getClass();
                boxHeaderViewHolder.b(iqVar8, qk3.b());
                boxHeaderViewHolder.title.setText(iqVar8.title);
                if (ma0.m(iqVar8.subtitle)) {
                    boxHeaderViewHolder.subTitle.setVisibility(8);
                } else {
                    boxHeaderViewHolder.subTitle.setVisibility(0);
                    boxHeaderViewHolder.subTitle.setText(iqVar8.subtitle);
                }
                if (vt1Var.b.getDestination().type != 0) {
                    boxHeaderViewHolder.b.setOnClickListener(new View.OnClickListener() { // from class: yo
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            String string;
                            ap apVar = this.a;
                            vt1 vt1Var2 = vt1Var;
                            int i3 = i;
                            apVar.getClass();
                            iq iqVar9 = vt1Var2.b;
                            int i4 = apVar.b;
                            if (i4 == 0 || i4 == 1) {
                                r70 r70VarC = r70.c(ap.f);
                                FragmentActivity fragmentActivity = ap.f;
                                r70VarC.d(iqVar9, i3, ((MainActivity) fragmentActivity).Z, apVar.c, fragmentActivity.getResources().getString(R.string.click_on_more), iqVar9.title);
                            } else if (i4 == 2) {
                                r70 r70VarC2 = r70.c(ap.f);
                                String str3 = apVar.c;
                                String string2 = ap.f.getResources().getString(R.string.book_details);
                                String string3 = ap.f.getResources().getString(R.string.open_related_list);
                                String str4 = apVar.c;
                                String string4 = ((Context) r70VarC2.a).getResources().getString(R.string.box2);
                                if (iqVar9.title == null) {
                                    StringBuilder sbA = p12.a(string4);
                                    sbA.append(iqVar9.getAnalyticLabel());
                                    string = sbA.toString();
                                } else {
                                    StringBuilder sbA2 = p12.a(string4);
                                    sbA2.append(iqVar9.title);
                                    string = sbA2.toString();
                                }
                                f5.a((Context) r70VarC2.a).b(iqVar9.getEcommerceId(), string, i3 + 1, ((Context) r70VarC2.a).getResources().getString(R.string.book_is) + str3, string2, string3, str4);
                            } else if (i4 == 3) {
                                r70 r70VarC3 = r70.c(ap.f);
                                FragmentActivity fragmentActivity2 = ap.f;
                                r70VarC3.d(iqVar9, i3, ((MainActivity) fragmentActivity2).Z, fragmentActivity2.getResources().getString(R.string.search), ap.f.getResources().getString(R.string.opend_box_from_search), iqVar9.title);
                            }
                            if (ma0.m(vt1Var2.b.getDestination().pageTitle)) {
                                vt1Var2.b.getDestination().pageTitle = vt1Var2.b.title;
                            }
                            ((MainActivity) ap.f).l0(vt1Var2.b.getDestination(), null, false);
                        }
                    });
                    return;
                }
                return;
            case 8:
            case 10:
            case 13:
            default:
                return;
            case 9:
                vt1Var.getClass();
                throw null;
            case 11:
                ContentBoxGeneralViewHolder contentBoxGeneralViewHolder = (ContentBoxGeneralViewHolder) eu3Var;
                iq iqVar9 = vt1Var.c;
                contentBoxGeneralViewHolder.getClass();
                if (iqVar9 == null) {
                    return;
                }
                iqVar9.applyBoxTheme(contentBoxGeneralViewHolder.c, qk3.b());
                tw1 tw1Var2 = iqVar9.logo;
                if (tw1Var2 == null || ma0.m(tw1Var2.imageUrl)) {
                    contentBoxGeneralViewHolder.circleImage.setVisibility(8);
                    contentBoxGeneralViewHolder.squareImage.setVisibility(8);
                    contentBoxGeneralViewHolder.circleImage.setClickable(false);
                    contentBoxGeneralViewHolder.squareImage.setClickable(false);
                } else {
                    if (iqVar9.logo.type == 1) {
                        imageView = contentBoxGeneralViewHolder.circleImage;
                        imageView.setVisibility(0);
                        contentBoxGeneralViewHolder.squareImage.setVisibility(8);
                    } else {
                        imageView = contentBoxGeneralViewHolder.squareImage;
                        imageView.setVisibility(0);
                        contentBoxGeneralViewHolder.circleImage.setVisibility(8);
                    }
                    qk2.f(contentBoxGeneralViewHolder.b).n(ma0.f(iqVar9.logo.imageUrl, 0, qk2.c(68.0f, contentBoxGeneralViewHolder.b))).B(imageView);
                    imageView.setClickable(true);
                    imageView.setOnClickListener(new c90(contentBoxGeneralViewHolder, iqVar9));
                }
                if (ma0.m(iqVar9.title)) {
                    contentBoxGeneralViewHolder.title.setVisibility(8);
                    contentBoxGeneralViewHolder.title.setClickable(false);
                } else {
                    contentBoxGeneralViewHolder.title.setText(iqVar9.title);
                    contentBoxGeneralViewHolder.title.setVisibility(0);
                    contentBoxGeneralViewHolder.title.setClickable(true);
                    contentBoxGeneralViewHolder.title.setOnClickListener(new d90(contentBoxGeneralViewHolder, iqVar9));
                }
                if (ma0.m(iqVar9.getContentConfig().content)) {
                    contentBoxGeneralViewHolder.des.setVisibility(8);
                } else {
                    contentBoxGeneralViewHolder.des.setText(Html.fromHtml(iqVar9.getContentConfig().content));
                    contentBoxGeneralViewHolder.des.setMovementMethod(LinkMovementMethod.getInstance());
                    contentBoxGeneralViewHolder.des.setVisibility(0);
                    if (iqVar9.getContentConfig().isCollapsed) {
                        contentBoxGeneralViewHolder.des.setMaxLines(5);
                    } else {
                        contentBoxGeneralViewHolder.des.setMaxLines(1000);
                    }
                    contentBoxGeneralViewHolder.des.setOnClickListener(new e90(contentBoxGeneralViewHolder, iqVar9));
                }
                if (ma0.m(iqVar9.getActionConfig().text)) {
                    contentBoxGeneralViewHolder.callToActionPanel.setVisibility(8);
                    contentBoxGeneralViewHolder.callToActionPanel.setClickable(false);
                } else {
                    contentBoxGeneralViewHolder.callToActionPanel.setVisibility(0);
                    contentBoxGeneralViewHolder.callToActionPanel.setText(iqVar9.getActionConfig().text);
                    contentBoxGeneralViewHolder.callToActionPanel.setClickable(true);
                    contentBoxGeneralViewHolder.callToActionPanel.setOnClickListener(new f90(contentBoxGeneralViewHolder, iqVar9));
                }
                jp jpVar6 = iqVar9.getContentConfig().getBooks().length > 0 ? iqVar9.getContentConfig().getBooks()[0] : null;
                jp jpVar7 = iqVar9.getContentConfig().getBooks().length > 1 ? iqVar9.getContentConfig().getBooks()[1] : null;
                jp jpVar8 = iqVar9.getContentConfig().getBooks().length > 2 ? iqVar9.getContentConfig().getBooks()[2] : null;
                jp jpVar9 = iqVar9.getContentConfig().getBooks().length > 3 ? iqVar9.getContentConfig().getBooks()[3] : null;
                jp jpVar10 = iqVar9.getContentConfig().getBooks().length > 4 ? iqVar9.getContentConfig().getBooks()[4] : null;
                if (jpVar6 != null) {
                    ContentBoxGeneralViewHolder.a.a(contentBoxGeneralViewHolder.d, jpVar6);
                    contentBoxGeneralViewHolder.d.a.setVisibility(0);
                } else {
                    contentBoxGeneralViewHolder.d.a.setVisibility(8);
                }
                if (jpVar7 != null) {
                    ContentBoxGeneralViewHolder.a.a(contentBoxGeneralViewHolder.e, jpVar7);
                    contentBoxGeneralViewHolder.e.a.setVisibility(0);
                } else {
                    contentBoxGeneralViewHolder.e.a.setVisibility(8);
                }
                if (jpVar8 != null) {
                    ContentBoxGeneralViewHolder.a.a(contentBoxGeneralViewHolder.f, jpVar8);
                    contentBoxGeneralViewHolder.f.a.setVisibility(0);
                } else {
                    contentBoxGeneralViewHolder.f.a.setVisibility(8);
                }
                if (jpVar9 != null) {
                    ContentBoxGeneralViewHolder.a.a(contentBoxGeneralViewHolder.g, jpVar9);
                    contentBoxGeneralViewHolder.g.a.setVisibility(0);
                } else {
                    contentBoxGeneralViewHolder.g.a.setVisibility(8);
                }
                if (jpVar10 != null) {
                    ContentBoxGeneralViewHolder.a.a(contentBoxGeneralViewHolder.h, jpVar10);
                    contentBoxGeneralViewHolder.h.a.setVisibility(0);
                } else {
                    contentBoxGeneralViewHolder.h.a.setVisibility(8);
                }
                if (iqVar9.getContentConfig().getBooks().length == 0) {
                    contentBoxGeneralViewHolder.bookPanel.setVisibility(8);
                    return;
                } else {
                    contentBoxGeneralViewHolder.bookPanel.setVisibility(0);
                    return;
                }
            case 12:
                ContentBoxHeaderViewHolder contentBoxHeaderViewHolder = (ContentBoxHeaderViewHolder) eu3Var;
                iq iqVar10 = vt1Var.c;
                contentBoxHeaderViewHolder.getClass();
                if (iqVar10 == null) {
                    return;
                }
                iqVar10.applyBoxTheme(contentBoxHeaderViewHolder.c, qk3.b());
                if (ma0.m(iqVar10.title)) {
                    contentBoxHeaderViewHolder.title.setVisibility(8);
                } else {
                    contentBoxHeaderViewHolder.title.setText(iqVar10.title);
                    contentBoxHeaderViewHolder.title.setVisibility(0);
                }
                if (ma0.m(iqVar10.subtitle)) {
                    contentBoxHeaderViewHolder.subTitle.setVisibility(8);
                } else {
                    contentBoxHeaderViewHolder.subTitle.setText(iqVar10.subtitle);
                    contentBoxHeaderViewHolder.subTitle.setVisibility(0);
                }
                if (ma0.m(iqVar10.getContentConfig().content)) {
                    contentBoxHeaderViewHolder.des.setVisibility(8);
                } else {
                    contentBoxHeaderViewHolder.des.setText(Html.fromHtml(iqVar10.getContentConfig().content));
                    contentBoxHeaderViewHolder.des.setMovementMethod(LinkMovementMethod.getInstance());
                    contentBoxHeaderViewHolder.des.setVisibility(0);
                    if (iqVar10.getContentConfig().isCollapsed) {
                        contentBoxHeaderViewHolder.des.setMaxLines(5);
                    } else {
                        contentBoxHeaderViewHolder.des.setMaxLines(1000);
                    }
                    contentBoxHeaderViewHolder.des.setOnClickListener(new g90(contentBoxHeaderViewHolder, iqVar10));
                }
                if (ma0.m(iqVar10.getActionConfig().text)) {
                    contentBoxHeaderViewHolder.callToActionPanel.setVisibility(8);
                    contentBoxHeaderViewHolder.callToActionPanel.setClickable(false);
                    return;
                } else {
                    contentBoxHeaderViewHolder.callToActionPanel.setVisibility(0);
                    contentBoxHeaderViewHolder.callToActionPanel.setText(iqVar10.getActionConfig().text);
                    contentBoxHeaderViewHolder.callToActionPanel.setClickable(true);
                    contentBoxHeaderViewHolder.callToActionPanel.setOnClickListener(new h90(contentBoxHeaderViewHolder, iqVar10));
                    return;
                }
            case 14:
                ((ContentBoxBookViewHolder) eu3Var).c(vt1Var.c);
                return;
            case 15:
                ((RowViewHolder) eu3Var).b(vt1Var.a, this.c, joVar);
                return;
            case 16:
                final CellViewHolder cellViewHolder = (CellViewHolder) eu3Var;
                final jp jpVar11 = vt1Var.a;
                String str3 = this.c;
                if (str3 == null) {
                    str3 = "";
                }
                cellViewHolder.d = str3;
                cellViewHolder.bookCoverImageView.setAudioBookCover(jpVar11.isAudioBook());
                cellViewHolder.bookCoverImageView.z(l(jpVar11.isAudioBook(), jpVar11.getCoverUri()), jpVar11.isShowOverlay());
                BookCoverImageView bookCoverImageView = cellViewHolder.bookCoverImageView;
                if (jpVar11.isAudioBook()) {
                    sb = new StringBuilder();
                    str = "کتاب صوتی ";
                } else {
                    sb = new StringBuilder();
                    str = "کتاب متنی ";
                }
                sb.append(str);
                sb.append(jpVar11.getTitle());
                bookCoverImageView.setContentDescription(sb.toString());
                if (ma0.m(jpVar11.getSticker())) {
                    cellViewHolder.bookCoverImageView.s();
                } else {
                    cellViewHolder.bookCoverImageView.setOffLabel(jpVar11.getSticker());
                }
                if (jpVar11.getTitle() != null) {
                    cellViewHolder.bookCoverTitle.setText(jpVar11.getTitle());
                    cellViewHolder.bookCoverTitle.setVisibility(0);
                } else {
                    cellViewHolder.bookCoverTitle.setVisibility(4);
                }
                if (jpVar11.getAuthorsStringByType(1) != null) {
                    cellViewHolder.bookCoverAuthor.setText(jpVar11.getAuthorsStringByType(1));
                    cellViewHolder.bookCoverAuthor.setVisibility(0);
                } else {
                    cellViewHolder.bookCoverAuthor.setVisibility(4);
                }
                cellViewHolder.b.setOnClickListener(new View.OnClickListener() { // from class: jy
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        CellViewHolder cellViewHolder2 = cellViewHolder;
                        jp jpVar12 = jpVar11;
                        jo joVar2 = joVar;
                        cellViewHolder2.getClass();
                        String str4 = jpVar12.isAudioBook() ? "Audio" : jpVar12.getHasPhysicalEdition() ? "Text physical" : "Text";
                        ArrayList arrayList2 = new ArrayList();
                        Iterator<hy> it = jpVar12.getCategories().iterator();
                        while (it.hasNext()) {
                            arrayList2.add(it.next().title);
                        }
                        t81.t(String.valueOf(jpVar12.getId()), jpVar12.getTitle(), arrayList2, jpVar12.getPublisher(), jpVar12.getPrice(), str4, cellViewHolder2.d, String.valueOf(cellViewHolder2.c.e.d().id));
                        cellViewHolder2.c.T0(jpVar12, cellViewHolder2.bookCoverImageView, joVar2);
                    }
                });
                cellViewHolder.b.setOnLongClickListener(new View.OnLongClickListener() { // from class: ky
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        CellViewHolder cellViewHolder2 = cellViewHolder;
                        jp jpVar12 = jpVar11;
                        cellViewHolder2.getClass();
                        hl hlVar = new hl();
                        hlVar.y = cellViewHolder2;
                        hlVar.y2(ap.l(jpVar12.isAudioBook(), jpVar12.getCoverUri()), ma0.d(jpVar12.getCoverUri()), qk2.p(cellViewHolder2.bookCoverImageView), false);
                        hlVar.show(cellViewHolder2.c.getSupportFragmentManager(), "safdfdsad");
                        return true;
                    }
                });
                return;
            case 17:
                km3 km3Var = (km3) eu3Var;
                km3Var.d = vt1Var.d;
                km3Var.c(qk3.b());
                return;
            case 18:
                ay ayVar = (ay) eu3Var;
                ayVar.c(vt1Var.c.getGenericData(), vt1Var.c);
                ayVar.e = new ni1(this);
                return;
            case 19:
                k32 k32Var = (k32) eu3Var;
                iq iqVar11 = vt1Var.c;
                iqVar11.applyBoxTheme(k32Var.c, qk3.b());
                hi bannerData3 = iqVar11.getBannerData();
                k32Var.e = bannerData3;
                k32Var.d.b(bannerData3, true);
                if (bannerData3.hasHeaderBeforeThis) {
                    k32Var.c.setPadding(0, 0, 0, 0);
                    z = false;
                } else {
                    k32Var.c.setPadding(0, k32.g, 0, 0);
                }
                ViewGroup.LayoutParams layoutParams6 = k32Var.c.getLayoutParams();
                int length = bannerData3.getBanners().length;
                bannerData3.isBig();
                boolean z14 = bannerData3.showFooter;
                boolean z15 = bannerData3.showSubfooter;
                cp cpVar8 = g;
                if (cpVar8 == null) {
                    dimension = 0;
                } else {
                    int dimensionPixelSize4 = z14 ? cpVar8.a.getResources().getDimensionPixelSize(R.dimen.text_size_medium_height) : 0;
                    if (z15) {
                        dimensionPixelSize4 += cpVar8.a.getResources().getDimensionPixelSize(R.dimen.text_size_small_height);
                    }
                    dimension = ((int) ((cpVar8.g * 9) / 16.0f)) + ((int) (cpVar8.a.getResources().getDimension(R.dimen.new_medium_padding) + cpVar8.a.getResources().getDimension(R.dimen.new_small_padding) + cpVar8.a.getResources().getDimension(R.dimen.new_half_large_padding))) + dimensionPixelSize4;
                }
                layoutParams6.height = dimension + (z ? k32.g : 0);
                k32Var.b(k32Var.e.scrollValue);
                return;
            case 20:
                BoxHeaderViewHolder boxHeaderViewHolder2 = (BoxHeaderViewHolder) eu3Var;
                boxHeaderViewHolder2.title.setText(vt1Var.f.title);
                boxHeaderViewHolder2.subTitle.setVisibility(8);
                boxHeaderViewHolder2.b(vt1Var.f, qk3.b());
                boxHeaderViewHolder2.more.setVisibility(8);
                return;
            case 21:
                ((GenreBoxViewHolder) eu3Var).b(vt1Var.e, new a(bVar, runnable));
                return;
            case 22:
                ArrayList<ab3> items = vt1Var.c.getShortcuts().getItems();
                i32 i32Var = (i32) eu3Var;
                i32Var.getClass();
                kb.f(items, FirebaseAnalytics.Param.ITEMS);
                bb3 bb3Var = i32Var.e;
                if (bb3Var != null) {
                    bb3Var.p(items);
                    bb3Var.a = new h32(i32Var, items);
                    return;
                }
                return;
        }
    }

    public final eu3 s(ViewGroup viewGroup, int i) {
        switch (i) {
            case 0:
                return new vr((MainActivity) f, (RecyclerView) this.a.inflate(R.layout.item_books_box, viewGroup, false), this.d, this.e);
            case 1:
                return new wr((MainActivity) f, (RecyclerView) this.a.inflate(R.layout.item_books_box, viewGroup, false));
            case 2:
                return new yr(f, (RecyclerView) this.a.inflate(R.layout.item_books_box, viewGroup, false));
            case 3:
                return new xr((MainActivity) f, (RecyclerView) this.a.inflate(R.layout.item_books_box, viewGroup, false));
            case 4:
                return new FeaturedBoxViewHolder((MainActivity) f, this.a.inflate(R.layout.item_featured_box, viewGroup, false));
            case 5:
                return new ii(this.a.inflate(R.layout.item_books_box, viewGroup, false), (MainActivity) f);
            case 6:
                return new u31((MainActivity) f);
            case 7:
                return new BoxHeaderViewHolder(this.a.inflate(R.layout.item_books_box_header, viewGroup, false));
            case 8:
                return new sr(this.a.inflate(R.layout.item_divider, viewGroup, false));
            case 9:
                return new GenericItemViewHolder(this.a.inflate(R.layout.item_generic, viewGroup, false));
            case 10:
            case 13:
            default:
                return null;
            case 11:
                return new ContentBoxGeneralViewHolder((MainActivity) f, this.a.inflate(R.layout.item_content_general, viewGroup, false));
            case 12:
                return new ContentBoxHeaderViewHolder((MainActivity) f, this.a.inflate(R.layout.item_content_header, viewGroup, false));
            case 14:
                return new ContentBoxBookViewHolder((MainActivity) f, this.a.inflate(R.layout.item_content_book, viewGroup, false));
            case 15:
                return new RowViewHolder(this.a.inflate(R.layout.item_book_row, viewGroup, false), (MainActivity) f);
            case 16:
                return new CellViewHolder(this.a.inflate(R.layout.item_book, viewGroup, false), (MainActivity) f);
            case 17:
                return new km3(this.a.inflate(R.layout.item_top_infinity, viewGroup, false), (MainActivity) f);
            case 18:
                return new ay(this.a.inflate(R.layout.item_category_infinity, viewGroup, false), f);
            case 19:
                return new k32(this.a.inflate(R.layout.item_books_box, viewGroup, false), (MainActivity) f);
            case 20:
                return new BoxHeaderViewHolder(this.a.inflate(R.layout.item_books_box_header, viewGroup, false));
            case 21:
                return new GenreBoxViewHolder((MainActivity) f, this.a.inflate(R.layout.item_genre_selection, viewGroup, false));
            case 22:
                return new i32((MainActivity) f, this.a.inflate(R.layout.item_books_box_margin_top, viewGroup, false));
        }
    }

    public ap(String str) {
        this.a = LayoutInflater.from(f);
        this.b = 2;
        this.c = str;
    }
}
