package defpackage;

import io.realm.l;
import java.io.Serializable;
import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
public class np extends lr2 implements Serializable, op {
    public static final String COL_BOOK_FILE = "file";
    public static final String COL_ID = "id";
    public static final String COL_PAGE_NO = "pageNo";
    private Date creationDate;
    private zn file;
    private int id;
    private String note;
    private int pageNo;
    private double percentage;

    /* JADX WARN: Multi-variable type inference failed */
    public np() {
        if (this instanceof nr2) {
            ((nr2) this).a();
        }
    }

    public static np getBookmark(l lVar, int i) {
        try {
            vr2 vr2VarM0 = lVar.m0(np.class);
            vr2VarM0.h(COL_PAGE_NO, Integer.valueOf(i));
            return (np) lVar.Z((np) vr2VarM0.p());
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public Date getCreationDate() {
        return realmGet$creationDate();
    }

    public zn getFile() {
        return realmGet$file();
    }

    public int getId() {
        return realmGet$id();
    }

    public String getNote() {
        return realmGet$note();
    }

    public int getPageNo() {
        return realmGet$pageNo();
    }

    public double getPercentage() {
        return realmGet$percentage();
    }

    public Date realmGet$creationDate() {
        return this.creationDate;
    }

    public zn realmGet$file() {
        return this.file;
    }

    public int realmGet$id() {
        return this.id;
    }

    public String realmGet$note() {
        return this.note;
    }

    public int realmGet$pageNo() {
        return this.pageNo;
    }

    public double realmGet$percentage() {
        return this.percentage;
    }

    public void realmSet$creationDate(Date date) {
        this.creationDate = date;
    }

    public void realmSet$file(zn znVar) {
        this.file = znVar;
    }

    public void realmSet$id(int i) {
        this.id = i;
    }

    public void realmSet$note(String str) {
        this.note = str;
    }

    public void realmSet$pageNo(int i) {
        this.pageNo = i;
    }

    public void realmSet$percentage(double d) {
        this.percentage = d;
    }

    public void setCreationDate(Date date) {
        realmSet$creationDate(date);
    }

    public void setFile(zn znVar) {
        realmSet$file(znVar);
    }

    public void setId(int i) {
        realmSet$id(i);
    }

    public void setNote(String str) {
        realmSet$note(str);
    }

    public void setPageNo(int i) {
        realmSet$pageNo(i);
    }

    public void setPercentage(double d) {
        realmSet$percentage(d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public np(int i, double d, String str, zn znVar) {
        if (this instanceof nr2) {
            ((nr2) this).a();
        }
        setPageNo(i);
        setPercentage(d);
        setNote(str);
        setCreationDate(new Date());
        setFile(znVar);
    }
}
