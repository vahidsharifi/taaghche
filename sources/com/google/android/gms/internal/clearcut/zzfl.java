package com.google.android.gms.internal.clearcut;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'zzqe' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public class zzfl {
    public static final /* synthetic */ zzfl[] c;
    public static final zzfl zzqc;
    public static final zzfl zzqd;
    public static final zzfl zzqe;
    public static final zzfl zzqf;
    public static final zzfl zzqg;
    public static final zzfl zzqh;
    public static final zzfl zzqi;
    public static final zzfl zzqj;
    public static final zzfl zzqk;
    public static final zzfl zzql;
    public static final zzfl zzqm;
    public static final zzfl zzqn;
    public static final zzfl zzqo;
    public static final zzfl zzqp;
    public static final zzfl zzqq;
    public static final zzfl zzqr;
    public static final zzfl zzqs;
    public static final zzfl zzqt;
    public final zzfq a;
    public final int b;

    static {
        zzfl zzflVar = new zzfl("DOUBLE", 0, zzfq.DOUBLE, 1);
        zzqc = zzflVar;
        zzfl zzflVar2 = new zzfl("FLOAT", 1, zzfq.FLOAT, 5);
        zzqd = zzflVar2;
        zzfq zzfqVar = zzfq.LONG;
        zzfl zzflVar3 = new zzfl("INT64", 2, zzfqVar, 0);
        zzqe = zzflVar3;
        zzfl zzflVar4 = new zzfl("UINT64", 3, zzfqVar, 0);
        zzqf = zzflVar4;
        zzfq zzfqVar2 = zzfq.INT;
        zzfl zzflVar5 = new zzfl("INT32", 4, zzfqVar2, 0);
        zzqg = zzflVar5;
        zzfl zzflVar6 = new zzfl("FIXED64", 5, zzfqVar, 1);
        zzqh = zzflVar6;
        zzfl zzflVar7 = new zzfl("FIXED32", 6, zzfqVar2, 5);
        zzqi = zzflVar7;
        zzfl zzflVar8 = new zzfl("BOOL", 7, zzfq.BOOLEAN, 0);
        zzqj = zzflVar8;
        final zzfq zzfqVar3 = zzfq.STRING;
        zzfl zzflVar9 = new zzfl(zzfqVar3) { // from class: dh4
        };
        zzqk = zzflVar9;
        final zzfq zzfqVar4 = zzfq.MESSAGE;
        zzfl zzflVar10 = new zzfl(zzfqVar4) { // from class: gh4
        };
        zzql = zzflVar10;
        zzfl zzflVar11 = new zzfl(zzfqVar4) { // from class: ih4
        };
        zzqm = zzflVar11;
        final zzfq zzfqVar5 = zzfq.BYTE_STRING;
        zzfl zzflVar12 = new zzfl(zzfqVar5) { // from class: lh4
        };
        zzqn = zzflVar12;
        zzfl zzflVar13 = new zzfl("UINT32", 12, zzfqVar2, 0);
        zzqo = zzflVar13;
        zzfl zzflVar14 = new zzfl("ENUM", 13, zzfq.ENUM, 0);
        zzqp = zzflVar14;
        zzfl zzflVar15 = new zzfl("SFIXED32", 14, zzfqVar2, 5);
        zzqq = zzflVar15;
        zzfl zzflVar16 = new zzfl("SFIXED64", 15, zzfqVar, 1);
        zzqr = zzflVar16;
        zzfl zzflVar17 = new zzfl("SINT32", 16, zzfqVar2, 0);
        zzqs = zzflVar17;
        zzfl zzflVar18 = new zzfl("SINT64", 17, zzfqVar, 0);
        zzqt = zzflVar18;
        c = new zzfl[]{zzflVar, zzflVar2, zzflVar3, zzflVar4, zzflVar5, zzflVar6, zzflVar7, zzflVar8, zzflVar9, zzflVar10, zzflVar11, zzflVar12, zzflVar13, zzflVar14, zzflVar15, zzflVar16, zzflVar17, zzflVar18};
    }

    public zzfl(String str, int i, zzfq zzfqVar, int i2) {
        this.a = zzfqVar;
        this.b = i2;
    }

    public static zzfl[] values() {
        return (zzfl[]) c.clone();
    }

    public final zzfq zzek() {
        return this.a;
    }

    public final int zzel() {
        return this.b;
    }
}
