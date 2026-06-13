package defpackage;

import android.content.Context;
import androidx.recyclerview.widget.DiffUtil;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class p43 extends ek {
    public static final DiffUtil.ItemCallback<x42> e = new a();
    public List<hy> c;
    public boolean d;

    public static final class a extends DiffUtil.ItemCallback<x42> {
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final boolean areContentsTheSame(x42 x42Var, x42 x42Var2) {
            x42 x42Var3 = x42Var;
            x42 x42Var4 = x42Var2;
            kb.f(x42Var3, "oldItem");
            kb.f(x42Var4, "newItem");
            if (!(x42Var3.a instanceof hy)) {
                return false;
            }
            boolean z = x42Var4.a instanceof hy;
            return false;
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final boolean areItemsTheSame(x42 x42Var, x42 x42Var2) {
            x42 x42Var3 = x42Var;
            x42 x42Var4 = x42Var2;
            kb.f(x42Var3, "oldItem");
            kb.f(x42Var4, "newItem");
            if (!(x42Var3.a instanceof hy)) {
                return false;
            }
            boolean z = x42Var4.a instanceof hy;
            return false;
        }
    }

    public p43(Context context, dn2 dn2Var) {
        super(context, dn2Var, e);
        this.c = new ArrayList();
        this.d = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002e  */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(defpackage.hy r13) {
        /*
            r12 = this;
            java.lang.String r0 = "rootCategory"
            defpackage.kb.f(r13, r0)
            java.util.List<hy> r0 = r12.c
            r0.clear()
            java.util.List<hy> r0 = r12.c
            java.util.List<hy> r1 = r13.children
            java.lang.String r2 = "rootCategory.children"
            defpackage.kb.e(r1, r2)
            r0.addAll(r1)
            int r0 = r13.id
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L2e
            java.util.List<hy> r0 = r13.children
            if (r0 == 0) goto L29
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L27
            goto L29
        L27:
            r0 = 0
            goto L2a
        L29:
            r0 = 1
        L2a:
            if (r0 != 0) goto L2e
            r0 = 1
            goto L2f
        L2e:
            r0 = 0
        L2f:
            if (r0 == 0) goto L6d
            java.util.List<hy> r0 = r12.c
            hy r11 = new hy
            int r4 = r13.id
            pk0 r5 = r13.getDestination()
            int r6 = r13.parent
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            android.content.Context r7 = r12.a
            android.content.res.Resources r7 = r7.getResources()
            r8 = 2131951673(0x7f130039, float:1.9539767E38)
            java.lang.String r7 = r7.getString(r8)
            r3.append(r7)
            r7 = 32
            r3.append(r7)
            java.lang.String r7 = r13.title
            r3.append(r7)
            java.lang.String r7 = r3.toString()
            java.lang.String r9 = r13.iconUrl
            int r10 = r13.viewType
            java.lang.String r8 = "#00a2a4"
            r3 = r11
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            r0.add(r2, r11)
        L6d:
            int r13 = r13.id
            if (r13 != 0) goto L72
            goto L73
        L72:
            r1 = 0
        L73:
            r12.d = r1
            java.util.List<hy> r13 = r12.c
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 10
            int r1 = defpackage.g50.s(r13, r1)
            r0.<init>(r1)
            java.util.Iterator r13 = r13.iterator()
        L86:
            boolean r1 = r13.hasNext()
            if (r1 == 0) goto L9b
            java.lang.Object r1 = r13.next()
            hy r1 = (defpackage.hy) r1
            x42 r3 = new x42
            r3.<init>(r1, r2)
            r0.add(r3)
            goto L86
        L9b:
            r12.submitList(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p43.c(hy):void");
    }
}
