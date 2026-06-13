package ir.mservices.mybook.reader.epub.ui;

import android.view.View;
import android.widget.ImageView;
import butterknife.ButterKnife;
import ir.mservices.mybook.R;
import ir.mservices.presentation.components.stickyListHeaders.StickyListHeadersListView;
import ir.mservices.presentation.views.EditText;

/* JADX INFO: loaded from: classes2.dex */
public class EpubSearchViewDialogFragment$$ViewInjector {

    public class a implements View.OnClickListener {
        public final /* synthetic */ EpubSearchViewDialogFragment a;

        public a(EpubSearchViewDialogFragment epubSearchViewDialogFragment) {
            this.a = epubSearchViewDialogFragment;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.onSearchButtonClicked();
        }
    }

    public class b implements View.OnClickListener {
        public final /* synthetic */ EpubSearchViewDialogFragment a;

        public b(EpubSearchViewDialogFragment epubSearchViewDialogFragment) {
            this.a = epubSearchViewDialogFragment;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.cancelSearchBtn();
        }
    }

    public class c implements View.OnClickListener {
        public final /* synthetic */ EpubSearchViewDialogFragment a;

        public c(EpubSearchViewDialogFragment epubSearchViewDialogFragment) {
            this.a = epubSearchViewDialogFragment;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.closeEveryThings();
        }
    }

    public static void inject(ButterKnife.Finder finder, EpubSearchViewDialogFragment epubSearchViewDialogFragment, Object obj) {
        epubSearchViewDialogFragment.background = finder.findOptionalView(obj, R.id.background);
        epubSearchViewDialogFragment.searchEditText = (EditText) finder.findOptionalView(obj, R.id.dialogSearchEditText);
        epubSearchViewDialogFragment.listView = (StickyListHeadersListView) finder.findOptionalView(obj, R.id.list);
        View viewFindOptionalView = finder.findOptionalView(obj, R.id.dialogSearchBtn);
        epubSearchViewDialogFragment.searchButton = (ImageView) viewFindOptionalView;
        if (viewFindOptionalView != null) {
            viewFindOptionalView.setOnClickListener(new a(epubSearchViewDialogFragment));
        }
        View viewFindOptionalView2 = finder.findOptionalView(obj, R.id.dialogSearchCancel);
        epubSearchViewDialogFragment.closeButton = (ImageView) viewFindOptionalView2;
        if (viewFindOptionalView2 != null) {
            viewFindOptionalView2.setOnClickListener(new b(epubSearchViewDialogFragment));
        }
        epubSearchViewDialogFragment.searchLayout = finder.findOptionalView(obj, R.id.searchLayout);
        View viewFindOptionalView3 = finder.findOptionalView(obj, R.id.dialogSearchPanel);
        if (viewFindOptionalView3 != null) {
            viewFindOptionalView3.setOnClickListener(new c(epubSearchViewDialogFragment));
        }
    }

    public static void reset(EpubSearchViewDialogFragment epubSearchViewDialogFragment) {
        epubSearchViewDialogFragment.background = null;
        epubSearchViewDialogFragment.searchEditText = null;
        epubSearchViewDialogFragment.listView = null;
        epubSearchViewDialogFragment.searchButton = null;
        epubSearchViewDialogFragment.closeButton = null;
        epubSearchViewDialogFragment.searchLayout = null;
    }
}
