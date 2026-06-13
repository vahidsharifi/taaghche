package ir.mservices.presentation.views;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.graphics.drawable.RoundedBitmapDrawable;
import androidx.core.graphics.drawable.RoundedBitmapDrawableFactory;
import com.bumptech.glide.load.engine.GlideException;
import defpackage.b21;
import defpackage.el0;
import defpackage.ew2;
import defpackage.fm1;
import defpackage.nw2;
import defpackage.pc0;
import defpackage.qk2;
import defpackage.sw2;
import defpackage.ua2;
import ir.mservices.mybook.R;
import java.io.File;
import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
public class CircleImageView extends AppCompatImageView {
    public static int[] i = {-2592923, -615071, -7570990, -9981091, -11099461, -10708787, -7570990, -819290};
    public final Context a;
    public int b;
    public int c;
    public float d;
    public Paint e;
    public Bitmap f;
    public d g;
    public a h;

    public class a extends c {
        public a() {
        }

        @Override // defpackage.mj3
        public final void e(@NonNull Object obj) {
            CircleImageView.this.setImageBitmap((Bitmap) obj);
            d dVar = CircleImageView.this.g;
        }

        @Override // defpackage.pc0, defpackage.mj3
        public final void g(@Nullable Drawable drawable) {
            CircleImageView circleImageView = CircleImageView.this;
            d dVar = circleImageView.g;
            if (dVar != null) {
                dVar.b(circleImageView.getTag(), drawable);
            }
        }

        @Override // defpackage.pc0, defpackage.mj3
        public final void h(@Nullable Drawable drawable) {
            CircleImageView circleImageView = CircleImageView.this;
            d dVar = circleImageView.g;
            if (dVar != null) {
                dVar.a(circleImageView.getTag());
            }
        }

        @Override // defpackage.mj3
        public final void j(@Nullable Drawable drawable) {
        }
    }

    public class b implements nw2 {
        public final /* synthetic */ d a;

        public b(d dVar) {
            this.a = dVar;
        }

        @Override // defpackage.nw2
        public final void b(Object obj) {
            d dVar = this.a;
            if (dVar != null) {
                dVar.c(CircleImageView.this.getTag(), (Bitmap) obj);
            }
        }

        @Override // defpackage.nw2
        public final void c(@Nullable GlideException glideException) {
            d dVar = this.a;
            if (dVar != null) {
                dVar.b(CircleImageView.this.getTag(), null);
            }
        }
    }

    public abstract class c extends pc0<Bitmap> {
    }

    public interface d {
        void a(Object obj);

        void b(Object obj, Drawable drawable);

        void c(Object obj, Bitmap bitmap);
    }

    public CircleImageView(Context context) {
        super(context);
        this.b = -1;
        this.c = 100;
        this.d = 20.0f;
        this.h = new a();
        this.a = context;
        a(null);
    }

    public final void a(AttributeSet attributeSet) {
        this.d = this.a.getResources().getDimension(R.dimen.text_size_medium);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = this.a.obtainStyledAttributes(attributeSet, fm1.d);
            this.d = typedArrayObtainStyledAttributes.getDimension(1, this.d);
            this.c = (int) typedArrayObtainStyledAttributes.getDimension(0, this.c);
            typedArrayObtainStyledAttributes.recycle();
        }
        this.e = new Paint(1);
        this.e.setTypeface(b21.a(getContext(), "Nazanintar"));
        this.e.setTextSize(this.d);
        int i2 = this.c;
        this.f = Bitmap.createBitmap(i2, i2, Bitmap.Config.ARGB_8888);
    }

    public final void b(String str, String str2, int i2, String str3, boolean z, boolean z2, boolean z3, d dVar) {
        ew2 ew2VarM;
        Resources resources = getResources();
        String strValueOf = (str3 == null || str3.trim().length() == 0) ? " " : String.valueOf(str3.trim().toCharArray()[0]);
        Canvas canvas = new Canvas(this.f);
        Paint paint = this.e;
        if (i2 < 0) {
            i2 = 0;
        }
        paint.setColor(i[i2 % 8]);
        Rect rect = new Rect();
        this.e.getTextBounds(strValueOf, 0, strValueOf.length(), rect);
        int iWidth = (this.c - rect.width()) / 2;
        int iHeight = (rect.height() + this.c) / 2;
        canvas.drawPaint(this.e);
        this.e.setColor(this.b);
        canvas.drawText(strValueOf, iWidth, iHeight, this.e);
        RoundedBitmapDrawable roundedBitmapDrawableCreate = RoundedBitmapDrawableFactory.create(resources, this.f);
        roundedBitmapDrawableCreate.setCornerRadius(this.c / 2.0f);
        setTargetListener(dVar);
        if (str == null || str.trim().equals("")) {
            setImageDrawable(roundedBitmapDrawableCreate);
            d dVar2 = this.g;
            if (dVar2 != null) {
                dVar2.c(getTag(), ((RoundedBitmapDrawable) getDrawable()).getBitmap());
                return;
            }
            return;
        }
        this.h.getClass();
        Context context = this.a;
        SharedPreferences sharedPreferences = context.getSharedPreferences(context.getPackageName(), 0);
        if (str.startsWith("/") || str.startsWith("file:/")) {
            File file = new File(str);
            if (z) {
                file.delete();
                ew2<Bitmap> ew2VarB = qk2.f(this.a).b();
                ew2VarB.K = file;
                ew2VarB.M = true;
                ew2VarM = ew2VarB.x(sw2.w());
                ew2VarM.r();
                ew2VarM.f(el0.c);
            } else {
                ew2<Bitmap> ew2VarB2 = qk2.f(this.a).b();
                ew2VarB2.K = file;
                ew2VarB2.M = true;
                ew2VarM = ew2VarB2.x(sw2.w()).m(roundedBitmapDrawableCreate);
            }
        } else if (z) {
            long time = new Date().getTime();
            sharedPreferences.edit().putLong("cache_img", time).commit();
            ew2<Bitmap> ew2VarB3 = qk2.f(this.a).b();
            ew2VarB3.K = str;
            ew2VarB3.M = true;
            ew2VarM = ew2VarB3.q(new ua2(String.valueOf(time))).x(sw2.w());
        } else {
            ew2<Bitmap> ew2VarB4 = qk2.f(this.a).b();
            ew2VarB4.K = str;
            ew2VarB4.M = true;
            ew2VarM = (ew2) ew2VarB4.q(new ua2(String.valueOf(sharedPreferences.getLong("cache_img", 0L)))).m(roundedBitmapDrawableCreate);
        }
        ew2VarM.h();
        ew2VarM.w(new b(dVar));
        if (z2) {
            ew2VarM.z(this.h);
        } else {
            ew2VarM.B(this);
        }
    }

    public int getImageWidth() {
        return this.c;
    }

    public int getTextColor() {
        return this.b;
    }

    public float getTextSize() {
        return this.d;
    }

    public void setImageWidth(int i2) {
        this.c = i2;
        this.f = Bitmap.createBitmap(i2, i2, Bitmap.Config.ARGB_8888);
    }

    public void setTargetListener(d dVar) {
        this.g = dVar;
    }

    public void setTextColor(int i2) {
        this.b = i2;
    }

    public void setTextSize(float f) {
        this.d = f;
        this.e.setTextSize(f);
    }

    public CircleImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = -1;
        this.c = 100;
        this.d = 20.0f;
        this.h = new a();
        this.a = context;
        a(attributeSet);
    }

    public CircleImageView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.b = -1;
        this.c = 100;
        this.d = 20.0f;
        this.h = new a();
        this.a = context;
        a(attributeSet);
    }
}
