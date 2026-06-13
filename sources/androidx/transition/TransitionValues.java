package androidx.transition;

import android.view.View;
import androidx.annotation.NonNull;
import defpackage.p12;
import defpackage.th3;
import defpackage.v1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class TransitionValues {
    public View view;
    public final Map<String, Object> values = new HashMap();
    public final ArrayList<Transition> mTargetedTransitions = new ArrayList<>();

    @Deprecated
    public TransitionValues() {
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof TransitionValues)) {
            return false;
        }
        TransitionValues transitionValues = (TransitionValues) obj;
        return this.view == transitionValues.view && this.values.equals(transitionValues.values);
    }

    public int hashCode() {
        return this.values.hashCode() + (this.view.hashCode() * 31);
    }

    public String toString() {
        StringBuilder sbA = p12.a("TransitionValues@");
        sbA.append(Integer.toHexString(hashCode()));
        sbA.append(":\n");
        StringBuilder sbE = v1.e(sbA.toString(), "    view = ");
        sbE.append(this.view);
        sbE.append("\n");
        String strA = th3.a(sbE.toString(), "    values:");
        for (String str : this.values.keySet()) {
            strA = strA + "    " + str + ": " + this.values.get(str) + "\n";
        }
        return strA;
    }

    public TransitionValues(@NonNull View view) {
        this.view = view;
    }
}
