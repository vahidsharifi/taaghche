package ir.mservices.mybook.viewholder;

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import butterknife.ButterKnife;
import butterknife.InjectView;
import butterknife.OnClick;
import butterknife.Optional;
import carbon.widget.LinearLayout;
import defpackage.bl2;
import defpackage.cw3;
import defpackage.dk2;
import defpackage.dl2;
import defpackage.eu3;
import defpackage.g60;
import defpackage.ma0;
import defpackage.oi3;
import defpackage.ow0;
import defpackage.v62;
import defpackage.wv2;
import defpackage.xx2;
import defpackage.y80;
import defpackage.zy;
import ir.mservices.mybook.BuildConfig;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.mybook.fragments.AboutUsFragment;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.components.ThemeLayout;
import ir.mservices.presentation.views.ButtonWithLoading;
import ir.taaghche.dataprovider.data.response.CoreUrlResponse;
import ir.taaghche.generics.base.MservicesActivity;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ProfileViewHolder extends eu3 {

    @Optional
    @InjectView(R.id.accountSocialLayout)
    public LinearLayout accountSocialLayout;

    @Optional
    @InjectView(R.id.arrow_0)
    public ImageView arrow_0;

    @Optional
    @InjectView(R.id.arrow_1)
    public ImageView arrow_1;

    @Optional
    @InjectView(R.id.arrow_2)
    public ImageView arrow_2;

    @Optional
    @InjectView(R.id.arrow_3)
    public ImageView arrow_3;

    @Optional
    @InjectView(R.id.arrow_4)
    public ImageView arrow_4;

    @Optional
    @InjectView(R.id.arrow_5)
    public ImageView arrow_5;

    @Optional
    @InjectView(R.id.arrow_6)
    public ImageView arrow_6;
    public View b;
    public MservicesActivity c;

    @Optional
    @InjectView(R.id.check_in)
    public ImageView checkIn;

    @Optional
    @InjectView(R.id.currencyUnitTv)
    public TextView currencyUnitTv;
    public oi3 d;

    @Optional
    @InjectView(R.id.divide_0)
    public View divide_0;

    @Optional
    @InjectView(R.id.divide_1)
    public View divide_1;

    @Optional
    @InjectView(R.id.divide_2)
    public View divide_2;

    @Optional
    @InjectView(R.id.divide_3)
    public View divide_3;

    @Optional
    @InjectView(R.id.divide_4)
    public View divide_4;

    @Optional
    @InjectView(R.id.divide_5)
    public View divide_5;

    @Optional
    @InjectView(R.id.divide_6)
    public View divide_6;
    public g60 e;
    public xx2 f;

    @Optional
    @InjectView(R.id.icon_0)
    public ImageView icon_0;

    @Optional
    @InjectView(R.id.icon_1)
    public ImageView icon_1;

    @Optional
    @InjectView(R.id.icon_2)
    public ImageView icon_2;

    @Optional
    @InjectView(R.id.icon_3)
    public ImageView icon_3;

    @Optional
    @InjectView(R.id.icon_4)
    public ImageView icon_4;

    @Optional
    @InjectView(R.id.icon_5)
    public ImageView icon_5;

    @Optional
    @InjectView(R.id.icon_6)
    public ImageView icon_6;

    @Optional
    @InjectView(R.id.linearLoginAccount)
    public LinearLayout linearLoginAccount;

    @Optional
    @InjectView(R.id.linear_0)
    public View linear_0;

    @Optional
    @InjectView(R.id.linear_1)
    public View linear_1;

    @Optional
    @InjectView(R.id.linear_2)
    public View linear_2;

    @Optional
    @InjectView(R.id.linear_3)
    public View linear_3;

    @Optional
    @InjectView(R.id.linear_4)
    public View linear_4;

    @Optional
    @InjectView(R.id.linear_5)
    public View linear_5;

    @Optional
    @InjectView(R.id.linear_6)
    public View linear_6;

    @Optional
    @InjectView(R.id.bwl_login)
    public ButtonWithLoading login;

    @Optional
    @InjectView(R.id.notificationBadge)
    public View notificationBadge;

    @Optional
    @InjectView(R.id.profileBorder)
    public ImageView profileBorder;

    @Optional
    @InjectView(R.id.register)
    public TextView register;

    @Optional
    @InjectView(R.id.socialInstagram)
    public ImageView socialInstagram;

    @Optional
    @InjectView(R.id.socialTelegram)
    public ImageView socialTelegram;

    @Optional
    @InjectView(R.id.socialTwitter)
    public ImageView socialTwitter;

    @Optional
    @InjectView(R.id.text_0)
    public TextView text_0;

    @Optional
    @InjectView(R.id.text_1)
    public TextView text_1;

    @Optional
    @InjectView(R.id.text_2)
    public TextView text_2;

    @Optional
    @InjectView(R.id.text_3)
    public TextView text_3;

    @Optional
    @InjectView(R.id.text_4)
    public TextView text_4;

    @Optional
    @InjectView(R.id.text_5)
    public TextView text_5;

    @Optional
    @InjectView(R.id.text_6)
    public TextView text_6;

    @Optional
    @InjectView(R.id.themeLayout)
    public ThemeLayout themeLayout;

    @Optional
    @InjectView(R.id.versionText)
    public TextView versionText;

    @Optional
    @InjectView(R.id.view_1)
    public View view_1;

    public class a implements dk2 {
        public a() {
        }

        @Override // defpackage.dk2
        public final void b(String str) {
            ProfileViewHolder.this.c.Y();
            if (ma0.m(str)) {
                return;
            }
            ProfileViewHolder.this.c.a(str, null);
        }

        @Override // defpackage.dk2
        public final void c(String str) {
            ProfileViewHolder.this.c.Y();
        }
    }

    public ProfileViewHolder(MservicesActivity mservicesActivity, oi3 oi3Var) {
        super(mservicesActivity);
        this.c = mservicesActivity;
        this.d = oi3Var;
        this.e = oi3Var.g;
        this.f = oi3Var.i;
        View viewInflate = this.a.inflate(R.layout.view_profile, (ViewGroup) null, false);
        this.b = viewInflate;
        ButterKnife.inject(this, viewInflate);
        b();
    }

    @Override // defpackage.eu3
    public final View a() {
        return this.b;
    }

    public final void b() {
        if (this.e.a()) {
            this.checkIn.setVisibility(0);
        } else {
            this.checkIn.setVisibility(8);
        }
        if (ma0.m(this.e.g().rooyeshUrl)) {
            this.linear_0.setVisibility(8);
            this.divide_0.setVisibility(8);
        } else {
            this.linear_0.setVisibility(0);
            this.divide_0.setVisibility(0);
        }
        this.versionText.setText(String.format("نسخه %s", BuildConfig.VERSION_NAME));
        if (!this.f.g()) {
            this.linear_1.setVisibility(8);
            this.divide_1.setVisibility(8);
            return;
        }
        this.linear_1.setVisibility(0);
        this.divide_1.setVisibility(0);
        if (this.f.e()) {
            this.currencyUnitTv.setText(this.f.d());
        } else {
            this.currencyUnitTv.setText(this.f.a());
        }
    }

    @OnClick({R.id.check_in})
    @Optional
    public void checkInClicked() {
        ((MainActivity) this.c).M0();
        dl2 dl2Var = bl2.a;
        if (dl2Var != null) {
            dl2Var.c("pf_click_konjkav", null);
        }
    }

    @OnClick({R.id.socialInstagram})
    @Optional
    public void instagramListener() {
        bl2.a("instagram");
        this.e.d.d(new ow0(this.e.g().instagram));
    }

    @OnClick({R.id.linear_6})
    @Optional
    public void linearAboutUsListener() {
        bl2.b(0);
        this.c.V(new AboutUsFragment());
    }

    @OnClick({R.id.linear_4})
    @Optional
    public void linearCallUsListener() {
        bl2.e(0);
        this.c.V(new y80());
    }

    @OnClick({R.id.bwl_login})
    @Optional
    public void linearLoginListener() {
        ((MainActivity) this.c).W0(false);
    }

    @OnClick({R.id.linear_1})
    @Optional
    public void linearPaymentUnitBtnListener() {
        MainActivity mainActivity = (MainActivity) this.c;
        mainActivity.getClass();
        new zy().show(mainActivity.getSupportFragmentManager(), "");
    }

    @OnClick({R.id.register})
    @Optional
    public void linearRegisterListener() {
        ((MainActivity) this.c).W0(true);
    }

    @OnClick({R.id.linear_0})
    @Optional
    public void linearRooyeshBtnListener() {
        if (!wv2.m()) {
            MservicesActivity mservicesActivity = this.c;
            mservicesActivity.a(mservicesActivity.getResources().getString(R.string.network_error), null);
            return;
        }
        CoreUrlResponse coreUrlResponseG = this.e.g();
        String strB = wv2.b(coreUrlResponseG.rooyeshWebview.booleanValue(), coreUrlResponseG.rooyeshUrl, this.e.i());
        if (!coreUrlResponseG.rooyeshWebview.booleanValue()) {
            this.e.d.d(new ow0(strB));
            return;
        }
        cw3 cw3Var = new cw3();
        cw3Var.setArguments(cw3.Q2(strB));
        this.c.V(cw3Var);
    }

    @OnClick({R.id.linear_2})
    @Optional
    public void linearUpdateListener() {
        boolean z;
        bl2.i(0);
        this.c.W();
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse("https://play.google.com"));
        List<String> listH = ma0.h(this.c, intent);
        intent.setData(Uri.parse("https://market.android.com"));
        List<String> listH2 = ma0.h(this.c, intent);
        int i = 0;
        while (true) {
            try {
                ArrayList arrayList = (ArrayList) listH2;
                if (i >= arrayList.size()) {
                    break;
                }
                int i2 = 0;
                while (true) {
                    ArrayList arrayList2 = (ArrayList) listH;
                    if (i2 >= arrayList2.size()) {
                        z = false;
                        break;
                    } else {
                        if (((String) arrayList2.get(i2)).equalsIgnoreCase((String) arrayList.get(i))) {
                            z = true;
                            break;
                        }
                        i2++;
                    }
                }
                if (z) {
                    int i3 = i - 1;
                    arrayList.remove(i);
                    i = i3;
                }
                i++;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        ((ArrayList) listH).addAll(listH2);
        this.d.b.e(listH, new a());
    }

    @OnClick({R.id.linear_5})
    @Optional
    public void linearWeblogBtnListener() {
        bl2.c(0);
        this.e.d.d(new ow0(this.e.g().helpUrl));
    }

    @OnClick({R.id.notification})
    @Optional
    public void notificationClicked() {
        dl2 dl2Var = bl2.a;
        if (dl2Var != null) {
            dl2Var.c("pf_click_notifications", null);
        }
        MainActivity mainActivity = (MainActivity) this.c;
        mainActivity.getClass();
        mainActivity.V(new v62());
    }

    @OnClick({R.id.linear_3})
    @Optional
    public void onKetabgardiClick() {
        MservicesActivity mservicesActivity = this.c;
        ((MainActivity) mservicesActivity).V0(3, -1, -1, mservicesActivity.getResources().getString(R.string.explore_page));
    }

    @OnClick({R.id.socialTelegram})
    @Optional
    public void telegramListener() {
        bl2.a("telegram");
        this.e.d.d(new ow0(this.e.g().telegram));
    }

    @OnClick({R.id.socialTwitter})
    @Optional
    public void twitterListener() {
        bl2.a("twitter");
        this.e.d.d(new ow0(this.e.g().twitter));
    }
}
