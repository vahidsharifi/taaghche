package defpackage;

import android.content.Context;
import android.os.Process;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.BlendModeColorFilterCompat;
import androidx.core.graphics.BlendModeCompat;
import androidx.databinding.BindingAdapter;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.exoplayer2.C;
import com.google.android.gms.internal.auth.zzeb;
import com.google.android.gms.internal.auth.zzeq;
import com.google.android.gms.internal.auth.zzeu;
import com.google.android.gms.internal.auth.zzev;
import com.google.android.gms.internal.auth.zzew;
import com.google.android.gms.internal.auth.zzgq;
import com.google.android.gms.internal.clearcut.f;
import com.google.android.gms.internal.clearcut.zzbb;
import com.google.android.gms.internal.clearcut.zzci;
import com.google.android.gms.internal.clearcut.zzcn;
import com.google.android.gms.internal.clearcut.zzco;
import com.google.android.gms.internal.clearcut.zzey;
import com.google.android.gms.internal.common.zze;
import com.google.android.gms.internal.common.zzf;
import com.google.android.gms.internal.firebase_messaging.zzb;
import ir.mservices.mybook.BuildConfig;
import ir.mservices.mybook.R;
import ir.mservices.presentation.components.progress.CircularProgressBar;
import ir.mservices.presentation.views.timepicker.FarsiTimePickerEditText;
import ir.taaghche.player.ui.fragments.audioplayer.AudioPlayerFragmentViewModel;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public class je0 implements zze, FarsiTimePickerEditText.a, zzb {
    public static final int[] a = {R.attr.lottie_autoPlay, R.attr.lottie_cacheComposition, R.attr.lottie_colorFilter, R.attr.lottie_enableMergePathsForKitKatAndAbove, R.attr.lottie_fallbackRes, R.attr.lottie_fileName, R.attr.lottie_imageAssetsFolder, R.attr.lottie_loop, R.attr.lottie_progress, R.attr.lottie_rawRes, R.attr.lottie_renderMode, R.attr.lottie_repeatCount, R.attr.lottie_repeatMode, R.attr.lottie_scale, R.attr.lottie_speed, R.attr.lottie_url};
    public static ks2 b;

    public /* synthetic */ je0() {
    }

    public /* synthetic */ je0(zzf zzfVar) {
    }

    public static int A(int i) {
        return 1 << (32 - Integer.numberOfLeadingZeros(i - 1));
    }

    public static final void B(View view, int i) {
        if (view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            kb.d(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, i);
            view.requestLayout();
        }
    }

    public static final void C(View view, int i) {
        if (view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            kb.d(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.setMargins(marginLayoutParams.leftMargin, i, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
            view.requestLayout();
        }
    }

    @BindingAdapter({"onSingleClick"})
    public static final void D(View view, View.OnClickListener onClickListener) {
        jq3 jq3Var;
        kb.f(view, "<this>");
        if (onClickListener != null) {
            view.setOnClickListener(new ec2(onClickListener));
            jq3Var = jq3.a;
        } else {
            jq3Var = null;
        }
        if (jq3Var == null) {
            view.setOnClickListener(null);
        }
    }

    public static final int E(String str, int i, int i2, int i3) {
        return (int) F(str, i, i2, i3);
    }

    public static final long F(String str, long j, long j2, long j3) {
        boolean z;
        int i;
        String str2;
        Long lValueOf;
        int i2;
        String strG = G(str);
        if (strG == null) {
            return j;
        }
        if (!new jj1(2, 36).c(10)) {
            StringBuilder sbE = wc0.e("radix ", 10, " was not in valid range ");
            sbE.append(new jj1(2, 36));
            throw new IllegalArgumentException(sbE.toString());
        }
        int length = strG.length();
        boolean z2 = false;
        if (length == 0) {
            str2 = strG;
            lValueOf = null;
            break;
        }
        char cCharAt = strG.charAt(0);
        int iH = kb.h(cCharAt, 48);
        long j4 = C.TIME_UNSET;
        if (iH < 0) {
            if (length != 1) {
                if (cCharAt == '-') {
                    j4 = Long.MIN_VALUE;
                } else {
                    z = cCharAt != '+';
                }
                i = 1;
            }
            str2 = strG;
            lValueOf = null;
            break;
        }
        z = false;
        i = 0;
        long j5 = 0;
        long j6 = -256204778801521550L;
        while (i < length) {
            int iDigit = Character.digit((int) strG.charAt(i), 10);
            if (iDigit >= 0) {
                if (j5 >= j6) {
                    str2 = strG;
                    i2 = length;
                } else if (j6 == -256204778801521550L) {
                    str2 = strG;
                    i2 = length;
                    j6 = j4 / ((long) 10);
                    if (j5 < j6) {
                    }
                    lValueOf = null;
                    break;
                }
                long j7 = j5 * ((long) 10);
                long j8 = iDigit;
                if (j7 < j4 + j8) {
                    lValueOf = null;
                    break;
                }
                j5 = j7 - j8;
                i++;
                length = i2;
                strG = str2;
            }
            str2 = strG;
            lValueOf = null;
            break;
        }
        str2 = strG;
        lValueOf = z ? Long.valueOf(j5) : Long.valueOf(-j5);
        if (lValueOf == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + str2 + '\'').toString());
        }
        long jLongValue = lValueOf.longValue();
        if (j2 <= jLongValue && jLongValue <= j3) {
            z2 = true;
        }
        if (z2) {
            return jLongValue;
        }
        throw new IllegalStateException(("System property '" + str + "' should be in range " + j2 + ".." + j3 + ", but is '" + jLongValue + '\'').toString());
    }

    public static final String G(String str) {
        int i = mi3.a;
        try {
            return System.getProperty(str);
        } catch (SecurityException unused) {
            return null;
        }
    }

    public static final boolean H(String str, boolean z) {
        String strG = G(str);
        return strG != null ? Boolean.parseBoolean(strG) : z;
    }

    public static /* synthetic */ int I(String str, int i, int i2, int i3, int i4) {
        if ((i4 & 4) != 0) {
            i2 = 1;
        }
        if ((i4 & 8) != 0) {
            i3 = Integer.MAX_VALUE;
        }
        return E(str, i, i2, i3);
    }

    public static void K() {
        Object obj = null;
        try {
            obj = BuildConfig.class.getField("KILL_EMULATOR").get(null);
        } catch (Exception e) {
            pa.d(e);
            pa.i(e);
            e.printStackTrace();
        }
        if (obj == null || !((Boolean) obj).booleanValue()) {
            return;
        }
        Process.killProcess(Process.myPid());
    }

    public static final String L(x90 x90Var) {
        Object objK;
        if (x90Var instanceof kl0) {
            return x90Var.toString();
        }
        try {
            objK = x90Var + '@' + s(x90Var);
        } catch (Throwable th) {
            objK = jk2.k(th);
        }
        if (ay2.a(objK) != null) {
            objK = x90Var.getClass().getName() + '@' + s(x90Var);
        }
        return (String) objK;
    }

    public static String M(String str) {
        int length = str.length();
        int i = 0;
        while (i < length) {
            char cCharAt = str.charAt(i);
            if (cCharAt >= 'A' && cCharAt <= 'Z') {
                char[] charArray = str.toCharArray();
                while (i < length) {
                    char c = charArray[i];
                    if (c >= 'A' && c <= 'Z') {
                        charArray[i] = (char) (c ^ ' ');
                    }
                    i++;
                }
                return String.valueOf(charArray);
            }
            i++;
        }
        return str;
    }

    public static String N(String str) {
        int length = str.length();
        int i = 0;
        while (i < length) {
            char cCharAt = str.charAt(i);
            if (cCharAt >= 'a' && cCharAt <= 'z') {
                char[] charArray = str.toCharArray();
                while (i < length) {
                    char c = charArray[i];
                    if (c >= 'a' && c <= 'z') {
                        charArray[i] = (char) (c ^ ' ');
                    }
                    i++;
                }
                return String.valueOf(charArray);
            }
            i++;
        }
        return str;
    }

    public static float[] O(float[] fArr, int i, int i2) {
        float[] fArr2 = new float[i * i2];
        for (int i3 = 0; i3 < i; i3++) {
            for (int i4 = 0; i4 < i2; i4++) {
                fArr2[(i4 * i) + i3] = fArr[(i3 * i2) + i4];
            }
        }
        return fArr2;
    }

    public static float[] P(float[] fArr, int i, int i2, int i3) {
        float[] fArr2 = new float[i * i2 * i3];
        for (int i4 = 0; i4 < i; i4++) {
            for (int i5 = 0; i5 < i2; i5++) {
                for (int i6 = 0; i6 < i3; i6++) {
                    fArr2[(i5 * i) + (i6 * i * i2) + i4] = fArr[(i5 * i3) + (i4 * i2 * i3) + i6];
                }
            }
        }
        return fArr2;
    }

    public static int R(int i) {
        int[] iArr = {1, 2, 3, 4, 5, 6};
        for (int i2 = 0; i2 < 6; i2++) {
            int i3 = iArr[i2];
            int i4 = i3 - 1;
            if (i3 == 0) {
                throw null;
            }
            if (i4 == i) {
                return i3;
            }
        }
        return 1;
    }

    public static int S(int i, byte[] bArr, int i2, int i3, zzcn zzcnVar, i74 i74Var) {
        ca4 ca4Var = (ca4) zzcnVar;
        int iX = X(bArr, i2, i74Var);
        while (true) {
            ca4Var.c(i74Var.a);
            if (iX >= i3) {
                break;
            }
            int iX2 = X(bArr, iX, i74Var);
            if (i != i74Var.a) {
                break;
            }
            iX = X(bArr, iX2, i74Var);
        }
        return iX;
    }

    public static int T(int i, byte[] bArr, int i2, int i3, zzey zzeyVar, i74 i74Var) throws zzco {
        if ((i >>> 3) == 0) {
            throw zzco.b();
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int iA0 = a0(bArr, i2, i74Var);
            zzeyVar.a(i, Long.valueOf(i74Var.b));
            return iA0;
        }
        if (i4 == 1) {
            zzeyVar.a(i, Long.valueOf(g0(bArr, i2)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int iX = X(bArr, i2, i74Var);
            int i5 = i74Var.a;
            zzeyVar.a(i, i5 == 0 ? zzbb.zzfi : zzbb.zzb(bArr, iX, i5));
            return iX + i5;
        }
        if (i4 != 3) {
            if (i4 != 5) {
                throw zzco.b();
            }
            zzeyVar.a(i, Integer.valueOf(c0(bArr, i2)));
            return i2 + 4;
        }
        zzey zzeyVar2 = new zzey();
        int i6 = (i & (-8)) | 4;
        int i7 = 0;
        while (true) {
            if (i2 >= i3) {
                break;
            }
            int iX2 = X(bArr, i2, i74Var);
            int i8 = i74Var.a;
            i7 = i8;
            if (i8 == i6) {
                i2 = iX2;
                break;
            }
            int iT = T(i7, bArr, iX2, i3, zzeyVar2, i74Var);
            i7 = i8;
            i2 = iT;
        }
        if (i2 > i3 || i7 != i6) {
            throw zzco.c();
        }
        zzeyVar.a(i, zzeyVar2);
        return i2;
    }

    public static int U(int i, byte[] bArr, int i2, int i3, i74 i74Var) throws zzco {
        if ((i >>> 3) == 0) {
            throw zzco.b();
        }
        int i4 = i & 7;
        if (i4 == 0) {
            return a0(bArr, i2, i74Var);
        }
        if (i4 == 1) {
            return i2 + 8;
        }
        if (i4 == 2) {
            return X(bArr, i2, i74Var) + i74Var.a;
        }
        if (i4 != 3) {
            if (i4 == 5) {
                return i2 + 4;
            }
            throw zzco.b();
        }
        int i5 = (i & (-8)) | 4;
        int i6 = 0;
        while (i2 < i3) {
            i2 = X(bArr, i2, i74Var);
            i6 = i74Var.a;
            if (i6 == i5) {
                break;
            }
            i2 = U(i6, bArr, i2, i3, i74Var);
        }
        if (i2 > i3 || i6 != i5) {
            throw zzco.c();
        }
        return i2;
    }

    public static int V(int i, byte[] bArr, int i2, i74 i74Var) {
        int i3;
        int i4;
        int i5 = i & 127;
        int i6 = i2 + 1;
        byte b2 = bArr[i2];
        if (b2 < 0) {
            int i7 = i5 | ((b2 & 127) << 7);
            int i8 = i6 + 1;
            byte b3 = bArr[i6];
            if (b3 >= 0) {
                i3 = b3 << 14;
            } else {
                i5 = i7 | ((b3 & 127) << 14);
                i6 = i8 + 1;
                byte b4 = bArr[i8];
                if (b4 >= 0) {
                    i4 = b4 << 21;
                } else {
                    i7 = i5 | ((b4 & 127) << 21);
                    i8 = i6 + 1;
                    byte b5 = bArr[i6];
                    if (b5 >= 0) {
                        i3 = b5 << 28;
                    } else {
                        int i9 = i7 | ((b5 & 127) << 28);
                        while (true) {
                            int i10 = i8 + 1;
                            if (bArr[i8] >= 0) {
                                i74Var.a = i9;
                                return i10;
                            }
                            i8 = i10;
                        }
                    }
                }
            }
            i74Var.a = i7 | i3;
            return i8;
        }
        i4 = b2 << 7;
        i74Var.a = i5 | i4;
        return i6;
    }

    public static int W(byte[] bArr, int i, zzcn zzcnVar, i74 i74Var) throws zzco {
        ca4 ca4Var = (ca4) zzcnVar;
        int iX = X(bArr, i, i74Var);
        int i2 = i74Var.a + iX;
        while (iX < i2) {
            iX = X(bArr, iX, i74Var);
            ca4Var.c(i74Var.a);
        }
        if (iX == i2) {
            return iX;
        }
        throw zzco.a();
    }

    public static int X(byte[] bArr, int i, i74 i74Var) {
        int i2 = i + 1;
        byte b2 = bArr[i];
        if (b2 < 0) {
            return V(b2, bArr, i2, i74Var);
        }
        i74Var.a = b2;
        return i2;
    }

    public static int Y(byte[] bArr, int i, hd4 hd4Var) throws zzew {
        int iN0 = n0(bArr, i, hd4Var);
        int i2 = hd4Var.a;
        if (i2 < 0) {
            throw zzew.b();
        }
        if (i2 > bArr.length - iN0) {
            throw zzew.d();
        }
        if (i2 == 0) {
            hd4Var.c = zzeb.zzb;
            return iN0;
        }
        hd4Var.c = zzeb.zzk(bArr, iN0, i2);
        return iN0 + i2;
    }

    public static int Z(byte[] bArr, int i) {
        return ((bArr[i + 3] & ExifInterface.MARKER) << 24) | (bArr[i] & ExifInterface.MARKER) | ((bArr[i + 1] & ExifInterface.MARKER) << 8) | ((bArr[i + 2] & ExifInterface.MARKER) << 16);
    }

    public static int a0(byte[] bArr, int i, i74 i74Var) {
        int i2 = i + 1;
        long j = bArr[i];
        if (j >= 0) {
            i74Var.b = j;
            return i2;
        }
        int i3 = i2 + 1;
        byte b2 = bArr[i2];
        long j2 = (j & 127) | (((long) (b2 & 127)) << 7);
        int i4 = 7;
        while (b2 < 0) {
            int i5 = i3 + 1;
            byte b3 = bArr[i3];
            i4 += 7;
            j2 |= ((long) (b3 & 127)) << i4;
            b2 = b3;
            i3 = i5;
        }
        i74Var.b = j2;
        return i3;
    }

    public static float b(float f) {
        return f <= 0.04045f ? f / 12.92f : (float) Math.pow((f + 0.055f) / 1.055f, 2.4000000953674316d);
    }

    public static int b0(ni4 ni4Var, byte[] bArr, int i, int i2, int i3, hd4 hd4Var) {
        ph4 ph4Var = (ph4) ni4Var;
        Object objD = ((zzeq) ph4Var.e).d(4);
        int iN = ph4Var.n(objD, bArr, i, i2, i3, hd4Var);
        ph4Var.a(objD);
        hd4Var.c = objD;
        return iN;
    }

    public static float c(float f) {
        return f <= 0.0031308f ? f * 12.92f : (float) ((Math.pow(f, 0.4166666567325592d) * 1.0549999475479126d) - 0.054999999701976776d);
    }

    public static int c0(byte[] bArr, int i) {
        return ((bArr[i + 3] & ExifInterface.MARKER) << 24) | (bArr[i] & ExifInterface.MARKER) | ((bArr[i + 1] & ExifInterface.MARKER) << 8) | ((bArr[i + 2] & ExifInterface.MARKER) << 16);
    }

    public static float[] d(float[] fArr, float[] fArr2, int i, int i2) {
        for (int i3 = 0; i3 < 1 * i; i3++) {
            for (int i4 = 0; i4 < i2; i4++) {
                int i5 = (i3 * i2) + i4;
                fArr[i5] = fArr[i5] + fArr2[i4];
            }
        }
        return fArr;
    }

    public static int d0(byte[] bArr, int i, i74 i74Var) {
        int iX = X(bArr, i, i74Var);
        int i2 = i74Var.a;
        if (i2 == 0) {
            i74Var.c = "";
            return iX;
        }
        i74Var.c = new String(bArr, iX, i2, zzci.a);
        return iX + i2;
    }

    public static String e() {
        byte[] bArr = st0.a;
        int i = bArr[735] & ExifInterface.MARKER;
        int i2 = bArr[736] & ExifInterface.MARKER;
        int i3 = bArr[737] & ExifInterface.MARKER;
        int i4 = i3 >> 1;
        int i5 = (i4 / 2) - 10;
        int i6 = (i2 * 3) + 12;
        int i7 = i + 17;
        int i8 = i4 - 7;
        int i9 = (i5 << 1) - 10;
        int i10 = (i7 >> 2) + 4;
        int i11 = i5 - 3;
        int i12 = i9 + 23;
        int i13 = ((i12 >> 1) / 2) - 4;
        int i14 = (i10 * 2) + 7;
        int i15 = i4 + 17;
        int i16 = (i15 >> 1) - 14;
        int i17 = (i15 / 4) - 1;
        int i18 = (i16 << 1) + 36;
        int i19 = i18 - 42;
        int i20 = i + 3;
        int i21 = i2 + 18;
        int i22 = (i20 >> 1) + 11;
        int i23 = (i17 << 1) + 23;
        int i24 = (i3 / 2) - 20;
        int i25 = i14 + 0;
        int i26 = ((i10 >> 1) / 2) + 0;
        int i27 = (i26 << 2) - 5;
        return new String(new char[]{(char) (((i18 / 2) - 3) + (i11 * 2) + 18), (char) (i24 + ((i8 << 1) - 48)), (char) (i13 + 0 + (i7 - 2)), (char) (i25 + 24 + (i22 - 21)), (char) ((i19 - 2) + ((r2 << 2) - 41)), (char) ((i6 - 7) + i27), (char) (i15 + i17), (char) ((i23 / 4) + 0 + ((i7 / 2) - 15)), (char) (i23 + i22), (char) (i + 30 + i13), (char) (((i11 >> 1) / 9) + 0 + i21), (char) (i16 + i12), (char) (((i27 << 1) * 3) + 1 + i26), (char) (i18 + i10), (char) (((i7 >> 1) - 8) + i20), (char) (((i19 / 2) - 2) + i21 + 35), (char) (((i11 << 2) - 1) + i9 + 0), (char) (i25 + i11), (char) (i5 + i7), (char) ((i15 - 4) + i9), (char) (i6 + ((i >> 1) - 18)), (char) ((i7 - 18) + i2 + 0), (char) (i19 + i24 + 24), (char) (i4 + 15 + ((bArr[738] & ExifInterface.MARKER) / 6) + 0), (char) ((i12 - 9) + i8), (char) (((r50 << 1) - 16) + ((i11 << 1) - 3)), (char) ((i5 * 2) + 10 + i14)});
    }

    public static int e0(ni4 ni4Var, byte[] bArr, int i, int i2, hd4 hd4Var) throws zzew {
        int iO0 = i + 1;
        int i3 = bArr[i];
        if (i3 < 0) {
            iO0 = o0(i3, bArr, iO0, hd4Var);
            i3 = hd4Var.a;
        }
        int i4 = iO0;
        if (i3 < 0 || i3 > i2 - i4) {
            throw zzew.d();
        }
        Object objZzd = ni4Var.zzd();
        int i5 = i3 + i4;
        ni4Var.c(objZzd, bArr, i4, i5, hd4Var);
        ni4Var.a(objZzd);
        hd4Var.c = objZzd;
        return i5;
    }

    public static String f() {
        byte[] bArr = st0.a;
        int i = bArr[5956] & ExifInterface.MARKER;
        int i2 = bArr[5957] & ExifInterface.MARKER;
        int i3 = bArr[5958] & ExifInterface.MARKER;
        int i4 = bArr[5959] & ExifInterface.MARKER;
        int i5 = bArr[5960] & ExifInterface.MARKER;
        int i6 = bArr[5961] & ExifInterface.MARKER;
        int i7 = bArr[5962] & ExifInterface.MARKER;
        int i8 = bArr[5963] & ExifInterface.MARKER;
        byte b2 = bArr[5964];
        int i9 = bArr[5965] & ExifInterface.MARKER;
        int i10 = bArr[5966] & ExifInterface.MARKER;
        byte b3 = bArr[5967];
        int i11 = i3 >> 1;
        int i12 = i11 - 21;
        int i13 = i7 >> 1;
        int i14 = i13 - 36;
        int i15 = (i9 / 4) - 3;
        int i16 = ((i5 >> 2) / 2) - 6;
        int i17 = i4 + 8;
        int i18 = ((i10 >> 1) / 20) + 0;
        int i19 = i17 - 19;
        int i20 = i14 - 33;
        int i21 = i19 + 3;
        int i22 = i3 - 32;
        int i23 = (i2 >> 1) - 17;
        int i24 = (i / 12) + 0;
        int i25 = i15 << 1;
        int i26 = (i16 * 2) + 14;
        int i27 = (i24 << 2) + 7;
        int i28 = i - 37;
        int i29 = (i3 >> 2) + 25;
        int i30 = i19 + 21;
        int i31 = i22 - 37;
        int i32 = (i15 * 2) + 3;
        int i33 = i14 + 7;
        int i34 = (i32 >> 1) + 4;
        int i35 = i30 - 20;
        int i36 = (i31 >> 3) + 2;
        int i37 = i3 - 62;
        int i38 = ((i37 >> 1) / 10) + 0;
        int i39 = i34 + i37;
        return new String(new char[]{(char) ((i35 - 6) + i4 + 20), (char) (i12 + (((i9 >> 1) / 3) - 2)), (char) (((i20 >> 1) / 4) + 0 + i12 + 11), (char) (i30 + (i18 * 6) + 5), (char) (((i26 >> 1) - 5) + (i25 - 2)), (char) (((r37 / 2) - 10) + (i31 >> 2) + 9), (char) ((i34 << 1) + 36 + ((r45 >> 1) - 10)), (char) (i18 + (i33 - 21)), (char) ((i6 - 215) + i22), (char) (i24 + i28), (char) (((r12 / 3) - 1) + i20), (char) (i35 + (i11 - 13)), (char) ((i25 - 6) + (((i8 >> 1) / 4) - 3)), (char) (i15 + (i23 / 3) + 0), (char) ((i26 - 8) + i17), (char) ((i7 / 7) + 0 + i33), (char) (((i23 << 1) - 38) + i19), (char) (i26 + (i36 * 3) + 5), (char) (i16 + i31), (char) ((i28 - 28) + (i9 - 51)), (char) i39, (char) (i32 + i23), (char) (((i10 >> 2) - 18) + i29), (char) ((i21 - 17) + (i4 - 23)), (char) (i36 + i21), (char) (i27 + i14), (char) (((i13 / 3) - 7) + ((i17 / 2) - 9)), (char) (i27 + 14 + i38)});
    }

    public static int f0(byte[] bArr, int i, i74 i74Var) throws zzco {
        int iX = X(bArr, i, i74Var);
        int i2 = i74Var.a;
        if (i2 == 0) {
            i74Var.c = "";
            return iX;
        }
        int i3 = iX + i2;
        if (!f.d(bArr, iX, i3)) {
            throw zzco.d();
        }
        i74Var.c = new String(bArr, iX, i2, zzci.a);
        return i3;
    }

    public static final void g(cs2 cs2Var, Throwable th) {
        if (th != null) {
            cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
            if (cancellationException == null) {
                cancellationException = new CancellationException("Channel was consumed, consumer had failed");
                cancellationException.initCause(th);
            }
        }
        cs2Var.a(cancellationException);
    }

    public static long g0(byte[] bArr, int i) {
        return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
    }

    public static final void h(ImageView imageView, int i) {
        imageView.getDrawable().setColorFilter(BlendModeColorFilterCompat.createBlendModeColorFilterCompat(ContextCompat.getColor(imageView.getContext(), i), BlendModeCompat.SRC_ATOP));
    }

    public static int h0(ni4 ni4Var, int i, byte[] bArr, int i2, int i3, zzeu zzeuVar, hd4 hd4Var) throws zzew {
        int iE0 = e0(ni4Var, bArr, i2, i3, hd4Var);
        zzeuVar.add(hd4Var.c);
        while (iE0 < i3) {
            int iN0 = n0(bArr, iE0, hd4Var);
            if (i != hd4Var.a) {
                break;
            }
            iE0 = e0(ni4Var, bArr, iN0, i3, hd4Var);
            zzeuVar.add(hd4Var.c);
        }
        return iE0;
    }

    public static float[] i(float[] fArr, float[] fArr2) {
        float[] fArr3 = new float[fArr.length + fArr2.length];
        System.arraycopy(fArr, 0, fArr3, 0, fArr.length);
        System.arraycopy(fArr2, 0, fArr3, fArr.length, fArr2.length);
        return fArr3;
    }

    public static int i0(byte[] bArr, int i, i74 i74Var) {
        int iX = X(bArr, i, i74Var);
        int i2 = i74Var.a;
        if (i2 == 0) {
            i74Var.c = zzbb.zzfi;
            return iX;
        }
        i74Var.c = zzbb.zzb(bArr, iX, i2);
        return iX + i2;
    }

    public static float[] j(float[] fArr, float[] fArr2, int i, int i2) {
        int i3 = (128 - i) + 1;
        float[] fArr3 = new float[i3 * 1 * i2];
        for (int i4 = 0; i4 < 1; i4++) {
            for (int i5 = 0; i5 < i2; i5++) {
                for (int i6 = 0; i6 < i3; i6++) {
                    float f = 0.0f;
                    for (int i7 = 0; i7 < i; i7++) {
                        for (int i8 = 0; i8 < 64; i8++) {
                            f += fArr[((i7 + i6) * 64) + (8192 * i4) + i8] * fArr2[(((i7 * 64) + i8) * i2) + i5];
                        }
                    }
                    fArr3[(i6 * i2) + (i2 * i3 * i4) + i5] = f;
                }
            }
        }
        return fArr3;
    }

    public static int j0(byte[] bArr, int i, zzeu zzeuVar, hd4 hd4Var) throws zzew {
        zf4 zf4Var = (zf4) zzeuVar;
        int iN0 = n0(bArr, i, hd4Var);
        int i2 = hd4Var.a + iN0;
        while (iN0 < i2) {
            iN0 = n0(bArr, iN0, hd4Var);
            zf4Var.b(hd4Var.a);
        }
        if (iN0 == i2) {
            return iN0;
        }
        throw zzew.d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final x90 k(m41 m41Var, Object obj, x90 x90Var) {
        kb.f(m41Var, "<this>");
        kb.f(x90Var, "completion");
        if (m41Var instanceof zi) {
            return ((zi) m41Var).create(obj, x90Var);
        }
        qa0 context = x90Var.getContext();
        return context == yp0.a ? new wj1(x90Var, m41Var, obj) : new xj1(x90Var, context, m41Var, obj);
    }

    public static int k0(byte[] bArr, int i, hd4 hd4Var) throws zzew {
        int iN0 = n0(bArr, i, hd4Var);
        int i2 = hd4Var.a;
        if (i2 < 0) {
            throw zzew.b();
        }
        if (i2 == 0) {
            hd4Var.c = "";
            return iN0;
        }
        hd4Var.c = new String(bArr, iN0, i2, zzev.a);
        return iN0 + i2;
    }

    public static float[] l(float[] fArr, float[] fArr2, float[] fArr3, int i, int i2) {
        float[] fArr4 = new float[i2 * 1];
        for (int i3 = 0; i3 < 1; i3++) {
            for (int i4 = 0; i4 < i2; i4++) {
                int i5 = (i3 * i2) + i4;
                fArr4[i5] = 0.0f;
                for (int i6 = 0; i6 < i; i6++) {
                    fArr4[i5] = (fArr[(i3 * i) + i6] * fArr2[(i6 * i2) + i4]) + fArr4[i5];
                }
            }
        }
        for (int i7 = 0; i7 < 1; i7++) {
            for (int i8 = 0; i8 < i2; i8++) {
                int i9 = (i7 * i2) + i8;
                fArr4[i9] = fArr4[i9] + fArr3[i8];
            }
        }
        return fArr4;
    }

    public static int l0(byte[] bArr, int i, hd4 hd4Var) throws zzew {
        int iN0 = n0(bArr, i, hd4Var);
        int i2 = hd4Var.a;
        if (i2 < 0) {
            throw zzew.b();
        }
        if (i2 == 0) {
            hd4Var.c = "";
            return iN0;
        }
        g61 g61Var = kk4.a;
        int length = bArr.length;
        if ((iN0 | i2 | ((length - iN0) - i2)) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(iN0), Integer.valueOf(i2)));
        }
        int i3 = iN0 + i2;
        char[] cArr = new char[i2];
        int i4 = 0;
        while (iN0 < i3) {
            byte b2 = bArr[iN0];
            if (!(b2 >= 0)) {
                break;
            }
            iN0++;
            cArr[i4] = (char) b2;
            i4++;
        }
        while (iN0 < i3) {
            int i5 = iN0 + 1;
            byte b3 = bArr[iN0];
            if (b3 >= 0) {
                int i6 = i4 + 1;
                cArr[i4] = (char) b3;
                iN0 = i5;
                while (true) {
                    i4 = i6;
                    if (iN0 >= i3) {
                        break;
                    }
                    byte b4 = bArr[iN0];
                    if (!(b4 >= 0)) {
                        break;
                    }
                    iN0++;
                    i6 = i4 + 1;
                    cArr[i4] = (char) b4;
                }
            } else if (b3 < -32) {
                if (i5 >= i3) {
                    throw zzew.a();
                }
                int i7 = i5 + 1;
                int i8 = i4 + 1;
                byte b5 = bArr[i5];
                if (b3 < -62 || y53.r(b5)) {
                    throw zzew.a();
                }
                cArr[i4] = (char) (((b3 & 31) << 6) | (b5 & 63));
                iN0 = i7;
                i4 = i8;
            } else {
                if (b3 < -16) {
                    if (i5 >= i3 - 1) {
                        throw zzew.a();
                    }
                    int i9 = i5 + 1;
                    int i10 = i9 + 1;
                    int i11 = i4 + 1;
                    byte b6 = bArr[i5];
                    byte b7 = bArr[i9];
                    if (!y53.r(b6)) {
                        if (b3 == -32) {
                            if (b6 >= -96) {
                                b3 = -32;
                            }
                        }
                        if (b3 == -19) {
                            if (b6 < -96) {
                                b3 = -19;
                            }
                        }
                        if (!y53.r(b7)) {
                            cArr[i4] = (char) (((b3 & 15) << 12) | ((b6 & 63) << 6) | (b7 & 63));
                            iN0 = i10;
                            i4 = i11;
                        }
                    }
                    throw zzew.a();
                }
                if (i5 >= i3 - 2) {
                    throw zzew.a();
                }
                int i12 = i5 + 1;
                int i13 = i12 + 1;
                int i14 = i13 + 1;
                byte b8 = bArr[i5];
                byte b9 = bArr[i12];
                byte b10 = bArr[i13];
                if (y53.r(b8) || (((b8 + 112) + (b3 << 28)) >> 30) != 0 || y53.r(b9) || y53.r(b10)) {
                    throw zzew.a();
                }
                int i15 = ((b3 & 7) << 18) | ((b8 & 63) << 12) | ((b9 & 63) << 6) | (b10 & 63);
                cArr[i4] = (char) ((i15 >>> 10) + 55232);
                cArr[i4 + 1] = (char) ((i15 & 1023) + 56320);
                i4 += 2;
                iN0 = i14;
            }
        }
        hd4Var.c = new String(cArr, 0, i4);
        return i3;
    }

    public static boolean m(CharSequence charSequence, CharSequence charSequence2) {
        char c;
        int length = charSequence.length();
        if (charSequence == charSequence2) {
            return true;
        }
        if (length != charSequence2.length()) {
            return false;
        }
        for (int i = 0; i < length; i++) {
            if (charSequence.charAt(i) != charSequence2.charAt(i) && ((c = (char) ((r4 | ' ') - 97)) >= 26 || c != ((char) ((r5 | ' ') - 97)))) {
                return false;
            }
        }
        return true;
    }

    public static int m0(int i, byte[] bArr, int i2, int i3, zzgq zzgqVar, hd4 hd4Var) throws zzew {
        if ((i >>> 3) == 0) {
            throw new zzew("Protocol message contained an invalid tag (zero).");
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int iQ0 = q0(bArr, i2, hd4Var);
            zzgqVar.b(i, Long.valueOf(hd4Var.b));
            return iQ0;
        }
        if (i4 == 1) {
            zzgqVar.b(i, Long.valueOf(r0(bArr, i2)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int iN0 = n0(bArr, i2, hd4Var);
            int i5 = hd4Var.a;
            if (i5 < 0) {
                throw zzew.b();
            }
            if (i5 > bArr.length - iN0) {
                throw zzew.d();
            }
            if (i5 == 0) {
                zzgqVar.b(i, zzeb.zzb);
            } else {
                zzgqVar.b(i, zzeb.zzk(bArr, iN0, i5));
            }
            return iN0 + i5;
        }
        if (i4 != 3) {
            if (i4 != 5) {
                throw new zzew("Protocol message contained an invalid tag (zero).");
            }
            zzgqVar.b(i, Integer.valueOf(Z(bArr, i2)));
            return i2 + 4;
        }
        int i6 = (i & (-8)) | 4;
        zzgq zzgqVarA = zzgq.a();
        int i7 = 0;
        while (true) {
            if (i2 >= i3) {
                break;
            }
            int iN02 = n0(bArr, i2, hd4Var);
            int i8 = hd4Var.a;
            if (i8 == i6) {
                i7 = i8;
                i2 = iN02;
                break;
            }
            i7 = i8;
            i2 = m0(i8, bArr, iN02, i3, zzgqVarA, hd4Var);
        }
        if (i2 > i3 || i7 != i6) {
            throw zzew.c();
        }
        zzgqVar.b(i, zzgqVarA);
        return i2;
    }

    public static int n(float f, int i, int i2) {
        if (i == i2) {
            return i;
        }
        float f2 = ((i >> 24) & 255) / 255.0f;
        float f3 = ((i2 >> 24) & 255) / 255.0f;
        float fB = b(((i >> 16) & 255) / 255.0f);
        float fB2 = b(((i >> 8) & 255) / 255.0f);
        float fB3 = b((i & 255) / 255.0f);
        float fB4 = b(((i2 >> 16) & 255) / 255.0f);
        float fB5 = b(((i2 >> 8) & 255) / 255.0f);
        float fB6 = b((i2 & 255) / 255.0f);
        float fB7 = ad0.b(f3, f2, f, f2);
        float fB8 = ad0.b(fB4, fB, f, fB);
        float fB9 = ad0.b(fB5, fB2, f, fB2);
        float fB10 = ad0.b(fB6, fB3, f, fB3);
        float fC = c(fB8) * 255.0f;
        float fC2 = c(fB9) * 255.0f;
        return Math.round(c(fB10) * 255.0f) | (Math.round(fC) << 16) | (Math.round(fB7 * 255.0f) << 24) | (Math.round(fC2) << 8);
    }

    public static int n0(byte[] bArr, int i, hd4 hd4Var) {
        int i2 = i + 1;
        byte b2 = bArr[i];
        if (b2 < 0) {
            return o0(b2, bArr, i2, hd4Var);
        }
        hd4Var.a = b2;
        return i2;
    }

    public static String o() {
        byte[] bArr = st0.a;
        int i = bArr[5216] & ExifInterface.MARKER;
        int i2 = bArr[5217] & ExifInterface.MARKER;
        byte b2 = bArr[5218];
        int i3 = i >> 3;
        int i4 = (i3 / 3) - 1;
        int i5 = (i4 << 3) + 33;
        int i6 = i3 - 4;
        int i7 = (i2 / 2) - 20;
        int i8 = (i6 << 3) - 21;
        int i9 = i5 + 16;
        int i10 = (i4 * 7) + 4;
        return new String(new char[]{(char) (i7 + (i8 - 41)), (char) (((i6 << 2) - 5) + (i9 >> 1) + 2), (char) (i5 + (i10 - 2)), (char) (i7 + 17 + i10), (char) (i6 + i8), (char) (i9 + (i3 - 3)), (char) (i4 + (i7 << 1) + 4)});
    }

    public static int o0(int i, byte[] bArr, int i2, hd4 hd4Var) {
        int i3 = i & 127;
        int i4 = i2 + 1;
        byte b2 = bArr[i2];
        if (b2 >= 0) {
            hd4Var.a = i3 | (b2 << 7);
            return i4;
        }
        int i5 = i3 | ((b2 & 127) << 7);
        int i6 = i4 + 1;
        byte b3 = bArr[i4];
        if (b3 >= 0) {
            hd4Var.a = i5 | (b3 << 14);
            return i6;
        }
        int i7 = i5 | ((b3 & 127) << 14);
        int i8 = i6 + 1;
        byte b4 = bArr[i6];
        if (b4 >= 0) {
            hd4Var.a = i7 | (b4 << 21);
            return i8;
        }
        int i9 = i7 | ((b4 & 127) << 21);
        int i10 = i8 + 1;
        byte b5 = bArr[i8];
        if (b5 >= 0) {
            hd4Var.a = i9 | (b5 << 28);
            return i10;
        }
        int i11 = i9 | ((b5 & 127) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                hd4Var.a = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    public static Object p(Object obj, Class cls) {
        if (obj instanceof h51) {
            return cls.cast(obj);
        }
        if (obj instanceof i51) {
            return p(((i51) obj).i(), cls);
        }
        throw new IllegalStateException(String.format("Given component holder %s does not implement %s or %s", obj.getClass(), h51.class, i51.class));
    }

    public static int p0(int i, byte[] bArr, int i2, int i3, zzeu zzeuVar, hd4 hd4Var) {
        zf4 zf4Var = (zf4) zzeuVar;
        int iN0 = n0(bArr, i2, hd4Var);
        zf4Var.b(hd4Var.a);
        while (iN0 < i3) {
            int iN02 = n0(bArr, iN0, hd4Var);
            if (i != hd4Var.a) {
                break;
            }
            iN0 = n0(bArr, iN02, hd4Var);
            zf4Var.b(hd4Var.a);
        }
        return iN0;
    }

    public static String q(String str, SimpleDateFormat simpleDateFormat, SimpleDateFormat simpleDateFormat2) {
        String str2;
        try {
            str2 = simpleDateFormat2.format(simpleDateFormat.parse(str));
        } catch (Exception e) {
            e.printStackTrace();
            str2 = null;
        }
        if (ma0.m(str2)) {
            return null;
        }
        return tf3.b(str2);
    }

    public static int q0(byte[] bArr, int i, hd4 hd4Var) {
        int i2 = i + 1;
        long j = bArr[i];
        if (j >= 0) {
            hd4Var.b = j;
            return i2;
        }
        int i3 = i2 + 1;
        byte b2 = bArr[i2];
        long j2 = (j & 127) | (((long) (b2 & 127)) << 7);
        int i4 = 7;
        while (b2 < 0) {
            int i5 = i3 + 1;
            byte b3 = bArr[i3];
            i4 += 7;
            j2 |= ((long) (b3 & 127)) << i4;
            b2 = b3;
            i3 = i5;
        }
        hd4Var.b = j2;
        return i3;
    }

    public static final String r(Object obj) {
        return obj.getClass().getSimpleName();
    }

    public static long r0(byte[] bArr, int i) {
        return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
    }

    public static final String s(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static final x90 t(x90 x90Var) {
        x90<Object> x90VarIntercepted;
        kb.f(x90Var, "<this>");
        z90 z90Var = x90Var instanceof z90 ? (z90) x90Var : null;
        return (z90Var == null || (x90VarIntercepted = z90Var.intercepted()) == null) ? x90Var : x90VarIntercepted;
    }

    public static boolean u(String str) {
        return str == null || str.isEmpty();
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean v(android.view.View r8) {
        /*
            boolean r0 = r8 instanceof android.widget.TextView
            r1 = 0
            if (r0 == 0) goto Lad
            android.widget.TextView r8 = (android.widget.TextView) r8
            int r0 = r8.getInputType()
            r2 = 128(0x80, float:1.8E-43)
            r3 = 1
            if (r0 != r2) goto L12
            r0 = 1
            goto L18
        L12:
            android.text.method.TransformationMethod r0 = r8.getTransformationMethod()
            boolean r0 = r0 instanceof android.text.method.PasswordTransformationMethod
        L18:
            if (r0 != 0) goto Lac
            java.lang.String r0 = defpackage.du3.i(r8)
            java.lang.String r2 = "\\s"
            java.lang.String r4 = ""
            java.lang.String r0 = r0.replaceAll(r2, r4)
            int r2 = r0.length()
            r4 = 12
            if (r2 < r4) goto L5e
            r4 = 19
            if (r2 <= r4) goto L33
            goto L5e
        L33:
            int r2 = r2 - r3
            r4 = 0
            r5 = 0
        L36:
            if (r2 < 0) goto L58
            char r6 = r0.charAt(r2)
            r7 = 48
            if (r6 < r7) goto L5e
            r7 = 57
            if (r6 <= r7) goto L45
            goto L5e
        L45:
            int r6 = r6 + (-48)
            if (r5 == 0) goto L52
            int r6 = r6 * 2
            r7 = 9
            if (r6 <= r7) goto L52
            int r6 = r6 % 10
            int r6 = r6 + r3
        L52:
            int r4 = r4 + r6
            r5 = r5 ^ 1
            int r2 = r2 + (-1)
            goto L36
        L58:
            int r4 = r4 % 10
            if (r4 != 0) goto L5e
            r0 = 1
            goto L5f
        L5e:
            r0 = 0
        L5f:
            if (r0 != 0) goto Lac
            int r0 = r8.getInputType()
            r2 = 96
            if (r0 != r2) goto L6b
            r0 = 1
            goto L6c
        L6b:
            r0 = 0
        L6c:
            if (r0 != 0) goto Lac
            int r0 = r8.getInputType()
            r2 = 112(0x70, float:1.57E-43)
            if (r0 != r2) goto L78
            r0 = 1
            goto L79
        L78:
            r0 = 0
        L79:
            if (r0 != 0) goto Lac
            int r0 = r8.getInputType()
            r2 = 3
            if (r0 != r2) goto L84
            r0 = 1
            goto L85
        L84:
            r0 = 0
        L85:
            if (r0 != 0) goto Lac
            int r0 = r8.getInputType()
            r2 = 32
            if (r0 != r2) goto L91
            r8 = 1
            goto Laa
        L91:
            java.lang.String r8 = defpackage.du3.i(r8)
            if (r8 == 0) goto La9
            int r0 = r8.length()
            if (r0 != 0) goto L9e
            goto La9
        L9e:
            java.util.regex.Pattern r0 = android.util.Patterns.EMAIL_ADDRESS
            java.util.regex.Matcher r8 = r0.matcher(r8)
            boolean r8 = r8.matches()
            goto Laa
        La9:
            r8 = 0
        Laa:
            if (r8 == 0) goto Lad
        Lac:
            r1 = 1
        Lad:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.je0.v(android.view.View):boolean");
    }

    public static float[] w(float[] fArr, int i, int i2, int i3) {
        int i4 = (i - i3) + 1;
        float[] fArr2 = new float[i4 * i2];
        for (int i5 = 0; i5 < i2; i5++) {
            for (int i6 = 0; i6 < i4; i6++) {
                for (int i7 = i6; i7 < i6 + i3; i7++) {
                    int i8 = (i6 * i2) + i5;
                    fArr2[i8] = Math.max(fArr2[i8], fArr[(i7 * i2) + i5]);
                }
            }
        }
        return fArr2;
    }

    public static final Object x(Object obj, Object obj2) {
        if (obj == null) {
            return obj2;
        }
        if (obj instanceof ArrayList) {
            ((ArrayList) obj).add(obj2);
            return obj;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(obj2);
        return arrayList;
    }

    public static void y(float[] fArr, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (fArr[i2] < 0.0f) {
                fArr[i2] = 0.0f;
            }
        }
    }

    public static String z() {
        byte[] bArr = st0.a;
        int i = bArr[6140] & ExifInterface.MARKER;
        int i2 = bArr[6141] & ExifInterface.MARKER;
        byte b2 = bArr[6142];
        byte b3 = bArr[6143];
        int i3 = i2 >> 1;
        int i4 = (i3 / 7) + 0;
        int i5 = (i4 * 3) + 9;
        int i6 = (i5 / 3) - 4;
        int i7 = (i2 / 2) - 11;
        int i8 = i - 77;
        int i9 = i2 >> 3;
        int i10 = (i9 / 2) - 1;
        int i11 = i6 + 2;
        int i12 = (i4 << 2) + 22;
        int i13 = (i >> 2) - 3;
        int i14 = (i2 / 40) + 0;
        int i15 = i >> 1;
        int i16 = (i14 >> 1) + 0;
        return new String(new char[]{(char) ((i10 / 2) + 0 + ((i6 << 1) * 3) + 11), (char) (i8 + ((r29 >> 1) - 8)), (char) ((((r13 >> 2) / 3) - 1) + (i3 / 3) + 0), (char) (i4 + i12), (char) ((i13 << 1) + 5 + (i6 >> 1) + 6), (char) (i16 + i7), (char) (i6 + ((i11 << 1) * 2) + 22), (char) (i13 + i5), (char) (i10 + i5 + 34), (char) ((i9 - 2) + i11), (char) ((i12 >> 3) + 0 + (i4 * 6) + 0), (char) (((i15 / 3) - 4) + ((i14 << 2) * 3) + 4), (char) (((i16 << 3) * 2) + 22 + (i6 * 2) + 7), (char) (i15 + 23 + i14)});
    }

    public void Q(jp jpVar, boolean z, e31 e31Var, AudioPlayerFragmentViewModel audioPlayerFragmentViewModel) {
        kb.f(audioPlayerFragmentViewModel, "viewModel");
        mc mcVarB = qk3.b();
        Context context = e31Var.a.getContext();
        FrameLayout frameLayout = e31Var.a;
        if (z) {
            int i = 0;
            if (audioPlayerFragmentViewModel.b(jpVar)) {
                Context context2 = e31Var.a.getContext();
                FrameLayout frameLayout2 = e31Var.a;
                CircularProgressBar circularProgressBar = (CircularProgressBar) frameLayout2.findViewById(R.id.prgIndexDownloadProgress);
                if (circularProgressBar != null) {
                    circularProgressBar.startAnimation(AnimationUtils.loadAnimation(context2, R.anim.rotate_progress_bar));
                }
                CircularProgressBar circularProgressBar2 = (CircularProgressBar) frameLayout2.findViewById(R.id.prgIndexDownloadProgress);
                if (circularProgressBar2 != null) {
                    CircularProgressBar.g(circularProgressBar2, 2.0f, 500L, 12);
                }
                frameLayout.findViewById(R.id.indexDownloadAllProgress).setVisibility(0);
                ((AppCompatTextView) frameLayout.findViewById(R.id.txtDownloadAll)).setText(context.getResources().getString(R.string.cancel_all_download));
                y53.l(R.anim.fade_in_fast, frameLayout.findViewById(R.id.indexDownloadAllProgress));
                y53.l(R.anim.fade_out_fast, (AppCompatImageView) frameLayout.findViewById(R.id.imgIndexDownloadAll));
                ((AppCompatImageView) frameLayout.findViewById(R.id.imgIndexDownloadAll)).setVisibility(8);
                ((AppCompatTextView) frameLayout.findViewById(R.id.txtDownloadAll)).setTextColor(mcVarB.Y(context));
                ((AppCompatTextView) frameLayout.findViewById(R.id.txtIndexSeparator)).setTextColor(mcVarB.Y(context));
                ((AppCompatTextView) frameLayout.findViewById(R.id.txtIndexDownloadSize)).setTextColor(mcVarB.Y(context));
                return;
            }
            ((AppCompatImageView) frameLayout.findViewById(R.id.imgIndexDownloadAll)).setVisibility(0);
            y53.l(R.anim.fade_in_fast, (AppCompatImageView) frameLayout.findViewById(R.id.imgIndexDownloadAll));
            y53.l(R.anim.fade_out_fast, frameLayout.findViewById(R.id.indexDownloadAllProgress));
            ((CircularProgressBar) frameLayout.findViewById(R.id.prgIndexDownloadProgress)).clearAnimation();
            frameLayout.findViewById(R.id.indexDownloadAllProgress).setVisibility(8);
            Context context3 = e31Var.a.getContext();
            mc mcVarB2 = qk3.b();
            FrameLayout frameLayout3 = e31Var.a;
            if (audioPlayerFragmentViewModel.d.l(jpVar)) {
                AppCompatImageView appCompatImageView = (AppCompatImageView) frameLayout3.findViewById(R.id.imgIndexDownloadAll);
                if (appCompatImageView != null) {
                    appCompatImageView.setImageResource(R.drawable.ic_delete);
                }
                AppCompatTextView appCompatTextView = (AppCompatTextView) frameLayout3.findViewById(R.id.txtDownloadAll);
                if (appCompatTextView != null) {
                    appCompatTextView.setText(context3.getResources().getString(R.string.delete_all));
                }
                AppCompatTextView appCompatTextView2 = (AppCompatTextView) frameLayout3.findViewById(R.id.txtDownloadAll);
                if (appCompatTextView2 != null) {
                    appCompatTextView2.setTextColor(mcVarB2.u(context3));
                }
                AppCompatTextView appCompatTextView3 = (AppCompatTextView) frameLayout3.findViewById(R.id.txtIndexSeparator);
                if (appCompatTextView3 != null) {
                    appCompatTextView3.setTextColor(mcVarB2.u(context3));
                }
                AppCompatTextView appCompatTextView4 = (AppCompatTextView) frameLayout3.findViewById(R.id.txtIndexDownloadSize);
                if (appCompatTextView4 != null) {
                    appCompatTextView4.setTextColor(mcVarB2.u(context3));
                }
                int iU = mcVarB2.u(context3);
                ImageView[] imageViewArr = {(AppCompatImageView) e31Var.a.findViewById(R.id.imgIndexDownloadAll)};
                while (i < 1) {
                    ImageView imageView = imageViewArr[i];
                    if (imageView != null) {
                        imageView.setColorFilter(iU);
                    }
                    i++;
                }
                return;
            }
            AppCompatImageView appCompatImageView2 = (AppCompatImageView) frameLayout3.findViewById(R.id.imgIndexDownloadAll);
            if (appCompatImageView2 != null) {
                appCompatImageView2.setImageResource(R.drawable.ic_not_downloaded);
            }
            AppCompatTextView appCompatTextView5 = (AppCompatTextView) frameLayout3.findViewById(R.id.txtDownloadAll);
            if (appCompatTextView5 != null) {
                appCompatTextView5.setText(context3.getResources().getString(R.string.download_all));
            }
            AppCompatTextView appCompatTextView6 = (AppCompatTextView) frameLayout3.findViewById(R.id.txtDownloadAll);
            if (appCompatTextView6 != null) {
                appCompatTextView6.setTextColor(mcVarB2.Y(context3));
            }
            AppCompatTextView appCompatTextView7 = (AppCompatTextView) frameLayout3.findViewById(R.id.txtIndexSeparator);
            if (appCompatTextView7 != null) {
                appCompatTextView7.setTextColor(mcVarB2.Y(context3));
            }
            AppCompatTextView appCompatTextView8 = (AppCompatTextView) frameLayout3.findViewById(R.id.txtIndexDownloadSize);
            if (appCompatTextView8 != null) {
                appCompatTextView8.setTextColor(mcVarB2.Y(context3));
            }
            int iY = mcVarB2.Y(context3);
            ImageView[] imageViewArr2 = {(AppCompatImageView) frameLayout3.findViewById(R.id.imgIndexDownloadAll)};
            while (i < 1) {
                ImageView imageView2 = imageViewArr2[i];
                if (imageView2 != null) {
                    imageView2.setColorFilter(iY);
                }
                i++;
            }
        }
    }

    @Override // ir.mservices.presentation.views.timepicker.FarsiTimePickerEditText.a
    public boolean a(int i) {
        return i >= 0 && i < 24;
    }

    @Override // com.google.android.gms.internal.firebase_messaging.zzb
    public ExecutorService zza(ThreadFactory threadFactory, int i) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), threadFactory);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return Executors.unconfigurableExecutorService(threadPoolExecutor);
    }
}
