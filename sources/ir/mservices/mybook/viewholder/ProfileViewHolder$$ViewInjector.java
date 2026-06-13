package ir.mservices.mybook.viewholder;

import android.view.View;
import android.widget.ImageView;
import butterknife.ButterKnife;
import carbon.widget.LinearLayout;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.components.ThemeLayout;
import ir.mservices.presentation.views.ButtonWithLoading;

/* JADX INFO: loaded from: classes2.dex */
public class ProfileViewHolder$$ViewInjector {

    public class a implements View.OnClickListener {
        public final /* synthetic */ ProfileViewHolder a;

        public a(ProfileViewHolder profileViewHolder) {
            this.a = profileViewHolder;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.linearAboutUsListener();
        }
    }

    public class b implements View.OnClickListener {
        public final /* synthetic */ ProfileViewHolder a;

        public b(ProfileViewHolder profileViewHolder) {
            this.a = profileViewHolder;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.twitterListener();
        }
    }

    public class c implements View.OnClickListener {
        public final /* synthetic */ ProfileViewHolder a;

        public c(ProfileViewHolder profileViewHolder) {
            this.a = profileViewHolder;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.instagramListener();
        }
    }

    public class d implements View.OnClickListener {
        public final /* synthetic */ ProfileViewHolder a;

        public d(ProfileViewHolder profileViewHolder) {
            this.a = profileViewHolder;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.telegramListener();
        }
    }

    public class e implements View.OnClickListener {
        public final /* synthetic */ ProfileViewHolder a;

        public e(ProfileViewHolder profileViewHolder) {
            this.a = profileViewHolder;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.notificationClicked();
        }
    }

    public class f implements View.OnClickListener {
        public final /* synthetic */ ProfileViewHolder a;

        public f(ProfileViewHolder profileViewHolder) {
            this.a = profileViewHolder;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.checkInClicked();
        }
    }

    public class g implements View.OnClickListener {
        public final /* synthetic */ ProfileViewHolder a;

        public g(ProfileViewHolder profileViewHolder) {
            this.a = profileViewHolder;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.linearRegisterListener();
        }
    }

    public class h implements View.OnClickListener {
        public final /* synthetic */ ProfileViewHolder a;

        public h(ProfileViewHolder profileViewHolder) {
            this.a = profileViewHolder;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.linearLoginListener();
        }
    }

    public class i implements View.OnClickListener {
        public final /* synthetic */ ProfileViewHolder a;

        public i(ProfileViewHolder profileViewHolder) {
            this.a = profileViewHolder;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.linearRooyeshBtnListener();
        }
    }

    public class j implements View.OnClickListener {
        public final /* synthetic */ ProfileViewHolder a;

        public j(ProfileViewHolder profileViewHolder) {
            this.a = profileViewHolder;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.linearPaymentUnitBtnListener();
        }
    }

    public class k implements View.OnClickListener {
        public final /* synthetic */ ProfileViewHolder a;

        public k(ProfileViewHolder profileViewHolder) {
            this.a = profileViewHolder;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.linearUpdateListener();
        }
    }

    public class l implements View.OnClickListener {
        public final /* synthetic */ ProfileViewHolder a;

        public l(ProfileViewHolder profileViewHolder) {
            this.a = profileViewHolder;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.onKetabgardiClick();
        }
    }

    public class m implements View.OnClickListener {
        public final /* synthetic */ ProfileViewHolder a;

        public m(ProfileViewHolder profileViewHolder) {
            this.a = profileViewHolder;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.linearCallUsListener();
        }
    }

    public class n implements View.OnClickListener {
        public final /* synthetic */ ProfileViewHolder a;

        public n(ProfileViewHolder profileViewHolder) {
            this.a = profileViewHolder;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.linearWeblogBtnListener();
        }
    }

    public static void inject(ButterKnife.Finder finder, ProfileViewHolder profileViewHolder, Object obj) {
        View viewFindOptionalView = finder.findOptionalView(obj, R.id.check_in);
        profileViewHolder.checkIn = (ImageView) viewFindOptionalView;
        if (viewFindOptionalView != null) {
            viewFindOptionalView.setOnClickListener(new f(profileViewHolder));
        }
        profileViewHolder.notificationBadge = finder.findOptionalView(obj, R.id.notificationBadge);
        profileViewHolder.profileBorder = (ImageView) finder.findOptionalView(obj, R.id.profileBorder);
        View viewFindOptionalView2 = finder.findOptionalView(obj, R.id.register);
        profileViewHolder.register = (TextView) viewFindOptionalView2;
        if (viewFindOptionalView2 != null) {
            viewFindOptionalView2.setOnClickListener(new g(profileViewHolder));
        }
        View viewFindOptionalView3 = finder.findOptionalView(obj, R.id.bwl_login);
        profileViewHolder.login = (ButtonWithLoading) viewFindOptionalView3;
        if (viewFindOptionalView3 != null) {
            viewFindOptionalView3.setOnClickListener(new h(profileViewHolder));
        }
        profileViewHolder.linearLoginAccount = (LinearLayout) finder.findOptionalView(obj, R.id.linearLoginAccount);
        profileViewHolder.currencyUnitTv = (TextView) finder.findOptionalView(obj, R.id.currencyUnitTv);
        profileViewHolder.versionText = (TextView) finder.findOptionalView(obj, R.id.versionText);
        profileViewHolder.themeLayout = (ThemeLayout) finder.findOptionalView(obj, R.id.themeLayout);
        profileViewHolder.view_1 = finder.findOptionalView(obj, R.id.view_1);
        profileViewHolder.arrow_0 = (ImageView) finder.findOptionalView(obj, R.id.arrow_0);
        profileViewHolder.arrow_1 = (ImageView) finder.findOptionalView(obj, R.id.arrow_1);
        profileViewHolder.arrow_2 = (ImageView) finder.findOptionalView(obj, R.id.arrow_2);
        profileViewHolder.arrow_3 = (ImageView) finder.findOptionalView(obj, R.id.arrow_3);
        profileViewHolder.arrow_4 = (ImageView) finder.findOptionalView(obj, R.id.arrow_4);
        profileViewHolder.arrow_5 = (ImageView) finder.findOptionalView(obj, R.id.arrow_5);
        profileViewHolder.arrow_6 = (ImageView) finder.findOptionalView(obj, R.id.arrow_6);
        profileViewHolder.text_0 = (TextView) finder.findOptionalView(obj, R.id.text_0);
        profileViewHolder.text_1 = (TextView) finder.findOptionalView(obj, R.id.text_1);
        profileViewHolder.text_2 = (TextView) finder.findOptionalView(obj, R.id.text_2);
        profileViewHolder.text_3 = (TextView) finder.findOptionalView(obj, R.id.text_3);
        profileViewHolder.text_4 = (TextView) finder.findOptionalView(obj, R.id.text_4);
        profileViewHolder.text_5 = (TextView) finder.findOptionalView(obj, R.id.text_5);
        profileViewHolder.text_6 = (TextView) finder.findOptionalView(obj, R.id.text_6);
        profileViewHolder.icon_0 = (ImageView) finder.findOptionalView(obj, R.id.icon_0);
        profileViewHolder.icon_1 = (ImageView) finder.findOptionalView(obj, R.id.icon_1);
        profileViewHolder.icon_2 = (ImageView) finder.findOptionalView(obj, R.id.icon_2);
        profileViewHolder.icon_3 = (ImageView) finder.findOptionalView(obj, R.id.icon_3);
        profileViewHolder.icon_4 = (ImageView) finder.findOptionalView(obj, R.id.icon_4);
        profileViewHolder.icon_5 = (ImageView) finder.findOptionalView(obj, R.id.icon_5);
        profileViewHolder.icon_6 = (ImageView) finder.findOptionalView(obj, R.id.icon_6);
        profileViewHolder.divide_0 = finder.findOptionalView(obj, R.id.divide_0);
        profileViewHolder.divide_1 = finder.findOptionalView(obj, R.id.divide_1);
        profileViewHolder.divide_2 = finder.findOptionalView(obj, R.id.divide_2);
        profileViewHolder.divide_3 = finder.findOptionalView(obj, R.id.divide_3);
        profileViewHolder.divide_4 = finder.findOptionalView(obj, R.id.divide_4);
        profileViewHolder.divide_5 = finder.findOptionalView(obj, R.id.divide_5);
        profileViewHolder.divide_6 = finder.findOptionalView(obj, R.id.divide_6);
        View viewFindOptionalView4 = finder.findOptionalView(obj, R.id.linear_0);
        profileViewHolder.linear_0 = viewFindOptionalView4;
        if (viewFindOptionalView4 != null) {
            viewFindOptionalView4.setOnClickListener(new i(profileViewHolder));
        }
        View viewFindOptionalView5 = finder.findOptionalView(obj, R.id.linear_1);
        profileViewHolder.linear_1 = viewFindOptionalView5;
        if (viewFindOptionalView5 != null) {
            viewFindOptionalView5.setOnClickListener(new j(profileViewHolder));
        }
        View viewFindOptionalView6 = finder.findOptionalView(obj, R.id.linear_2);
        profileViewHolder.linear_2 = viewFindOptionalView6;
        if (viewFindOptionalView6 != null) {
            viewFindOptionalView6.setOnClickListener(new k(profileViewHolder));
        }
        View viewFindOptionalView7 = finder.findOptionalView(obj, R.id.linear_3);
        profileViewHolder.linear_3 = viewFindOptionalView7;
        if (viewFindOptionalView7 != null) {
            viewFindOptionalView7.setOnClickListener(new l(profileViewHolder));
        }
        View viewFindOptionalView8 = finder.findOptionalView(obj, R.id.linear_4);
        profileViewHolder.linear_4 = viewFindOptionalView8;
        if (viewFindOptionalView8 != null) {
            viewFindOptionalView8.setOnClickListener(new m(profileViewHolder));
        }
        View viewFindOptionalView9 = finder.findOptionalView(obj, R.id.linear_5);
        profileViewHolder.linear_5 = viewFindOptionalView9;
        if (viewFindOptionalView9 != null) {
            viewFindOptionalView9.setOnClickListener(new n(profileViewHolder));
        }
        View viewFindOptionalView10 = finder.findOptionalView(obj, R.id.linear_6);
        profileViewHolder.linear_6 = viewFindOptionalView10;
        if (viewFindOptionalView10 != null) {
            viewFindOptionalView10.setOnClickListener(new a(profileViewHolder));
        }
        profileViewHolder.accountSocialLayout = (LinearLayout) finder.findOptionalView(obj, R.id.accountSocialLayout);
        View viewFindOptionalView11 = finder.findOptionalView(obj, R.id.socialTwitter);
        profileViewHolder.socialTwitter = (ImageView) viewFindOptionalView11;
        if (viewFindOptionalView11 != null) {
            viewFindOptionalView11.setOnClickListener(new b(profileViewHolder));
        }
        View viewFindOptionalView12 = finder.findOptionalView(obj, R.id.socialInstagram);
        profileViewHolder.socialInstagram = (ImageView) viewFindOptionalView12;
        if (viewFindOptionalView12 != null) {
            viewFindOptionalView12.setOnClickListener(new c(profileViewHolder));
        }
        View viewFindOptionalView13 = finder.findOptionalView(obj, R.id.socialTelegram);
        profileViewHolder.socialTelegram = (ImageView) viewFindOptionalView13;
        if (viewFindOptionalView13 != null) {
            viewFindOptionalView13.setOnClickListener(new d(profileViewHolder));
        }
        View viewFindOptionalView14 = finder.findOptionalView(obj, R.id.notification);
        if (viewFindOptionalView14 != null) {
            viewFindOptionalView14.setOnClickListener(new e(profileViewHolder));
        }
    }

    public static void reset(ProfileViewHolder profileViewHolder) {
        profileViewHolder.checkIn = null;
        profileViewHolder.notificationBadge = null;
        profileViewHolder.profileBorder = null;
        profileViewHolder.register = null;
        profileViewHolder.login = null;
        profileViewHolder.linearLoginAccount = null;
        profileViewHolder.currencyUnitTv = null;
        profileViewHolder.versionText = null;
        profileViewHolder.themeLayout = null;
        profileViewHolder.view_1 = null;
        profileViewHolder.arrow_0 = null;
        profileViewHolder.arrow_1 = null;
        profileViewHolder.arrow_2 = null;
        profileViewHolder.arrow_3 = null;
        profileViewHolder.arrow_4 = null;
        profileViewHolder.arrow_5 = null;
        profileViewHolder.arrow_6 = null;
        profileViewHolder.text_0 = null;
        profileViewHolder.text_1 = null;
        profileViewHolder.text_2 = null;
        profileViewHolder.text_3 = null;
        profileViewHolder.text_4 = null;
        profileViewHolder.text_5 = null;
        profileViewHolder.text_6 = null;
        profileViewHolder.icon_0 = null;
        profileViewHolder.icon_1 = null;
        profileViewHolder.icon_2 = null;
        profileViewHolder.icon_3 = null;
        profileViewHolder.icon_4 = null;
        profileViewHolder.icon_5 = null;
        profileViewHolder.icon_6 = null;
        profileViewHolder.divide_0 = null;
        profileViewHolder.divide_1 = null;
        profileViewHolder.divide_2 = null;
        profileViewHolder.divide_3 = null;
        profileViewHolder.divide_4 = null;
        profileViewHolder.divide_5 = null;
        profileViewHolder.divide_6 = null;
        profileViewHolder.linear_0 = null;
        profileViewHolder.linear_1 = null;
        profileViewHolder.linear_2 = null;
        profileViewHolder.linear_3 = null;
        profileViewHolder.linear_4 = null;
        profileViewHolder.linear_5 = null;
        profileViewHolder.linear_6 = null;
        profileViewHolder.accountSocialLayout = null;
        profileViewHolder.socialTwitter = null;
        profileViewHolder.socialInstagram = null;
        profileViewHolder.socialTelegram = null;
    }
}
