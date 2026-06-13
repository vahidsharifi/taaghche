package defpackage;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.airbnb.lottie.parser.moshi.a;
import defpackage.it;
import ir.mservices.mybook.R;
import java.nio.ByteBuffer;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class g61 implements ix2, ct3 {
    public static final g61 a = new g61();
    public static final int[] b = {R.attr.animAlphaStart, R.attr.animDuration, R.attr.collapseIndicator, R.attr.ellipsize, R.attr.expandCollapseMaskId, R.attr.expandCollapseToggleId, R.attr.expandIndicator, R.attr.expandToggleOnTextClick, R.attr.expandToggleType, R.attr.expandableTextId, R.attr.maxCollapsedLines};
    public static final int[] c = {R.attr.overlaySrc, R.attr.src};
    public static final int[] d = {android.R.attr.textAppearance, android.R.attr.gravity, R.attr.ttlm_arrowRatio, R.attr.ttlm_backgroundColor, R.attr.ttlm_cornerRadius, R.attr.ttlm_elevation, R.attr.ttlm_font, R.attr.ttlm_overlayStyle, R.attr.ttlm_padding, R.attr.ttlm_strokeColor, R.attr.ttlm_strokeWeight};
    public static final int[] e = {android.R.attr.layout_margin, android.R.attr.color, android.R.attr.alpha, R.attr.ttlm_duration, R.attr.ttlm_repeatCount};
    public static final vp4 f = new vp4();
    public static final wp4 g = new wp4();

    public static String b(Object obj) {
        if (obj == null) {
            return null;
        }
        if ((obj instanceof JSONArray) || (obj instanceof JSONObject)) {
            return obj.toString();
        }
        try {
            return obj instanceof Collection ? new JSONArray((Collection) obj).toString() : obj instanceof Map ? new JSONObject((Map) obj).toString() : obj.toString();
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // defpackage.ix2
    @Nullable
    public xw2 a(@NonNull xw2 xw2Var, @NonNull sc2 sc2Var) {
        byte[] bArrArray;
        ByteBuffer byteBufferAsReadOnlyBuffer = ((f61) xw2Var.get()).a.a.a.getData().asReadOnlyBuffer();
        AtomicReference<byte[]> atomicReference = it.a;
        it.b bVar = (byteBufferAsReadOnlyBuffer.isReadOnly() || !byteBufferAsReadOnlyBuffer.hasArray()) ? null : new it.b(byteBufferAsReadOnlyBuffer.array(), byteBufferAsReadOnlyBuffer.arrayOffset(), byteBufferAsReadOnlyBuffer.limit());
        if (bVar != null && bVar.a == 0 && bVar.b == bVar.c.length) {
            bArrArray = byteBufferAsReadOnlyBuffer.array();
        } else {
            ByteBuffer byteBufferAsReadOnlyBuffer2 = byteBufferAsReadOnlyBuffer.asReadOnlyBuffer();
            byte[] bArr = new byte[byteBufferAsReadOnlyBuffer2.limit()];
            byteBufferAsReadOnlyBuffer2.position(0);
            byteBufferAsReadOnlyBuffer2.get(bArr);
            bArrArray = bArr;
        }
        return new lt(bArrArray);
    }

    @Override // defpackage.ct3
    public Object c(a aVar, float f2) {
        return qn1.b(aVar, f2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean d(byte[] bArr, int i, int i2) {
        int iA;
        while (i < i2 && bArr[i] >= 0) {
            i++;
        }
        if (i >= i2) {
            iA = 0;
        } else {
            while (i < i2) {
                int i3 = i + 1;
                iA = bArr[i];
                if (iA < 0) {
                    if (iA >= -32) {
                        if (iA >= -16) {
                            if (i3 < i2 - 2) {
                                int i4 = i3 + 1;
                                int i5 = bArr[i3];
                                if (i5 <= -65) {
                                    if ((((i5 + 112) + (iA << 28)) >> 30) == 0) {
                                        int i6 = i4 + 1;
                                        if (bArr[i4] <= -65) {
                                            i3 = i6 + 1;
                                            if (bArr[i6] > -65) {
                                            }
                                        }
                                    }
                                }
                                iA = -1;
                                break;
                            }
                            iA = kk4.a(bArr, i3, i2);
                            break;
                        }
                        if (i3 < i2 - 1) {
                            int i7 = i3 + 1;
                            char c2 = bArr[i3];
                            if (c2 <= -65 && ((iA != -32 || c2 >= -96) && (iA != -19 || c2 < -96))) {
                                i = i7 + 1;
                                if (bArr[i7] > -65) {
                                }
                            }
                            iA = -1;
                            break;
                        }
                        iA = kk4.a(bArr, i3, i2);
                        break;
                    }
                    if (i3 < i2) {
                        if (iA >= -62) {
                            i = i3 + 1;
                            if (bArr[i3] > -65) {
                            }
                        }
                        iA = -1;
                        break;
                    }
                    break;
                }
                i = i3;
            }
            iA = 0;
        }
        return iA == 0;
    }
}
