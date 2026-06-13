package com.webengage.sdk.android.utils.htmlspanner;

import android.text.SpannableStringBuilder;
import com.webengage.sdk.android.Logger;
import defpackage.aj3;
import defpackage.p12;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Stack;

/* JADX INFO: loaded from: classes2.dex */
public class e {
    private Stack<d> a = new Stack<>();
    private Set<com.webengage.sdk.android.utils.htmlspanner.i.b> b = new HashSet();
    private Map<aj3, List<com.webengage.sdk.android.utils.htmlspanner.i.b>> c = new HashMap();

    public class a implements d {
        public final /* synthetic */ Object a;
        public final /* synthetic */ int b;
        public final /* synthetic */ int c;

        public a(Object obj, int i, int i2) {
            this.a = obj;
            this.b = i;
            this.c = i2;
        }

        @Override // com.webengage.sdk.android.utils.htmlspanner.d
        public void a(c cVar, SpannableStringBuilder spannableStringBuilder) {
            spannableStringBuilder.setSpan(this.a, this.b, this.c, 33);
        }
    }

    public com.webengage.sdk.android.utils.htmlspanner.n.a a(aj3 aj3Var, com.webengage.sdk.android.utils.htmlspanner.n.a aVar) {
        if (!this.c.containsKey(aj3Var)) {
            ArrayList arrayList = new ArrayList();
            for (com.webengage.sdk.android.utils.htmlspanner.i.b bVar : this.b) {
                if (bVar.a(aj3Var)) {
                    arrayList.add(bVar);
                }
            }
            this.c.put(aj3Var, arrayList);
        }
        Iterator<com.webengage.sdk.android.utils.htmlspanner.i.b> it = this.c.get(aj3Var).iterator();
        while (it.hasNext()) {
            aVar = it.next().a(aVar);
        }
        return aVar;
    }

    public void a(c cVar, SpannableStringBuilder spannableStringBuilder) {
        while (!this.a.isEmpty()) {
            this.a.pop().a(cVar, spannableStringBuilder);
        }
    }

    public void a(d dVar) {
        this.a.push(dVar);
    }

    public void a(com.webengage.sdk.android.utils.htmlspanner.i.b bVar) {
        this.b.add(bVar);
    }

    public void a(Object obj, int i, int i2) {
        if (i2 > i) {
            this.a.push(new a(obj, i, i2));
            return;
        }
        StringBuilder sbA = p12.a("refusing to put span of type ");
        sbA.append(obj.getClass().getSimpleName());
        sbA.append(" and length ");
        sbA.append(i2 - i);
        Logger.d("WebEngage", sbA.toString());
    }
}
