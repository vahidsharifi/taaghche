package com.airbnb.lottie;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.PathMeasure;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.AttrRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.view.ViewCompat;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import defpackage.bg2;
import defpackage.cx1;
import defpackage.ex1;
import defpackage.fk3;
import defpackage.fx1;
import defpackage.gx1;
import defpackage.ho1;
import defpackage.hx1;
import defpackage.ix1;
import defpackage.jb3;
import defpackage.je0;
import defpackage.kx1;
import defpackage.nv2;
import defpackage.nx1;
import defpackage.ox1;
import defpackage.px1;
import defpackage.r11;
import defpackage.s11;
import defpackage.sx1;
import defpackage.th3;
import defpackage.tv1;
import defpackage.tx1;
import defpackage.ux1;
import defpackage.vg1;
import defpackage.wg1;
import defpackage.xo1;
import defpackage.ys3;
import ir.mservices.mybook.R;
import java.io.ByteArrayInputStream;
import java.io.InterruptedIOException;
import java.lang.ref.WeakReference;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import java.nio.channels.ClosedChannelException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.net.ssl.SSLException;

/* JADX INFO: loaded from: classes.dex */
public class LottieAnimationView extends AppCompatImageView {
    public static final nx1<Throwable> s = new a();
    public final nx1<cx1> a;
    public final nx1<Throwable> b;

    @Nullable
    public nx1<Throwable> c;

    @DrawableRes
    public int d;
    public final kx1 e;
    public boolean f;
    public String g;

    @RawRes
    public int h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;
    public boolean m;
    public nv2 n;
    public Set<ox1> o;
    public int p;

    @Nullable
    public sx1<cx1> q;

    @Nullable
    public cx1 r;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        public String a;
        public int b;
        public float c;
        public boolean d;
        public String e;
        public int f;
        public int g;

        public class a implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            public final SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.a);
            parcel.writeFloat(this.c);
            parcel.writeInt(this.d ? 1 : 0);
            parcel.writeString(this.e);
            parcel.writeInt(this.f);
            parcel.writeInt(this.g);
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.a = parcel.readString();
            this.c = parcel.readFloat();
            this.d = parcel.readInt() == 1;
            this.e = parcel.readString();
            this.f = parcel.readInt();
            this.g = parcel.readInt();
        }
    }

    public class a implements nx1<Throwable> {
        @Override // defpackage.nx1
        public final void onResult(Throwable th) {
            Throwable th2 = th;
            PathMeasure pathMeasure = ys3.a;
            if (!((th2 instanceof SocketException) || (th2 instanceof ClosedChannelException) || (th2 instanceof InterruptedIOException) || (th2 instanceof ProtocolException) || (th2 instanceof SSLException) || (th2 instanceof UnknownHostException) || (th2 instanceof UnknownServiceException))) {
                throw new IllegalStateException("Unable to parse composition", th2);
            }
            tv1.c("Unable to load composition.");
        }
    }

    public class b implements nx1<cx1> {
        public b() {
        }

        @Override // defpackage.nx1
        public final void onResult(cx1 cx1Var) {
            LottieAnimationView.this.setComposition(cx1Var);
        }
    }

    public class c implements nx1<Throwable> {
        public c() {
        }

        @Override // defpackage.nx1
        public final void onResult(Throwable th) {
            Throwable th2 = th;
            LottieAnimationView lottieAnimationView = LottieAnimationView.this;
            int i = lottieAnimationView.d;
            if (i != 0) {
                lottieAnimationView.setImageResource(i);
            }
            nx1<Throwable> nx1Var = LottieAnimationView.this.c;
            if (nx1Var == null) {
                nx1<Throwable> nx1Var2 = LottieAnimationView.s;
                nx1Var = LottieAnimationView.s;
            }
            nx1Var.onResult(th2);
        }
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new b();
        this.b = new c();
        this.d = 0;
        this.e = new kx1();
        this.i = false;
        this.j = false;
        this.k = false;
        this.l = false;
        this.m = true;
        this.n = nv2.AUTOMATIC;
        this.o = new HashSet();
        this.p = 0;
        c(attributeSet, R.attr.lottieAnimationViewStyle);
    }

    private void setCompositionTask(sx1<cx1> sx1Var) {
        this.r = null;
        this.e.c();
        a();
        sx1Var.b(this.a);
        sx1Var.a(this.b);
        this.q = sx1Var;
    }

    public final void a() {
        sx1<cx1> sx1Var = this.q;
        if (sx1Var != null) {
            nx1<cx1> nx1Var = this.a;
            synchronized (sx1Var) {
                sx1Var.a.remove(nx1Var);
            }
            sx1<cx1> sx1Var2 = this.q;
            nx1<Throwable> nx1Var2 = this.b;
            synchronized (sx1Var2) {
                sx1Var2.b.remove(nx1Var2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x000c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b() {
        /*
            r6 = this;
            nv2 r0 = r6.n
            int r0 = r0.ordinal()
            r1 = 2
            r2 = 1
            if (r0 == 0) goto Le
            if (r0 == r2) goto L30
        Lc:
            r1 = 1
            goto L30
        Le:
            cx1 r0 = r6.r
            r3 = 0
            if (r0 == 0) goto L1e
            boolean r4 = r0.n
            if (r4 == 0) goto L1e
            int r4 = android.os.Build.VERSION.SDK_INT
            r5 = 28
            if (r4 >= r5) goto L1e
            goto L2e
        L1e:
            if (r0 == 0) goto L26
            int r0 = r0.o
            r4 = 4
            if (r0 <= r4) goto L26
            goto L2e
        L26:
            int r0 = android.os.Build.VERSION.SDK_INT
            r4 = 21
            if (r0 >= r4) goto L2d
            goto L2e
        L2d:
            r3 = 1
        L2e:
            if (r3 == 0) goto Lc
        L30:
            int r0 = r6.getLayerType()
            if (r1 == r0) goto L3a
            r0 = 0
            r6.setLayerType(r1, r0)
        L3a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.LottieAnimationView.b():void");
    }

    @Override // android.view.View
    public final void buildDrawingCache(boolean z) {
        this.p++;
        super.buildDrawingCache(z);
        if (this.p == 1 && getWidth() > 0 && getHeight() > 0 && getLayerType() == 1 && getDrawingCache(z) == null) {
            setRenderMode(nv2.HARDWARE);
        }
        this.p--;
        xo1.a();
    }

    public final void c(@Nullable AttributeSet attributeSet, @AttrRes int i) {
        String string;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, je0.a, i, 0);
        if (!isInEditMode()) {
            this.m = typedArrayObtainStyledAttributes.getBoolean(1, true);
            boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(9);
            boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(5);
            boolean zHasValue3 = typedArrayObtainStyledAttributes.hasValue(15);
            if (zHasValue && zHasValue2) {
                throw new IllegalArgumentException("lottie_rawRes and lottie_fileName cannot be used at the same time. Please use only one at once.");
            }
            if (zHasValue) {
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(9, 0);
                if (resourceId != 0) {
                    setAnimation(resourceId);
                }
            } else if (zHasValue2) {
                String string2 = typedArrayObtainStyledAttributes.getString(5);
                if (string2 != null) {
                    setAnimation(string2);
                }
            } else if (zHasValue3 && (string = typedArrayObtainStyledAttributes.getString(15)) != null) {
                setAnimationFromUrl(string);
            }
            setFallbackResource(typedArrayObtainStyledAttributes.getResourceId(4, 0));
        }
        if (typedArrayObtainStyledAttributes.getBoolean(0, false)) {
            this.k = true;
            this.l = true;
        }
        if (typedArrayObtainStyledAttributes.getBoolean(7, false)) {
            this.e.c.setRepeatCount(-1);
        }
        if (typedArrayObtainStyledAttributes.hasValue(12)) {
            setRepeatMode(typedArrayObtainStyledAttributes.getInt(12, 1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(11)) {
            setRepeatCount(typedArrayObtainStyledAttributes.getInt(11, -1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(14)) {
            setSpeed(typedArrayObtainStyledAttributes.getFloat(14, 1.0f));
        }
        setImageAssetsFolder(typedArrayObtainStyledAttributes.getString(6));
        setProgress(typedArrayObtainStyledAttributes.getFloat(8, 0.0f));
        boolean z = typedArrayObtainStyledAttributes.getBoolean(3, false);
        kx1 kx1Var = this.e;
        if (kx1Var.n != z) {
            if (Build.VERSION.SDK_INT < 19) {
                tv1.b("Merge paths are not supported pre-Kit Kat.");
            } else {
                kx1Var.n = z;
                if (kx1Var.b != null) {
                    kx1Var.b();
                }
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            this.e.a(new ho1("**"), px1.C, new ux1(new jb3(typedArrayObtainStyledAttributes.getColor(2, 0))));
        }
        if (typedArrayObtainStyledAttributes.hasValue(13)) {
            this.e.v(typedArrayObtainStyledAttributes.getFloat(13, 1.0f));
        }
        if (typedArrayObtainStyledAttributes.hasValue(10)) {
            int i2 = typedArrayObtainStyledAttributes.getInt(10, 0);
            if (i2 >= nv2.values().length) {
                i2 = 0;
            }
            setRenderMode(nv2.values()[i2]);
        }
        if (getScaleType() != null) {
            this.e.i = getScaleType();
        }
        typedArrayObtainStyledAttributes.recycle();
        kx1 kx1Var2 = this.e;
        Boolean boolValueOf = Boolean.valueOf(ys3.d(getContext()) != 0.0f);
        kx1Var2.getClass();
        kx1Var2.e = boolValueOf.booleanValue();
        b();
        this.f = true;
    }

    @MainThread
    public final void d() {
        if (!isShown()) {
            this.i = true;
        } else {
            this.e.j();
            b();
        }
    }

    @Nullable
    public cx1 getComposition() {
        return this.r;
    }

    public long getDuration() {
        cx1 cx1Var = this.r;
        if (cx1Var != null) {
            return (long) cx1Var.b();
        }
        return 0L;
    }

    public int getFrame() {
        return (int) this.e.c.f;
    }

    @Nullable
    public String getImageAssetsFolder() {
        return this.e.k;
    }

    public float getMaxFrame() {
        return this.e.e();
    }

    public float getMinFrame() {
        return this.e.f();
    }

    @Nullable
    public bg2 getPerformanceTracker() {
        cx1 cx1Var = this.e.b;
        if (cx1Var != null) {
            return cx1Var.a;
        }
        return null;
    }

    @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d)
    public float getProgress() {
        return this.e.g();
    }

    public int getRepeatCount() {
        return this.e.h();
    }

    public int getRepeatMode() {
        return this.e.c.getRepeatMode();
    }

    public float getScale() {
        return this.e.d;
    }

    public float getSpeed() {
        return this.e.c.c;
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(@NonNull Drawable drawable) {
        Drawable drawable2 = getDrawable();
        kx1 kx1Var = this.e;
        if (drawable2 == kx1Var) {
            super.invalidateDrawable(kx1Var);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.l || this.k) {
            d();
            this.l = false;
            this.k = false;
        }
        if (Build.VERSION.SDK_INT < 23) {
            onVisibilityChanged(this, getVisibility());
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        if (this.e.i()) {
            this.k = false;
            this.j = false;
            this.i = false;
            kx1 kx1Var = this.e;
            kx1Var.g.clear();
            kx1Var.c.cancel();
            b();
            this.k = true;
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        String str = savedState.a;
        this.g = str;
        if (!TextUtils.isEmpty(str)) {
            setAnimation(this.g);
        }
        int i = savedState.b;
        this.h = i;
        if (i != 0) {
            setAnimation(i);
        }
        setProgress(savedState.c);
        if (savedState.d) {
            d();
        }
        this.e.k = savedState.e;
        setRepeatMode(savedState.f);
        setRepeatCount(savedState.g);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.a = this.g;
        savedState.b = this.h;
        savedState.c = this.e.g();
        savedState.d = this.e.i() || (!ViewCompat.isAttachedToWindow(this) && this.k);
        kx1 kx1Var = this.e;
        savedState.e = kx1Var.k;
        savedState.f = kx1Var.c.getRepeatMode();
        savedState.g = this.e.h();
        return savedState;
    }

    @Override // android.view.View
    public final void onVisibilityChanged(@NonNull View view, int i) {
        if (this.f) {
            if (isShown()) {
                if (this.j) {
                    if (isShown()) {
                        this.e.k();
                        b();
                    } else {
                        this.i = false;
                        this.j = true;
                    }
                } else if (this.i) {
                    d();
                }
                this.j = false;
                this.i = false;
                return;
            }
            if (this.e.i()) {
                this.l = false;
                this.k = false;
                this.j = false;
                this.i = false;
                kx1 kx1Var = this.e;
                kx1Var.g.clear();
                kx1Var.c.l();
                b();
                this.j = true;
            }
        }
    }

    public void setAnimation(@RawRes int i) {
        sx1<cx1> sx1VarA;
        this.h = i;
        this.g = null;
        if (this.m) {
            Context context = getContext();
            sx1VarA = ex1.a(ex1.f(context, i), new hx1(new WeakReference(context), context.getApplicationContext(), i));
        } else {
            Context context2 = getContext();
            Map<String, sx1<cx1>> map = ex1.a;
            sx1VarA = ex1.a(null, new hx1(new WeakReference(context2), context2.getApplicationContext(), i));
        }
        setCompositionTask(sx1VarA);
    }

    @Deprecated
    public void setAnimationFromJson(String str) {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(str.getBytes());
        Map<String, sx1<cx1>> map = ex1.a;
        setCompositionTask(ex1.a(null, new ix1(byteArrayInputStream)));
    }

    public void setAnimationFromUrl(String str) {
        sx1<cx1> sx1VarA;
        if (this.m) {
            Context context = getContext();
            Map<String, sx1<cx1>> map = ex1.a;
            String strA = th3.a("url_", str);
            sx1VarA = ex1.a(strA, new fx1(context, str, strA));
        } else {
            Context context2 = getContext();
            Map<String, sx1<cx1>> map2 = ex1.a;
            sx1VarA = ex1.a(null, new fx1(context2, str, null));
        }
        setCompositionTask(sx1VarA);
    }

    public void setApplyingOpacityToLayersEnabled(boolean z) {
        this.e.r = z;
    }

    public void setCacheComposition(boolean z) {
        this.m = z;
    }

    /* JADX WARN: Type inference failed for: r7v6, types: [java.util.HashSet, java.util.Set<ox1>] */
    public void setComposition(@NonNull cx1 cx1Var) {
        this.e.setCallback(this);
        this.r = cx1Var;
        kx1 kx1Var = this.e;
        boolean z = true;
        if (kx1Var.b == cx1Var) {
            z = false;
        } else {
            kx1Var.y = false;
            kx1Var.c();
            kx1Var.b = cx1Var;
            kx1Var.b();
            tx1 tx1Var = kx1Var.c;
            boolean z2 = tx1Var.j == null;
            tx1Var.j = cx1Var;
            if (z2) {
                tx1Var.n((int) Math.max(tx1Var.h, cx1Var.k), (int) Math.min(tx1Var.i, cx1Var.l));
            } else {
                tx1Var.n((int) cx1Var.k, (int) cx1Var.l);
            }
            float f = tx1Var.f;
            tx1Var.f = 0.0f;
            tx1Var.m((int) f);
            tx1Var.d();
            kx1Var.u(kx1Var.c.getAnimatedFraction());
            kx1Var.v(kx1Var.d);
            kx1Var.w();
            Iterator it = new ArrayList(kx1Var.g).iterator();
            while (it.hasNext()) {
                ((kx1.o) it.next()).run();
                it.remove();
            }
            kx1Var.g.clear();
            cx1Var.a.a = kx1Var.q;
            Drawable.Callback callback = kx1Var.getCallback();
            if (callback instanceof ImageView) {
                ImageView imageView = (ImageView) callback;
                imageView.setImageDrawable(null);
                imageView.setImageDrawable(kx1Var);
            }
        }
        b();
        if (getDrawable() != this.e || z) {
            onVisibilityChanged(this, getVisibility());
            requestLayout();
            Iterator it2 = this.o.iterator();
            while (it2.hasNext()) {
                ((ox1) it2.next()).a();
            }
        }
    }

    public void setFailureListener(@Nullable nx1<Throwable> nx1Var) {
        this.c = nx1Var;
    }

    public void setFallbackResource(@DrawableRes int i) {
        this.d = i;
    }

    public void setFontAssetDelegate(r11 r11Var) {
        s11 s11Var = this.e.m;
    }

    public void setFrame(int i) {
        this.e.l(i);
    }

    public void setImageAssetDelegate(vg1 vg1Var) {
        kx1 kx1Var = this.e;
        kx1Var.l = vg1Var;
        wg1 wg1Var = kx1Var.j;
        if (wg1Var != null) {
            wg1Var.c = vg1Var;
        }
    }

    public void setImageAssetsFolder(String str) {
        this.e.k = str;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        a();
        super.setImageBitmap(bitmap);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        a();
        super.setImageDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i) {
        a();
        super.setImageResource(i);
    }

    public void setMaxFrame(int i) {
        this.e.m(i);
    }

    public void setMaxProgress(@FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f) {
        this.e.o(f);
    }

    public void setMinAndMaxFrame(String str) {
        this.e.q(str);
    }

    public void setMinFrame(int i) {
        this.e.r(i);
    }

    public void setMinProgress(float f) {
        this.e.t(f);
    }

    public void setPerformanceTrackingEnabled(boolean z) {
        kx1 kx1Var = this.e;
        kx1Var.q = z;
        cx1 cx1Var = kx1Var.b;
        if (cx1Var != null) {
            cx1Var.a.a = z;
        }
    }

    public void setProgress(@FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f) {
        this.e.u(f);
    }

    public void setRenderMode(nv2 nv2Var) {
        this.n = nv2Var;
        b();
    }

    public void setRepeatCount(int i) {
        this.e.c.setRepeatCount(i);
    }

    public void setRepeatMode(int i) {
        this.e.c.setRepeatMode(i);
    }

    public void setSafeMode(boolean z) {
        this.e.f = z;
    }

    public void setScale(float f) {
        this.e.v(f);
        if (getDrawable() == this.e) {
            setImageDrawable(null);
            setImageDrawable(this.e);
        }
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        super.setScaleType(scaleType);
        kx1 kx1Var = this.e;
        if (kx1Var != null) {
            kx1Var.i = scaleType;
        }
    }

    public void setSpeed(float f) {
        this.e.c.c = f;
    }

    public void setTextDelegate(fk3 fk3Var) {
        this.e.getClass();
    }

    public void setMaxFrame(String str) {
        this.e.n(str);
    }

    public void setMinFrame(String str) {
        this.e.s(str);
    }

    public void setAnimation(String str) {
        sx1<cx1> sx1VarA;
        this.g = str;
        this.h = 0;
        if (this.m) {
            Context context = getContext();
            Map<String, sx1<cx1>> map = ex1.a;
            String strA = th3.a("asset_", str);
            sx1VarA = ex1.a(strA, new gx1(context.getApplicationContext(), str, strA));
        } else {
            Context context2 = getContext();
            Map<String, sx1<cx1>> map2 = ex1.a;
            sx1VarA = ex1.a(null, new gx1(context2.getApplicationContext(), str, null));
        }
        setCompositionTask(sx1VarA);
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new b();
        this.b = new c();
        this.d = 0;
        this.e = new kx1();
        this.i = false;
        this.j = false;
        this.k = false;
        this.l = false;
        this.m = true;
        this.n = nv2.AUTOMATIC;
        this.o = new HashSet();
        this.p = 0;
        c(attributeSet, i);
    }
}
