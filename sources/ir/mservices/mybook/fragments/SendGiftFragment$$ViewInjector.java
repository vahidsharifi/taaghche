package ir.mservices.mybook.fragments;

import android.view.View;
import butterknife.ButterKnife;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.views.SquareImageView;

/* JADX INFO: loaded from: classes2.dex */
public class SendGiftFragment$$ViewInjector {

    public class a implements View.OnClickListener {
        public final /* synthetic */ SendGiftFragment a;

        public a(SendGiftFragment sendGiftFragment) {
            this.a = sendGiftFragment;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.onSendClicked();
        }
    }

    public class b implements View.OnClickListener {
        public final /* synthetic */ SendGiftFragment a;

        public b(SendGiftFragment sendGiftFragment) {
            this.a = sendGiftFragment;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.onCancelClicked();
        }
    }

    public static void inject(ButterKnife.Finder finder, SendGiftFragment sendGiftFragment, Object obj) {
        View viewFindOptionalView = finder.findOptionalView(obj, R.id.giftSendBtn);
        sendGiftFragment.sendButton = viewFindOptionalView;
        if (viewFindOptionalView != null) {
            viewFindOptionalView.setOnClickListener(new a(sendGiftFragment));
        }
        sendGiftFragment.sendProgress = finder.findOptionalView(obj, R.id.giftSendProgress);
        sendGiftFragment.sendText = (TextView) finder.findOptionalView(obj, R.id.giftSendBtnText);
        View viewFindOptionalView2 = finder.findOptionalView(obj, R.id.giftDialogLeftArrow);
        sendGiftFragment.backBtn = viewFindOptionalView2;
        if (viewFindOptionalView2 != null) {
            viewFindOptionalView2.setOnClickListener(new b(sendGiftFragment));
        }
        sendGiftFragment.scrollView = finder.findOptionalView(obj, R.id.scrollView);
        sendGiftFragment.giftContainer = finder.findOptionalView(obj, R.id.giftDialogContainer);
        sendGiftFragment.giftContentContainer = finder.findOptionalView(obj, R.id.giftContentContainer);
        sendGiftFragment.divider = finder.findOptionalView(obj, R.id.divider);
        sendGiftFragment.giftImageView = (SquareImageView) finder.findOptionalView(obj, R.id.giftDialogCover);
        sendGiftFragment.giftConfirmationText = (TextView) finder.findOptionalView(obj, R.id.giftConfirmationText);
        sendGiftFragment.titleText = (TextView) finder.findOptionalView(obj, R.id.giftDialogActionBarTitle);
    }

    public static void reset(SendGiftFragment sendGiftFragment) {
        sendGiftFragment.sendButton = null;
        sendGiftFragment.sendProgress = null;
        sendGiftFragment.sendText = null;
        sendGiftFragment.backBtn = null;
        sendGiftFragment.scrollView = null;
        sendGiftFragment.giftContainer = null;
        sendGiftFragment.giftContentContainer = null;
        sendGiftFragment.divider = null;
        sendGiftFragment.giftImageView = null;
        sendGiftFragment.giftConfirmationText = null;
        sendGiftFragment.titleText = null;
    }
}
