package androidx.paging;

import androidx.annotation.VisibleForTesting;
import defpackage.jq3;
import defpackage.x90;

/* JADX INFO: loaded from: classes.dex */
@VisibleForTesting
public interface ActiveFlowTracker {

    public enum FlowType {
        PAGED_DATA_FLOW,
        PAGE_EVENT_FLOW
    }

    Object onComplete(FlowType flowType, x90<? super jq3> x90Var);

    Object onStart(FlowType flowType, x90<? super jq3> x90Var);
}
