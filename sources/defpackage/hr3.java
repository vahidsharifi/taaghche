package defpackage;

import android.app.AlertDialog;
import android.app.Dialog;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.TranslateAnimation;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.presentation.views.ButtonWithLoading;
import ir.taaghche.core.utils.StorageNotFoundException;

/* JADX INFO: loaded from: classes2.dex */
public class hr3 extends td1 implements nm0 {
    public static boolean y = true;
    public String g;
    public String h;
    public int i;
    public View j;
    public TextView k;
    public ButtonWithLoading l;
    public ButtonWithLoading m;
    public View n;
    public TextView o;
    public ProgressBar p;
    public oi3 q;
    public g60 r;
    public rm0 s;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            hr3 hr3Var = hr3.this;
            hr3Var.y2(hr3Var.s.f(hr3Var.q.g.k()));
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            hr3.x2(hr3.this);
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (hr3.this.getDialog() != null) {
                hr3.this.getDialog().dismiss();
            }
        }
    }

    public class d implements View.OnClickListener {
        public final /* synthetic */ wm0 a;

        public d(wm0 wm0Var) {
            this.a = wm0Var;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            hr3 hr3Var = hr3.this;
            boolean z = hr3.y;
            if (ma0.j(hr3Var.a, this.a.f())) {
                if (hr3.this.getDialog() != null) {
                    hr3.this.getDialog().dismiss();
                }
            } else {
                hr3 hr3Var2 = hr3.this;
                hr3Var2.s.r(hr3Var2.i);
                hr3.x2(hr3.this);
            }
        }
    }

    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (hr3.this.getDialog() != null) {
                hr3.this.getDialog().dismiss();
            }
        }
    }

    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (hr3.this.getDialog() != null) {
                hr3.this.getDialog().dismiss();
            }
        }
    }

    public class g implements View.OnClickListener {
        public g() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (hr3.this.getDialog() != null) {
                hr3.this.getDialog().dismiss();
            }
            hr3 hr3Var = hr3.this;
            hr3Var.s.r(hr3Var.i);
        }
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public static void x2(hr3 hr3Var) {
        hr3Var.getClass();
        try {
            rm0 rm0Var = hr3Var.s;
            hr3Var.i = ((xm0) rm0Var.b.a(hr3Var.h, rm0Var.j(), null, "-3:16", 202)).a;
            hr3Var.r.r("");
            g60 g60Var = hr3Var.q.g;
            int i = hr3Var.i;
            synchronized (g60Var) {
                g60Var.a.edit().putInt("PREFS_UPDATE_APK_DID", i).apply();
                g60Var.c.put("PREFS_UPDATE_APK_DID", Integer.valueOf(i));
            }
        } catch (StorageNotFoundException unused) {
            hr3Var.getDialog().dismiss();
            new AlertDialog.Builder(hr3Var.a).setMessage(hr3Var.a.getResources().getString(R.string.storage_not_found_message)).setPositiveButton(hr3Var.a.getResources().getString(R.string.close), new ir3()).show();
        }
    }

    @Override // defpackage.nm0
    public final void G0(wm0 wm0Var) {
        rm0 rm0Var = this.s;
        if (rm0Var.n(rm0Var.f(this.i))) {
            this.p.setProgress(Math.round((((xm0) wm0Var).i / ((xm0) wm0Var).h) * 100.0f));
        }
    }

    @Override // defpackage.nm0
    public final void n0(wm0 wm0Var, int i) {
        if (this.s.n(wm0Var)) {
            y2(wm0Var);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.g = arguments.getString("UPDATE_MSG");
        this.h = arguments.getString("UPDATE_URL");
        this.i = this.q.g.k();
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        View viewInflate = this.a.getLayoutInflater().inflate(R.layout.dialog_update, (ViewGroup) null);
        this.j = viewInflate.findViewById(R.id.updateDialogDesPannel);
        this.k = (TextView) viewInflate.findViewById(R.id.updateDialogDes);
        this.l = (ButtonWithLoading) viewInflate.findViewById(R.id.updateDialogOkBtn);
        this.m = (ButtonWithLoading) viewInflate.findViewById(R.id.updateDialogCancelBtn);
        this.n = viewInflate.findViewById(R.id.updateDialogAppIcon);
        this.o = (TextView) viewInflate.findViewById(R.id.updateDialogNewVersion);
        this.p = (ProgressBar) viewInflate.findViewById(R.id.updateDialogProgressBar);
        Dialog dialog = new Dialog(this.a, android.R.style.Theme.Translucent.NoTitleBar);
        dialog.getWindow().setContentView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
        new Handler().post(new a());
        return dialog;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        this.s.u(this);
    }

    @Override // defpackage.s42, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        this.s.q(this);
    }

    @Override // defpackage.s42
    public final CharSequence v2() {
        return getResources().getString(R.string.force_update);
    }

    public final void y2(wm0 wm0Var) {
        if (wm0Var == null) {
            this.k.setText(this.g);
            this.l.setText(getResources().getString(R.string.download));
            this.m.setText(getResources().getString(R.string.cancel));
            this.l.setOnClickListener(new b());
            this.m.setOnClickListener(new c());
            return;
        }
        int status = wm0Var.getStatus();
        if (status == 100) {
            this.j.setVisibility(8);
            this.n.setVisibility(0);
            this.p.setVisibility(0);
            this.p.setProgress(this.s.g(wm0Var));
            this.o.setVisibility(0);
            if (y) {
                y = false;
                TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, -qk2.c(116.0f, this.a), 0.0f);
                translateAnimation.setDuration(300L);
                this.n.startAnimation(translateAnimation);
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                alphaAnimation.setDuration(300L);
                alphaAnimation.setStartOffset(300L);
                this.o.startAnimation(alphaAnimation);
                this.p.startAnimation(alphaAnimation);
            }
            this.l.setText(getResources().getString(R.string.hide));
            this.m.setText(getResources().getString(R.string.cancel));
            this.l.setOnClickListener(new f());
            this.m.setOnClickListener(new g());
            return;
        }
        if (status != 130) {
            if (status == 140) {
                this.j.setVisibility(8);
                this.n.setVisibility(0);
                this.p.setVisibility(0);
                this.p.setProgress(100);
                this.o.setVisibility(0);
                this.l.setText(getResources().getString(R.string.install));
                this.m.setText(getResources().getString(R.string.cancel));
                this.l.setOnClickListener(new d(wm0Var));
                this.m.setOnClickListener(new e());
                return;
            }
            if (status != 190) {
                return;
            }
        }
        if (getDialog() != null) {
            this.s.r(this.i);
            this.q.g.b();
            getDialog().dismiss();
            FragmentActivity fragmentActivity = this.a;
            ((MainActivity) fragmentActivity).U(null, fragmentActivity.getString(R.string.server_error), null, null);
        }
    }
}
