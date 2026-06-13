package ir.mservices.mybook.reader.pdf;

import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import butterknife.ButterKnife;
import com.radaee.util.PDFThumbView;
import ir.mservices.mybook.R;
import ir.mservices.mybook.reader.pdf.layout.MyPDFLayoutView;
import ir.mservices.presentation.views.AlphaAnimatingLayout;
import ir.mservices.presentation.views.TransactionAnimatingLayout;

/* JADX INFO: loaded from: classes2.dex */
public class NewPDFReaderActivity$$ViewInjector {

    public class a implements View.OnClickListener {
        public final /* synthetic */ NewPDFReaderActivity a;

        public a(NewPDFReaderActivity newPDFReaderActivity) {
            this.a = newPDFReaderActivity;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.onFindNext();
        }
    }

    public class b implements View.OnClickListener {
        public final /* synthetic */ NewPDFReaderActivity a;

        public b(NewPDFReaderActivity newPDFReaderActivity) {
            this.a = newPDFReaderActivity;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.cancelSearchBtn();
        }
    }

    public class c implements View.OnClickListener {
        public final /* synthetic */ NewPDFReaderActivity a;

        public c(NewPDFReaderActivity newPDFReaderActivity) {
            this.a = newPDFReaderActivity;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.buyFullVersionClick();
        }
    }

    public class d implements View.OnClickListener {
        public final /* synthetic */ NewPDFReaderActivity a;

        public d(NewPDFReaderActivity newPDFReaderActivity) {
            this.a = newPDFReaderActivity;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.onHomeClick();
        }
    }

    public class e implements View.OnClickListener {
        public final /* synthetic */ NewPDFReaderActivity a;

        public e(NewPDFReaderActivity newPDFReaderActivity) {
            this.a = newPDFReaderActivity;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.darkModeListener();
        }
    }

    public class f implements View.OnClickListener {
        public final /* synthetic */ NewPDFReaderActivity a;

        public f(NewPDFReaderActivity newPDFReaderActivity) {
            this.a = newPDFReaderActivity;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.orientationListener();
        }
    }

    public class g implements View.OnClickListener {
        public final /* synthetic */ NewPDFReaderActivity a;

        public g(NewPDFReaderActivity newPDFReaderActivity) {
            this.a = newPDFReaderActivity;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.bookMarkPageListener();
        }
    }

    public class h implements View.OnClickListener {
        public final /* synthetic */ NewPDFReaderActivity a;

        public h(NewPDFReaderActivity newPDFReaderActivity) {
            this.a = newPDFReaderActivity;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.searchBtnClick();
        }
    }

    public class i implements View.OnClickListener {
        public final /* synthetic */ NewPDFReaderActivity a;

        public i(NewPDFReaderActivity newPDFReaderActivity) {
            this.a = newPDFReaderActivity;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.openContentFragment();
        }
    }

    public class j implements View.OnClickListener {
        public final /* synthetic */ NewPDFReaderActivity a;

        public j(NewPDFReaderActivity newPDFReaderActivity) {
            this.a = newPDFReaderActivity;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.showGotoDialog();
        }
    }

    public class k implements View.OnClickListener {
        public final /* synthetic */ NewPDFReaderActivity a;

        public k(NewPDFReaderActivity newPDFReaderActivity) {
            this.a = newPDFReaderActivity;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.onFindPrev();
        }
    }

    public static void inject(ButterKnife.Finder finder, NewPDFReaderActivity newPDFReaderActivity, Object obj) {
        newPDFReaderActivity.pdfLayout = (MyPDFLayoutView) finder.findOptionalView(obj, R.id.pdf_layout);
        newPDFReaderActivity.thumbs = (PDFThumbView) finder.findOptionalView(obj, R.id.pdfReaderthumbs);
        newPDFReaderActivity.panelUp = (TransactionAnimatingLayout) finder.findOptionalView(obj, R.id.pdfReaderUpPanel);
        newPDFReaderActivity.frameBuy = finder.findOptionalView(obj, R.id.pdfTopPanelBuyFrame);
        View viewFindOptionalView = finder.findOptionalView(obj, R.id.pdfTopPanelBuyFullVersion);
        newPDFReaderActivity.btnBuyFullVersion = (Button) viewFindOptionalView;
        if (viewFindOptionalView != null) {
            viewFindOptionalView.setOnClickListener(new c(newPDFReaderActivity));
        }
        View viewFindOptionalView2 = finder.findOptionalView(obj, R.id.pdfReaderHomeBtn);
        newPDFReaderActivity.btnHome = (ImageButton) viewFindOptionalView2;
        if (viewFindOptionalView2 != null) {
            viewFindOptionalView2.setOnClickListener(new d(newPDFReaderActivity));
        }
        View viewFindOptionalView3 = finder.findOptionalView(obj, R.id.pdfReaderDarkModeBtn);
        newPDFReaderActivity.btnDarkMode = (ImageButton) viewFindOptionalView3;
        if (viewFindOptionalView3 != null) {
            viewFindOptionalView3.setOnClickListener(new e(newPDFReaderActivity));
        }
        View viewFindOptionalView4 = finder.findOptionalView(obj, R.id.pdfReaderOrientationBtn);
        newPDFReaderActivity.btnOrientation = (ImageButton) viewFindOptionalView4;
        if (viewFindOptionalView4 != null) {
            viewFindOptionalView4.setOnClickListener(new f(newPDFReaderActivity));
        }
        View viewFindOptionalView5 = finder.findOptionalView(obj, R.id.pdfReaderBookMarkPageBtn);
        newPDFReaderActivity.btnBookMarkPage = (ImageButton) viewFindOptionalView5;
        if (viewFindOptionalView5 != null) {
            viewFindOptionalView5.setOnClickListener(new g(newPDFReaderActivity));
        }
        View viewFindOptionalView6 = finder.findOptionalView(obj, R.id.pdfReaderSearchBtn);
        newPDFReaderActivity.btnSearch = (ImageButton) viewFindOptionalView6;
        if (viewFindOptionalView6 != null) {
            viewFindOptionalView6.setOnClickListener(new h(newPDFReaderActivity));
        }
        View viewFindOptionalView7 = finder.findOptionalView(obj, R.id.pdfReaderContentBtn);
        newPDFReaderActivity.contentBtn = (ImageButton) viewFindOptionalView7;
        if (viewFindOptionalView7 != null) {
            viewFindOptionalView7.setOnClickListener(new i(newPDFReaderActivity));
        }
        newPDFReaderActivity.title = (TextView) finder.findOptionalView(obj, R.id.pdfReaderTitle);
        newPDFReaderActivity.panelDown = (AlphaAnimatingLayout) finder.findOptionalView(obj, R.id.pdfReaderDownpanel);
        View viewFindOptionalView8 = finder.findOptionalView(obj, R.id.pdfReaderPageCount);
        newPDFReaderActivity.pageCount = (TextView) viewFindOptionalView8;
        if (viewFindOptionalView8 != null) {
            viewFindOptionalView8.setOnClickListener(new j(newPDFReaderActivity));
        }
        newPDFReaderActivity.searchPanel = (AlphaAnimatingLayout) finder.findOptionalView(obj, R.id.pdfReaderSearchBtnsPanel);
        View viewFindOptionalView9 = finder.findOptionalView(obj, R.id.pdfReaderPrevSearch);
        newPDFReaderActivity.prevSearch = viewFindOptionalView9;
        if (viewFindOptionalView9 != null) {
            viewFindOptionalView9.setOnClickListener(new k(newPDFReaderActivity));
        }
        View viewFindOptionalView10 = finder.findOptionalView(obj, R.id.pdfReaderNextSearch);
        newPDFReaderActivity.nextSearch = viewFindOptionalView10;
        if (viewFindOptionalView10 != null) {
            viewFindOptionalView10.setOnClickListener(new a(newPDFReaderActivity));
        }
        View viewFindOptionalView11 = finder.findOptionalView(obj, R.id.pdfReaderCancelSearch);
        newPDFReaderActivity.cancelSearch = viewFindOptionalView11;
        if (viewFindOptionalView11 != null) {
            viewFindOptionalView11.setOnClickListener(new b(newPDFReaderActivity));
        }
    }

    public static void reset(NewPDFReaderActivity newPDFReaderActivity) {
        newPDFReaderActivity.pdfLayout = null;
        newPDFReaderActivity.thumbs = null;
        newPDFReaderActivity.panelUp = null;
        newPDFReaderActivity.frameBuy = null;
        newPDFReaderActivity.btnBuyFullVersion = null;
        newPDFReaderActivity.btnHome = null;
        newPDFReaderActivity.btnDarkMode = null;
        newPDFReaderActivity.btnOrientation = null;
        newPDFReaderActivity.btnBookMarkPage = null;
        newPDFReaderActivity.btnSearch = null;
        newPDFReaderActivity.contentBtn = null;
        newPDFReaderActivity.title = null;
        newPDFReaderActivity.panelDown = null;
        newPDFReaderActivity.pageCount = null;
        newPDFReaderActivity.searchPanel = null;
        newPDFReaderActivity.prevSearch = null;
        newPDFReaderActivity.nextSearch = null;
        newPDFReaderActivity.cancelSearch = null;
    }
}
