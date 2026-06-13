package defpackage;

import java.io.Serializable;
import java.util.Date;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public class up2 extends lr2 implements Serializable, vp2 {
    public static final String COL_ACCOUNT_ID = "accountId";
    public static final String COL_BOOK_ID = "bookId";
    public static final String COL_CLOSED_POSITION = "closedPosition";
    public static final String COL_CLOSED_TIME = "closedTime";
    public static final String COL_FILE_TYPE = "fileType";
    public static final String COL_ID = "id";
    public static final String COL_LOCAL_ID = "localId";
    public static final String COL_OPENED_POSITION = "openedPosition";
    public static final String COL_OPENED_TIME = "openedTime";
    public static final String COL_READ_TIME = "readTimeSec";
    public static final String COL_SIGN = "sign";
    public static final String READING_EVENT_CLASS = "ReadingEvent";
    private int accountId;
    private int bookId;
    private String closedPosition;
    private Date closedTime;
    private int fileType;
    private int id;
    private String localId;
    private String openedPosition;
    private Date openedTime;
    private String readTimeSec;
    private String sign;

    public static class a {
        private int account;
        private int book;
        private int fileType;
        private String openedPage;

        public a(int i, int i2) {
            this.account = i;
            this.book = i2;
        }

        public up2 build() {
            return new up2(this);
        }

        public a openPage(String str) {
            this.openedPage = str;
            return this;
        }

        public a type(int i) {
            this.fileType = i;
            return this;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public up2() {
        if (this instanceof nr2) {
            ((nr2) this).a();
        }
    }

    private void startRecord(int i, int i2, String str, int i3) {
        setLocalId(UUID.randomUUID().toString());
        setAccountId(i);
        setBookId(i2);
        setOpenedTime(new Date());
        setOpenedPosition(str);
        setFileType(i3);
    }

    public int getAccountId() {
        return realmGet$accountId();
    }

    public int getBookId() {
        return realmGet$bookId();
    }

    public String getClosedPosition() {
        return realmGet$closedPosition();
    }

    public Date getClosedTime() {
        return realmGet$closedTime();
    }

    public int getFileType() {
        return realmGet$fileType();
    }

    public int getId() {
        return realmGet$id();
    }

    public String getLocalId() {
        return realmGet$localId();
    }

    public String getOpenedPosition() {
        return realmGet$openedPosition();
    }

    public Date getOpenedTime() {
        return realmGet$openedTime();
    }

    public String getReadTimeSec() {
        return realmGet$readTimeSec();
    }

    public String getSign() {
        return realmGet$sign();
    }

    public int realmGet$accountId() {
        return this.accountId;
    }

    public int realmGet$bookId() {
        return this.bookId;
    }

    public String realmGet$closedPosition() {
        return this.closedPosition;
    }

    public Date realmGet$closedTime() {
        return this.closedTime;
    }

    public int realmGet$fileType() {
        return this.fileType;
    }

    public int realmGet$id() {
        return this.id;
    }

    public String realmGet$localId() {
        return this.localId;
    }

    public String realmGet$openedPosition() {
        return this.openedPosition;
    }

    public Date realmGet$openedTime() {
        return this.openedTime;
    }

    public String realmGet$readTimeSec() {
        return this.readTimeSec;
    }

    public String realmGet$sign() {
        return this.sign;
    }

    public void realmSet$accountId(int i) {
        this.accountId = i;
    }

    public void realmSet$bookId(int i) {
        this.bookId = i;
    }

    public void realmSet$closedPosition(String str) {
        this.closedPosition = str;
    }

    public void realmSet$closedTime(Date date) {
        this.closedTime = date;
    }

    public void realmSet$fileType(int i) {
        this.fileType = i;
    }

    public void realmSet$id(int i) {
        this.id = i;
    }

    public void realmSet$localId(String str) {
        this.localId = str;
    }

    public void realmSet$openedPosition(String str) {
        this.openedPosition = str;
    }

    public void realmSet$openedTime(Date date) {
        this.openedTime = date;
    }

    public void realmSet$readTimeSec(String str) {
        this.readTimeSec = str;
    }

    public void realmSet$sign(String str) {
        this.sign = str;
    }

    public void setAccountId(int i) {
        realmSet$accountId(i);
    }

    public void setBookId(int i) {
        realmSet$bookId(i);
    }

    public void setClosedPosition(String str) {
        realmSet$closedPosition(str);
    }

    public void setClosedTime(Date date) {
        realmSet$closedTime(date);
    }

    public void setFileType(int i) {
        realmSet$fileType(i);
    }

    public void setId(int i) {
        realmSet$id(i);
    }

    public void setLocalId(String str) {
        realmSet$localId(str);
    }

    public void setOpenedPosition(String str) {
        realmSet$openedPosition(str);
    }

    public void setOpenedTime(Date date) {
        realmSet$openedTime(date);
    }

    public void setReadTimeSec(String str) {
        realmSet$readTimeSec(str);
    }

    public void setSign(String str) {
        realmSet$sign(str);
    }

    public void stopRecord(String str, long j) {
        setClosedTime(new Date());
        setClosedPosition(str);
        setReadTimeSec(String.valueOf(j));
        getLocalId();
        getOpenedTime().toString();
        getClosedTime().toString();
        getOpenedPosition();
        getClosedPosition();
        getReadTimeSec();
        String.valueOf(getFileType());
        getAccountId();
        getBookId();
        setSign("");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public up2(a aVar) {
        if (this instanceof nr2) {
            ((nr2) this).a();
        }
        startRecord(aVar.account, aVar.book, aVar.openedPage, aVar.fileType);
    }
}
