package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.res.ResourcesCompat;
import androidx.lifecycle.ViewModelProvider;
import carbon.widget.FrameLayout;
import ir.mservices.mybook.R;
import ir.mservices.mybook.fragments.AboutUsFragment;
import ir.mservices.mybook.readingtime.receiver.alarm.ReminderBootCompleteReceiver;
import ir.mservices.mybook.readingtime.viewmodel.ReadingDeskViewModel;
import ir.mservices.mybook.readingtime.viewmodel.ReadingReportViewModel;
import ir.mservices.mybook.readingtime.viewmodel.ReadingTimeViewModel;
import ir.mservices.mybook.readingtime.viewmodel.ReadingTimeViewModel.a;
import ir.mservices.presentation.TextView;
import ir.taaghche.core.session.ConnectivityMonitor;
import ir.taaghche.player.ui.activity.AudioPlayerActivity;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class bz0 extends ir.mservices.mybook.fragments.a implements ConnectivityMonitor.a {
    public static final /* synthetic */ int A0 = 0;
    public rt0 q0;
    public ConnectivityMonitor r0;
    public ReadingTimeViewModel s0;
    public ImageView t0;
    public boolean u0;
    public mq2 v0;
    public boolean w0;
    public um1 x0;
    public um1 y0;
    public pc0<Bitmap> z0;

    public class a extends pc0<Bitmap> {
        public a() {
        }

        @Override // defpackage.mj3
        public final void e(@NonNull Object obj) {
            Bitmap bitmap = (Bitmap) obj;
            bz0.this.t0.setImageBitmap(bitmap);
            new Thread(new su1(this, bitmap, 3)).start();
        }

        @Override // defpackage.pc0, defpackage.mj3
        public final void g(@Nullable Drawable drawable) {
            String string;
            String string2;
            bz0 bz0Var = bz0.this;
            if (bz0Var.u0) {
                ow2 ow2VarF = qk2.f(bz0Var.h);
                g60 g60Var = bz0.this.c;
                synchronized (g60Var) {
                    string2 = g60Var.a.getString("PREFS_IMAGE_URL_DARK", "");
                }
                ow2VarF.l(new File(string2)).B(bz0.this.t0);
                return;
            }
            ow2 ow2VarF2 = qk2.f(bz0Var.h);
            g60 g60Var2 = bz0.this.c;
            synchronized (g60Var2) {
                string = g60Var2.a.getString("PREFS_IMAGE_URL", "");
            }
            ow2VarF2.l(new File(string)).B(bz0.this.t0);
        }

        @Override // defpackage.mj3
        public final void j(@Nullable Drawable drawable) {
        }
    }

    public bz0() {
        super(0);
        this.z0 = new a();
    }

    @Override // defpackage.t42
    public final int A2() {
        return 17;
    }

    @Override // defpackage.t42
    public final boolean C2() {
        return false;
    }

    @Override // defpackage.t42
    public final boolean D2() {
        return true;
    }

    @Override // ir.taaghche.core.session.ConnectivityMonitor.a
    public final void E0() {
        ReadingTimeViewModel readingTimeViewModel;
        Context contextRequireContext = requireContext();
        kb.f(contextRequireContext, "context");
        if (!(!(a90.f(contextRequireContext).length == 0))) {
            if (this.w0) {
                j3();
                n3();
                this.w0 = false;
                return;
            }
            return;
        }
        if (this.v0 != null && (readingTimeViewModel = this.s0) != null) {
            ArrayList arrayList = new ArrayList();
            for (int i : a90.f(readingTimeViewModel.i)) {
                arrayList.add(new cp2(i, cp2.TYPE_ADD));
            }
            xa2<ox2<s51>> xa2VarC = readingTimeViewModel.e.i().c(new fp2(arrayList));
            d dVar = d.a;
            xa2VarC.getClass();
            xa2 xa2VarD = new ab2(xa2VarC, dVar).h(c23.c).d(v5.a());
            gp1 gp1Var = new gp1(readingTimeViewModel.new a(), nv0.b);
            xa2VarD.f(gp1Var);
            readingTimeViewModel.j = gp1Var;
        }
        n3();
    }

    @Override // defpackage.to, defpackage.t42
    public final void I2(View view, int i) {
        super.I2(view, i);
        if (i != 1) {
            if (i == 2) {
                this.h.V(new AboutUsFragment());
                return;
            }
            return;
        }
        this.h.V(new dy());
        int iE = this.c.e();
        g51 g51Var = l.g;
        if (g51Var != null) {
            Bundle bundle = new Bundle();
            bundle.putInt("user_id", iE);
            g51Var.c("tg_main_category", bundle);
        }
    }

    @Override // defpackage.t42
    public final boolean K2() {
        return false;
    }

    @Override // defpackage.to, defpackage.xq0
    public final View U2() {
        mq2 mq2Var;
        if (wv2.l() && (mq2Var = this.v0) != null) {
            return mq2Var;
        }
        if (!wv2.l()) {
            return null;
        }
        AudioPlayerActivity audioPlayerActivity = (AudioPlayerActivity) this.h;
        ReadingDeskViewModel readingDeskViewModel = (ReadingDeskViewModel) new ViewModelProvider(this).get(ReadingDeskViewModel.class);
        ReadingReportViewModel readingReportViewModel = (ReadingReportViewModel) new ViewModelProvider(this).get(ReadingReportViewModel.class);
        this.s0 = (ReadingTimeViewModel) new ViewModelProvider(this).get(ReadingTimeViewModel.class);
        mq2 mq2Var2 = new mq2(audioPlayerActivity, this.s0, readingDeskViewModel, readingReportViewModel);
        this.v0 = mq2Var2;
        mq2Var2.getContext().getPackageManager().setComponentEnabledSetting(new ComponentName(mq2Var2.getContext(), (Class<?>) ReminderBootCompleteReceiver.class), 1, 1);
        return this.v0;
    }

    @Override // defpackage.xq0
    public final void j3() {
        mq2 mq2Var = this.v0;
        if (mq2Var == null || !mq2Var.g()) {
            return;
        }
        this.v0.i();
    }

    @Override // defpackage.to, defpackage.xq0, defpackage.t42, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.z = false;
    }

    @Override // defpackage.to, defpackage.xq0, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        rt0 rt0Var;
        int i = 2;
        this.y0 = this.q0.b(gt2.class).a(new mo(this, i));
        this.x0 = this.q0.b(rv1.class).a(new no(this, i));
        mq2 mq2Var = this.v0;
        if (mq2Var != null) {
            ReadingDeskViewModel readingDeskViewModel = mq2Var.g;
            mq2Var.f = (readingDeskViewModel == null || (rt0Var = readingDeskViewModel.k) == null) ? null : rt0Var.b(rv1.class).a(new lq2(mq2Var));
        }
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // defpackage.to, defpackage.xq0, defpackage.t42, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        r3();
        mq2 mq2Var = this.v0;
        if (mq2Var != null) {
            jp2 jp2Var = mq2Var.j;
            if (jp2Var != null && jp2Var.j != null) {
                Context context = jp2Var.a.getContext();
                kb.e(context, "parentLayout.context");
                if (context.getSharedPreferences(" ir.taaghche.readingtime.persistence.STORAGE", 0).getBoolean("keyRequiresDeskUpdate", false)) {
                    jp2Var.m();
                    jp2Var.w();
                    jp2Var.q(false);
                }
            }
            jp2 jp2Var2 = this.v0.j;
            if (jp2Var2 != null) {
                jp2Var2.f();
            }
            this.v0.j();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        if (this.v0 != null) {
            this.h.Y();
        }
    }

    @Override // ir.taaghche.core.session.ConnectivityMonitor.a
    public final void s1() {
        this.w0 = true;
    }

    @Override // defpackage.to
    public final void u3(ut1 ut1Var) {
        this.h.M();
        super.u3(ut1Var);
    }

    @Override // defpackage.to
    public final void v3() {
        this.W = null;
        this.j0 = 0;
    }

    @Override // defpackage.to, defpackage.t42
    public final ArrayList<q1> w2() {
        TextView textView = new TextView(this.h);
        FrameLayout.d dVar = new FrameLayout.d(-2, -2);
        dVar.setMargins((int) getResources().getDimension(R.dimen.new_large_padding), 0, 0, 0);
        ((FrameLayout.LayoutParams) dVar).gravity = 19;
        textView.setLayoutParams(dVar);
        textView.setText(R.string.category);
        textView.setTextColor(-1);
        textView.setTextSize(0, getResources().getDimension(R.dimen.text_size_small));
        textView.setBackground(ResourcesCompat.getDrawable(requireContext().getResources(), R.drawable.design_bookdetails, requireContext().getTheme()));
        textView.setPadding((int) getResources().getDimension(R.dimen.new_small_padding), 0, (int) getResources().getDimension(R.dimen.new_small_padding), (int) getResources().getDimension(R.dimen.new_micro_padding));
        this.t0 = new ImageView(this.h);
        FrameLayout.d dVar2 = new FrameLayout.d(-2, qk2.c(30.0f, this.h));
        dVar2.setMargins(0, qk2.c(13.0f, this.h), getResources().getDimensionPixelSize(R.dimen.new_large_padding), 0);
        this.t0.setLayoutParams(dVar2);
        this.t0.setImportantForAccessibility(2);
        boolean z = qk3.b() instanceof kc;
        this.u0 = z;
        String str = z ? this.c.g().darkLogo : this.c.g().logo_new;
        this.t0.setScaleType(ImageView.ScaleType.FIT_END);
        try {
            ew2<Bitmap> ew2VarB = qk2.f(this.h).b();
            ew2VarB.K = ma0.f(str, 0, qk2.c(30.0f, this.h));
            ew2VarB.M = true;
            ew2VarB.z(this.z0);
        } catch (Exception e) {
            e.printStackTrace();
        }
        ArrayList<q1> arrayList = new ArrayList<>();
        int i = zo1.e0;
        q1 q1Var = new q1(1, 1, textView);
        q1 q1Var2 = new q1(2, 0, this.t0);
        arrayList.add(q1Var);
        arrayList.add(q1Var2);
        return arrayList;
    }

    @Override // defpackage.to, defpackage.t42
    public final CharSequence y2() {
        return null;
    }

    @Override // defpackage.to, defpackage.t42
    public final CharSequence z2() {
        return null;
    }
}
