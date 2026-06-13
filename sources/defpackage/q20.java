package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.viewbinding.ViewBinding;
import com.mikhaellopez.circularimageview.CircularImageView;
import defpackage.dk;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
public final class q20 extends qk<gh> {
    public final ViewBinding b;

    public static final class a extends pc0<Bitmap> {
        public a() {
        }

        @Override // defpackage.mj3
        public final void e(Object obj) {
            ((CircularImageView) q20.this.b.getRoot().findViewById(R.id.cimgProfileAvatar)).setImageBitmap((Bitmap) obj);
        }

        @Override // defpackage.pc0, defpackage.mj3
        public final void g(Drawable drawable) {
            ((CircularImageView) q20.this.b.getRoot().findViewById(R.id.cimgProfileAvatar)).setImageResource(R.drawable.ic_avatar_place_holder_png);
        }

        @Override // defpackage.pc0, defpackage.mj3
        public final void h(Drawable drawable) {
            ((CircularImageView) q20.this.b.getRoot().findViewById(R.id.cimgProfileAvatar)).setImageResource(R.drawable.ic_avatar_place_holder_png);
        }

        @Override // defpackage.mj3
        public final void j(Drawable drawable) {
            ((CircularImageView) q20.this.b.getRoot().findViewById(R.id.cimgProfileAvatar)).setImageResource(R.drawable.ic_avatar_place_holder_png);
        }
    }

    public q20(ViewBinding viewBinding, dk.a aVar) {
        super(viewBinding, aVar);
        this.b = viewBinding;
    }

    public final void a(gh ghVar) {
        Context context = this.b.getRoot().getContext();
        kb.e(context, "viewBinding.root.context");
        String imageUrl = ghVar.getImageUrl();
        a aVar = new a();
        if (imageUrl != null) {
            ew2<Bitmap> ew2VarB = com.bumptech.glide.a.e(context).b();
            ew2VarB.K = imageUrl;
            ew2VarB.M = true;
            ew2 ew2VarS = ew2VarB.s(in0.a, new dz0());
            ew2VarS.D = true;
            ew2VarS.z(aVar);
        }
        kb.e(qk3.b(), "getCurrentTheme()");
    }
}
