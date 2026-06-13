package defpackage;

import android.os.Bundle;
import android.text.Layout;
import android.text.Spannable;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.Toast;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import ir.mservices.mybook.R;
import ir.mservices.mybook.databinding.EpubHighlightMenuBinding;
import ir.mservices.mybook.reader.epub.EpubReaderActivity;
import ir.mservices.mybook.reader.epub.ui.SendQuoteFragment;
import ir.mservices.mybook.reader.epub.ui.shareText.CopiedModel;
import ir.taaghche.taaghche_epub.view.Circle;

/* JADX INFO: loaded from: classes2.dex */
public final class j91 {
    public final EpubHighlightMenuBinding a;
    public final View b;
    public final k91 c;
    public final PopupWindow d;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public final ea0 j;
    public int[] k;
    public final Circle[] l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    public final int r;
    public int e = 0;
    public d s = new d();
    public e t = new e();
    public f u = new f();
    public g v = new g();
    public h w = new h();
    public i x = new i();
    public j y = new j();
    public k z = new k();
    public a A = new a();
    public b B = new b();

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            k91 k91Var = j91.this.c;
            if (k91Var != null) {
                EpubReaderActivity.j jVar = (EpubReaderActivity.j) k91Var;
                if (!wv2.m()) {
                    EpubReaderActivity epubReaderActivity = EpubReaderActivity.this;
                    th.h(epubReaderActivity, R.string.network_error, epubReaderActivity, 1);
                    return;
                }
                EpubReaderActivity epubReaderActivity2 = EpubReaderActivity.this;
                if (epubReaderActivity2.D == null || epubReaderActivity2.l0 == null || epubReaderActivity2.H == null) {
                    th.h(epubReaderActivity2, R.string.app_failed, epubReaderActivity2, 1);
                    return;
                }
                String strA = jVar.a();
                if (strA.length() > 40) {
                    EpubReaderActivity epubReaderActivity3 = EpubReaderActivity.this;
                    th.h(epubReaderActivity3, R.string.too_much_selected_string, epubReaderActivity3, 1);
                    return;
                }
                String strReplaceAll = strA.trim().replaceAll("[.()،«»:؛]", "").replaceAll(" ", "_");
                if (qk2.a(strReplaceAll)) {
                    jVar.c(h0.a(new StringBuilder(), EpubReaderActivity.this.e.g().wikiEn, strReplaceAll), false, true, false);
                    nu.f(false);
                } else {
                    jVar.c(h0.a(new StringBuilder(), EpubReaderActivity.this.e.g().wikiFa, strReplaceAll), false, true, false);
                    nu.f(true);
                }
            }
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            k91 k91Var = j91.this.c;
            if (k91Var != null) {
                EpubReaderActivity.j jVar = (EpubReaderActivity.j) k91Var;
                if (!wv2.m()) {
                    EpubReaderActivity epubReaderActivity = EpubReaderActivity.this;
                    th.h(epubReaderActivity, R.string.network_error, epubReaderActivity, 1);
                    return;
                }
                EpubReaderActivity epubReaderActivity2 = EpubReaderActivity.this;
                if (epubReaderActivity2.D == null || epubReaderActivity2.l0 == null || epubReaderActivity2.H == null) {
                    th.h(epubReaderActivity2, R.string.app_failed, epubReaderActivity2, 1);
                    return;
                }
                String strA = jVar.a();
                if (strA.length() > 80) {
                    EpubReaderActivity epubReaderActivity3 = EpubReaderActivity.this;
                    th.h(epubReaderActivity3, R.string.too_much_selected_string, epubReaderActivity3, 1);
                    return;
                }
                String strReplaceAll = strA.trim().replaceAll(" ", "%20");
                if (qk2.a(strReplaceAll)) {
                    jVar.c(h0.a(new StringBuilder(), EpubReaderActivity.this.e.g().translateEn, strReplaceAll), true, false, true);
                    nu.e(false);
                } else {
                    jVar.c(h0.a(new StringBuilder(), EpubReaderActivity.this.e.g().translateFa, strReplaceAll), true, false, true);
                    nu.e(true);
                }
            }
        }
    }

    public class c implements View.OnClickListener {
        public final /* synthetic */ k91 a;

        public c(k91 k91Var) {
            this.a = k91Var;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            k91 k91Var = this.a;
            if (k91Var != null) {
                EpubReaderActivity.j jVar = (EpubReaderActivity.j) k91Var;
                EpubReaderActivity epubReaderActivity = EpubReaderActivity.this;
                Cdo cdo = epubReaderActivity.k0;
                if (cdo == null) {
                    epubReaderActivity.f0();
                    return;
                }
                if (ma0.m(cdo.getNote())) {
                    EpubReaderActivity.H(EpubReaderActivity.this);
                    return;
                }
                j91 j91Var = EpubReaderActivity.this.m0;
                if (j91Var != null) {
                    j91Var.d();
                }
                EpubReaderActivity epubReaderActivity2 = EpubReaderActivity.this;
                if (epubReaderActivity2.t0 == null) {
                    View viewInflate = epubReaderActivity2.getLayoutInflater().inflate(R.layout.dialog_epub_remove_note, (ViewGroup) null, false);
                    epubReaderActivity2.t0 = viewInflate;
                    View viewFindViewById = viewInflate.findViewById(R.id.epubNoteRemove);
                    View viewFindViewById2 = epubReaderActivity2.t0.findViewById(R.id.epubNoteCancel);
                    epubReaderActivity2.t0.setOnClickListener(new es0(epubReaderActivity2));
                    viewFindViewById.setOnClickListener(new fs0(epubReaderActivity2));
                    viewFindViewById2.setOnClickListener(new gs0(epubReaderActivity2));
                }
                epubReaderActivity2.rootView.addView(epubReaderActivity2.t0, new RelativeLayout.LayoutParams(-1, -1));
                epubReaderActivity2.n0 = true;
            }
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            int iIntValue = Integer.valueOf(view.getTag().toString()).intValue();
            j91 j91Var = j91.this;
            if (iIntValue == j91Var.e || !((EpubReaderActivity.j) j91Var.c).b(iIntValue)) {
                return;
            }
            j91 j91Var2 = j91.this;
            j91Var2.e = iIntValue;
            j91Var2.e();
            j91 j91Var3 = j91.this;
            j91Var3.l[j91Var3.e].a();
        }
    }

    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            boolean z;
            EpubReaderActivity epubReaderActivity = EpubReaderActivity.this;
            if (epubReaderActivity.f0) {
                z = true;
            } else {
                th.h(epubReaderActivity, R.string.no_share_in_ltr_book, epubReaderActivity, 1);
                z = false;
            }
            if (z) {
                j91 j91Var = j91.this;
                j91Var.g = true;
                j91Var.g();
                j91 j91Var2 = j91.this;
                j91Var2.d.update(j91Var2.b(), j91.this.c(), j91.this.q, -1);
                ((FrameLayout.LayoutParams) j91.this.a.highlightMenuTriangle.getLayoutParams()).leftMargin = j91.this.a();
            }
        }
    }

    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            EpubReaderActivity epubReaderActivity;
            e91 e91Var;
            k91 k91Var = j91.this.c;
            if (k91Var == null || (e91Var = (epubReaderActivity = EpubReaderActivity.this).l0) == null) {
                return;
            }
            if (!epubReaderActivity.f0) {
                th.h(epubReaderActivity, R.string.no_share_in_ltr_book, epubReaderActivity, 1);
                return;
            }
            ak2 ak2VarH = e91Var.h();
            ak2 ak2VarF = epubReaderActivity.l0.f();
            String strTrim = epubReaderActivity.e0((Spannable) epubReaderActivity.D.n(epubReaderActivity.H.f.g, ak2VarH.b, ak2VarH.c, ak2VarF.b, ak2VarF.c)).trim();
            if (strTrim.split(" ").length < 4) {
                th.h(epubReaderActivity, R.string.share_too_short, epubReaderActivity, 1);
                return;
            }
            if (strTrim.length() > 1000) {
                th.h(epubReaderActivity, R.string.too_much_selected_string, epubReaderActivity, 1);
                return;
            }
            TextPaint textPaint = new TextPaint();
            textPaint.setAntiAlias(true);
            textPaint.setTextSize(epubReaderActivity.getResources().getDimension(R.dimen._4ssp));
            textPaint.setTypeface(ResourcesCompat.getFont(e72.a, R.font.iran_yekan_regular));
            int dimension = (int) epubReaderActivity.getResources().getDimension(R.dimen._221sdp);
            Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
            if (Boolean.valueOf(((float) new StaticLayout(strTrim, textPaint, dimension, alignment, 1.0f, 0.0f, false).getHeight()) / ((float) new StaticLayout("یک لاین", textPaint, dimension, alignment, 1.0f, 0.0f, false).getHeight()) > 15.0f).booleanValue()) {
                Toast.makeText(e72.a, "تعداد خطوط انتخاب شده بیش از حد مجاز است.", 0).show();
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putParcelable("data", new CopiedModel(1, epubReaderActivity.d0.getBook().getTitle(), epubReaderActivity.d0.getBook().getAuthorListByType(1).size() == 1 ? epubReaderActivity.d0.getBook().getAuthorsStringByType(1) : "", epubReaderActivity.d0.getBook().getPublisher(), strTrim, epubReaderActivity.j));
            oa3 oa3Var = new oa3();
            epubReaderActivity.A = oa3Var;
            oa3Var.setArguments(bundle);
            epubReaderActivity.A.show(epubReaderActivity.getSupportFragmentManager(), (String) null);
        }
    }

    public class g implements View.OnClickListener {
        public g() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            e91 e91Var;
            EpubReaderActivity.j jVar = (EpubReaderActivity.j) j91.this.c;
            if (EpubReaderActivity.this.d0.getBook().isSample()) {
                EpubReaderActivity epubReaderActivity = EpubReaderActivity.this;
                th.h(epubReaderActivity, R.string.no_share_in_sample_book, epubReaderActivity, 0);
                return;
            }
            if (!wv2.l()) {
                EpubReaderActivity epubReaderActivity2 = EpubReaderActivity.this;
                th.h(epubReaderActivity2, R.string.quote_logout_mode, epubReaderActivity2, 0);
                return;
            }
            EpubReaderActivity epubReaderActivity3 = EpubReaderActivity.this;
            if (!epubReaderActivity3.f0) {
                th.h(epubReaderActivity3, R.string.no_share_in_ltr_book, epubReaderActivity3, 1);
                return;
            }
            if (epubReaderActivity3.D == null || (e91Var = epubReaderActivity3.l0) == null || epubReaderActivity3.H == null) {
                th.h(epubReaderActivity3, R.string.share_failed, epubReaderActivity3, 1);
                return;
            }
            ak2 ak2VarH = e91Var.h();
            ak2 ak2VarF = EpubReaderActivity.this.l0.f();
            EpubReaderActivity epubReaderActivity4 = EpubReaderActivity.this;
            String strReplaceAll = EpubReaderActivity.this.e0((Spannable) epubReaderActivity4.D.n(epubReaderActivity4.H.f.g, ak2VarH.b, ak2VarH.c, ak2VarF.b, ak2VarF.c)).trim().replaceAll("\\s*$", "");
            if (strReplaceAll.split(" ").length < 4) {
                EpubReaderActivity epubReaderActivity5 = EpubReaderActivity.this;
                th.h(epubReaderActivity5, R.string.share_too_short, epubReaderActivity5, 1);
                return;
            }
            jp book = EpubReaderActivity.this.d0.getBook();
            if (!new lm(book.getTitle(), book.getAuthorListByType(1).size() == 1 ? book.getAuthorsStringByType(1) : "", book.getPublisher(), strReplaceAll, EpubReaderActivity.this.E.j).c(EpubReaderActivity.this, 32)) {
                EpubReaderActivity epubReaderActivity6 = EpubReaderActivity.this;
                th.h(epubReaderActivity6, R.string.too_much_to_share, epubReaderActivity6, 1);
                return;
            }
            eo2 eo2Var = new eo2();
            eo2Var.accountId = EpubReaderActivity.this.e.d().id;
            EpubReaderActivity epubReaderActivity7 = EpubReaderActivity.this;
            eo2Var.bookId = epubReaderActivity7.e0;
            eo2Var.bookName = epubReaderActivity7.d0.getBook().getTitle();
            eo2Var.authorName = EpubReaderActivity.this.d0.getBook().getAuthorListByType(1).size() == 1 ? EpubReaderActivity.this.d0.getBook().getAuthorsStringByType(1) : "";
            jn2 jn2Var = eo2Var.data;
            jn2Var.quote = strReplaceAll;
            jn2Var.startAtomId = ak2VarH.b;
            jn2Var.startOffset = ak2VarH.c;
            jn2Var.endAtomId = ak2VarF.b;
            jn2Var.endOffset = ak2VarF.c;
            EpubReaderActivity epubReaderActivity8 = EpubReaderActivity.this;
            jn2Var.chapterIndex = epubReaderActivity8.H.f.g;
            SendQuoteFragment sendQuoteFragment = new SendQuoteFragment();
            Bundle bundle = new Bundle();
            bundle.putString("quote", new y71().h(eo2Var));
            sendQuoteFragment.setArguments(bundle);
            epubReaderActivity8.z = sendQuoteFragment;
            EpubReaderActivity epubReaderActivity9 = EpubReaderActivity.this;
            epubReaderActivity9.z.show(epubReaderActivity9.getSupportFragmentManager(), (String) null);
        }
    }

    public class h implements View.OnClickListener {
        public h() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            j91 j91Var = j91.this;
            if (((EpubReaderActivity.j) j91Var.c).b(j91Var.e)) {
                j91.this.g();
                j91 j91Var2 = j91.this;
                j91Var2.d.update(j91Var2.b(), j91.this.c(), j91.this.q, -1);
                ((FrameLayout.LayoutParams) j91.this.a.highlightMenuTriangle.getLayoutParams()).leftMargin = j91.this.a();
            }
        }
    }

    public class i implements View.OnClickListener {
        public i() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            EpubReaderActivity.j jVar = (EpubReaderActivity.j) j91.this.c;
            if (EpubReaderActivity.this.d0.getBook().isSample()) {
                EpubReaderActivity epubReaderActivity = EpubReaderActivity.this;
                th.h(epubReaderActivity, R.string.no_highlight_on_sample_book, epubReaderActivity, 0);
                return;
            }
            if (!wv2.l()) {
                EpubReaderActivity epubReaderActivity2 = EpubReaderActivity.this;
                th.h(epubReaderActivity2, R.string.highlight_not_saved_in_logout_mode, epubReaderActivity2, 0);
                return;
            }
            EpubReaderActivity.this.m0.d();
            EpubReaderActivity.this.l0.m();
            EpubReaderActivity.this.l0.d.a(new int[3]);
            EpubReaderActivity epubReaderActivity3 = EpubReaderActivity.this;
            Cdo cdo = epubReaderActivity3.k0;
            EpubReaderActivity.I(epubReaderActivity3, cdo == null ? -1 : cdo.getId());
            EpubReaderActivity epubReaderActivity4 = EpubReaderActivity.this;
            EpubReaderActivity.J(epubReaderActivity4, epubReaderActivity4.k0, true);
            bp2 bp2Var = nu.e;
            if (bp2Var != null) {
                bp2Var.c("reader_note", null);
            }
        }
    }

    public class j implements View.OnClickListener {
        public j() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            k91 k91Var = j91.this.c;
            if (k91Var != null) {
                EpubReaderActivity.j jVar = (EpubReaderActivity.j) k91Var;
                EpubReaderActivity epubReaderActivity = EpubReaderActivity.this;
                int i = EpubReaderActivity.z0;
                epubReaderActivity.f0();
                EpubReaderActivity epubReaderActivity2 = EpubReaderActivity.this;
                if (epubReaderActivity2.f0) {
                    EpubReaderActivity.K(epubReaderActivity2);
                } else {
                    EpubReaderActivity.L(epubReaderActivity2);
                }
            }
        }
    }

    public class k implements View.OnClickListener {
        public k() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            k91 k91Var = j91.this.c;
            if (k91Var != null) {
                EpubReaderActivity.j jVar = (EpubReaderActivity.j) k91Var;
                EpubReaderActivity epubReaderActivity = EpubReaderActivity.this;
                int i = EpubReaderActivity.z0;
                epubReaderActivity.f0();
                EpubReaderActivity epubReaderActivity2 = EpubReaderActivity.this;
                if (epubReaderActivity2.f0) {
                    EpubReaderActivity.L(epubReaderActivity2);
                } else {
                    EpubReaderActivity.K(epubReaderActivity2);
                }
            }
        }
    }

    public j91(View view, ij3 ij3Var, ea0 ea0Var, int i2, k91 k91Var, boolean z) {
        int i3 = 0;
        EpubHighlightMenuBinding epubHighlightMenuBindingInflate = EpubHighlightMenuBinding.inflate(LayoutInflater.from(view.getContext()));
        this.a = epubHighlightMenuBindingInflate;
        this.b = view;
        this.c = k91Var;
        this.r = i2;
        PopupWindow popupWindow = new PopupWindow(epubHighlightMenuBindingInflate.getRoot());
        this.d = popupWindow;
        popupWindow.setHeight(-2);
        epubHighlightMenuBindingInflate.txtHighlightMenuLeftOuter.setOnClickListener(this.y);
        epubHighlightMenuBindingInflate.txtHighlightMenuLeft.setOnClickListener(this.y);
        epubHighlightMenuBindingInflate.txtHighlightMenuRightOuter.setOnClickListener(this.z);
        epubHighlightMenuBindingInflate.txtHighlightMenuRight.setOnClickListener(this.z);
        epubHighlightMenuBindingInflate.epubHighlightMenuShareTaaghche.setOnClickListener(this.v);
        epubHighlightMenuBindingInflate.epubHighlightMenuShareOthers.setOnClickListener(this.u);
        this.j = ea0Var;
        this.f = z;
        this.h = true;
        this.i = true;
        Circle[] circleArr = {epubHighlightMenuBindingInflate.epubHighlightMenuColor1, epubHighlightMenuBindingInflate.epubHighlightMenuColor2, epubHighlightMenuBindingInflate.epubHighlightMenuColor3, epubHighlightMenuBindingInflate.epubHighlightMenuColor4, epubHighlightMenuBindingInflate.epubHighlightMenuColor5};
        this.l = circleArr;
        for (int i4 = 0; i4 < 5; i4++) {
            circleArr[i4].setOnClickListener(this.s);
        }
        this.a.epubHighlightMenuStartShare.setOnClickListener(this.t);
        this.a.epubHighlightMenuShareHighlighted.setOnClickListener(this.t);
        this.a.epubHighlightMenuDelete.setOnClickListener(new c(k91Var));
        this.a.epubHighlightMenuStartHighlight.setOnClickListener(this.w);
        this.a.epubHighlightMenuAddNote.setOnClickListener(this.x);
        this.a.epubHighlightMenuEditNote.setOnClickListener(this.x);
        this.a.epubHighlightMenuWiki.setOnClickListener(this.A);
        this.a.epubHighlightMenuTranslate.setOnClickListener(this.B);
        this.a.outerTriangle.setColor(ij3Var.H(view.getContext()));
        this.a.innerTriangle.setColor(ij3Var.c(view.getContext()));
        g();
        this.a.epubHighlightMenuMainLayout.setBackgroundColor(ij3Var.c(this.b.getContext()));
        this.a.epubHighlightMenuMainLayout.setStroke(ij3Var.H(this.b.getContext()));
        this.a.epubHighlightMenuTranslate.setTextColor(ij3Var.h(this.b.getContext()));
        this.a.epubHighlightMenuWiki.setTextColor(ij3Var.h(this.b.getContext()));
        this.a.epubHighlightMenuStartShare.setTextColor(ij3Var.h(this.b.getContext()));
        this.a.epubHighlightMenuAddNote.setTextColor(ij3Var.h(this.b.getContext()));
        this.a.epubHighlightMenuStartHighlight.setImageResource(ij3Var.O());
        this.a.epubHighlightMenuEditContentLayout.setBackgroundColor(ij3Var.c(this.b.getContext()));
        this.a.epubHighlightMenuEditContentLayout.setStroke(ij3Var.H(this.b.getContext()));
        this.a.txtHighlightMenuLeftOuterContainer.setBackgroundColor(ij3Var.k(this.b.getContext()));
        this.a.txtHighlightMenuRightOuterContainer.setBackgroundColor(ij3Var.k(this.b.getContext()));
        this.a.txtHighlightMenuLeft.setColorFilter(ij3Var.h(this.b.getContext()));
        this.a.txtHighlightMenuLeftOuter.setColorFilter(ij3Var.b(this.b.getContext()));
        this.a.txtHighlightMenuRight.setColorFilter(ij3Var.h(this.b.getContext()));
        this.a.txtHighlightMenuRightOuter.setColorFilter(ij3Var.b(this.b.getContext()));
        this.a.epubHighlightMenuDelete.setColorFilter(ij3Var.h(this.b.getContext()));
        this.a.epubHighlightMenuShareHighlighted.setColorFilter(ij3Var.h(this.b.getContext()));
        this.a.epubHighlightMenuEditNote.setColorFilter(ij3Var.h(this.b.getContext()));
        this.a.epubHighlightMenuShareLayout.setBackgroundColor(ij3Var.c(this.b.getContext()));
        this.a.epubHighlightMenuShareLayout.setStroke(ij3Var.H(this.b.getContext()));
        this.a.epubHighlightMenuShareOthers.setTextColor(ij3Var.h(this.b.getContext()));
        this.a.epubHighlightMenuShareTaaghche.setTextColor(ij3Var.h(this.b.getContext()));
        this.a.divider1.setBackgroundColor(ij3Var.N(this.b.getContext()));
        this.a.divider2.setBackgroundColor(ij3Var.N(this.b.getContext()));
        this.a.divider3.setBackgroundColor(ij3Var.N(this.b.getContext()));
        this.a.divider4.setBackgroundColor(ij3Var.N(this.b.getContext()));
        this.a.divider5.setBackgroundColor(ij3Var.N(this.b.getContext()));
        this.a.highlightMenuRightLine.setBackgroundColor(ij3Var.N(this.b.getContext()));
        this.a.highlightMenuLeftLine.setBackgroundColor(ij3Var.N(this.b.getContext()));
        this.k = ij3Var.j();
        while (true) {
            int[] iArr = this.k;
            if (i3 >= iArr.length) {
                return;
            }
            this.l[i3].setColor(iArr[i3]);
            i3++;
        }
    }

    public final int a() {
        int iMin = (int) Math.min((int) Math.max((int) ((this.m - (this.b.getResources().getDimension(R.dimen.triangle_pointer_width) / 2.0f)) - b()), this.b.getResources().getDimension(R.dimen.radius)), (this.q - this.b.getResources().getDimension(R.dimen.radius)) - this.b.getResources().getDimension(R.dimen.triangle_pointer_width));
        if (this.o == 0) {
            iMin = (int) Math.max(iMin, this.b.getResources().getDimension(R.dimen.radius) + this.j.j);
        }
        return this.p == 0 ? (int) Math.min(iMin, ((this.q - this.b.getResources().getDimension(R.dimen.radius)) - this.b.getResources().getDimension(R.dimen.triangle_pointer_width)) - this.j.l) : iMin;
    }

    public final int b() {
        int iMax = Math.max(this.m - (this.q / 2), this.o);
        return this.q + iMax > this.b.getWidth() - this.p ? (this.b.getWidth() - this.p) - this.q : iMax;
    }

    public final int c() {
        return (int) ((this.n - this.b.getResources().getDimension(R.dimen.highlight_menu_height)) - this.b.getResources().getDimension(R.dimen.triangle_pointer_height));
    }

    public final void d() {
        if (this.d.isShowing()) {
            this.d.dismiss();
        }
    }

    public final void e() {
        for (Circle circle : this.l) {
            if (circle.h) {
                circle.h = false;
                circle.invalidate();
            }
        }
    }

    public final boolean f() {
        return this.d.isShowing();
    }

    public final void g() {
        if (this.g) {
            this.a.epubHighlightMenuMainLayout.setVisibility(8);
            this.a.epubHighlightMenuEditContentLayout.setVisibility(8);
            this.a.epubHighlightMenuShareLayout.setVisibility(0);
            this.a.txtHighlightMenuLeftOuter.setVisibility(8);
            this.a.txtHighlightMenuRightOuter.setVisibility(8);
            ea0 ea0Var = this.j;
            int iMin = Math.min(ea0Var.r, ea0Var.s);
            this.q = iMin;
            this.q = Math.max(iMin, this.r);
            ea0 ea0Var2 = this.j;
            this.o = ea0Var2.j;
            this.p = ea0Var2.l;
        } else if (this.f) {
            this.a.epubHighlightMenuMainLayout.setVisibility(0);
            this.a.epubHighlightMenuEditContentLayout.setVisibility(8);
            this.a.epubHighlightMenuShareLayout.setVisibility(8);
            this.a.txtHighlightMenuLeftOuter.setVisibility(8);
            this.a.txtHighlightMenuRightOuter.setVisibility(8);
            ea0 ea0Var3 = this.j;
            int iMin2 = Math.min(ea0Var3.r, ea0Var3.s);
            this.q = iMin2;
            this.q = Math.max(iMin2, this.r);
            ea0 ea0Var4 = this.j;
            this.o = ea0Var4.j;
            this.p = ea0Var4.l;
        } else {
            this.a.epubHighlightMenuMainLayout.setVisibility(8);
            this.a.epubHighlightMenuShareLayout.setVisibility(8);
            this.a.epubHighlightMenuEditContentLayout.setVisibility(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.a.epubHighlightMenuEditContentLayout.getLayoutParams();
            this.a.txtHighlightMenuLeft.setVisibility(8);
            this.a.highlightMenuLeftLine.setVisibility(8);
            this.a.txtHighlightMenuRight.setVisibility(8);
            this.a.highlightMenuRightLine.setVisibility(8);
            this.a.txtHighlightMenuLeftOuter.setVisibility(8);
            this.a.txtHighlightMenuRightOuter.setVisibility(8);
            if (this.j.r >= this.b.getContext().getResources().getDimension(R.dimen.highlight_menu_height) * 10.0f) {
                layoutParams.setMargins(0, 0, 0, (int) this.b.getResources().getDimension(R.dimen.triangle_pointer_height));
                ea0 ea0Var5 = this.j;
                this.o = ea0Var5.j;
                this.p = ea0Var5.l;
                int iMin3 = Math.min(ea0Var5.r, ea0Var5.s);
                this.q = iMin3;
                int iMax = Math.max(iMin3, this.r);
                this.q = iMax;
                boolean z = this.i;
                if (z && this.h) {
                    ea0 ea0Var6 = this.j;
                    this.q = ea0Var6.j + ea0Var6.l + iMax;
                    this.a.txtHighlightMenuLeft.setVisibility(0);
                    this.a.highlightMenuLeftLine.setVisibility(0);
                    this.a.highlightMenuRightLine.setVisibility(0);
                    this.a.txtHighlightMenuRight.setVisibility(0);
                    this.a.epubHighlightMenuDelete.setBackgroundDrawable(ContextCompat.getDrawable(this.b.getContext(), R.drawable.design_epub_setting_button));
                    this.l[r0.length - 1].setBackgroundDrawable(ContextCompat.getDrawable(this.b.getContext(), R.drawable.design_epub_setting_button));
                } else if (this.h) {
                    this.q = iMax + this.j.j;
                    this.a.txtHighlightMenuLeft.setVisibility(0);
                    this.a.highlightMenuLeftLine.setVisibility(0);
                    this.a.epubHighlightMenuDelete.setBackgroundDrawable(ContextCompat.getDrawable(this.b.getContext(), R.drawable.design_epub_setting_button));
                    this.l[r0.length - 1].setBackgroundDrawable(ContextCompat.getDrawable(this.b.getContext(), R.drawable.design_epub_setting_button_right_rounded));
                } else if (z) {
                    this.q = iMax + this.j.l;
                    this.a.txtHighlightMenuRight.setVisibility(0);
                    this.a.highlightMenuRightLine.setVisibility(0);
                    this.a.epubHighlightMenuDelete.setBackgroundDrawable(ContextCompat.getDrawable(this.b.getContext(), R.drawable.design_epub_setting_button_left_rounded));
                    this.l[r0.length - 1].setBackgroundDrawable(ContextCompat.getDrawable(this.b.getContext(), R.drawable.design_epub_setting_button));
                } else {
                    this.a.epubHighlightMenuDelete.setBackgroundDrawable(ContextCompat.getDrawable(this.b.getContext(), R.drawable.design_epub_setting_button_left_rounded));
                    this.l[r0.length - 1].setBackgroundDrawable(ContextCompat.getDrawable(this.b.getContext(), R.drawable.design_epub_setting_button_right_rounded));
                }
                this.q = Math.min(this.j.r, this.q);
            } else {
                this.a.epubHighlightMenuDelete.setBackgroundDrawable(ContextCompat.getDrawable(this.b.getContext(), R.drawable.design_epub_setting_button_left_rounded));
                this.l[r1.length - 1].setBackgroundDrawable(ContextCompat.getDrawable(this.b.getContext(), R.drawable.design_epub_setting_button_right_rounded));
                int i2 = this.j.r;
                this.q = i2;
                this.q = Math.max(i2, this.r);
                boolean z2 = this.i;
                if (z2 && this.h) {
                    ea0 ea0Var7 = this.j;
                    layoutParams.setMargins(ea0Var7.j, 0, ea0Var7.l, (int) this.b.getResources().getDimension(R.dimen.triangle_pointer_height));
                    int i3 = this.q;
                    ea0 ea0Var8 = this.j;
                    this.q = ea0Var8.j + ea0Var8.l + i3;
                    this.a.txtHighlightMenuLeftOuter.setVisibility(0);
                    this.a.txtHighlightMenuRightOuter.setVisibility(0);
                    this.o = 0;
                    this.p = 0;
                } else if (this.h) {
                    layoutParams.setMargins(this.j.j, 0, 0, (int) this.b.getResources().getDimension(R.dimen.triangle_pointer_height));
                    this.q += this.j.j;
                    this.a.txtHighlightMenuLeftOuter.setVisibility(0);
                    this.o = 0;
                    this.p = this.j.l;
                } else if (z2) {
                    layoutParams.setMargins(0, 0, this.j.l, (int) this.b.getResources().getDimension(R.dimen.triangle_pointer_height));
                    this.q += this.j.l;
                    this.a.txtHighlightMenuRightOuter.setVisibility(0);
                    this.o = this.j.j;
                    this.p = 0;
                } else {
                    layoutParams.setMargins(0, 0, 0, (int) this.b.getResources().getDimension(R.dimen.triangle_pointer_height));
                    ea0 ea0Var9 = this.j;
                    this.o = ea0Var9.j;
                    this.p = ea0Var9.l;
                }
            }
        }
        this.d.setWidth(this.q);
    }
}
