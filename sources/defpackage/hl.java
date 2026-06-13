package defpackage;

import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.motion.widget.Key;
import androidx.core.content.ContextCompat;
import defpackage.nr;
import ir.mservices.mybook.R;
import ir.mservices.presentation.BookCoverImageView;
import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
public class hl extends ba1 {
    public static final /* synthetic */ int B = 0;
    public ha0 g;
    public ha0 h;
    public String i;
    public String j;
    public Boolean k;
    public boolean l;
    public float m;
    public BookCoverImageView q;
    public BookCoverImageView r;
    public ImageView s;
    public f8 y;
    public boolean n = false;
    public boolean o = false;
    public boolean p = false;
    public final pc0<Bitmap> z = new a();
    public final pc0<Bitmap> A = new b();

    public class a extends pc0<Bitmap> {
        public a() {
        }

        @Override // defpackage.mj3
        public final void e(@NonNull Object obj) {
            Bitmap bitmap = (Bitmap) obj;
            if (hl.this.isAdded()) {
                hl.this.q.setImageBitmap(bitmap);
                hl.this.r.setImageBitmap(bitmap);
                if (hl.this.isAdded()) {
                    hl hlVar = hl.this;
                    qr qrVar = new qr(hlVar.q, hlVar.g, hlVar.h, new gl(this));
                    qrVar.b.start();
                    qrVar.c.start();
                    qrVar.d.start();
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(hl.this.s, Key.ALPHA, 1.0f);
                    objectAnimatorOfFloat.setDuration(200L);
                    objectAnimatorOfFloat.start();
                }
                ew2<Bitmap> ew2VarB = qk2.f(hl.this.a).b();
                ew2VarB.K = hl.this.j;
                ew2VarB.M = true;
                ew2 ew2VarH = ew2VarB.h();
                hl hlVar2 = hl.this;
                if (hlVar2.l) {
                    ew2VarH.q(new ua2(String.valueOf(hlVar2.requireActivity().getSharedPreferences(hl.this.requireActivity().getPackageName(), 0).getLong("cache_img", 0L))));
                } else {
                    ew2VarH.q(ic.g());
                }
                ew2VarH.z(hl.this.A);
            }
        }

        @Override // defpackage.pc0, defpackage.mj3
        public final void g(@Nullable Drawable drawable) {
            hl hlVar = hl.this;
            int i = hl.B;
            hlVar.x2();
        }

        @Override // defpackage.mj3
        public final void j(@Nullable Drawable drawable) {
        }
    }

    public class b extends pc0<Bitmap> {
        public b() {
        }

        @Override // defpackage.mj3
        public final void e(@NonNull Object obj) {
            Bitmap bitmap = (Bitmap) obj;
            if (hl.this.isAdded()) {
                hl.this.r.setImageBitmap(bitmap);
            }
        }

        @Override // defpackage.mj3
        public final void j(@Nullable Drawable drawable) {
        }
    }

    public class c implements nr.a {
        public c() {
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.n = false;
        x2();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.k = Boolean.valueOf(arguments.getBoolean("ROUND"));
        this.i = arguments.getString("BOOK_ID");
        this.j = arguments.getString("BIG_IMAGE_URL");
        this.g = (ha0) arguments.getSerializable("COORDINATE");
        this.l = arguments.getBoolean("checkCacheSignature", false);
        this.h = new ha0();
        if (qk2.i(this.a) > qk2.j(this.a)) {
            this.h.c = (int) (qk2.j(this.a) - (this.a.getResources().getDimension(R.dimen.new_large_padding) * 2.0f));
            ha0 ha0Var = this.h;
            ha0 ha0Var2 = this.g;
            ha0Var.d = (int) ((ha0Var.c / ha0Var2.c) * ha0Var2.d);
            ha0Var.a = (int) this.a.getResources().getDimension(R.dimen.new_large_padding);
            this.h.b = (qk2.i(this.a) / 2) - (this.h.d / 2);
        } else {
            this.h.d = (int) (qk2.i(this.a) - (this.a.getResources().getDimension(R.dimen.new_large_padding) * 2.0f));
            ha0 ha0Var3 = this.h;
            ha0 ha0Var4 = this.g;
            ha0Var3.c = (int) ((ha0Var3.d / ha0Var4.d) * ha0Var4.c);
            ha0Var3.b = (int) this.a.getResources().getDimension(R.dimen.new_large_padding);
            this.h.a = (qk2.j(this.a) / 2) - (this.h.c / 2);
        }
        this.m = this.h.c / this.g.c;
    }

    @Override // androidx.fragment.app.DialogFragment
    @NonNull
    @SuppressLint({"ClickableViewAccessibility"})
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialog = new Dialog(this.a, android.R.style.Theme.Translucent.NoTitleBar);
        dialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: fl
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                hl hlVar = this.a;
                int i2 = hl.B;
                hlVar.getClass();
                if (i != 4 || keyEvent.getAction() != 1) {
                    return false;
                }
                hlVar.x2();
                return true;
            }
        });
        ha0 ha0Var = this.g;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(ha0Var.c, ha0Var.d);
        ha0 ha0Var2 = this.g;
        layoutParams.setMargins(ha0Var2.a, ha0Var2.b - qk2.n(this.a), 0, 0);
        BookCoverImageView bookCoverImageView = new BookCoverImageView(this.a);
        this.q = bookCoverImageView;
        bookCoverImageView.setLayoutParams(layoutParams);
        this.q.setCornerRadius(qk2.c(4.0f, this.a) / this.m);
        this.q.setElevation(0.0f);
        ha0 ha0Var3 = this.h;
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(ha0Var3.c, ha0Var3.d);
        ha0 ha0Var4 = this.h;
        layoutParams2.setMargins(ha0Var4.a, ha0Var4.b - qk2.n(this.a), 0, 0);
        BookCoverImageView bookCoverImageView2 = new BookCoverImageView(this.a);
        this.r = bookCoverImageView2;
        bookCoverImageView2.setLayoutParams(layoutParams2);
        this.r.setCornerRadius(qk2.c(4.0f, this.a));
        int i = 8;
        this.r.setVisibility(8);
        this.r.setElevation(0.0f);
        ha0 ha0Var5 = this.g;
        int i2 = 1;
        if (ha0Var5.c == ha0Var5.d) {
            this.q.setAudioBookCover(true);
            this.r.setAudioBookCover(true);
            if (this.k.booleanValue()) {
                this.q.setCornerRadius(r0.getLayoutParams().height / 2.0f);
                this.r.setCornerRadius(r0.getLayoutParams().height / 2.0f);
            }
        }
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
        ImageView imageView = new ImageView(this.a);
        this.s = imageView;
        imageView.setLayoutParams(layoutParams3);
        this.s.setBackgroundColor(ContextCompat.getColor(this.a, R.color.dialog_background));
        this.s.setAlpha(0.0f);
        FrameLayout frameLayout = new FrameLayout(this.a);
        frameLayout.addView(this.s);
        frameLayout.addView(this.q);
        frameLayout.addView(this.r);
        frameLayout.setOnClickListener(new br1(this, i));
        frameLayout.setOnTouchListener(new t3(this, i2));
        dialog.getWindow().setContentView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        String str = this.i;
        if (str == null || !(str.startsWith("/") || this.i.startsWith("file:/"))) {
            ew2<Bitmap> ew2VarB = qk2.f(this.a).b();
            ew2VarB.K = this.i;
            ew2VarB.M = true;
            ew2 ew2VarH = ew2VarB.h();
            if (this.l) {
                ew2VarH.q(new ua2(String.valueOf(requireActivity().getSharedPreferences(requireActivity().getPackageName(), 0).getLong("cache_img", 0L))));
            } else {
                ew2VarH.q(ic.g());
            }
            ew2VarH.z(this.z);
        } else {
            ew2<Bitmap> ew2VarB2 = qk2.f(this.a).b();
            ew2VarB2.K = new File(this.i);
            ew2VarB2.M = true;
            ((ew2) ew2VarB2.r()).h().f(el0.a).z(this.z);
        }
        return dialog;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(@NonNull DialogInterface dialogInterface) {
        this.y = null;
        super.onDismiss(dialogInterface);
    }

    @Override // defpackage.s42
    public final CharSequence v2() {
        return this.k.booleanValue() ? getResources().getString(R.string.big_profile_image) : getResources().getString(R.string.big_book_cover);
    }

    public final void x2() {
        if (!this.n) {
            f8 f8Var = this.y;
            if (f8Var != null) {
                f8Var.J0();
            }
            dismissAllowingStateLoss();
            return;
        }
        if (!this.o || this.p) {
            return;
        }
        this.p = true;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.s, Key.ALPHA, 0.0f);
        objectAnimatorOfFloat.setDuration(250L);
        objectAnimatorOfFloat.start();
        if (!this.k.booleanValue()) {
            this.r.setCornerRadius(qk2.c(4.0f, this.a) * this.m);
        }
        nr nrVar = new nr(this.r, this.h, this.g, new c());
        nrVar.b.start();
        nrVar.c.start();
        nrVar.d.start();
    }

    public final void y2(String str, String str2, ha0 ha0Var, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("ROUND", z);
        bundle.putString("BOOK_ID", str);
        bundle.putString("BIG_IMAGE_URL", str2);
        bundle.putSerializable("COORDINATE", ha0Var);
        setArguments(bundle);
    }
}
