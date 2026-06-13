package ir.mservices.mybook.reader.epub.ui;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import butterknife.ButterKnife;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.views.EditText;
import ir.mservices.presentation.views.TGSwitchButton;

/* JADX INFO: loaded from: classes2.dex */
public class SendQuoteFragment$$ViewInjector {

    public class a implements View.OnClickListener {
        public final /* synthetic */ SendQuoteFragment a;

        public a(SendQuoteFragment sendQuoteFragment) {
            this.a = sendQuoteFragment;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.sendQuoteListener();
        }
    }

    public class b implements View.OnClickListener {
        public final /* synthetic */ SendQuoteFragment a;

        public b(SendQuoteFragment sendQuoteFragment) {
            this.a = sendQuoteFragment;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.onCancelClicked();
        }
    }

    public class c implements View.OnClickListener {
        public final /* synthetic */ SendQuoteFragment a;

        public c(SendQuoteFragment sendQuoteFragment) {
            this.a = sendQuoteFragment;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.onShareClicked();
        }
    }

    public static void inject(ButterKnife.Finder finder, SendQuoteFragment sendQuoteFragment, Object obj) {
        sendQuoteFragment.quoteDescription = (EditText) finder.findOptionalView(obj, R.id.quoteShareDesc);
        View viewFindOptionalView = finder.findOptionalView(obj, R.id.quoteShareBtn);
        sendQuoteFragment.sendButton = viewFindOptionalView;
        if (viewFindOptionalView != null) {
            viewFindOptionalView.setOnClickListener(new a(sendQuoteFragment));
        }
        sendQuoteFragment.sendProgress = finder.findOptionalView(obj, R.id.quoteShareProgress);
        sendQuoteFragment.sendText = (TextView) finder.findOptionalView(obj, R.id.quoteShareBtnText);
        sendQuoteFragment.txtAllowComment = (TextView) finder.findOptionalView(obj, R.id.allow_comments);
        sendQuoteFragment.quoteRootView = (ViewGroup) finder.findOptionalView(obj, R.id.quoteRootView);
        View viewFindOptionalView2 = finder.findOptionalView(obj, R.id.quoteDialogLeftArrow);
        sendQuoteFragment.backBtn = viewFindOptionalView2;
        sendQuoteFragment.leftArrow = (ImageView) viewFindOptionalView2;
        if (viewFindOptionalView2 != null) {
            viewFindOptionalView2.setOnClickListener(new b(sendQuoteFragment));
        }
        View viewFindOptionalView3 = finder.findOptionalView(obj, R.id.quoteDialogShareBtn);
        sendQuoteFragment.shareBtn = (ImageView) viewFindOptionalView3;
        if (viewFindOptionalView3 != null) {
            viewFindOptionalView3.setOnClickListener(new c(sendQuoteFragment));
        }
        sendQuoteFragment.scrollView = finder.findOptionalView(obj, R.id.scrollView);
        sendQuoteFragment.quoteContainer = finder.findOptionalView(obj, R.id.quoteDialogContainer);
        sendQuoteFragment.actionBar = finder.findOptionalView(obj, R.id.quoteDialogActionBar);
        sendQuoteFragment.fragmentTitle = (TextView) finder.findOptionalView(obj, R.id.quoteDialogActionBarTitle);
        sendQuoteFragment.divider = finder.findOptionalView(obj, R.id.divider);
        sendQuoteFragment.switchButton = (TGSwitchButton) finder.findOptionalView(obj, R.id.sendQuoteSwitchButton);
        sendQuoteFragment.switchButtonPanel = finder.findOptionalView(obj, R.id.sendQuoteSwitchButtonPanel);
        sendQuoteFragment.dividerActionBar = finder.findOptionalView(obj, R.id.dividerActionQoute);
    }

    public static void reset(SendQuoteFragment sendQuoteFragment) {
        sendQuoteFragment.quoteDescription = null;
        sendQuoteFragment.sendButton = null;
        sendQuoteFragment.sendProgress = null;
        sendQuoteFragment.sendText = null;
        sendQuoteFragment.txtAllowComment = null;
        sendQuoteFragment.quoteRootView = null;
        sendQuoteFragment.backBtn = null;
        sendQuoteFragment.leftArrow = null;
        sendQuoteFragment.shareBtn = null;
        sendQuoteFragment.scrollView = null;
        sendQuoteFragment.quoteContainer = null;
        sendQuoteFragment.actionBar = null;
        sendQuoteFragment.fragmentTitle = null;
        sendQuoteFragment.divider = null;
        sendQuoteFragment.switchButton = null;
        sendQuoteFragment.switchButtonPanel = null;
        sendQuoteFragment.dividerActionBar = null;
    }
}
