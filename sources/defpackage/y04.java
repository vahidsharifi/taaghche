package defpackage;

import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.location.ActivityTransition;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public final class y04 implements Comparator {
    public final /* synthetic */ int a;

    public /* synthetic */ y04(int i) {
        this.a = i;
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                return ((Scope) obj).getScopeUri().compareTo(((Scope) obj2).getScopeUri());
            default:
                ActivityTransition activityTransition = (ActivityTransition) obj;
                ActivityTransition activityTransition2 = (ActivityTransition) obj2;
                Preconditions.checkNotNull(activityTransition);
                Preconditions.checkNotNull(activityTransition2);
                int activityType = activityTransition.getActivityType();
                int activityType2 = activityTransition2.getActivityType();
                int i = 1;
                if (activityType == activityType2) {
                    int transitionType = activityTransition.getTransitionType();
                    int transitionType2 = activityTransition2.getTransitionType();
                    if (transitionType == transitionType2) {
                        i = 0;
                    } else if (transitionType < transitionType2) {
                        i = -1;
                    }
                } else if (activityType < activityType2) {
                    return -1;
                }
                return i;
        }
    }
}
