package ir.mservices.mybook.reader.epub.ui;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import butterknife.ButterKnife;
import ir.mservices.mybook.R;
import ir.mservices.presentation.views.PagerSlidingTabStrip;

/* JADX INFO: loaded from: classes2.dex */
public class EpubContentDialogFragment$$ViewInjector {

    public class a implements View.OnClickListener {
        public final /* synthetic */ EpubContentDialogFragment a;

        public a(EpubContentDialogFragment epubContentDialogFragment) {
            this.a = epubContentDialogFragment;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.close();
        }
    }

    public static void inject(ButterKnife.Finder finder, EpubContentDialogFragment epubContentDialogFragment, Object obj) {
        epubContentDialogFragment.topPanel = finder.findOptionalView(obj, R.id.epubTocTopPanel);
        epubContentDialogFragment.title = (TextView) finder.findOptionalView(obj, R.id.epubTocTitle);
        View viewFindRequiredView = finder.findRequiredView(obj, R.id.epubTocBack, "method 'close'");
        epubContentDialogFragment.back = (ImageView) viewFindRequiredView;
        viewFindRequiredView.setOnClickListener(new a(epubContentDialogFragment));
        epubContentDialogFragment.viewPager = (ViewPager) finder.findOptionalView(obj, R.id.epubTocList);
        epubContentDialogFragment.indicator = (PagerSlidingTabStrip) finder.findOptionalView(obj, R.id.swipe_list_pager_indicator);
    }

    public static void reset(EpubContentDialogFragment epubContentDialogFragment) {
        epubContentDialogFragment.topPanel = null;
        epubContentDialogFragment.title = null;
        epubContentDialogFragment.back = null;
        epubContentDialogFragment.viewPager = null;
        epubContentDialogFragment.indicator = null;
    }
}
