package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF6' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public final class cy0 {
    public static final cy0 b;
    public static final cy0 c;
    public static final cy0[] d;
    public static final /* synthetic */ cy0[] e;
    public final int a;

    /* JADX INFO: Fake field, exist only in values array */
    cy0 EF6;

    static {
        qm1 qm1Var = qm1.DOUBLE;
        cy0 cy0Var = new cy0("DOUBLE", 0, 0, 1, qm1Var);
        qm1 qm1Var2 = qm1.FLOAT;
        cy0 cy0Var2 = new cy0("FLOAT", 1, 1, 1, qm1Var2);
        qm1 qm1Var3 = qm1.LONG;
        cy0 cy0Var3 = new cy0("INT64", 2, 2, 1, qm1Var3);
        cy0 cy0Var4 = new cy0("UINT64", 3, 3, 1, qm1Var3);
        qm1 qm1Var4 = qm1.INT;
        cy0 cy0Var5 = new cy0("INT32", 4, 4, 1, qm1Var4);
        cy0 cy0Var6 = new cy0("FIXED64", 5, 5, 1, qm1Var3);
        cy0 cy0Var7 = new cy0("FIXED32", 6, 6, 1, qm1Var4);
        qm1 qm1Var5 = qm1.BOOLEAN;
        cy0 cy0Var8 = new cy0("BOOL", 7, 7, 1, qm1Var5);
        qm1 qm1Var6 = qm1.STRING;
        cy0 cy0Var9 = new cy0("STRING", 8, 8, 1, qm1Var6);
        qm1 qm1Var7 = qm1.MESSAGE;
        cy0 cy0Var10 = new cy0("MESSAGE", 9, 9, 1, qm1Var7);
        qm1 qm1Var8 = qm1.BYTE_STRING;
        cy0 cy0Var11 = new cy0("BYTES", 10, 10, 1, qm1Var8);
        cy0 cy0Var12 = new cy0("UINT32", 11, 11, 1, qm1Var4);
        qm1 qm1Var9 = qm1.ENUM;
        cy0 cy0Var13 = new cy0("ENUM", 12, 12, 1, qm1Var9);
        cy0 cy0Var14 = new cy0("SFIXED32", 13, 13, 1, qm1Var4);
        cy0 cy0Var15 = new cy0("SFIXED64", 14, 14, 1, qm1Var3);
        cy0 cy0Var16 = new cy0("SINT32", 15, 15, 1, qm1Var4);
        cy0 cy0Var17 = new cy0("SINT64", 16, 16, 1, qm1Var3);
        cy0 cy0Var18 = new cy0("GROUP", 17, 17, 1, qm1Var7);
        cy0 cy0Var19 = new cy0("DOUBLE_LIST", 18, 18, 2, qm1Var);
        cy0 cy0Var20 = new cy0("FLOAT_LIST", 19, 19, 2, qm1Var2);
        cy0 cy0Var21 = new cy0("INT64_LIST", 20, 20, 2, qm1Var3);
        cy0 cy0Var22 = new cy0("UINT64_LIST", 21, 21, 2, qm1Var3);
        cy0 cy0Var23 = new cy0("INT32_LIST", 22, 22, 2, qm1Var4);
        cy0 cy0Var24 = new cy0("FIXED64_LIST", 23, 23, 2, qm1Var3);
        cy0 cy0Var25 = new cy0("FIXED32_LIST", 24, 24, 2, qm1Var4);
        cy0 cy0Var26 = new cy0("BOOL_LIST", 25, 25, 2, qm1Var5);
        cy0 cy0Var27 = new cy0("STRING_LIST", 26, 26, 2, qm1Var6);
        cy0 cy0Var28 = new cy0("MESSAGE_LIST", 27, 27, 2, qm1Var7);
        cy0 cy0Var29 = new cy0("BYTES_LIST", 28, 28, 2, qm1Var8);
        cy0 cy0Var30 = new cy0("UINT32_LIST", 29, 29, 2, qm1Var4);
        cy0 cy0Var31 = new cy0("ENUM_LIST", 30, 30, 2, qm1Var9);
        cy0 cy0Var32 = new cy0("SFIXED32_LIST", 31, 31, 2, qm1Var4);
        cy0 cy0Var33 = new cy0("SFIXED64_LIST", 32, 32, 2, qm1Var3);
        cy0 cy0Var34 = new cy0("SINT32_LIST", 33, 33, 2, qm1Var4);
        cy0 cy0Var35 = new cy0("SINT64_LIST", 34, 34, 2, qm1Var3);
        cy0 cy0Var36 = new cy0("DOUBLE_LIST_PACKED", 35, 35, 3, qm1Var);
        b = cy0Var36;
        cy0 cy0Var37 = new cy0("FLOAT_LIST_PACKED", 36, 36, 3, qm1Var2);
        cy0 cy0Var38 = new cy0("INT64_LIST_PACKED", 37, 37, 3, qm1Var3);
        cy0 cy0Var39 = new cy0("UINT64_LIST_PACKED", 38, 38, 3, qm1Var3);
        cy0 cy0Var40 = new cy0("INT32_LIST_PACKED", 39, 39, 3, qm1Var4);
        cy0 cy0Var41 = new cy0("FIXED64_LIST_PACKED", 40, 40, 3, qm1Var3);
        cy0 cy0Var42 = new cy0("FIXED32_LIST_PACKED", 41, 41, 3, qm1Var4);
        cy0 cy0Var43 = new cy0("BOOL_LIST_PACKED", 42, 42, 3, qm1Var5);
        cy0 cy0Var44 = new cy0("UINT32_LIST_PACKED", 43, 43, 3, qm1Var4);
        cy0 cy0Var45 = new cy0("ENUM_LIST_PACKED", 44, 44, 3, qm1Var9);
        cy0 cy0Var46 = new cy0("SFIXED32_LIST_PACKED", 45, 45, 3, qm1Var4);
        cy0 cy0Var47 = new cy0("SFIXED64_LIST_PACKED", 46, 46, 3, qm1Var3);
        cy0 cy0Var48 = new cy0("SINT32_LIST_PACKED", 47, 47, 3, qm1Var4);
        cy0 cy0Var49 = new cy0("SINT64_LIST_PACKED", 48, 48, 3, qm1Var3);
        c = cy0Var49;
        e = new cy0[]{cy0Var, cy0Var2, cy0Var3, cy0Var4, cy0Var5, cy0Var6, cy0Var7, cy0Var8, cy0Var9, cy0Var10, cy0Var11, cy0Var12, cy0Var13, cy0Var14, cy0Var15, cy0Var16, cy0Var17, cy0Var18, cy0Var19, cy0Var20, cy0Var21, cy0Var22, cy0Var23, cy0Var24, cy0Var25, cy0Var26, cy0Var27, cy0Var28, cy0Var29, cy0Var30, cy0Var31, cy0Var32, cy0Var33, cy0Var34, cy0Var35, cy0Var36, cy0Var37, cy0Var38, cy0Var39, cy0Var40, cy0Var41, cy0Var42, cy0Var43, cy0Var44, cy0Var45, cy0Var46, cy0Var47, cy0Var48, cy0Var49, new cy0("GROUP_LIST", 49, 49, 2, qm1Var7), new cy0("MAP", 50, 50, 4, qm1.VOID)};
        cy0[] cy0VarArrValues = values();
        d = new cy0[cy0VarArrValues.length];
        for (cy0 cy0Var50 : cy0VarArrValues) {
            d[cy0Var50.a] = cy0Var50;
        }
    }

    public cy0(String str, int i, int i2, int i3, qm1 qm1Var) {
        this.a = i2;
        if (i3 == 0) {
            throw null;
        }
        int i4 = i3 - 1;
        if (i4 == 1 || i4 == 3) {
            qm1Var.getClass();
        }
        if (i3 == 1) {
            qm1Var.ordinal();
        }
    }

    public static cy0 valueOf(String str) {
        return (cy0) Enum.valueOf(cy0.class, str);
    }

    public static cy0[] values() {
        return (cy0[]) e.clone();
    }
}
