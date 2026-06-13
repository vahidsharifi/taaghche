package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Px;
import androidx.annotation.RequiresApi;
import com.google.android.gms.analytics.ecommerce.Promotion;
import defpackage.a83;
import defpackage.b83;
import defpackage.ie0;
import defpackage.jj1;
import defpackage.jq3;
import defpackage.kb;
import defpackage.m41;
import defpackage.oa0;
import defpackage.wc0;
import defpackage.wx2;
import defpackage.x90;
import defpackage.xn1;
import defpackage.y31;
import defpackage.y73;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class ViewGroupKt {

    @ie0(c = "androidx.core.view.ViewGroupKt$descendants$1", f = "ViewGroup.kt", l = {118, 120}, m = "invokeSuspend")
    public static final class a extends wx2 implements m41<a83<? super View>, x90<? super jq3>, Object> {
        public ViewGroup b;
        public View c;
        public int d;
        public int e;
        public int f;
        public /* synthetic */ Object g;
        public final /* synthetic */ ViewGroup h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ViewGroup viewGroup, x90<? super a> x90Var) {
            super(x90Var);
            this.h = viewGroup;
        }

        @Override // defpackage.zi
        public final x90<jq3> create(Object obj, x90<?> x90Var) {
            a aVar = new a(this.h, x90Var);
            aVar.g = obj;
            return aVar;
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final Object mo4invoke(a83<? super View> a83Var, x90<? super jq3> x90Var) {
            return ((a) create(a83Var, x90Var)).invokeSuspend(jq3.a);
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x004c  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x0073  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x00a4  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x00ac  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0099 -> B:25:0x009b). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00a4 -> B:27:0x00aa). Please report as a decompilation issue!!! */
        @Override // defpackage.zi
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) throws java.lang.Throwable {
            /*
                r13 = this;
                ya0 r0 = defpackage.ya0.COROUTINE_SUSPENDED
                int r1 = r13.f
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L39
                if (r1 == r3) goto L26
                if (r1 != r2) goto L1e
                int r1 = r13.e
                int r4 = r13.d
                android.view.ViewGroup r5 = r13.b
                java.lang.Object r6 = r13.g
                a83 r6 = (defpackage.a83) r6
                defpackage.jk2.r(r14)
                r14 = r13
                r8 = r0
                r9 = r8
                goto L9b
            L1e:
                java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r14.<init>(r0)
                throw r14
            L26:
                int r1 = r13.e
                int r4 = r13.d
                android.view.View r5 = r13.c
                android.view.ViewGroup r6 = r13.b
                java.lang.Object r7 = r13.g
                a83 r7 = (defpackage.a83) r7
                defpackage.jk2.r(r14)
                r14 = r13
                r8 = r0
                r9 = r8
                goto L6f
            L39:
                defpackage.jk2.r(r14)
                java.lang.Object r14 = r13.g
                a83 r14 = (defpackage.a83) r14
                android.view.ViewGroup r1 = r13.h
                r4 = 0
                int r5 = r1.getChildCount()
                r6 = r13
                r7 = r0
                r8 = r7
            L4a:
                if (r4 >= r5) goto Lac
                android.view.View r9 = r1.getChildAt(r4)
                java.lang.String r10 = "getChildAt(index)"
                defpackage.kb.e(r9, r10)
                r6.g = r14
                r6.b = r1
                r6.c = r9
                r6.d = r4
                r6.e = r5
                r6.f = r3
                r14.a(r9, r6)
                if (r0 != r7) goto L67
                return r7
            L67:
                r11 = r7
                r7 = r14
                r14 = r6
                r6 = r1
                r1 = r5
                r5 = r9
                r9 = r8
                r8 = r11
            L6f:
                boolean r10 = r5 instanceof android.view.ViewGroup
                if (r10 == 0) goto La4
                android.view.ViewGroup r5 = (android.view.ViewGroup) r5
                y73 r5 = androidx.core.view.ViewGroupKt.getDescendants(r5)
                r14.g = r7
                r14.b = r6
                r10 = 0
                r14.c = r10
                r14.d = r4
                r14.e = r1
                r14.f = r2
                r7.getClass()
                java.util.Iterator r5 = r5.iterator()
                java.lang.Object r5 = r7.c(r5, r14)
                if (r5 != r9) goto L94
                goto L96
            L94:
                jq3 r5 = defpackage.jq3.a
            L96:
                if (r5 != r8) goto L99
                return r8
            L99:
                r5 = r6
                r6 = r7
            L9b:
                r7 = r8
                r8 = r9
                r11 = r6
                r6 = r14
                r14 = r11
                r12 = r5
                r5 = r1
                r1 = r12
                goto Laa
            La4:
                r5 = r1
                r1 = r6
                r6 = r14
                r14 = r7
                r7 = r8
                r8 = r9
            Laa:
                int r4 = r4 + r3
                goto L4a
            Lac:
                jq3 r14 = defpackage.jq3.a
                return r14
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.ViewGroupKt.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.ViewGroupKt$iterator$1, reason: invalid class name */
    public static final class AnonymousClass1 implements Iterator<View>, xn1 {
        public final /* synthetic */ ViewGroup $this_iterator;
        private int index;

        public AnonymousClass1(ViewGroup viewGroup) {
            this.$this_iterator = viewGroup;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.index < this.$this_iterator.getChildCount();
        }

        @Override // java.util.Iterator
        public void remove() {
            ViewGroup viewGroup = this.$this_iterator;
            int i = this.index - 1;
            this.index = i;
            viewGroup.removeViewAt(i);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Iterator
        public View next() {
            ViewGroup viewGroup = this.$this_iterator;
            int i = this.index;
            this.index = i + 1;
            View childAt = viewGroup.getChildAt(i);
            if (childAt != null) {
                return childAt;
            }
            throw new IndexOutOfBoundsException();
        }
    }

    public static final boolean contains(ViewGroup viewGroup, View view) {
        kb.f(viewGroup, "<this>");
        kb.f(view, Promotion.ACTION_VIEW);
        return viewGroup.indexOfChild(view) != -1;
    }

    public static final void forEach(ViewGroup viewGroup, y31<? super View, jq3> y31Var) {
        kb.f(viewGroup, "<this>");
        kb.f(y31Var, "action");
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            kb.e(childAt, "getChildAt(index)");
            y31Var.invoke(childAt);
        }
    }

    public static final void forEachIndexed(ViewGroup viewGroup, m41<? super Integer, ? super View, jq3> m41Var) {
        kb.f(viewGroup, "<this>");
        kb.f(m41Var, "action");
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            Integer numValueOf = Integer.valueOf(i);
            View childAt = viewGroup.getChildAt(i);
            kb.e(childAt, "getChildAt(index)");
            m41Var.mo4invoke(numValueOf, childAt);
        }
    }

    public static final View get(ViewGroup viewGroup, int i) {
        kb.f(viewGroup, "<this>");
        View childAt = viewGroup.getChildAt(i);
        if (childAt != null) {
            return childAt;
        }
        StringBuilder sbE = wc0.e("Index: ", i, ", Size: ");
        sbE.append(viewGroup.getChildCount());
        throw new IndexOutOfBoundsException(sbE.toString());
    }

    public static final y73<View> getChildren(final ViewGroup viewGroup) {
        kb.f(viewGroup, "<this>");
        return new y73<View>() { // from class: androidx.core.view.ViewGroupKt$children$1
            @Override // defpackage.y73
            public Iterator<View> iterator() {
                return ViewGroupKt.iterator(viewGroup);
            }
        };
    }

    public static final y73<View> getDescendants(ViewGroup viewGroup) {
        kb.f(viewGroup, "<this>");
        return new b83(new a(viewGroup, null));
    }

    public static final jj1 getIndices(ViewGroup viewGroup) {
        kb.f(viewGroup, "<this>");
        return oa0.i(0, viewGroup.getChildCount());
    }

    public static final int getSize(ViewGroup viewGroup) {
        kb.f(viewGroup, "<this>");
        return viewGroup.getChildCount();
    }

    public static final boolean isEmpty(ViewGroup viewGroup) {
        kb.f(viewGroup, "<this>");
        return viewGroup.getChildCount() == 0;
    }

    public static final boolean isNotEmpty(ViewGroup viewGroup) {
        kb.f(viewGroup, "<this>");
        return viewGroup.getChildCount() != 0;
    }

    public static final Iterator<View> iterator(ViewGroup viewGroup) {
        kb.f(viewGroup, "<this>");
        return new AnonymousClass1(viewGroup);
    }

    public static final void minusAssign(ViewGroup viewGroup, View view) {
        kb.f(viewGroup, "<this>");
        kb.f(view, Promotion.ACTION_VIEW);
        viewGroup.removeView(view);
    }

    public static final void plusAssign(ViewGroup viewGroup, View view) {
        kb.f(viewGroup, "<this>");
        kb.f(view, Promotion.ACTION_VIEW);
        viewGroup.addView(view);
    }

    public static final void setMargins(ViewGroup.MarginLayoutParams marginLayoutParams, @Px int i) {
        kb.f(marginLayoutParams, "<this>");
        marginLayoutParams.setMargins(i, i, i, i);
    }

    public static final void updateMargins(ViewGroup.MarginLayoutParams marginLayoutParams, @Px int i, @Px int i2, @Px int i3, @Px int i4) {
        kb.f(marginLayoutParams, "<this>");
        marginLayoutParams.setMargins(i, i2, i3, i4);
    }

    public static /* synthetic */ void updateMargins$default(ViewGroup.MarginLayoutParams marginLayoutParams, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = marginLayoutParams.leftMargin;
        }
        if ((i5 & 2) != 0) {
            i2 = marginLayoutParams.topMargin;
        }
        if ((i5 & 4) != 0) {
            i3 = marginLayoutParams.rightMargin;
        }
        if ((i5 & 8) != 0) {
            i4 = marginLayoutParams.bottomMargin;
        }
        kb.f(marginLayoutParams, "<this>");
        marginLayoutParams.setMargins(i, i2, i3, i4);
    }

    @RequiresApi(17)
    public static final void updateMarginsRelative(ViewGroup.MarginLayoutParams marginLayoutParams, @Px int i, @Px int i2, @Px int i3, @Px int i4) {
        kb.f(marginLayoutParams, "<this>");
        marginLayoutParams.setMarginStart(i);
        marginLayoutParams.topMargin = i2;
        marginLayoutParams.setMarginEnd(i3);
        marginLayoutParams.bottomMargin = i4;
    }

    public static /* synthetic */ void updateMarginsRelative$default(ViewGroup.MarginLayoutParams marginLayoutParams, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = marginLayoutParams.getMarginStart();
        }
        if ((i5 & 2) != 0) {
            i2 = marginLayoutParams.topMargin;
        }
        if ((i5 & 4) != 0) {
            i3 = marginLayoutParams.getMarginEnd();
        }
        if ((i5 & 8) != 0) {
            i4 = marginLayoutParams.bottomMargin;
        }
        kb.f(marginLayoutParams, "<this>");
        marginLayoutParams.setMarginStart(i);
        marginLayoutParams.topMargin = i2;
        marginLayoutParams.setMarginEnd(i3);
        marginLayoutParams.bottomMargin = i4;
    }
}
