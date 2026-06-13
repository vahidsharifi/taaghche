package defpackage;

import com.google.android.gms.internal.clearcut.zzbb;
import com.google.android.gms.internal.clearcut.zzcg;
import com.google.android.gms.internal.clearcut.zzci;
import com.google.android.gms.internal.clearcut.zzck;
import com.google.android.gms.internal.clearcut.zzcn;
import com.google.android.gms.internal.clearcut.zzco;
import com.google.android.gms.internal.clearcut.zzdo;
import com.google.android.gms.internal.clearcut.zzey;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes2.dex */
public final class kd4<T> implements te4<T> {
    public static final Unsafe q = sg4.n();
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final int e;
    public final zzdo f;
    public final boolean g;
    public final boolean h;
    public final int[] i;
    public final int[] j;
    public final int[] k;
    public final vd4 l;
    public final eb4 m;
    public final dg4<?, ?> n;
    public final v84<?> o;
    public final rc4 p;

    public kd4(int[] iArr, Object[] objArr, int i, int i2, int i3, zzdo zzdoVar, boolean z, int[] iArr2, int[] iArr3, int[] iArr4, vd4 vd4Var, eb4 eb4Var, dg4 dg4Var, v84 v84Var, rc4 rc4Var) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.e = i3;
        boolean z2 = zzdoVar instanceof zzcg;
        this.h = z;
        this.g = v84Var != null && v84Var.f(zzdoVar);
        this.i = iArr2;
        this.j = iArr3;
        this.k = iArr4;
        this.l = vd4Var;
        this.m = eb4Var;
        this.n = dg4Var;
        this.o = v84Var;
        this.f = zzdoVar;
        this.p = rc4Var;
    }

    public static <E> List<E> I(Object obj, long j) {
        return (List) sg4.x(obj, j);
    }

    public static <T> double J(T t, long j) {
        return ((Double) sg4.x(t, j)).doubleValue();
    }

    public static <T> float K(T t, long j) {
        return ((Float) sg4.x(t, j)).floatValue();
    }

    public static <T> int L(T t, long j) {
        return ((Integer) sg4.x(t, j)).intValue();
    }

    public static <T> long M(T t, long j) {
        return ((Long) sg4.x(t, j)).longValue();
    }

    public static <T> boolean N(T t, long j) {
        return ((Boolean) sg4.x(t, j)).booleanValue();
    }

    public static zzey O(Object obj) {
        zzcg zzcgVar = (zzcg) obj;
        zzey zzeyVar = zzcgVar.zzjp;
        if (zzeyVar != zzey.zzea()) {
            return zzeyVar;
        }
        zzey zzeyVar2 = new zzey();
        zzcgVar.zzjp = zzeyVar2;
        return zzeyVar2;
    }

    public static int n(te4<?> te4Var, int i, byte[] bArr, int i2, int i3, zzcn<?> zzcnVar, i74 i74Var) throws zzco {
        int iP = p(te4Var, bArr, i2, i3, i74Var);
        while (true) {
            zzcnVar.add(i74Var.c);
            if (iP >= i3) {
                break;
            }
            int iX = je0.X(bArr, iP, i74Var);
            if (i != i74Var.a) {
                break;
            }
            iP = p(te4Var, bArr, iX, i3, i74Var);
        }
        return iP;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static int o(te4 te4Var, byte[] bArr, int i, int i2, int i3, i74 i74Var) throws zzco {
        kd4 kd4Var = (kd4) te4Var;
        Object objA = kd4Var.l.a(kd4Var.f);
        int iM = kd4Var.m(objA, bArr, i, i2, i3, i74Var);
        kd4Var.e(objA);
        i74Var.c = objA;
        return iM;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static int p(te4 te4Var, byte[] bArr, int i, int i2, i74 i74Var) throws zzco {
        int iV = i + 1;
        int i3 = bArr[i];
        if (i3 < 0) {
            iV = je0.V(i3, bArr, iV, i74Var);
            i3 = i74Var.a;
        }
        int i4 = iV;
        if (i3 < 0 || i3 > i2 - i4) {
            throw zzco.a();
        }
        Object objB = te4Var.b();
        int i5 = i3 + i4;
        te4Var.g(objB, bArr, i4, i5, i74Var);
        te4Var.e(objB);
        i74Var.c = objB;
        return i5;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01b1 A[EDGE_INSN: B:111:0x01b1->B:106:0x01b1 BREAK  A[LOOP:0: B:27:0x0054->B:104:0x01a3], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0188  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static defpackage.kd4 q(defpackage.cd4 r22, defpackage.vd4 r23, defpackage.eb4 r24, defpackage.dg4 r25, defpackage.v84 r26, defpackage.rc4 r27) {
        /*
            Method dump skipped, instruction units count: 472
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kd4.q(cd4, vd4, eb4, dg4, v84, rc4):kd4");
    }

    public static void r(int i, Object obj, nh4 nh4Var) {
        if (obj instanceof String) {
            ((k84) nh4Var).a.zza(i, (String) obj);
        } else {
            ((k84) nh4Var).d(i, (zzbb) obj);
        }
    }

    public static <UT, UB> void t(dg4<UT, UB> dg4Var, T t, nh4 nh4Var) {
        dg4Var.b(dg4Var.i(t), nh4Var);
    }

    public final int A(int i) {
        return this.a[i + 1];
    }

    public final int B(int i) {
        return this.a[i + 2];
    }

    public final int C(int i) {
        int i2 = this.c;
        if (i >= i2) {
            int i3 = this.e;
            if (i < i3) {
                int i4 = (i - i2) << 2;
                if (this.a[i4] == i) {
                    return i4;
                }
                return -1;
            }
            if (i <= this.d) {
                int i5 = i3 - i2;
                int length = (this.a.length / 4) - 1;
                while (i5 <= length) {
                    int i6 = (length + i5) >>> 1;
                    int i7 = i6 << 2;
                    int i8 = this.a[i7];
                    if (i == i8) {
                        return i7;
                    }
                    if (i < i8) {
                        length = i6 - 1;
                    } else {
                        i5 = i6 + 1;
                    }
                }
            }
        }
        return -1;
    }

    public final void D(T t, int i) {
        if (this.h) {
            return;
        }
        int iB = B(i);
        long j = iB & 1048575;
        sg4.g(t, j, sg4.s(t, j) | (1 << (iB >>> 20)));
    }

    public final void E(T t, int i, int i2) {
        sg4.g(t, B(i2) & 1048575, i);
    }

    public final void F(T t, T t2, int i) {
        int iA = A(i);
        int i2 = this.a[i];
        long j = iA & 1048575;
        if (w(t2, i2, i)) {
            Object objX = sg4.x(t, j);
            Object objX2 = sg4.x(t2, j);
            if (objX != null && objX2 != null) {
                sg4.i(t, j, zzci.a(objX, objX2));
                E(t, i2, i);
            } else if (objX2 != null) {
                sg4.i(t, j, objX2);
                E(t, i2, i);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x03ba  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x03ca  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x03fe  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x040e  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x041e  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x042e  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x043e  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x044e  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0460  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0474  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0481  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0490  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x049f  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x04ae  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x04bd  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x04cc  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x04db  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x04ea  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void G(T r19, defpackage.nh4 r20) {
        /*
            Method dump skipped, instruction units count: 1448
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kd4.G(java.lang.Object, nh4):void");
    }

    public final boolean H(T t, T t2, int i) {
        return v(t, i) == v(t2, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01a2  */
    @Override // defpackage.te4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean a(T r10, T r11) {
        /*
            Method dump skipped, instruction units count: 610
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kd4.a(java.lang.Object, java.lang.Object):boolean");
    }

    @Override // defpackage.te4
    public final T b() {
        return (T) this.l.a(this.f);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00e2 A[PHI: r3
      0x00e2: PHI (r3v13 java.lang.Object) = (r3v11 java.lang.Object), (r3v14 java.lang.Object) binds: [B:67:0x00e0, B:62:0x00ce] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.te4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int c(T r9) {
        /*
            Method dump skipped, instruction units count: 476
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kd4.c(java.lang.Object):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0032  */
    @Override // defpackage.te4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(T r7, T r8) {
        /*
            Method dump skipped, instruction units count: 432
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kd4.d(java.lang.Object, java.lang.Object):void");
    }

    @Override // defpackage.te4
    public final void e(T t) {
        int[] iArr = this.j;
        if (iArr != null) {
            for (int i : iArr) {
                long jA = A(i) & 1048575;
                Object objX = sg4.x(t, jA);
                if (objX != null) {
                    sg4.i(t, jA, this.p.a(objX));
                }
            }
        }
        int[] iArr2 = this.k;
        if (iArr2 != null) {
            for (int i2 : iArr2) {
                this.m.a(t, i2);
            }
        }
        this.n.c(t);
        if (this.g) {
            this.o.e(t);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:231:0x042b, code lost:
    
        if (w(r20, r14, r4) != false) goto L372;
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x044b, code lost:
    
        if (w(r20, r14, r4) != false) goto L383;
     */
    /* JADX WARN: Code restructure failed: missing block: B:243:0x0453, code lost:
    
        if (w(r20, r14, r4) != false) goto L387;
     */
    /* JADX WARN: Code restructure failed: missing block: B:252:0x0473, code lost:
    
        if (w(r20, r14, r4) != false) goto L399;
     */
    /* JADX WARN: Code restructure failed: missing block: B:255:0x047b, code lost:
    
        if (w(r20, r14, r4) != false) goto L402;
     */
    /* JADX WARN: Code restructure failed: missing block: B:263:0x0493, code lost:
    
        if (w(r20, r14, r4) != false) goto L413;
     */
    /* JADX WARN: Code restructure failed: missing block: B:371:0x0704, code lost:
    
        if ((r7 & r6) != 0) goto L372;
     */
    /* JADX WARN: Code restructure failed: missing block: B:372:0x0706, code lost:
    
        r7 = com.google.android.gms.internal.clearcut.zzbn.d(r14, (com.google.android.gms.internal.clearcut.zzdo) r2.getObject(r20, r8), x(r4));
     */
    /* JADX WARN: Code restructure failed: missing block: B:382:0x0730, code lost:
    
        if ((r7 & r6) != 0) goto L383;
     */
    /* JADX WARN: Code restructure failed: missing block: B:383:0x0732, code lost:
    
        r9 = com.google.android.gms.internal.clearcut.zzbn.zzh(r14, 0L);
     */
    /* JADX WARN: Code restructure failed: missing block: B:386:0x073b, code lost:
    
        if ((r7 & r6) != 0) goto L387;
     */
    /* JADX WARN: Code restructure failed: missing block: B:387:0x073d, code lost:
    
        r8 = com.google.android.gms.internal.clearcut.zzbn.zzk(r14, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:398:0x075d, code lost:
    
        if ((r7 & r6) != 0) goto L399;
     */
    /* JADX WARN: Code restructure failed: missing block: B:399:0x075f, code lost:
    
        r7 = r2.getObject(r20, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:401:0x0765, code lost:
    
        if ((r7 & r6) != 0) goto L402;
     */
    /* JADX WARN: Code restructure failed: missing block: B:402:0x0767, code lost:
    
        r7 = defpackage.xe4.j(r14, r2.getObject(r20, r8), x(r4));
     */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01d2 A[PHI: r4
      0x01d2: PHI (r4v85 int) = 
      (r4v48 int)
      (r4v51 int)
      (r4v54 int)
      (r4v57 int)
      (r4v60 int)
      (r4v63 int)
      (r4v66 int)
      (r4v69 int)
      (r4v72 int)
      (r4v75 int)
      (r4v78 int)
      (r4v81 int)
      (r4v84 int)
      (r4v88 int)
     binds: [B:113:0x01d0, B:110:0x01c3, B:107:0x01b6, B:104:0x01a9, B:101:0x019c, B:98:0x018f, B:95:0x0182, B:92:0x0175, B:89:0x0165, B:86:0x0157, B:83:0x0149, B:80:0x013b, B:77:0x012d, B:74:0x011f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x035e A[PHI: r4
      0x035e: PHI (r4v107 java.lang.Object) = (r4v18 java.lang.Object), (r4v105 java.lang.Object), (r4v109 java.lang.Object) binds: [B:184:0x035c, B:44:0x00a8, B:177:0x0337] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0366 A[PHI: r4
      0x0366: PHI (r4v103 java.lang.Object) = (r4v18 java.lang.Object), (r4v105 java.lang.Object) binds: [B:184:0x035c, B:44:0x00a8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:330:0x05d9 A[PHI: r7
      0x05d9: PHI (r7v127 int) = 
      (r7v90 int)
      (r7v93 int)
      (r7v96 int)
      (r7v99 int)
      (r7v102 int)
      (r7v105 int)
      (r7v108 int)
      (r7v111 int)
      (r7v114 int)
      (r7v117 int)
      (r7v120 int)
      (r7v123 int)
      (r7v126 int)
      (r7v130 int)
     binds: [B:329:0x05d7, B:326:0x05ca, B:323:0x05bd, B:320:0x05b0, B:317:0x05a3, B:314:0x0596, B:311:0x0589, B:308:0x057c, B:305:0x056c, B:302:0x055e, B:299:0x0550, B:296:0x0542, B:293:0x0534, B:290:0x0526] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:407:0x077f A[PHI: r7
      0x077f: PHI (r7v162 java.lang.Object) = (r7v25 java.lang.Object), (r7v158 java.lang.Object), (r7v165 java.lang.Object) binds: [B:406:0x077d, B:260:0x048b, B:399:0x075f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:408:0x0786 A[PHI: r7
      0x0786: PHI (r7v154 java.lang.Object) = (r7v25 java.lang.Object), (r7v158 java.lang.Object) binds: [B:406:0x077d, B:260:0x048b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.te4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int f(T r20) {
        /*
            Method dump skipped, instruction units count: 2452
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kd4.f(java.lang.Object):int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:73:0x016e, code lost:
    
        if (r0 == r15) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01aa, code lost:
    
        if (r0 == r15) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01ac, code lost:
    
        r2 = r0;
     */
    @Override // defpackage.te4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void g(T r23, byte[] r24, int r25, int r26, defpackage.i74 r27) throws com.google.android.gms.internal.clearcut.zzco {
        /*
            Method dump skipped, instruction units count: 530
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kd4.g(java.lang.Object, byte[], int, int, i74):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x03fa  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x040c  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x041e  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0430  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0442  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0454  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0466  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x046c  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x047a  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0480  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0490  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0496  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x04a2  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x04b4  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x04c5  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x04d6  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x04e7  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x04f8  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0509  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x051a  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0567  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x059f  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x05a7  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x05b5  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x05c3  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x05d1  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x05df  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x05ed  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x05fb  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0603  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x060b  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0613  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0621  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x062f  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x063d  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x064b  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0659  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0667  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0675  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0683  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x068e  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x06a3  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x06b4  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x06c5  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x06d6  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x06e7  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x06f8  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0709  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x071a  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x072b  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x073c  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x074d  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x075e  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x076f  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0780  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0791  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x07a2  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x07b3  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x07c4  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x07d5  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x07e6  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x07f7  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0808  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x081d  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x082e  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x083f  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0850  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0861  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0872  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0883  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0894  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x08a5  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x08b6  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x08bc  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x08cb  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x08dc  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x08ed  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x08fe  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x090f  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0920  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x0931  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0937  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0944  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x094a  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x0959  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x095f  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x096a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x097b  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x098b  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x099b  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x09ab  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x09bb  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x09cb  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x09db  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:469:0x052a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:571:0x09ea A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0266  */
    @Override // defpackage.te4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void h(T r17, defpackage.nh4 r18) {
        /*
            Method dump skipped, instruction units count: 2860
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kd4.h(java.lang.Object, nh4):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00e6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x010d A[SYNTHETIC] */
    @Override // defpackage.te4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean i(T r17) {
        /*
            Method dump skipped, instruction units count: 292
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kd4.i(java.lang.Object):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00d0 A[PHI: r2 r3 r15
      0x00d0: PHI (r2v49 int) = (r2v32 int), (r2v53 int) binds: [B:37:0x00cc, B:12:0x004e] A[DONT_GENERATE, DONT_INLINE]
      0x00d0: PHI (r3v20 java.lang.Object) = (r3v7 java.lang.Object), (r3v24 java.lang.Object) binds: [B:37:0x00cc, B:12:0x004e] A[DONT_GENERATE, DONT_INLINE]
      0x00d0: PHI (r15v7 java.lang.Object) = (r15v5 java.lang.Object), (r15v9 java.lang.Object) binds: [B:37:0x00cc, B:12:0x004e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int j(T r17, byte[] r18, int r19, int r20, int r21, int r22, int r23, int r24, int r25, long r26, int r28, defpackage.i74 r29) throws com.google.android.gms.internal.clearcut.zzco {
        /*
            Method dump skipped, instruction units count: 420
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kd4.j(java.lang.Object, byte[], int, int, int, int, int, int, int, long, int, i74):int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:151:0x029b, code lost:
    
        if (r32.b != 0) goto L160;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x029e, code lost:
    
        r4 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x029f, code lost:
    
        r13.b(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x02a2, code lost:
    
        if (r1 >= r22) goto L280;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x02a4, code lost:
    
        r4 = defpackage.je0.X(r20, r1, r32);
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x02aa, code lost:
    
        if (r23 != r32.a) goto L281;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x02ac, code lost:
    
        r1 = defpackage.je0.a0(r20, r4, r32);
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x02b4, code lost:
    
        if (r32.b == 0) goto L282;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x02b6, code lost:
    
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:242:0x01ab, code lost:
    
        r13.add(com.google.android.gms.internal.clearcut.zzbb.zzfi);
     */
    /* JADX WARN: Code restructure failed: missing block: B:243:0x01fe, code lost:
    
        r13.add("");
     */
    /* JADX WARN: Code restructure failed: missing block: B:245:0x029f, code lost:
    
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:316:?, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:317:?, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:318:?, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:319:?, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01a0, code lost:
    
        if (r4 == 0) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01a3, code lost:
    
        r13.add(com.google.android.gms.internal.clearcut.zzbb.zzb(r20, r1, r4));
        r1 = r1 + r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01ab, code lost:
    
        if (r1 >= r22) goto L265;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01ad, code lost:
    
        r4 = defpackage.je0.X(r20, r1, r32);
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01b3, code lost:
    
        if (r23 != r32.a) goto L266;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01b5, code lost:
    
        r1 = defpackage.je0.X(r20, r4, r32);
        r4 = r32.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01bb, code lost:
    
        if (r4 != 0) goto L264;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01bd, code lost:
    
        r13.add(com.google.android.gms.internal.clearcut.zzbb.zzfi);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0236  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:114:0x0214 -> B:107:0x01fa). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:126:0x0244 -> B:117:0x0220). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:159:0x02b4 -> B:153:0x029e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:96:0x01bb -> B:91:0x01a3). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int k(T r19, byte[] r20, int r21, int r22, int r23, int r24, int r25, int r26, long r27, int r29, long r30, defpackage.i74 r32) throws com.google.android.gms.internal.clearcut.zzco {
        /*
            Method dump skipped, instruction units count: 1102
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kd4.k(java.lang.Object, byte[], int, int, int, int, int, int, long, int, long, i74):int");
    }

    public final int l(Object obj, byte[] bArr, int i, int i2, int i3, long j, i74 i74Var) throws zzco {
        Unsafe unsafe = q;
        y(i3);
        Object object = unsafe.getObject(obj, j);
        if (this.p.b(object)) {
            Object objZzk = this.p.zzk();
            this.p.c(objZzk, object);
            unsafe.putObject(obj, j, objZzk);
            object = objZzk;
        }
        this.p.zzl();
        this.p.g(object);
        int iX = je0.X(bArr, i, i74Var);
        int i4 = i74Var.a;
        if (i4 < 0 || i4 > i2 - iX) {
            throw zzco.a();
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x03af A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int m(T r31, byte[] r32, int r33, int r34, int r35, defpackage.i74 r36) throws com.google.android.gms.internal.clearcut.zzco {
        /*
            Method dump skipped, instruction units count: 1172
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kd4.m(java.lang.Object, byte[], int, int, int, i74):int");
    }

    public final void s(T t, T t2, int i) {
        long jA = A(i) & 1048575;
        if (v(t2, i)) {
            Object objX = sg4.x(t, jA);
            Object objX2 = sg4.x(t2, jA);
            if (objX != null && objX2 != null) {
                sg4.i(t, jA, zzci.a(objX, objX2));
                D(t, i);
            } else if (objX2 != null) {
                sg4.i(t, jA, objX2);
                D(t, i);
            }
        }
    }

    public final <K, V> void u(nh4 nh4Var, int i, Object obj, int i2) {
        if (obj != null) {
            rc4 rc4Var = this.p;
            y(i2);
            rc4Var.zzl();
            Map<?, ?> mapF = this.p.f(obj);
            k84 k84Var = (k84) nh4Var;
            k84Var.getClass();
            Iterator<Map.Entry<?, ?>> it = mapF.entrySet().iterator();
            if (it.hasNext()) {
                Map.Entry<?, ?> next = it.next();
                k84Var.a.zzb(i, 2);
                next.getKey();
                next.getValue();
                throw null;
            }
        }
    }

    public final boolean v(T t, int i) {
        if (!this.h) {
            int iB = B(i);
            return (sg4.s(t, (long) (iB & 1048575)) & (1 << (iB >>> 20))) != 0;
        }
        int iA = A(i);
        long j = iA & 1048575;
        switch ((iA & 267386880) >>> 20) {
            case 0:
                return sg4.w(t, j) != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            case 1:
                return sg4.v(t, j) != 0.0f;
            case 2:
                return sg4.t(t, j) != 0;
            case 3:
                return sg4.t(t, j) != 0;
            case 4:
                return sg4.s(t, j) != 0;
            case 5:
                return sg4.t(t, j) != 0;
            case 6:
                return sg4.s(t, j) != 0;
            case 7:
                return sg4.u(t, j);
            case 8:
                Object objX = sg4.x(t, j);
                if (objX instanceof String) {
                    return !((String) objX).isEmpty();
                }
                if (objX instanceof zzbb) {
                    return !zzbb.zzfi.equals(objX);
                }
                throw new IllegalArgumentException();
            case 9:
                return sg4.x(t, j) != null;
            case 10:
                return !zzbb.zzfi.equals(sg4.x(t, j));
            case 11:
                return sg4.s(t, j) != 0;
            case 12:
                return sg4.s(t, j) != 0;
            case 13:
                return sg4.s(t, j) != 0;
            case 14:
                return sg4.t(t, j) != 0;
            case 15:
                return sg4.s(t, j) != 0;
            case 16:
                return sg4.t(t, j) != 0;
            case 17:
                return sg4.x(t, j) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    public final boolean w(T t, int i, int i2) {
        return sg4.s(t, (long) (B(i2) & 1048575)) == i;
    }

    public final te4 x(int i) {
        int i2 = (i / 4) << 1;
        Object[] objArr = this.b;
        te4 te4Var = (te4) objArr[i2];
        if (te4Var != null) {
            return te4Var;
        }
        te4<T> te4VarA = ke4.c.a((Class) objArr[i2 + 1]);
        this.b[i2] = te4VarA;
        return te4VarA;
    }

    public final Object y(int i) {
        return this.b[(i / 4) << 1];
    }

    public final zzck<?> z(int i) {
        return (zzck) this.b[((i / 4) << 1) + 1];
    }
}
