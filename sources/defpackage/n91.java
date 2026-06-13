package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public final class n91 extends fk2 implements Serializable {
    public int accountId;
    public s91[] added;
    public s91[] deleted;
    public s91[] updated;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n91(String str, int i, Cdo[] cdoArr) {
        super("", false, false);
        this.accountId = i;
        if (cdoArr != null) {
            this.added = new s91[getAddedHighlightsCount(cdoArr)];
            this.updated = new s91[getUpdatedHighlightsCount(cdoArr)];
            this.deleted = new s91[getDeletedHighlightsCount(cdoArr)];
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            for (int i5 = 0; i5 < cdoArr.length; i5++) {
                if (isAdded(cdoArr[i5])) {
                    this.added[i2] = new s91(cdoArr[i5]);
                    i2++;
                } else if (isUpdated(cdoArr[i5])) {
                    this.updated[i3] = new s91(cdoArr[i5]);
                    i3++;
                } else if (isDeleted(cdoArr[i5])) {
                    this.deleted[i4] = new s91(cdoArr[i5]);
                    i4++;
                }
            }
        }
    }

    private int getAddedHighlightsCount(Cdo[] cdoArr) {
        int i = 0;
        for (Cdo cdo : cdoArr) {
            if (isAdded(cdo)) {
                i++;
            }
        }
        return i;
    }

    private int getDeletedHighlightsCount(Cdo[] cdoArr) {
        int i = 0;
        for (Cdo cdo : cdoArr) {
            if (isDeleted(cdo)) {
                i++;
            }
        }
        return i;
    }

    private int getUpdatedHighlightsCount(Cdo[] cdoArr) {
        int i = 0;
        for (Cdo cdo : cdoArr) {
            if (isUpdated(cdo)) {
                i++;
            }
        }
        return i;
    }

    private boolean isAdded(Cdo cdo) {
        return !cdo.hasServerId();
    }

    private boolean isDeleted(Cdo cdo) {
        return cdo.getState() == 1;
    }

    private boolean isUpdated(Cdo cdo) {
        return cdo.hasServerId() && cdo.getState() == 0;
    }

    public boolean containsData() {
        s91[] s91VarArr;
        s91[] s91VarArr2;
        s91[] s91VarArr3 = this.added;
        return (s91VarArr3 != null && s91VarArr3.length > 0) || ((s91VarArr = this.updated) != null && s91VarArr.length > 0) || ((s91VarArr2 = this.deleted) != null && s91VarArr2.length > 0);
    }
}
