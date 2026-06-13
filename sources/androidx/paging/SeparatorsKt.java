package androidx.paging;

import defpackage.fm1;
import defpackage.ie0;
import defpackage.j50;
import defpackage.jq3;
import defpackage.kb;
import defpackage.nd;
import defpackage.o41;
import defpackage.tz0;
import defpackage.ug1;
import defpackage.vz0;
import defpackage.x90;
import defpackage.xh3;
import defpackage.ya0;
import defpackage.z90;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class SeparatorsKt {

    /* JADX INFO: Add missing generic type declarations: [R, T] */
    @ie0(c = "androidx.paging.SeparatorsKt$insertEventSeparators$separatorState$1", f = "Separators.kt", l = {580}, m = "invokeSuspend")
    public static final class a<R, T> extends xh3 implements o41<T, T, x90<? super R>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public /* synthetic */ Object c;
        public final /* synthetic */ o41<T, T, x90<? super R>, Object> d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(o41<? super T, ? super T, ? super x90<? super R>, ? extends Object> o41Var, x90<? super a> x90Var) {
            super(3, x90Var);
            this.d = o41Var;
        }

        @Override // defpackage.o41
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            a aVar = new a(this.d, (x90) obj3);
            aVar.b = obj;
            aVar.c = obj2;
            return aVar.invokeSuspend(jq3.a);
        }

        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to androidx.paging.SeparatorsKt$a<R, T> for r5v1 'this'  java.lang.Object
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // defpackage.zi
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                ya0 r0 = defpackage.ya0.COROUTINE_SUSPENDED
                int r1 = r5.a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                defpackage.jk2.r(r6)
                goto L2a
            Ld:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L15:
                defpackage.jk2.r(r6)
                java.lang.Object r6 = r5.b
                java.lang.Object r1 = r5.c
                o41<T, T, x90<? super R>, java.lang.Object> r3 = r5.d
                r4 = 0
                r5.b = r4
                r5.a = r2
                java.lang.Object r6 = r3.invoke(r6, r1, r5)
                if (r6 != r0) goto L2a
                return r0
            L2a:
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.paging.SeparatorsKt.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @ie0(c = "androidx.paging.SeparatorsKt", f = "Separators.kt", l = {81}, m = "insertInternalSeparators")
    public static final class b<R, T extends R> extends z90 {
        public TransformablePage a;
        public o41 b;
        public ArrayList c;
        public ArrayList d;
        public Object e;
        public int f;
        public int g;
        public int h;
        public /* synthetic */ Object i;
        public int j;

        public b(x90<? super b> x90Var) {
            super(x90Var);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) {
            this.i = obj;
            this.j |= Integer.MIN_VALUE;
            return SeparatorsKt.insertInternalSeparators(null, null, this);
        }
    }

    public static final <T> void addSeparatorPage(List<TransformablePage<T>> list, T t, int[] iArr, int i, int i2) {
        kb.f(list, "<this>");
        kb.f(iArr, "originalPageOffsets");
        if (t == null) {
            return;
        }
        list.add(separatorPage(t, iArr, i, i2));
    }

    public static final <T extends R, R> tz0<PageEvent<R>> insertEventSeparators(final tz0<? extends PageEvent<T>> tz0Var, TerminalSeparatorType terminalSeparatorType, o41<? super T, ? super T, ? super x90<? super R>, ? extends Object> o41Var) {
        kb.f(tz0Var, "<this>");
        kb.f(terminalSeparatorType, "terminalSeparatorType");
        kb.f(o41Var, "generator");
        final SeparatorState separatorState = new SeparatorState(terminalSeparatorType, new a(o41Var, null));
        return new tz0<PageEvent<R>>() { // from class: androidx.paging.SeparatorsKt$insertEventSeparators$$inlined$map$1

            /* JADX INFO: Add missing generic type declarations: [T] */
            /* JADX INFO: renamed from: androidx.paging.SeparatorsKt$insertEventSeparators$$inlined$map$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements vz0<PageEvent<T>> {
                public final /* synthetic */ SeparatorState $separatorState$inlined;
                public final /* synthetic */ vz0 $this_unsafeFlow$inlined;

                /* JADX INFO: renamed from: androidx.paging.SeparatorsKt$insertEventSeparators$$inlined$map$1$2$1, reason: invalid class name */
                @ie0(c = "androidx.paging.SeparatorsKt$insertEventSeparators$$inlined$map$1$2", f = "Separators.kt", l = {137, 137}, m = "emit")
                public static final class AnonymousClass1 extends z90 {
                    public Object L$0;
                    public int label;
                    public /* synthetic */ Object result;

                    public AnonymousClass1(x90 x90Var) {
                        super(x90Var);
                    }

                    @Override // defpackage.zi
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(vz0 vz0Var, SeparatorState separatorState) {
                    this.$this_unsafeFlow$inlined = vz0Var;
                    this.$separatorState$inlined = separatorState;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // defpackage.vz0
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public java.lang.Object emit(java.lang.Object r7, defpackage.x90 r8) throws java.lang.Throwable {
                    /*
                        r6 = this;
                        boolean r0 = r8 instanceof androidx.paging.SeparatorsKt$insertEventSeparators$$inlined$map$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r8
                        androidx.paging.SeparatorsKt$insertEventSeparators$$inlined$map$1$2$1 r0 = (androidx.paging.SeparatorsKt$insertEventSeparators$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        androidx.paging.SeparatorsKt$insertEventSeparators$$inlined$map$1$2$1 r0 = new androidx.paging.SeparatorsKt$insertEventSeparators$$inlined$map$1$2$1
                        r0.<init>(r8)
                    L18:
                        java.lang.Object r8 = r0.result
                        ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
                        int r2 = r0.label
                        r3 = 2
                        r4 = 1
                        if (r2 == 0) goto L3a
                        if (r2 == r4) goto L32
                        if (r2 != r3) goto L2a
                        defpackage.jk2.r(r8)
                        goto L5d
                    L2a:
                        java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                        java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                        r7.<init>(r8)
                        throw r7
                    L32:
                        java.lang.Object r7 = r0.L$0
                        vz0 r7 = (defpackage.vz0) r7
                        defpackage.jk2.r(r8)
                        goto L51
                    L3a:
                        defpackage.jk2.r(r8)
                        vz0 r8 = r6.$this_unsafeFlow$inlined
                        androidx.paging.PageEvent r7 = (androidx.paging.PageEvent) r7
                        androidx.paging.SeparatorState r2 = r6.$separatorState$inlined
                        r0.L$0 = r8
                        r0.label = r4
                        java.lang.Object r7 = r2.a(r7, r0)
                        if (r7 != r1) goto L4e
                        return r1
                    L4e:
                        r5 = r8
                        r8 = r7
                        r7 = r5
                    L51:
                        r2 = 0
                        r0.L$0 = r2
                        r0.label = r3
                        java.lang.Object r7 = r7.emit(r8, r0)
                        if (r7 != r1) goto L5d
                        return r1
                    L5d:
                        jq3 r7 = defpackage.jq3.a
                        return r7
                    */
                    throw new UnsupportedOperationException("Method not decompiled: androidx.paging.SeparatorsKt$insertEventSeparators$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, x90):java.lang.Object");
                }
            }

            @Override // defpackage.tz0
            public Object collect(vz0 vz0Var, x90 x90Var) {
                Object objCollect = tz0Var.collect(new AnonymousClass2(vz0Var, separatorState), x90Var);
                return objCollect == ya0.COROUTINE_SUSPENDED ? objCollect : jq3.a;
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00d0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00d1 -> B:31:0x00da). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final <R, T extends R> java.lang.Object insertInternalSeparators(androidx.paging.TransformablePage<T> r12, defpackage.o41<? super T, ? super T, ? super defpackage.x90<? super R>, ? extends java.lang.Object> r13, defpackage.x90<? super androidx.paging.TransformablePage<R>> r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 284
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.SeparatorsKt.insertInternalSeparators(androidx.paging.TransformablePage, o41, x90):java.lang.Object");
    }

    public static final <T> TransformablePage<T> separatorPage(T t, int[] iArr, int i, int i2) {
        kb.f(t, "separator");
        kb.f(iArr, "originalPageOffsets");
        return new TransformablePage<>(iArr, fm1.l(t), i, fm1.l(Integer.valueOf(i2)));
    }

    public static final <R, T extends R> void addSeparatorPage(List<TransformablePage<R>> list, R r, TransformablePage<T> transformablePage, TransformablePage<T> transformablePage2, int i, int i2) {
        List listU;
        kb.f(list, "<this>");
        int[] originalPageOffsets = transformablePage == null ? null : transformablePage.getOriginalPageOffsets();
        int[] originalPageOffsets2 = transformablePage2 != null ? transformablePage2.getOriginalPageOffsets() : null;
        if (originalPageOffsets != null && originalPageOffsets2 != null) {
            int length = originalPageOffsets.length;
            int length2 = originalPageOffsets2.length;
            int[] iArrCopyOf = Arrays.copyOf(originalPageOffsets, length + length2);
            System.arraycopy(originalPageOffsets2, 0, iArrCopyOf, length, length2);
            kb.e(iArrCopyOf, "result");
            LinkedHashSet linkedHashSet = new LinkedHashSet(ug1.b(iArrCopyOf.length));
            for (int i3 : iArrCopyOf) {
                linkedHashSet.add(Integer.valueOf(i3));
            }
            List listF = j50.F(linkedHashSet);
            if (listF.size() <= 1) {
                listU = j50.F(listF);
            } else {
                Object[] array = listF.toArray(new Comparable[0]);
                kb.d(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                Comparable[] comparableArr = (Comparable[]) array;
                if (comparableArr.length > 1) {
                    Arrays.sort(comparableArr);
                }
                listU = nd.u(comparableArr);
            }
            originalPageOffsets = j50.E(listU);
        } else if (originalPageOffsets == null && originalPageOffsets2 != null) {
            originalPageOffsets = originalPageOffsets2;
        } else if (originalPageOffsets == null || originalPageOffsets2 != null) {
            throw new IllegalArgumentException("Separator page expected adjacentPageBefore or adjacentPageAfter, but both were null.");
        }
        addSeparatorPage(list, r, originalPageOffsets, i, i2);
    }
}
