package ir.taaghche.register;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.navigation.ActivityNavigator;
import androidx.navigation.NavOptions;
import androidx.navigation.Navigator;
import androidx.viewpager2.widget.ViewPager2;
import defpackage.fk;
import defpackage.it2;
import defpackage.kb;
import defpackage.mc;
import defpackage.qw1;
import ir.mservices.mybook.R;
import ir.mservices.presentation.components.indicator.CircleIndicator3;
import ir.taaghche.register.databinding.ItemLoginBinding;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class RegisterActivity extends Hilt_RegisterActivity {
    public static final a z = new a();

    public static final class a {
        public final void a(Context context, boolean z, boolean z2, boolean z3, fk fkVar) {
            kb.f(context, "context");
            ActivityNavigator activityNavigator = new ActivityNavigator(context);
            NavOptions navOptionsBuild = new NavOptions.Builder().setEnterAnim(R.anim.slide_in_bottom_up).setExitAnim(R.anim.slide_out_up_bottom).build();
            kb.e(navOptionsBuild, "Builder()\n              …\n                .build()");
            Intent intent = new Intent(context, (Class<?>) RegisterActivity.class);
            intent.putExtra("splash", z);
            intent.putExtra("signUp", z2);
            intent.putExtra("isProfile", z3);
            intent.putExtra("REGISTER_HANDLER", fkVar);
            ActivityNavigator.Destination intent2 = activityNavigator.createDestination().setIntent(intent);
            kb.e(intent2, "activityNavigator.create…ination().setIntent(this)");
            activityNavigator.navigate(intent2, (Bundle) null, navOptionsBuild, (Navigator.Extras) null);
        }
    }

    public RegisterActivity() {
        new LinkedHashMap();
    }

    @Override // ir.taaghche.generics.base.BaseActivity
    public final void L(mc mcVar) {
        N().getRoot().setBackgroundColor(mcVar.S1(this));
        N().back.setColorFilter(mcVar.J1(this));
        N().txtTitle.setTextColor(mcVar.Q1(this));
    }

    @Override // ir.taaghche.register.base.BaseRegisterActivity
    public final void M() {
        Intent intent = getIntent();
        if (intent != null) {
            this.o = (fk) intent.getSerializableExtra("REGISTER_HANDLER");
            this.p = intent.getBooleanExtra("isProfile", false);
        }
    }

    @Override // ir.taaghche.register.base.BaseRegisterActivity, ir.taaghche.generics.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (N().frameLayout.viewPager == null) {
            return;
        }
        qw1 qw1Var = new qw1();
        it2 it2Var = new it2(this);
        ItemLoginBinding itemLoginBinding = N().frameLayout;
        ViewPager2 viewPager2 = itemLoginBinding.viewPager;
        if (viewPager2 != null) {
            viewPager2.setAdapter(qw1Var);
        }
        ViewPager2 viewPager22 = itemLoginBinding.viewPager;
        if (viewPager22 != null) {
            viewPager22.registerOnPageChangeCallback(it2Var);
        }
        ViewPager2 viewPager23 = itemLoginBinding.viewPager;
        if (viewPager23 != null) {
            viewPager23.setCurrentItem(0);
        }
        CircleIndicator3 circleIndicator3 = itemLoginBinding.indicator;
        if (circleIndicator3 != null) {
            circleIndicator3.setViewPager(itemLoginBinding.viewPager);
        }
    }
}
