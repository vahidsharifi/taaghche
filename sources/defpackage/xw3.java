package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'e' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public class xw3 {
    public static final xw3 c;
    public static final xw3 d;
    public static final xw3 e;
    public static final xw3 f;
    public static final xw3 g;
    public static final xw3 h;
    public static final xw3 i;
    public static final xw3 j;
    public static final a k;
    public static final b l;
    public static final c m;
    public static final d n;
    public static final xw3 o;
    public static final xw3 p;
    public static final xw3 q;
    public static final xw3 r;
    public static final xw3 s;
    public static final xw3 y;
    public static final /* synthetic */ xw3[] z;
    public final yw3 a;
    public final int b;

    public enum a extends xw3 {
        public a() {
            super("STRING", 8, yw3.STRING, 2);
        }
    }

    public enum b extends xw3 {
        public b(yw3 yw3Var) {
            super("GROUP", 9, yw3Var, 3);
        }
    }

    public enum c extends xw3 {
        public c(yw3 yw3Var) {
            super("MESSAGE", 10, yw3Var, 2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v3, types: [xw3$d] */
    static {
        xw3 xw3Var = new xw3("DOUBLE", 0, yw3.DOUBLE, 1);
        c = xw3Var;
        xw3 xw3Var2 = new xw3("FLOAT", 1, yw3.FLOAT, 5);
        d = xw3Var2;
        yw3 yw3Var = yw3.LONG;
        xw3 xw3Var3 = new xw3("INT64", 2, yw3Var, 0);
        e = xw3Var3;
        xw3 xw3Var4 = new xw3("UINT64", 3, yw3Var, 0);
        f = xw3Var4;
        yw3 yw3Var2 = yw3.INT;
        xw3 xw3Var5 = new xw3("INT32", 4, yw3Var2, 0);
        g = xw3Var5;
        xw3 xw3Var6 = new xw3("FIXED64", 5, yw3Var, 1);
        h = xw3Var6;
        xw3 xw3Var7 = new xw3("FIXED32", 6, yw3Var2, 5);
        i = xw3Var7;
        xw3 xw3Var8 = new xw3("BOOL", 7, yw3.BOOLEAN, 0);
        j = xw3Var8;
        yw3 yw3Var3 = yw3.STRING;
        a aVar = new a();
        k = aVar;
        yw3 yw3Var4 = yw3.MESSAGE;
        b bVar = new b(yw3Var4);
        l = bVar;
        c cVar = new c(yw3Var4);
        m = cVar;
        ?? r8 = new xw3(yw3.BYTE_STRING) { // from class: xw3.d
        };
        n = r8;
        xw3 xw3Var9 = new xw3("UINT32", 12, yw3Var2, 0);
        o = xw3Var9;
        xw3 xw3Var10 = new xw3("ENUM", 13, yw3.ENUM, 0);
        p = xw3Var10;
        xw3 xw3Var11 = new xw3("SFIXED32", 14, yw3Var2, 5);
        q = xw3Var11;
        xw3 xw3Var12 = new xw3("SFIXED64", 15, yw3Var, 1);
        r = xw3Var12;
        xw3 xw3Var13 = new xw3("SINT32", 16, yw3Var2, 0);
        s = xw3Var13;
        xw3 xw3Var14 = new xw3("SINT64", 17, yw3Var, 0);
        y = xw3Var14;
        z = new xw3[]{xw3Var, xw3Var2, xw3Var3, xw3Var4, xw3Var5, xw3Var6, xw3Var7, xw3Var8, aVar, bVar, cVar, r8, xw3Var9, xw3Var10, xw3Var11, xw3Var12, xw3Var13, xw3Var14};
    }

    public xw3(String str, int i2, yw3 yw3Var, int i3) {
        this.a = yw3Var;
        this.b = i3;
    }

    public static xw3 valueOf(String str) {
        return (xw3) Enum.valueOf(xw3.class, str);
    }

    public static xw3[] values() {
        return (xw3[]) z.clone();
    }
}
