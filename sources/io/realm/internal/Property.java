package io.realm.internal;

import androidx.renderscript.ScriptIntrinsicBLAS;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import defpackage.j72;
import io.realm.RealmFieldType;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public class Property implements j72 {
    public static final long b = nativeGetFinalizerPtr();
    public long a;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[RealmFieldType.values().length];
            a = iArr;
            try {
                iArr[RealmFieldType.OBJECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[RealmFieldType.LIST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[RealmFieldType.LINKING_OBJECTS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[RealmFieldType.INTEGER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[RealmFieldType.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[RealmFieldType.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[RealmFieldType.BINARY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[RealmFieldType.DATE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[RealmFieldType.FLOAT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[RealmFieldType.DOUBLE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[RealmFieldType.INTEGER_LIST.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[RealmFieldType.BOOLEAN_LIST.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[RealmFieldType.STRING_LIST.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                a[RealmFieldType.BINARY_LIST.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                a[RealmFieldType.DATE_LIST.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                a[RealmFieldType.FLOAT_LIST.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                a[RealmFieldType.DOUBLE_LIST.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    public Property(long j) {
        this.a = j;
        b.b.a(this);
    }

    public static int a(RealmFieldType realmFieldType, boolean z) {
        int i = 1;
        switch (a.a[realmFieldType.ordinal()]) {
            case 1:
                return 71;
            case 2:
                return TsExtractor.TS_STREAM_TYPE_E_AC3;
            case 3:
                return 136;
            case 4:
                i = 0;
                break;
            case 5:
                break;
            case 6:
                i = 2;
                break;
            case 7:
                i = 3;
                break;
            case 8:
                i = 4;
                break;
            case 9:
                i = 5;
                break;
            case 10:
                i = 6;
                break;
            case 11:
                i = 128;
                break;
            case 12:
                i = TsExtractor.TS_STREAM_TYPE_AC3;
                break;
            case 13:
                i = TsExtractor.TS_STREAM_TYPE_HDMV_DTS;
                break;
            case 14:
                i = ScriptIntrinsicBLAS.NON_UNIT;
                break;
            case 15:
                i = ScriptIntrinsicBLAS.UNIT;
                break;
            case 16:
                i = 133;
                break;
            case 17:
                i = TsExtractor.TS_STREAM_TYPE_SPLICE_INFO;
                break;
            default:
                throw new IllegalArgumentException(String.format(Locale.US, "Unsupported filed type: '%s'.", realmFieldType.name()));
        }
        return i | (z ? 0 : 64);
    }

    public static native long nativeCreateComputedLinkProperty(String str, String str2, String str3);

    public static native long nativeCreatePersistedLinkProperty(String str, int i, String str2);

    public static native long nativeCreatePersistedProperty(String str, int i, boolean z, boolean z2);

    private static native long nativeGetColumnIndex(long j);

    private static native long nativeGetFinalizerPtr();

    private static native String nativeGetLinkedObjectName(long j);

    private static native int nativeGetType(long j);

    public final long b() {
        return nativeGetColumnIndex(this.a);
    }

    public final String c() {
        return nativeGetLinkedObjectName(this.a);
    }

    public final RealmFieldType d() {
        int iNativeGetType = nativeGetType(this.a);
        int i = iNativeGetType & (-65);
        switch (i) {
            case 0:
                return RealmFieldType.INTEGER;
            case 1:
                return RealmFieldType.BOOLEAN;
            case 2:
                return RealmFieldType.STRING;
            case 3:
                return RealmFieldType.BINARY;
            case 4:
                return RealmFieldType.DATE;
            case 5:
                return RealmFieldType.FLOAT;
            case 6:
                return RealmFieldType.DOUBLE;
            case 7:
                return RealmFieldType.OBJECT;
            default:
                switch (i) {
                    case 128:
                        return RealmFieldType.INTEGER_LIST;
                    case TsExtractor.TS_STREAM_TYPE_AC3 /* 129 */:
                        return RealmFieldType.BOOLEAN_LIST;
                    case TsExtractor.TS_STREAM_TYPE_HDMV_DTS /* 130 */:
                        return RealmFieldType.STRING_LIST;
                    case ScriptIntrinsicBLAS.NON_UNIT /* 131 */:
                        return RealmFieldType.BINARY_LIST;
                    case ScriptIntrinsicBLAS.UNIT /* 132 */:
                        return RealmFieldType.DATE_LIST;
                    case 133:
                        return RealmFieldType.FLOAT_LIST;
                    case TsExtractor.TS_STREAM_TYPE_SPLICE_INFO /* 134 */:
                        return RealmFieldType.DOUBLE_LIST;
                    case TsExtractor.TS_STREAM_TYPE_E_AC3 /* 135 */:
                        return RealmFieldType.LIST;
                    case 136:
                        return RealmFieldType.LINKING_OBJECTS;
                    default:
                        throw new IllegalArgumentException(String.format(Locale.US, "Unsupported property type: '%d'", Integer.valueOf(iNativeGetType)));
                }
        }
    }

    @Override // defpackage.j72
    public final long getNativeFinalizerPtr() {
        return b;
    }

    @Override // defpackage.j72
    public final long getNativePtr() {
        return this.a;
    }
}
