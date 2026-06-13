package ir.mservices.mybook.dialogfragments;

import android.view.View;
import android.widget.LinearLayout;
import butterknife.ButterKnife;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.views.ButtonWithLoading;

/* JADX INFO: loaded from: classes2.dex */
public class UserExtensionDialog$$ViewInjector {

    public class a implements View.OnClickListener {
        public final /* synthetic */ UserExtensionDialog a;

        public a(UserExtensionDialog userExtensionDialog) {
            this.a = userExtensionDialog;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.onClick();
        }
    }

    public static void inject(ButterKnife.Finder finder, UserExtensionDialog userExtensionDialog, Object obj) {
        userExtensionDialog.extensionLayout = (LinearLayout) finder.findOptionalView(obj, R.id.extensionLayout);
        userExtensionDialog.txtSubscriptionMessage = (TextView) finder.findOptionalView(obj, R.id.txtSubscriptionMessage);
        View viewFindRequiredView = finder.findRequiredView(obj, R.id.btnSubscriptionExtendedTitle, "method 'onClick'");
        userExtensionDialog.btnSubscriptionExtendedTitle = (ButtonWithLoading) viewFindRequiredView;
        viewFindRequiredView.setOnClickListener(new a(userExtensionDialog));
    }

    public static void reset(UserExtensionDialog userExtensionDialog) {
        userExtensionDialog.extensionLayout = null;
        userExtensionDialog.txtSubscriptionMessage = null;
        userExtensionDialog.btnSubscriptionExtendedTitle = null;
    }
}
