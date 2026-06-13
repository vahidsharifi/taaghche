package defpackage;

import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
public final class f91 {
    public int chapterIndex;
    public int colorIndex;
    public Date creationDate;
    public long endAtomId;
    public int endOffset;
    public String note;
    public String serverId;
    public long startAtomId;
    public int startOffset;

    public f91(Cdo cdo) {
        this.chapterIndex = cdo.getChapterIndex();
        this.colorIndex = cdo.getColorIndex();
        this.creationDate = cdo.getCreationDate();
        this.endAtomId = cdo.getEndAtomId();
        this.endOffset = cdo.getEndOffset();
        this.startAtomId = cdo.getStartAtomId();
        this.startOffset = cdo.getStartOffset();
        this.serverId = cdo.getServerId();
        this.note = cdo.getNote();
    }
}
