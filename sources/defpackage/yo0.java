package defpackage;

import io.realm.RealmFieldType;
import io.realm.internal.OsList;
import io.realm.internal.OsObjectStore;
import java.util.Arrays;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class yo0 extends lr2 implements nr2 {
    public final vl2<yo0> a;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[RealmFieldType.values().length];
            a = iArr;
            try {
                iArr[RealmFieldType.BOOLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[RealmFieldType.INTEGER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[RealmFieldType.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[RealmFieldType.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[RealmFieldType.STRING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[RealmFieldType.BINARY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[RealmFieldType.DATE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[RealmFieldType.OBJECT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[RealmFieldType.LIST.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[RealmFieldType.LINKING_OBJECTS.ordinal()] = 10;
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

    public yo0(io.realm.a aVar, qz2 qz2Var) {
        vl2<yo0> vl2Var = new vl2<>(this);
        this.a = vl2Var;
        vl2Var.e = aVar;
        vl2Var.c = qz2Var;
        vl2Var.c();
    }

    public final void E(String str, int i) {
        this.a.e.b();
        d(str);
        this.a.c.y(this.a.c.getColumnIndex(str), i);
    }

    public final void I(String str, long j) {
        this.a.e.b();
        d(str);
        this.a.c.y(this.a.c.getColumnIndex(str), j);
    }

    public final void N(String str, String str2) {
        this.a.e.b();
        d(str);
        this.a.c.b(this.a.c.getColumnIndex(str), str2);
    }

    @Override // defpackage.nr2
    public final void a() {
    }

    @Override // defpackage.nr2
    public final vl2 b() {
        return this.a;
    }

    public final void c(String str, long j, RealmFieldType realmFieldType) {
        RealmFieldType realmFieldTypeR0 = this.a.c.R0(j);
        if (realmFieldTypeR0 != realmFieldType) {
            RealmFieldType realmFieldType2 = RealmFieldType.INTEGER;
            String str2 = "n";
            String str3 = (realmFieldType == realmFieldType2 || realmFieldType == RealmFieldType.OBJECT) ? "n" : "";
            if (realmFieldTypeR0 != realmFieldType2 && realmFieldTypeR0 != RealmFieldType.OBJECT) {
                str2 = "";
            }
            throw new IllegalArgumentException(String.format(Locale.US, "'%s' is not a%s '%s', but a%s '%s'.", str, str3, realmFieldType, str2, realmFieldTypeR0));
        }
    }

    public final void d(String str) {
        xr2 xr2VarI = this.a.e.I();
        this.a.e.b();
        or2 or2VarE = xr2VarI.e(this.a.c.d().g());
        if (OsObjectStore.c(or2VarE.b.d, or2VarE.h()) != null) {
            String strC = OsObjectStore.c(or2VarE.b.d, or2VarE.h());
            if (strC != null) {
                if (strC.equals(str)) {
                    throw new IllegalArgumentException(String.format(Locale.US, "Primary key field '%s' cannot be changed after object was created.", str));
                }
            } else {
                throw new IllegalStateException(or2VarE.h() + " doesn't have a primary key.");
            }
        }
    }

    public final boolean equals(Object obj) {
        this.a.e.b();
        if (this == obj) {
            return true;
        }
        if (obj == null || yo0.class != obj.getClass()) {
            return false;
        }
        yo0 yo0Var = (yo0) obj;
        String str = this.a.e.b.c;
        String str2 = yo0Var.a.e.b.c;
        if (str == null ? str2 != null : !str.equals(str2)) {
            return false;
        }
        String strM = this.a.c.d().m();
        String strM2 = yo0Var.a.c.d().m();
        if (strM == null ? strM2 == null : strM.equals(strM2)) {
            return this.a.c.a() == yo0Var.a.c.a();
        }
        return false;
    }

    public final Date g() {
        this.a.e.b();
        long columnIndex = this.a.c.getColumnIndex(jp.COL_LAST_OPEN_DATE);
        c(jp.COL_LAST_OPEN_DATE, columnIndex, RealmFieldType.DATE);
        if (this.a.c.V(columnIndex)) {
            return null;
        }
        return this.a.c.R(columnIndex);
    }

    public final int h(String str) {
        this.a.e.b();
        long columnIndex = this.a.c.getColumnIndex(str);
        try {
            return (int) this.a.c.j(columnIndex);
        } catch (IllegalArgumentException e) {
            c(str, columnIndex, RealmFieldType.INTEGER);
            throw e;
        }
    }

    public final int hashCode() {
        this.a.e.b();
        vl2<yo0> vl2Var = this.a;
        String str = vl2Var.e.b.c;
        String strM = vl2Var.c.d().m();
        long jA = this.a.c.a();
        return ((((527 + (str != null ? str.hashCode() : 0)) * 31) + (strM != null ? strM.hashCode() : 0)) * 31) + ((int) ((jA >>> 32) ^ jA));
    }

    public final fr2<yo0> i(String str) {
        this.a.e.b();
        long columnIndex = this.a.c.getColumnIndex(str);
        try {
            OsList osListX = this.a.c.x(columnIndex);
            return new fr2<>(osListX.b.g(), osListX, this.a.e);
        } catch (IllegalArgumentException e) {
            c(str, columnIndex, RealmFieldType.LIST);
            throw e;
        }
    }

    public final yo0 j(String str) {
        this.a.e.b();
        long columnIndex = this.a.c.getColumnIndex(str);
        c(str, columnIndex, RealmFieldType.OBJECT);
        if (this.a.c.n0(columnIndex)) {
            return null;
        }
        return new yo0(this.a.e, this.a.c.d().l(columnIndex).f(this.a.c.E0(columnIndex)));
    }

    public final String l(String str) {
        this.a.e.b();
        long columnIndex = this.a.c.getColumnIndex(str);
        try {
            return this.a.c.H0(columnIndex);
        } catch (IllegalArgumentException e) {
            c(str, columnIndex, RealmFieldType.STRING);
            throw e;
        }
    }

    public final String toString() {
        this.a.e.b();
        if (!this.a.c.I()) {
            return "Invalid object";
        }
        StringBuilder sb = new StringBuilder(th3.a(this.a.c.d().g(), " = dynamic["));
        this.a.e.b();
        int columnCount = (int) this.a.c.getColumnCount();
        String[] strArr = new String[columnCount];
        for (int i = 0; i < columnCount; i++) {
            strArr[i] = this.a.c.X(i);
        }
        for (int i2 = 0; i2 < columnCount; i2++) {
            String str = strArr[i2];
            long columnIndex = this.a.c.getColumnIndex(str);
            RealmFieldType realmFieldTypeR0 = this.a.c.R0(columnIndex);
            i0.c(sb, "{", str, ":");
            String str2 = "null";
            switch (a.a[realmFieldTypeR0.ordinal()]) {
                case 1:
                    Object objValueOf = str2;
                    if (!this.a.c.V(columnIndex)) {
                        objValueOf = Boolean.valueOf(this.a.c.i(columnIndex));
                    }
                    sb.append(objValueOf);
                    break;
                case 2:
                    Object objValueOf2 = str2;
                    if (!this.a.c.V(columnIndex)) {
                        objValueOf2 = Long.valueOf(this.a.c.j(columnIndex));
                    }
                    sb.append(objValueOf2);
                    break;
                case 3:
                    Object objValueOf3 = str2;
                    if (!this.a.c.V(columnIndex)) {
                        objValueOf3 = Float.valueOf(this.a.c.G0(columnIndex));
                    }
                    sb.append(objValueOf3);
                    break;
                case 4:
                    Object objValueOf4 = str2;
                    if (!this.a.c.V(columnIndex)) {
                        objValueOf4 = Double.valueOf(this.a.c.w0(columnIndex));
                    }
                    sb.append(objValueOf4);
                    break;
                case 5:
                    sb.append(this.a.c.H0(columnIndex));
                    break;
                case 6:
                    sb.append(Arrays.toString(this.a.c.p0(columnIndex)));
                    break;
                case 7:
                    Object objR = str2;
                    if (!this.a.c.V(columnIndex)) {
                        objR = this.a.c.R(columnIndex);
                    }
                    sb.append(objR);
                    break;
                case 8:
                    String strG = str2;
                    if (!this.a.c.n0(columnIndex)) {
                        strG = this.a.c.d().l(columnIndex).g();
                    }
                    sb.append(strG);
                    break;
                case 9:
                    sb.append(String.format(Locale.US, "RealmList<%s>[%s]", this.a.c.d().l(columnIndex).g(), Long.valueOf(this.a.c.x(columnIndex).K())));
                    break;
                case 10:
                default:
                    sb.append("?");
                    break;
                case 11:
                    sb.append(String.format(Locale.US, "RealmList<Long>[%s]", Long.valueOf(this.a.c.J0(columnIndex, realmFieldTypeR0).K())));
                    break;
                case 12:
                    sb.append(String.format(Locale.US, "RealmList<Boolean>[%s]", Long.valueOf(this.a.c.J0(columnIndex, realmFieldTypeR0).K())));
                    break;
                case 13:
                    sb.append(String.format(Locale.US, "RealmList<String>[%s]", Long.valueOf(this.a.c.J0(columnIndex, realmFieldTypeR0).K())));
                    break;
                case 14:
                    sb.append(String.format(Locale.US, "RealmList<byte[]>[%s]", Long.valueOf(this.a.c.J0(columnIndex, realmFieldTypeR0).K())));
                    break;
                case 15:
                    sb.append(String.format(Locale.US, "RealmList<Date>[%s]", Long.valueOf(this.a.c.J0(columnIndex, realmFieldTypeR0).K())));
                    break;
                case 16:
                    sb.append(String.format(Locale.US, "RealmList<Float>[%s]", Long.valueOf(this.a.c.J0(columnIndex, realmFieldTypeR0).K())));
                    break;
                case 17:
                    sb.append(String.format(Locale.US, "RealmList<Double>[%s]", Long.valueOf(this.a.c.J0(columnIndex, realmFieldTypeR0).K())));
                    break;
            }
            sb.append("},");
        }
        sb.replace(sb.length() - 1, sb.length(), "");
        sb.append("]");
        return sb.toString();
    }

    public final void x(String str, boolean z) {
        this.a.e.b();
        this.a.c.h(this.a.c.getColumnIndex(str), z);
    }

    public final void y(String str, Date date) {
        this.a.e.b();
        long columnIndex = this.a.c.getColumnIndex(str);
        if (date == null) {
            this.a.c.o0(columnIndex);
        } else {
            this.a.c.L0(columnIndex, date);
        }
    }
}
