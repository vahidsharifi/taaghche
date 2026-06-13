package com.google.android.gms.internal.clearcut;

import defpackage.t94;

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
public final class zzcb {
    public static final zzcb[] b;
    public static final /* synthetic */ zzcb[] c;
    public static final zzcb zzhh;
    public static final zzcb zzhk;
    public static final zzcb zzhp;
    public static final zzcb zzhq;
    public static final zzcb zzhz;
    public static final zzcb zzic;
    public static final zzcb zzih;
    public static final zzcb zziq;
    public static final zzcb zziu;
    public static final zzcb zziv;
    public static final zzcb zziw;
    public final int a;

    /* JADX INFO: Fake field, exist only in values array */
    zzcb EF6;

    static {
        zzcq zzcqVar = zzcq.DOUBLE;
        zzcb zzcbVar = new zzcb("DOUBLE", 0, 0, 1, zzcqVar);
        zzcq zzcqVar2 = zzcq.FLOAT;
        zzcb zzcbVar2 = new zzcb("FLOAT", 1, 1, 1, zzcqVar2);
        zzcq zzcqVar3 = zzcq.LONG;
        zzcb zzcbVar3 = new zzcb("INT64", 2, 2, 1, zzcqVar3);
        zzcb zzcbVar4 = new zzcb("UINT64", 3, 3, 1, zzcqVar3);
        zzcq zzcqVar4 = zzcq.INT;
        zzcb zzcbVar5 = new zzcb("INT32", 4, 4, 1, zzcqVar4);
        zzcb zzcbVar6 = new zzcb("FIXED64", 5, 5, 1, zzcqVar3);
        zzcb zzcbVar7 = new zzcb("FIXED32", 6, 6, 1, zzcqVar4);
        zzcq zzcqVar5 = zzcq.BOOLEAN;
        zzcb zzcbVar8 = new zzcb("BOOL", 7, 7, 1, zzcqVar5);
        zzcq zzcqVar6 = zzcq.STRING;
        zzcb zzcbVar9 = new zzcb("STRING", 8, 8, 1, zzcqVar6);
        zzcq zzcqVar7 = zzcq.MESSAGE;
        zzcb zzcbVar10 = new zzcb("MESSAGE", 9, 9, 1, zzcqVar7);
        zzhh = zzcbVar10;
        zzcq zzcqVar8 = zzcq.BYTE_STRING;
        zzcb zzcbVar11 = new zzcb("BYTES", 10, 10, 1, zzcqVar8);
        zzcb zzcbVar12 = new zzcb("UINT32", 11, 11, 1, zzcqVar4);
        zzcq zzcqVar9 = zzcq.ENUM;
        zzcb zzcbVar13 = new zzcb("ENUM", 12, 12, 1, zzcqVar9);
        zzhk = zzcbVar13;
        zzcb zzcbVar14 = new zzcb("SFIXED32", 13, 13, 1, zzcqVar4);
        zzcb zzcbVar15 = new zzcb("SFIXED64", 14, 14, 1, zzcqVar3);
        zzcb zzcbVar16 = new zzcb("SINT32", 15, 15, 1, zzcqVar4);
        zzcb zzcbVar17 = new zzcb("SINT64", 16, 16, 1, zzcqVar3);
        zzcb zzcbVar18 = new zzcb("GROUP", 17, 17, 1, zzcqVar7);
        zzhp = zzcbVar18;
        zzcb zzcbVar19 = new zzcb("DOUBLE_LIST", 18, 18, 2, zzcqVar);
        zzhq = zzcbVar19;
        zzcb zzcbVar20 = new zzcb("FLOAT_LIST", 19, 19, 2, zzcqVar2);
        zzcb zzcbVar21 = new zzcb("INT64_LIST", 20, 20, 2, zzcqVar3);
        zzcb zzcbVar22 = new zzcb("UINT64_LIST", 21, 21, 2, zzcqVar3);
        zzcb zzcbVar23 = new zzcb("INT32_LIST", 22, 22, 2, zzcqVar4);
        zzcb zzcbVar24 = new zzcb("FIXED64_LIST", 23, 23, 2, zzcqVar3);
        zzcb zzcbVar25 = new zzcb("FIXED32_LIST", 24, 24, 2, zzcqVar4);
        zzcb zzcbVar26 = new zzcb("BOOL_LIST", 25, 25, 2, zzcqVar5);
        zzcb zzcbVar27 = new zzcb("STRING_LIST", 26, 26, 2, zzcqVar6);
        zzcb zzcbVar28 = new zzcb("MESSAGE_LIST", 27, 27, 2, zzcqVar7);
        zzhz = zzcbVar28;
        zzcb zzcbVar29 = new zzcb("BYTES_LIST", 28, 28, 2, zzcqVar8);
        zzcb zzcbVar30 = new zzcb("UINT32_LIST", 29, 29, 2, zzcqVar4);
        zzcb zzcbVar31 = new zzcb("ENUM_LIST", 30, 30, 2, zzcqVar9);
        zzic = zzcbVar31;
        zzcb zzcbVar32 = new zzcb("SFIXED32_LIST", 31, 31, 2, zzcqVar4);
        zzcb zzcbVar33 = new zzcb("SFIXED64_LIST", 32, 32, 2, zzcqVar3);
        zzcb zzcbVar34 = new zzcb("SINT32_LIST", 33, 33, 2, zzcqVar4);
        zzcb zzcbVar35 = new zzcb("SINT64_LIST", 34, 34, 2, zzcqVar3);
        zzcb zzcbVar36 = new zzcb("DOUBLE_LIST_PACKED", 35, 35, 3, zzcqVar);
        zzih = zzcbVar36;
        zzcb zzcbVar37 = new zzcb("FLOAT_LIST_PACKED", 36, 36, 3, zzcqVar2);
        zzcb zzcbVar38 = new zzcb("INT64_LIST_PACKED", 37, 37, 3, zzcqVar3);
        zzcb zzcbVar39 = new zzcb("UINT64_LIST_PACKED", 38, 38, 3, zzcqVar3);
        zzcb zzcbVar40 = new zzcb("INT32_LIST_PACKED", 39, 39, 3, zzcqVar4);
        zzcb zzcbVar41 = new zzcb("FIXED64_LIST_PACKED", 40, 40, 3, zzcqVar3);
        zzcb zzcbVar42 = new zzcb("FIXED32_LIST_PACKED", 41, 41, 3, zzcqVar4);
        zzcb zzcbVar43 = new zzcb("BOOL_LIST_PACKED", 42, 42, 3, zzcqVar5);
        zzcb zzcbVar44 = new zzcb("UINT32_LIST_PACKED", 43, 43, 3, zzcqVar4);
        zzcb zzcbVar45 = new zzcb("ENUM_LIST_PACKED", 44, 44, 3, zzcqVar9);
        zziq = zzcbVar45;
        zzcb zzcbVar46 = new zzcb("SFIXED32_LIST_PACKED", 45, 45, 3, zzcqVar4);
        zzcb zzcbVar47 = new zzcb("SFIXED64_LIST_PACKED", 46, 46, 3, zzcqVar3);
        zzcb zzcbVar48 = new zzcb("SINT32_LIST_PACKED", 47, 47, 3, zzcqVar4);
        zzcb zzcbVar49 = new zzcb("SINT64_LIST_PACKED", 48, 48, 3, zzcqVar3);
        zziu = zzcbVar49;
        zzcb zzcbVar50 = new zzcb("GROUP_LIST", 49, 49, 2, zzcqVar7);
        zziv = zzcbVar50;
        zzcb zzcbVar51 = new zzcb("MAP", 50, 50, 4, zzcq.VOID);
        zziw = zzcbVar51;
        c = new zzcb[]{zzcbVar, zzcbVar2, zzcbVar3, zzcbVar4, zzcbVar5, zzcbVar6, zzcbVar7, zzcbVar8, zzcbVar9, zzcbVar10, zzcbVar11, zzcbVar12, zzcbVar13, zzcbVar14, zzcbVar15, zzcbVar16, zzcbVar17, zzcbVar18, zzcbVar19, zzcbVar20, zzcbVar21, zzcbVar22, zzcbVar23, zzcbVar24, zzcbVar25, zzcbVar26, zzcbVar27, zzcbVar28, zzcbVar29, zzcbVar30, zzcbVar31, zzcbVar32, zzcbVar33, zzcbVar34, zzcbVar35, zzcbVar36, zzcbVar37, zzcbVar38, zzcbVar39, zzcbVar40, zzcbVar41, zzcbVar42, zzcbVar43, zzcbVar44, zzcbVar45, zzcbVar46, zzcbVar47, zzcbVar48, zzcbVar49, zzcbVar50, zzcbVar51};
        zzcb[] zzcbVarArrValues = values();
        b = new zzcb[zzcbVarArrValues.length];
        for (zzcb zzcbVar52 : zzcbVarArrValues) {
            b[zzcbVar52.a] = zzcbVar52;
        }
    }

    public zzcb(String str, int i, int i2, int i3, zzcq zzcqVar) {
        this.a = i2;
        int[] iArr = t94.a;
        if (i3 == 0) {
            throw null;
        }
        int i4 = iArr[i3 - 1];
        if (i4 == 1 || i4 == 2) {
            zzcqVar.zzbq();
        }
        if (i3 == 1) {
            int i5 = t94.b[zzcqVar.ordinal()];
        }
    }

    public static zzcb[] values() {
        return (zzcb[]) c.clone();
    }

    public final int id() {
        return this.a;
    }
}
