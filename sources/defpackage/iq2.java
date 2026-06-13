package defpackage;

import android.graphics.Typeface;
import android.view.View;
import androidx.annotation.IdRes;
import androidx.core.content.res.ResourcesCompat;
import defpackage.kj3;
import ir.mservices.mybook.R;
import ir.taaghche.player.ui.activity.AudioPlayerActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class iq2 {
    public static final iq2 a = new iq2();

    public static final class a extends kj3.l {
        public final /* synthetic */ AudioPlayerActivity a;
        public final /* synthetic */ jj3 b;

        public a(AudioPlayerActivity audioPlayerActivity, jj3 jj3Var) {
            this.a = audioPlayerActivity;
            this.b = jj3Var;
        }

        @Override // kj3.l
        public final void a(kj3 kj3Var) {
            b(kj3Var);
        }

        @Override // kj3.l
        public final void b(kj3 kj3Var) {
            kj3Var.b(false);
            AudioPlayerActivity audioPlayerActivity = this.a;
            kj3.g(audioPlayerActivity, this.b, new hq2(audioPlayerActivity));
        }

        @Override // kj3.l
        public final void c(kj3 kj3Var) {
            kj3Var.b(true);
            AudioPlayerActivity audioPlayerActivity = this.a;
            kj3.g(audioPlayerActivity, this.b, new hq2(audioPlayerActivity));
        }
    }

    public final jj3 a(@IdRes int i, AudioPlayerActivity audioPlayerActivity, String str, String str2) {
        View viewFindViewById = audioPlayerActivity.findViewById(i);
        Typeface font = ResourcesCompat.getFont(audioPlayerActivity, R.font.iran_yekan_mobile_bold);
        if (viewFindViewById == null) {
            return null;
        }
        ev3 ev3Var = new ev3(viewFindViewById, str, str2);
        ev3Var.i = R.color.cl_discovery_dark;
        ev3Var.c();
        ev3Var.j = R.color.white;
        ev3Var.n = 20;
        ev3Var.o = 14;
        ev3Var.l = R.color.white;
        ev3Var.m = R.color.white;
        ev3Var.d(font);
        ev3Var.k = R.color.black;
        ev3Var.p = true;
        ev3Var.q = true;
        ev3Var.r = true;
        ev3Var.s = false;
        ev3Var.d = 72;
        return ev3Var;
    }

    public final void b(AudioPlayerActivity audioPlayerActivity) {
        kb.f(audioPlayerActivity, "activity");
        if (audioPlayerActivity.getSharedPreferences(" ir.taaghche.readingtime.persistence.STORAGE", 0).getBoolean("keyFeatureDiscoveryDisplayed", false)) {
            return;
        }
        String string = audioPlayerActivity.getString(R.string.reading_desk_feature_discover_title);
        kb.e(string, "activity.getString(R.str…k_feature_discover_title)");
        String string2 = audioPlayerActivity.getString(R.string.reading_desk_feature_discover_description);
        kb.e(string2, "activity.getString(R.str…ure_discover_description)");
        jj3 jj3VarA = a(R.id.txtDeskHeaderTitle, audioPlayerActivity, string, string2);
        String string3 = audioPlayerActivity.getString(R.string.reading_report_feature_discover_title);
        kb.e(string3, "activity.getString(R.str…t_feature_discover_title)");
        String string4 = audioPlayerActivity.getString(R.string.reading_report_feature_discover_description);
        kb.e(string4, "activity.getString(R.str…ure_discover_description)");
        jj3 jj3VarA2 = a(R.id.txtReportHeaderTitle, audioPlayerActivity, string3, string4);
        if (jj3VarA == null || jj3VarA2 == null) {
            return;
        }
        kj3.g(audioPlayerActivity, jj3VarA, new a(audioPlayerActivity, jj3VarA2));
        audioPlayerActivity.getSharedPreferences(" ir.taaghche.readingtime.persistence.STORAGE", 0).edit().putBoolean("keyFeatureDiscoveryDisplayed", true).apply();
    }
}
