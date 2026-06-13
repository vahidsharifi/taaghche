package ir.mservices.mybook.fragments;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import butterknife.ButterKnife;
import ir.mservices.mybook.R;
import ir.mservices.presentation.LProgressWheel;
import ir.mservices.presentation.TextView;

/* JADX INFO: loaded from: classes2.dex */
public class AboutUsFragment$$ViewInjector {

    public class a implements View.OnClickListener {
        public final /* synthetic */ AboutUsFragment a;

        public a(AboutUsFragment aboutUsFragment) {
            this.a = aboutUsFragment;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.btnCheckForUpdateListener();
        }
    }

    public static void inject(ButterKnife.Finder finder, AboutUsFragment aboutUsFragment, Object obj) {
        aboutUsFragment.root = finder.findOptionalView(obj, R.id.root);
        aboutUsFragment.divider = finder.findOptionalView(obj, R.id.divider);
        aboutUsFragment.txtUpdateText = (TextView) finder.findOptionalView(obj, R.id.btnUpdateText);
        aboutUsFragment.progressUpdate = (LProgressWheel) finder.findOptionalView(obj, R.id.btnUpdateProgress);
        View viewFindOptionalView = finder.findOptionalView(obj, R.id.btnCheckForUpdate);
        aboutUsFragment.btnCheckForUpdate = (FrameLayout) viewFindOptionalView;
        if (viewFindOptionalView != null) {
            viewFindOptionalView.setOnClickListener(new a(aboutUsFragment));
        }
        aboutUsFragment.txtVersion = (TextView) finder.findOptionalView(obj, R.id.txtVersion);
        aboutUsFragment.linearQuestions = (LinearLayout) finder.findOptionalView(obj, R.id.AboutUsPopularQuestions);
    }

    public static void reset(AboutUsFragment aboutUsFragment) {
        aboutUsFragment.root = null;
        aboutUsFragment.divider = null;
        aboutUsFragment.txtUpdateText = null;
        aboutUsFragment.progressUpdate = null;
        aboutUsFragment.btnCheckForUpdate = null;
        aboutUsFragment.txtVersion = null;
        aboutUsFragment.linearQuestions = null;
    }
}
