package com.google.android.gms.internal.places;

import defpackage.j74;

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
public final class zzaw {
    public static final zzaw[] b;
    public static final /* synthetic */ zzaw[] c;
    public static final zzaw zzgw;
    public static final zzaw zzhj;
    public final int a;

    /* JADX INFO: Fake field, exist only in values array */
    zzaw EF6;

    static {
        zzbm zzbmVar = zzbm.DOUBLE;
        zzaw zzawVar = new zzaw("DOUBLE", 0, 0, 1, zzbmVar);
        zzbm zzbmVar2 = zzbm.FLOAT;
        zzaw zzawVar2 = new zzaw("FLOAT", 1, 1, 1, zzbmVar2);
        zzbm zzbmVar3 = zzbm.LONG;
        zzaw zzawVar3 = new zzaw("INT64", 2, 2, 1, zzbmVar3);
        zzaw zzawVar4 = new zzaw("UINT64", 3, 3, 1, zzbmVar3);
        zzbm zzbmVar4 = zzbm.INT;
        zzaw zzawVar5 = new zzaw("INT32", 4, 4, 1, zzbmVar4);
        zzaw zzawVar6 = new zzaw("FIXED64", 5, 5, 1, zzbmVar3);
        zzaw zzawVar7 = new zzaw("FIXED32", 6, 6, 1, zzbmVar4);
        zzbm zzbmVar5 = zzbm.BOOLEAN;
        zzaw zzawVar8 = new zzaw("BOOL", 7, 7, 1, zzbmVar5);
        zzbm zzbmVar6 = zzbm.STRING;
        zzaw zzawVar9 = new zzaw("STRING", 8, 8, 1, zzbmVar6);
        zzbm zzbmVar7 = zzbm.MESSAGE;
        zzaw zzawVar10 = new zzaw("MESSAGE", 9, 9, 1, zzbmVar7);
        zzbm zzbmVar8 = zzbm.BYTE_STRING;
        zzaw zzawVar11 = new zzaw("BYTES", 10, 10, 1, zzbmVar8);
        zzaw zzawVar12 = new zzaw("UINT32", 11, 11, 1, zzbmVar4);
        zzbm zzbmVar9 = zzbm.ENUM;
        zzaw zzawVar13 = new zzaw("ENUM", 12, 12, 1, zzbmVar9);
        zzaw zzawVar14 = new zzaw("SFIXED32", 13, 13, 1, zzbmVar4);
        zzaw zzawVar15 = new zzaw("SFIXED64", 14, 14, 1, zzbmVar3);
        zzaw zzawVar16 = new zzaw("SINT32", 15, 15, 1, zzbmVar4);
        zzaw zzawVar17 = new zzaw("SINT64", 16, 16, 1, zzbmVar3);
        zzaw zzawVar18 = new zzaw("GROUP", 17, 17, 1, zzbmVar7);
        zzaw zzawVar19 = new zzaw("DOUBLE_LIST", 18, 18, 2, zzbmVar);
        zzaw zzawVar20 = new zzaw("FLOAT_LIST", 19, 19, 2, zzbmVar2);
        zzaw zzawVar21 = new zzaw("INT64_LIST", 20, 20, 2, zzbmVar3);
        zzaw zzawVar22 = new zzaw("UINT64_LIST", 21, 21, 2, zzbmVar3);
        zzaw zzawVar23 = new zzaw("INT32_LIST", 22, 22, 2, zzbmVar4);
        zzaw zzawVar24 = new zzaw("FIXED64_LIST", 23, 23, 2, zzbmVar3);
        zzaw zzawVar25 = new zzaw("FIXED32_LIST", 24, 24, 2, zzbmVar4);
        zzaw zzawVar26 = new zzaw("BOOL_LIST", 25, 25, 2, zzbmVar5);
        zzaw zzawVar27 = new zzaw("STRING_LIST", 26, 26, 2, zzbmVar6);
        zzaw zzawVar28 = new zzaw("MESSAGE_LIST", 27, 27, 2, zzbmVar7);
        zzaw zzawVar29 = new zzaw("BYTES_LIST", 28, 28, 2, zzbmVar8);
        zzaw zzawVar30 = new zzaw("UINT32_LIST", 29, 29, 2, zzbmVar4);
        zzaw zzawVar31 = new zzaw("ENUM_LIST", 30, 30, 2, zzbmVar9);
        zzaw zzawVar32 = new zzaw("SFIXED32_LIST", 31, 31, 2, zzbmVar4);
        zzaw zzawVar33 = new zzaw("SFIXED64_LIST", 32, 32, 2, zzbmVar3);
        zzaw zzawVar34 = new zzaw("SINT32_LIST", 33, 33, 2, zzbmVar4);
        zzaw zzawVar35 = new zzaw("SINT64_LIST", 34, 34, 2, zzbmVar3);
        zzaw zzawVar36 = new zzaw("DOUBLE_LIST_PACKED", 35, 35, 3, zzbmVar);
        zzgw = zzawVar36;
        zzaw zzawVar37 = new zzaw("FLOAT_LIST_PACKED", 36, 36, 3, zzbmVar2);
        zzaw zzawVar38 = new zzaw("INT64_LIST_PACKED", 37, 37, 3, zzbmVar3);
        zzaw zzawVar39 = new zzaw("UINT64_LIST_PACKED", 38, 38, 3, zzbmVar3);
        zzaw zzawVar40 = new zzaw("INT32_LIST_PACKED", 39, 39, 3, zzbmVar4);
        zzaw zzawVar41 = new zzaw("FIXED64_LIST_PACKED", 40, 40, 3, zzbmVar3);
        zzaw zzawVar42 = new zzaw("FIXED32_LIST_PACKED", 41, 41, 3, zzbmVar4);
        zzaw zzawVar43 = new zzaw("BOOL_LIST_PACKED", 42, 42, 3, zzbmVar5);
        zzaw zzawVar44 = new zzaw("UINT32_LIST_PACKED", 43, 43, 3, zzbmVar4);
        zzaw zzawVar45 = new zzaw("ENUM_LIST_PACKED", 44, 44, 3, zzbmVar9);
        zzaw zzawVar46 = new zzaw("SFIXED32_LIST_PACKED", 45, 45, 3, zzbmVar4);
        zzaw zzawVar47 = new zzaw("SFIXED64_LIST_PACKED", 46, 46, 3, zzbmVar3);
        zzaw zzawVar48 = new zzaw("SINT32_LIST_PACKED", 47, 47, 3, zzbmVar4);
        zzaw zzawVar49 = new zzaw("SINT64_LIST_PACKED", 48, 48, 3, zzbmVar3);
        zzhj = zzawVar49;
        c = new zzaw[]{zzawVar, zzawVar2, zzawVar3, zzawVar4, zzawVar5, zzawVar6, zzawVar7, zzawVar8, zzawVar9, zzawVar10, zzawVar11, zzawVar12, zzawVar13, zzawVar14, zzawVar15, zzawVar16, zzawVar17, zzawVar18, zzawVar19, zzawVar20, zzawVar21, zzawVar22, zzawVar23, zzawVar24, zzawVar25, zzawVar26, zzawVar27, zzawVar28, zzawVar29, zzawVar30, zzawVar31, zzawVar32, zzawVar33, zzawVar34, zzawVar35, zzawVar36, zzawVar37, zzawVar38, zzawVar39, zzawVar40, zzawVar41, zzawVar42, zzawVar43, zzawVar44, zzawVar45, zzawVar46, zzawVar47, zzawVar48, zzawVar49, new zzaw("GROUP_LIST", 49, 49, 2, zzbmVar7), new zzaw("MAP", 50, 50, 4, zzbm.VOID)};
        zzaw[] zzawVarArrValues = values();
        b = new zzaw[zzawVarArrValues.length];
        for (zzaw zzawVar50 : zzawVarArrValues) {
            b[zzawVar50.a] = zzawVar50;
        }
    }

    public zzaw(String str, int i, int i2, int i3, zzbm zzbmVar) {
        this.a = i2;
        int[] iArr = j74.a;
        if (i3 == 0) {
            throw null;
        }
        int i4 = iArr[i3 - 1];
        if (i4 == 1 || i4 == 2) {
            zzbmVar.zzbw();
        }
        if (i3 == 1) {
            int i5 = j74.b[zzbmVar.ordinal()];
        }
    }

    public static zzaw[] values() {
        return (zzaw[]) c.clone();
    }

    public final int id() {
        return this.a;
    }
}
