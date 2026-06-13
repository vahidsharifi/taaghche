package defpackage;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.annotation.CheckResult;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.c;
import com.bumptech.glide.load.engine.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class ew2<TranscodeType> extends gk<ew2<TranscodeType>> {
    public final Context F;
    public final ow2 G;
    public final Class<TranscodeType> H;
    public final c I;

    @NonNull
    public ho3<?, ? super TranscodeType> J;

    @Nullable
    public Object K;

    @Nullable
    public List<nw2<TranscodeType>> L;
    public boolean M;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[vk2.values().length];
            b = iArr;
            try {
                iArr[3] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[2] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[1] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[0] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[ImageView.ScaleType.values().length];
            a = iArr2;
            try {
                iArr2[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[ImageView.ScaleType.FIT_START.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[ImageView.ScaleType.FIT_XY.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[ImageView.ScaleType.CENTER.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[ImageView.ScaleType.MATRIX.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    static {
    }

    @SuppressLint({"CheckResult"})
    public ew2(@NonNull com.bumptech.glide.a aVar, ow2 ow2Var, Class<TranscodeType> cls, Context context) {
        sw2 sw2Var;
        this.G = ow2Var;
        this.H = cls;
        this.F = context;
        c cVar = ow2Var.a.c;
        ho3 ho3Var = cVar.f.get(cls);
        if (ho3Var == null) {
            for (Map.Entry<Class<?>, ho3<?, ?>> entry : cVar.f.entrySet()) {
                if (entry.getKey().isAssignableFrom(cls)) {
                    ho3Var = (ho3) entry.getValue();
                }
            }
        }
        this.J = ho3Var == null ? c.k : ho3Var;
        this.I = aVar.c;
        Iterator<nw2<Object>> it = ow2Var.j.iterator();
        while (it.hasNext()) {
            w((nw2) it.next());
        }
        synchronized (ow2Var) {
            sw2Var = ow2Var.k;
        }
        x(sw2Var);
    }

    /* JADX WARN: Type inference failed for: r15v5, types: [java.util.ArrayList, java.util.List<zv2>] */
    public final <Y extends mj3<TranscodeType>> Y A(@NonNull Y y, @Nullable nw2<TranscodeType> nw2Var, gk<?> gkVar, Executor executor) {
        jk2.f(y);
        if (!this.M) {
            throw new IllegalArgumentException("You must call #load() before calling #into()");
        }
        zv2 zv2VarY = y(new Object(), y, nw2Var, this.J, gkVar.d, gkVar.k, gkVar.j, gkVar, executor);
        zv2 zv2VarI = y.i();
        yb3 yb3Var = (yb3) zv2VarY;
        if (yb3Var.i(zv2VarI)) {
            if (!(!gkVar.i && zv2VarI.d())) {
                jk2.f(zv2VarI);
                if (!zv2VarI.isRunning()) {
                    zv2VarI.c();
                }
                return y;
            }
        }
        this.G.k(y);
        y.d(zv2VarY);
        ow2 ow2Var = this.G;
        synchronized (ow2Var) {
            ow2Var.f.a.add(y);
            uw2 uw2Var = ow2Var.d;
            uw2Var.a.add(zv2VarY);
            if (uw2Var.c) {
                yb3Var.clear();
                uw2Var.b.add(zv2VarY);
            } else {
                yb3Var.c();
            }
        }
        return y;
    }

    @NonNull
    public final fv3<ImageView, TranscodeType> B(@NonNull ImageView imageView) {
        gk gkVarJ;
        fv3<ImageView, TranscodeType> qn0Var;
        ns3.a();
        jk2.f(imageView);
        if (!gk.i(this.a, 2048) && this.n && imageView.getScaleType() != null) {
            switch (a.a[imageView.getScaleType().ordinal()]) {
                case 1:
                    gkVarJ = clone().j(in0.c, new ly());
                    break;
                case 2:
                    gkVarJ = clone().j(in0.b, new my());
                    gkVarJ.D = true;
                    break;
                case 3:
                case 4:
                case 5:
                    gkVarJ = clone().j(in0.a, new dz0());
                    gkVarJ.D = true;
                    break;
                case 6:
                    gkVarJ = clone().j(in0.b, new my());
                    gkVarJ.D = true;
                    break;
                default:
                    gkVarJ = this;
                    break;
            }
        } else {
            gkVarJ = this;
        }
        c cVar = this.I;
        Class<TranscodeType> cls = this.H;
        cVar.c.getClass();
        if (Bitmap.class.equals(cls)) {
            qn0Var = new xl(imageView);
        } else {
            if (!Drawable.class.isAssignableFrom(cls)) {
                throw new IllegalArgumentException("Unhandled class: " + cls + ", try .as*(Class).transcode(ResourceTranscoder)");
            }
            qn0Var = new qn0(imageView);
        }
        A(qn0Var, null, gkVarJ, su0.a);
        return qn0Var;
    }

    @NonNull
    @CheckResult
    public final ew2<TranscodeType> C(@Nullable nw2<TranscodeType> nw2Var) {
        this.L = null;
        w(nw2Var);
        return this;
    }

    public final zv2 D(Object obj, mj3 mj3Var, nw2 nw2Var, gk gkVar, ho3 ho3Var, vk2 vk2Var, int i, int i2, Executor executor) {
        Context context = this.F;
        c cVar = this.I;
        Object obj2 = this.K;
        Class<TranscodeType> cls = this.H;
        List<nw2<TranscodeType>> list = this.L;
        g gVar = cVar.g;
        ho3Var.getClass();
        return new yb3(context, cVar, obj, obj2, cls, gkVar, i, i2, vk2Var, mj3Var, nw2Var, list, gVar, executor);
    }

    @Override // defpackage.gk
    @NonNull
    @CheckResult
    public final gk b(@NonNull gk gkVar) {
        jk2.f(gkVar);
        return (ew2) super.b(gkVar);
    }

    @Override // defpackage.gk
    @CheckResult
    public final Object clone() {
        ew2 ew2Var = (ew2) super.clone();
        ew2Var.J = ew2Var.J.b();
        return ew2Var;
    }

    @Override // defpackage.gk
    @CheckResult
    /* JADX INFO: renamed from: d */
    public final gk clone() {
        ew2 ew2Var = (ew2) super.clone();
        ew2Var.J = ew2Var.J.b();
        return ew2Var;
    }

    @NonNull
    @CheckResult
    public final ew2<TranscodeType> w(@Nullable nw2<TranscodeType> nw2Var) {
        if (nw2Var != null) {
            if (this.L == null) {
                this.L = new ArrayList();
            }
            this.L.add(nw2Var);
        }
        return this;
    }

    @NonNull
    @CheckResult
    public final ew2<TranscodeType> x(@NonNull gk<?> gkVar) {
        jk2.f(gkVar);
        return (ew2) super.b(gkVar);
    }

    public final zv2 y(Object obj, mj3 mj3Var, @Nullable nw2 nw2Var, ho3 ho3Var, vk2 vk2Var, int i, int i2, gk gkVar, Executor executor) {
        return D(obj, mj3Var, nw2Var, gkVar, ho3Var, vk2Var, i, i2, executor);
    }

    @NonNull
    public final <Y extends mj3<TranscodeType>> Y z(@NonNull Y y) {
        A(y, null, this, su0.a);
        return y;
    }
}
