package ir.mservices.presentation;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.ContextCompat;
import carbon.widget.FrameLayout;
import com.bumptech.glide.load.engine.GlideException;
import defpackage.ew2;
import defpackage.f8;
import defpackage.fm1;
import defpackage.ic;
import defpackage.nw2;
import defpackage.ow2;
import defpackage.qk2;
import defpackage.qk3;
import defpackage.vk2;
import ir.mservices.mybook.R;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class BookCoverImageView extends FrameLayout implements f8 {
    public Context U;
    public boolean V;
    public ImageView W;
    public ImageView a0;
    public ImageView b0;
    public ImageView c0;
    public ImageView d0;
    public ImageView e0;
    public ImageView f0;
    public FrameLayout g0;
    public FrameLayout h0;
    public ImageView i0;
    public AppCompatImageView j0;
    public FrameLayout.d k0;
    public int l0;
    public String m0;
    public e n0;

    public class a implements nw2<Drawable> {
        public a() {
        }

        @Override // defpackage.nw2
        public final void b(Object obj) {
            e eVar = BookCoverImageView.this.n0;
            if (eVar != null) {
                eVar.a();
            }
        }

        /* JADX WARN: Incorrect return type in method signature: (Lcom/bumptech/glide/load/engine/GlideException;Ljava/lang/Object;Lmj3<Landroid/graphics/drawable/Drawable;>;Z)Z */
        @Override // defpackage.nw2
        public final void c(@Nullable GlideException glideException) {
            for (Throwable th : (ArrayList) glideException.g()) {
            }
            glideException.h();
            e eVar = BookCoverImageView.this.n0;
            if (eVar != null) {
                eVar.b();
            }
        }
    }

    public class b implements nw2<Drawable> {
        public b() {
        }

        @Override // defpackage.nw2
        public final void b(Object obj) {
            e eVar = BookCoverImageView.this.n0;
            if (eVar != null) {
                eVar.a();
            }
        }

        /* JADX WARN: Incorrect return type in method signature: (Lcom/bumptech/glide/load/engine/GlideException;Ljava/lang/Object;Lmj3<Landroid/graphics/drawable/Drawable;>;Z)Z */
        @Override // defpackage.nw2
        public final void c(@Nullable GlideException glideException) {
            for (Throwable th : (ArrayList) glideException.g()) {
            }
            glideException.h();
            e eVar = BookCoverImageView.this.n0;
            if (eVar != null) {
                eVar.b();
            }
        }
    }

    public class c implements nw2<Drawable> {
        public c() {
        }

        @Override // defpackage.nw2
        public final void b(Object obj) {
            e eVar = BookCoverImageView.this.n0;
            if (eVar != null) {
                eVar.a();
            }
        }

        /* JADX WARN: Incorrect return type in method signature: (Lcom/bumptech/glide/load/engine/GlideException;Ljava/lang/Object;Lmj3<Landroid/graphics/drawable/Drawable;>;Z)Z */
        @Override // defpackage.nw2
        public final void c(@Nullable GlideException glideException) {
            for (Throwable th : (ArrayList) glideException.g()) {
            }
            glideException.h();
            e eVar = BookCoverImageView.this.n0;
            if (eVar != null) {
                eVar.b();
            }
        }
    }

    public class d implements nw2<Drawable> {
        public d() {
        }

        @Override // defpackage.nw2
        public final void b(Object obj) {
            BookCoverImageView bookCoverImageView = BookCoverImageView.this;
            bookCoverImageView.d0.setBackground(ContextCompat.getDrawable(bookCoverImageView.U, R.drawable.bg_play_bottom_icon));
            BookCoverImageView.this.d0.setVisibility(0);
        }

        /* JADX WARN: Incorrect return type in method signature: (Lcom/bumptech/glide/load/engine/GlideException;Ljava/lang/Object;Lmj3<Landroid/graphics/drawable/Drawable;>;Z)Z */
        @Override // defpackage.nw2
        public final void c(@Nullable GlideException glideException) {
        }
    }

    public interface e {
        void a();

        void b();
    }

    public BookCoverImageView(Context context) {
        super(context);
        x(context, null, 0);
    }

    public final void A() {
        this.a0.setVisibility(8);
    }

    public final void B() {
        ew2<Drawable> ew2VarM = qk2.f(this.U).m(Integer.valueOf(R.drawable.ic_player_play));
        ew2VarM.C(new d());
        ew2VarM.B(this.d0);
    }

    public final void C() {
        qk2.f(this.U).m(Integer.valueOf(R.drawable.ic_audiosample_badge)).B(this.a0);
        this.a0.setVisibility(0);
    }

    public final void D(boolean z, boolean z2) {
        q(z, z2, 18.0f);
    }

    public final void E(boolean z) {
        ImageView imageView = this.c0;
        FrameLayout.d dVar = new FrameLayout.d(qk2.c(14.0f, this.U), qk2.c(14.0f, this.U));
        ((FrameLayout.LayoutParams) dVar).gravity = 51;
        dVar.setMargins(getResources().getDimensionPixelSize(R.dimen.new_micro_padding), 0, 0, 0);
        imageView.setLayoutParams(dVar);
        q(z, false, 14.0f);
    }

    public final void F(boolean z, boolean z2) {
        r(this.c0, 14.0f);
        q(z, z2, 14.0f);
    }

    @Override // defpackage.f8
    public final void J0() {
        this.W.setVisibility(0);
    }

    @Override // defpackage.f8
    public final void a0() {
        this.W.setVisibility(4);
    }

    public String getCoverTransitionName() {
        return this.m0;
    }

    public e getGlideLoadListener() {
        return this.n0;
    }

    public ImageView getSampleLabel() {
        return this.a0;
    }

    public View getSharedElement() {
        return this.W;
    }

    @Override // carbon.widget.FrameLayout, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = this.l0;
        if (i3 != 0) {
            FrameLayout.d dVar = this.k0;
            ((FrameLayout.LayoutParams) dVar).width = i3;
            ((FrameLayout.LayoutParams) dVar).height = i3;
        } else {
            ((FrameLayout.LayoutParams) this.k0).width = View.MeasureSpec.getSize(i) / 2;
            ((FrameLayout.LayoutParams) this.k0).height = View.MeasureSpec.getSize(i) / 2;
        }
        if (this.V) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), View.MeasureSpec.getMode(i2)));
        } else {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (View.MeasureSpec.getSize(i) * 1.48f), View.MeasureSpec.getMode(i2)));
        }
    }

    public final void q(boolean z, boolean z2, float f) {
        ViewGroup.LayoutParams layoutParams = this.g0.getLayoutParams();
        if (z && z2) {
            layoutParams.height = qk2.c(f, this.U);
            this.g0.setBackgroundColor(ContextCompat.getColor(getContext(), R.color.cover_infinity));
        } else if (z) {
            layoutParams.height = qk2.c(f, this.U);
            this.g0.setBackgroundColor(ContextCompat.getColor(getContext(), R.color.cover_overlay));
        } else {
            layoutParams.height = -1;
        }
        this.g0.setVisibility(0);
    }

    public final void r(ImageView imageView, float f) {
        FrameLayout.d dVar = new FrameLayout.d(qk2.c(f, this.U), qk2.c(f, this.U));
        ((FrameLayout.LayoutParams) dVar).gravity = 53;
        dVar.setMargins(0, 0, getResources().getDimensionPixelSize(R.dimen.new_micro_padding), 0);
        imageView.setLayoutParams(dVar);
    }

    public final void s() {
        this.b0.setVisibility(8);
    }

    public void setAudioBookCover(boolean z) {
        this.V = z;
        v();
        u();
        if (z) {
            qk2.f(this.U).m(Integer.valueOf(qk3.b().y1())).B(this.e0);
        } else {
            qk2.f(this.U).m(Integer.valueOf(qk3.b().n1())).B(this.e0);
        }
    }

    public void setCoverTransitionName(String str) {
        this.m0 = str;
        if (Build.VERSION.SDK_INT >= 21) {
            this.W.setTransitionName(str);
        }
    }

    public void setGlideLoadListener(e eVar) {
        this.n0 = eVar;
    }

    public void setImageBitmap(Bitmap bitmap) {
        this.W.setImageBitmap(bitmap);
    }

    public void setOffLabel(String str) {
        qk2.f(this.U).n(str).q(ic.g()).B(this.b0);
        this.b0.setVisibility(0);
    }

    public final void t() {
        this.f0.setVisibility(8);
    }

    public final void u() {
        this.d0.setVisibility(8);
    }

    public final void v() {
        this.d0.setVisibility(8);
    }

    public final void w() {
        this.g0.setVisibility(8);
    }

    public final void x(Context context, AttributeSet attributeSet, int i) {
        this.m0 = context.obtainStyledAttributes(attributeSet, fm1.b).getString(0);
        setCornerRadius(qk2.c(4.0f, context));
        setElevation(qk2.c(8.0f, context));
        setBackgroundColor(qk3.b().c2(context));
        this.U = context;
        this.W = new ImageView(context);
        this.a0 = new ImageView(context);
        this.b0 = new ImageView(context);
        this.d0 = new ImageView(context);
        this.e0 = new ImageView(context);
        this.f0 = new ImageView(context);
        this.c0 = new ImageView(context);
        this.g0 = new carbon.widget.FrameLayout(context);
        this.j0 = new AppCompatImageView(context);
        this.W.setScaleType(ImageView.ScaleType.FIT_XY);
        this.W.setLayoutParams(new FrameLayout.d(-1, -1));
        setCoverTransitionName(this.m0);
        this.a0.setScaleType(ImageView.ScaleType.FIT_XY);
        FrameLayout.d dVar = new FrameLayout.d(-2, -2);
        this.k0 = dVar;
        ((FrameLayout.LayoutParams) dVar).gravity = 51;
        this.a0.setLayoutParams(dVar);
        this.a0.setVisibility(8);
        this.d0.setScaleType(ImageView.ScaleType.FIT_XY);
        FrameLayout.d dVar2 = new FrameLayout.d(qk2.c(20.0f, context), qk2.c(20.0f, context));
        ((FrameLayout.LayoutParams) dVar2).gravity = 83;
        this.d0.setLayoutParams(dVar2);
        this.d0.setVisibility(8);
        dVar2.setMargins(8, 0, 0, 8);
        this.d0.setPadding(2, 2, 2, 2);
        this.b0.setScaleType(ImageView.ScaleType.FIT_START);
        this.b0.setLayoutParams(this.k0);
        this.b0.setVisibility(8);
        qk2.f(context).m(Integer.valueOf(qk3.b().n1())).B(this.e0);
        this.e0.setLayoutParams(new FrameLayout.d(-1, -1));
        this.f0.setBackgroundColor(ContextCompat.getColor(getContext(), R.color.cover_overlay));
        this.f0.setLayoutParams(new FrameLayout.d(-1, -1));
        this.f0.setVisibility(4);
        this.g0.setLayoutParams(new FrameLayout.d(-1, qk2.c(18.0f, context)));
        this.g0.setBackgroundColor(ContextCompat.getColor(getContext(), R.color.cover_overlay));
        qk2.f(context).m(Integer.valueOf(R.drawable.infinity_white)).B(this.c0);
        FrameLayout.d dVar3 = new FrameLayout.d(qk2.c(18.0f, context), qk2.c(18.0f, context));
        ((FrameLayout.LayoutParams) dVar3).gravity = 53;
        dVar3.setMargins(0, 0, getResources().getDimensionPixelSize(R.dimen.new_small_padding), 0);
        this.c0.setLayoutParams(dVar3);
        this.g0.addView(this.c0);
        this.g0.setVisibility(8);
        int dimension = (int) getResources().getDimension(R.dimen.pin_icon_size);
        FrameLayout.d dVar4 = new FrameLayout.d(dimension, dimension);
        ((FrameLayout.LayoutParams) dVar4).gravity = 53;
        dVar4.setMargins(0, qk2.c(4.0f, context), qk2.c(4.0f, context), 0);
        this.j0.setImageResource(R.drawable.ic_pin_to_desk);
        this.j0.setLayoutParams(dVar4);
        this.j0.setVisibility(8);
        this.h0 = new carbon.widget.FrameLayout(context);
        this.h0.setLayoutParams(new FrameLayout.d(-1, -1));
        this.h0.setBackgroundColor(getResources().getColor(R.color.cl_download_shade));
        this.h0.setVisibility(8);
        this.i0 = new ImageView(context);
        int dimension2 = (int) getResources().getDimension(R.dimen.download_icon_size);
        FrameLayout.d dVar5 = new FrameLayout.d(dimension2, dimension2);
        ((FrameLayout.LayoutParams) dVar5).gravity = 17;
        this.i0.setImageResource(R.drawable.ic_reading_time_not_downloaded);
        this.i0.setLayoutParams(dVar5);
        this.h0.addView(this.i0);
        addView(this.W);
        addView(this.h0);
        addView(this.g0);
        addView(this.f0);
        addView(this.a0);
        addView(this.b0);
        addView(this.d0);
        addView(this.e0);
        addView(this.j0);
    }

    public final void y(Uri uri, boolean z) {
        vk2 vk2Var = vk2.HIGH;
        if (z) {
            this.e0.setVisibility(0);
        } else {
            this.e0.setVisibility(8);
        }
        if (uri == null) {
            this.W.setImageResource(android.R.color.transparent);
            return;
        }
        if (this.U == null) {
            return;
        }
        if (uri.toString().startsWith("/") || uri.toString().startsWith("file:/")) {
            ew2 ew2VarN = qk2.f(this.U).l(new File(uri.toString())).n(vk2Var);
            uri.toString();
            ew2 ew2VarQ = ew2VarN.q(ic.g());
            ew2VarQ.C(new a());
            ew2VarQ.B(this.W);
            return;
        }
        ew2<Drawable> ew2VarC = qk2.f(this.U).c();
        ew2VarC.K = uri;
        ew2VarC.M = true;
        ew2 ew2VarN2 = ew2VarC.n(vk2Var);
        uri.toString();
        ew2 ew2VarQ2 = ew2VarN2.q(ic.g());
        ew2VarQ2.C(new b());
        ew2VarQ2.B(this.W);
    }

    public final void z(String str, boolean z) {
        if (z) {
            this.e0.setVisibility(0);
        } else {
            this.e0.setVisibility(8);
        }
        if (this.U == null || str == null || str.isEmpty()) {
            return;
        }
        ow2 ow2VarF = qk2.f(this.U);
        Uri uri = Uri.parse(str);
        ew2<Drawable> ew2VarC = ow2VarF.c();
        ew2VarC.K = uri;
        ew2VarC.M = true;
        ew2 ew2VarQ = ew2VarC.n(vk2.HIGH).q(ic.g());
        ew2VarQ.C(new c());
        ew2VarQ.B(this.W);
    }

    public BookCoverImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        x(context, attributeSet, 0);
    }

    public BookCoverImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        x(context, attributeSet, i);
    }
}
