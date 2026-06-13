package androidx.navigation;

import android.os.Bundle;
import androidx.core.os.BundleKt;
import defpackage.bq0;
import defpackage.fm1;
import defpackage.jq3;
import defpackage.kb;
import defpackage.qe2;
import defpackage.y31;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TypeCastException;

/* JADX INFO: loaded from: classes.dex */
@NavDestinationDsl
public final class NavActionBuilder {
    private final Map<String, Object> defaultArguments = new LinkedHashMap();
    private int destinationId;
    private NavOptions navOptions;

    public final NavAction build$navigation_common_ktx_release() {
        Collection collectionL;
        Bundle bundleBundleOf;
        int i = this.destinationId;
        NavOptions navOptions = this.navOptions;
        if (this.defaultArguments.isEmpty()) {
            bundleBundleOf = null;
        } else {
            Map<String, Object> map = this.defaultArguments;
            kb.f(map, "<this>");
            if (map.size() == 0) {
                collectionL = bq0.a;
            } else {
                Iterator<Map.Entry<String, Object>> it = map.entrySet().iterator();
                if (it.hasNext()) {
                    Map.Entry<String, Object> next = it.next();
                    if (it.hasNext()) {
                        ArrayList arrayList = new ArrayList(map.size());
                        arrayList.add(new qe2(next.getKey(), next.getValue()));
                        do {
                            Map.Entry<String, Object> next2 = it.next();
                            arrayList.add(new qe2(next2.getKey(), next2.getValue()));
                        } while (it.hasNext());
                        collectionL = arrayList;
                    } else {
                        collectionL = fm1.l(new qe2(next.getKey(), next.getValue()));
                    }
                } else {
                    collectionL = bq0.a;
                }
            }
            Object[] array = collectionL.toArray(new qe2[0]);
            if (array == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            qe2[] qe2VarArr = (qe2[]) array;
            bundleBundleOf = BundleKt.bundleOf((qe2[]) Arrays.copyOf(qe2VarArr, qe2VarArr.length));
        }
        return new NavAction(i, navOptions, bundleBundleOf);
    }

    public final Map<String, Object> getDefaultArguments() {
        return this.defaultArguments;
    }

    public final int getDestinationId() {
        return this.destinationId;
    }

    public final void navOptions(y31<? super NavOptionsBuilder, jq3> y31Var) {
        kb.g(y31Var, "optionsBuilder");
        NavOptionsBuilder navOptionsBuilder = new NavOptionsBuilder();
        y31Var.invoke(navOptionsBuilder);
        this.navOptions = navOptionsBuilder.build$navigation_common_ktx_release();
    }

    public final void setDestinationId(int i) {
        this.destinationId = i;
    }
}
