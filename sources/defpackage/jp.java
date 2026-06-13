package defpackage;

import android.content.Context;
import android.os.Bundle;
import androidx.core.internal.view.SupportMenu;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.realm.l;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class jp extends lr2 implements Serializable, mp {
    public static final String BOOK_WRAPPER_CLASS = "BookWrapper";
    private static final String BUNDLE_KEY = "ir.mservices.mybook.BOOK_WRAPPER";
    public static final String COL_ARE_AUDIO_FILSE_DOWNLOADED = "areAudioFilesDownloaded";
    public static final String COL_AUTHORS = "authors";
    public static final String COL_BEFORE_OFF_PRICE = "beforeOffPrice";
    public static final String COL_BOOK_OWNERS = "bookOwners";
    public static final String COL_CATEGORIES = "categories";
    public static final String COL_CLOUD_BOOK = "cloudBook";
    public static final String COL_COVER_URI = "coverUri";
    public static final String COL_CREATION_TIME = "creationTime";
    public static final String COL_CURRENCY_BEFORE_OFF_PRICE = "currencyBeforeOffPrice";
    public static final String COL_CURRENCY_PRICE = "currencyPrice";
    public static final String COL_DESCRIPTION = "description";
    public static final String COL_DESTINATION = "destination";
    public static final String COL_DONE_DATE = "doneDate";
    public static final String COL_DONE_TIME = "doneTime";
    public static final String COL_DOWNLOADS = "downloads";
    public static final String COL_DOWNLOAD_DATE = "downloadDate";
    public static final String COL_EPUB_LAST_READ_PAGE = "epubLastReadPage";
    public static final String COL_FILES = "files";
    public static final String COL_FILE_REFS = "fileRefs";
    public static final String COL_FIRST_PUBLISH_DATE = "firstPublishDate";
    public static final String COL_HEADER_COLOR = "headerColor";
    public static final String COL_HIGHLIGHTS = "highlights";
    public static final String COL_HIGHLIGHT_VERSION_NUMBER = "highlightVersionNumber";
    public static final String COL_ID = "id";
    public static final String COL_ISBN = "ISBN";
    public static final String COL_IS_ON_DESK = "isOnDesk";
    public static final String COL_IS_PINNED_TO_DESK = "isPinnedToDesk";
    public static final String COL_IS_RTL = "isRtl";
    public static final String COL_IS_SUBSCRIPTION_AVAILABLE = "subscriptionAvailable";
    public static final String COL_LABELS = "labels";
    public static final String COL_LAST_ACTIVITY_TIME = "lastActivityTime";
    public static final String COL_LAST_AUDIO_FILE_INDEX = "lastAudioFileIndex";
    public static final String COL_LAST_AUDIO_FILE_POSITION = "lastAudioFilePosition";
    public static final String COL_LAST_OPEN_DATE = "lastOpennedDate";
    public static final String COL_LAST_READING_TIME = "lastReadingTime";
    public static final String COL_METADATA = "metaData";
    public static final String COL_NEWSLETTER_DATE = "newsItemCreationDate";
    public static final String COL_NEWSLETTER_ID = "newsletterId";
    public static final String COL_NEWSLETTER_SUBSCRIBED = "newsletterSubscribed";
    public static final String COL_NUMBER_OF_PAGES = "numberOfPages";
    public static final String COL_OFF_TEXT = "offText";
    public static final String COL_OWNERSHIP_STATE = "ownershipState";
    public static final String COL_PHYSICAL_PRICE = "PhysicalPrice";
    public static final String COL_PRESENT_FILE_FILTER = "presentFileFilter";
    public static final String COL_PRICE = "price";
    public static final String COL_PRICE_COLOR = "priceColor";
    public static final String COL_PUBLISHER = "publisher";
    public static final String COL_PUBLISHER_ID = "PublisherID";
    public static final String COL_PUBLISH_DATE = "publishDate";
    public static final String COL_RATES = "rates";
    public static final String COL_RATING = "rating";
    public static final String COL_READ = "read";
    public static final String COL_READ_PORTION = "readPortion";
    public static final String COL_RECOMMENDATION = "recommendation";
    public static final String COL_REF_ID = "refId";
    public static final String COL_SHARE_URI = "shareUri";
    public static final String COL_SHOW_OVERLAY = "showOverlay";
    public static final String COL_STICKER = "sticker";
    public static final String COL_SUBSCRIPTIONS = "subscriptions";
    public static final String COL_SUBTITLE = "subtitle";
    public static final String COL_TAG_REFS = "tagRefs";
    public static final String COL_TITLE = "title";
    public static final String COL_TYPE = "type";
    public static final String COL_USER_CATEGORY = "libraryUserCategories";
    public static final int FILTER_AUDIO_BOOK = 4;
    public static final int FILTER_BOOKS_ANY_FILE = 3;
    public static final int FILTER_BOOKS_HAVE_COMPLETE_FILE = 1;
    public static final int FILTER_BOOKS_HAVE_NO_FILE = 0;
    public static final int FILTER_BOOKS_HAVE_PREVIEW_FILE = 2;
    public static final int FILTER_READER_BOOK = 5;
    public static final int FILTER_READER_EXCLUDE_PREVIEW_BOOK = 7;
    public static final int FILTER_SUBSCRIBED_BOOK = 6;
    public static final int OWNERSHIP_STATE_BORROWED = 11;
    public static final int OWNERSHIP_STATE_IN_LIBRARY = 10;
    public static final int OWNERSHIP_STATE_None = 0;
    public static final int TAB_COMMENTS = 1;
    public static final int TAB_DETAILS = 0;
    public static final int TAB_QUOTES = 3;
    public static final int TAB_TOC = 2;
    private static final long serialVersionUID = 6621740700566753181L;
    private String ISBN;
    private int PhysicalPrice;
    private int PublisherID;
    private boolean areAudioFilesDownloaded;
    private ArrayList<bg> authors;
    private String authorsJSON;
    private int beforeOffPrice;
    private ArrayList<hy> categories;
    private boolean cloudBook;
    private ArrayList<an> correspondingBooks;
    private String coverUri;
    private long creationTime;
    private float currencyBeforeOffPrice;
    private float currencyPrice;
    private String description;
    private int destination;
    private String doneDate;
    private long doneTime;
    private Date downloadDate;
    private boolean encrypted;
    private String epubLastReadPage;
    private fr2<zn> fileRefs;
    private ArrayList<zn> files;
    private String finishDate;
    private long finishTime;
    private String firstPublishDate;
    private boolean hasPhysicalEdition;
    private String headerColor;
    private String highlightVersionNumber;
    private int hintColor;
    private String hintText;
    private String htmlDescription;
    private int id;
    private boolean isOnDesk;
    private boolean isPinnedToDesk;
    private boolean isRtl;
    private boolean isSubscribedToNewsletter;
    private ArrayList<w61> labels;
    private long lastActivityTime;
    private int lastAudioFileIndex;
    private int lastAudioFilePosition;
    private int lastReadPage;
    private long lastReadingTime;
    private fr2<qs1> libraryUserCategories;
    private String newsItemCreationDate;
    private int newsletterId;
    private int numberOfPages;
    private String offText;
    private int ownershipState;
    private b physical;
    private int presentFileFilter;
    private int price;
    private String priceColor;
    private String publishDate;
    private String publisher;
    private po2[] rateDetails;
    private ArrayList<qo2> rates;
    private String ratesJSON;
    private float rating;
    private boolean read;
    private double readPortion;
    private String recommendation;
    private String refId;
    private ArrayList<vn> reviews;
    private String shareText;
    private String shareUri;
    private boolean showOverlay;
    private int state;
    private int status;
    private String sticker;
    private boolean subscriptionAvailable;
    private fr2<w61> tagRefs;
    private String title;
    private String type;

    /* JADX INFO: loaded from: classes3.dex */
    public interface a {
        void onDeleteAudioFiles(zn znVar, boolean z);
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static class b implements Serializable {
        private static final long serialVersionUID = 1031075742925797122L;
        public String imageUri;
        public boolean isExternal;
        public int price;
        public String title;
        public String url;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public jp() {
        if (this instanceof nr2) {
            ((nr2) this).a();
        }
        realmSet$isRtl(true);
        this.hintColor = SupportMenu.CATEGORY_MASK;
        realmSet$readPortion(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        realmSet$lastReadPage(0);
        realmSet$lastAudioFileIndex(0);
        realmSet$lastAudioFilePosition(0);
        this.cloudBook = false;
        this.hasPhysicalEdition = false;
        realmSet$highlightVersionNumber("");
    }

    private void deleteFilesFromStorage(List<String> list) {
        if (list != null) {
            for (String str : list) {
                try {
                    File file = new File(str);
                    if (file.exists()) {
                        file.delete();
                    }
                    File file2 = new File(str + ".cached");
                    if (file2.exists()) {
                        file2.delete();
                    }
                } catch (Exception e) {
                    pa.d(e);
                    pa.i(e);
                }
            }
        }
    }

    public static jp deserialize(Bundle bundle) {
        String str = (String) bundle.get(BUNDLE_KEY);
        try {
            z71 z71Var = new z71();
            z71Var.b(jp.class, new kp());
            z71Var.b(zn.class, new bo());
            return (jp) z71Var.a().c(str, jp.class);
        } catch (Exception e) {
            pa.d(e);
            pa.i(e);
            e.printStackTrace();
            return null;
        }
    }

    private Integer[] findAllDownloadIds() {
        ArrayList arrayList = new ArrayList();
        if (!isAudioBook()) {
            int downloadId = getDownloadId(false);
            int downloadId2 = getDownloadId(true);
            arrayList.add(Integer.valueOf(downloadId));
            arrayList.add(Integer.valueOf(downloadId2));
        } else if (getAudioFilesOnLocal() != null && !getAudioFilesOnLocal().isEmpty()) {
            for (zn znVar : getAudioFilesOnLocal()) {
                if (znVar.getDownloadId() != -4) {
                    arrayList.add(Integer.valueOf(znVar.getDownloadId()));
                }
            }
        }
        return (Integer[]) arrayList.toArray(new Integer[arrayList.size()]);
    }

    private int findPosition(int i) {
        for (int i2 = 0; i2 < realmGet$fileRefs().size(); i2++) {
            if (((zn) realmGet$fileRefs().get(i2)).getId() == i) {
                return i2;
            }
        }
        return -1;
    }

    public static String getBookWrapperClass() {
        return BOOK_WRAPPER_CLASS;
    }

    private void refreshPresentFileFilter() {
        int i = 0;
        if (realmGet$fileRefs() != null) {
            Iterator it = realmGet$fileRefs().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                zn znVar = (zn) it.next();
                if (znVar.isBookCompleteVersion()) {
                    i = 1;
                    break;
                } else if (znVar.isBookPreviewVersion()) {
                    i = 2;
                } else if (znVar.isAudioFile()) {
                    i = 4;
                }
            }
        }
        setPresentFileFilter(i);
    }

    private static zn selectFileFromCollection(boolean z, Collection<zn> collection) {
        zn znVar = null;
        if (collection != null) {
            if (z) {
                for (zn znVar2 : collection) {
                    if (znVar2.isBookPreviewVersion()) {
                        return znVar2;
                    }
                }
            } else {
                for (zn znVar3 : collection) {
                    if (znVar3.getType() == 3) {
                        return znVar3;
                    }
                    if (znVar3.getType() == 1) {
                        znVar = znVar3;
                    }
                }
            }
        }
        return znVar;
    }

    private void updateTags(l lVar) {
        if (realmGet$tagRefs() == null) {
            realmSet$tagRefs(new fr2());
        }
        List listA0 = lVar.a0(realmGet$tagRefs());
        ArrayList arrayList = new ArrayList();
        ArrayList<w61> arrayList2 = new ArrayList();
        int iIncrement = as2.increment(lVar.m0(w61.class).u());
        w61 w61Var = new w61(3, getPublisherID(), getPublisher(), this);
        w61Var.setId(iIncrement);
        w61Var.setBook(this);
        arrayList.add(w61Var);
        if (!listA0.contains(w61Var)) {
            arrayList2.add(w61Var);
        }
        int i = iIncrement + 1;
        ArrayList<bg> authorList = getAuthorList();
        if (authorList != null) {
            for (bg bgVar : authorList) {
                w61 w61Var2 = new w61(1, bgVar.id, bgVar.getFullName(), this);
                w61Var2.setId(i);
                w61Var2.setBook(this);
                arrayList.add(w61Var2);
                if (!listA0.contains(w61Var2)) {
                    arrayList2.add(w61Var2);
                }
                i++;
            }
        }
        if (getCategories() != null) {
            for (hy hyVar : getCategories()) {
                w61 w61Var3 = new w61(4, hyVar.id, hyVar.title, this);
                w61Var3.setId(i);
                w61Var3.setBook(this);
                arrayList.add(w61Var3);
                if (!listA0.contains(w61Var3)) {
                    arrayList2.add(w61Var3);
                }
                i++;
            }
        }
        if (getLabels() != null) {
            for (w61 w61Var4 : getLabels()) {
                w61 w61Var5 = new w61(2, w61Var4.getTagID(), w61Var4.getTag(), this);
                w61Var5.setId(i);
                w61Var5.setBook(this);
                arrayList.add(w61Var5);
                if (!listA0.contains(w61Var5)) {
                    arrayList2.add(w61Var5);
                }
                i++;
            }
        }
        int i2 = 0;
        int i3 = 0;
        while (i3 < listA0.size()) {
            if (!arrayList.contains(listA0.get(i3))) {
                ((w61) realmGet$tagRefs().get(i3)).deleteFromRealm();
                listA0.remove(i3);
                i3--;
            }
            i3++;
        }
        for (w61 w61Var6 : arrayList2) {
            if (!listA0.contains(w61Var6)) {
                realmGet$tagRefs().add(w61Var6);
            }
        }
        while (i2 < listA0.size()) {
            w61 w61Var7 = (w61) listA0.get(i2);
            i2++;
            int i4 = i2;
            while (i4 < listA0.size()) {
                if (w61Var7.equals(listA0.get(i4))) {
                    listA0.remove(i4);
                    ((w61) realmGet$tagRefs().get(i4)).deleteFromRealm();
                    i4--;
                }
                i4++;
            }
        }
    }

    public boolean addFile(l lVar, zn znVar, boolean z) {
        if (z) {
            ArrayList<zn> arrayList = new ArrayList<>();
            arrayList.add(znVar);
            return addFiles(lVar, arrayList);
        }
        int iIncrement = as2.increment(lVar.m0(zn.class).u());
        if (realmGet$fileRefs() == null) {
            realmSet$fileRefs(new fr2());
        }
        znVar.setBook(this);
        if (znVar.getId() == 0) {
            znVar.setId(iIncrement);
        }
        realmGet$fileRefs().add(znVar);
        refreshPresentFileFilter();
        lVar.k0(this);
        return true;
    }

    public synchronized boolean addFiles(l lVar, ArrayList<zn> arrayList) {
        try {
            lVar.beginTransaction();
            int iIncrement = as2.increment(lVar.m0(zn.class).u());
            if (realmGet$fileRefs() == null) {
                realmSet$fileRefs(new fr2());
            }
            for (zn znVar : arrayList) {
                znVar.setBook(this);
                if (znVar.getId() == 0) {
                    znVar.setId(iIncrement);
                    iIncrement++;
                }
                realmGet$fileRefs().add(znVar);
            }
            refreshPresentFileFilter();
            lVar.k0(this);
            lVar.g();
        } catch (Exception e) {
            pa.d(e);
            pa.i(e);
            lVar.a();
            e.printStackTrace();
            return false;
        }
        return true;
    }

    public void addLibraryUserCategory(qs1 qs1Var) {
        if (realmGet$libraryUserCategories() == null) {
            realmSet$libraryUserCategories(new fr2());
        }
        if (realmGet$libraryUserCategories().contains(qs1Var)) {
            return;
        }
        realmGet$libraryUserCategories().add(qs1Var);
    }

    public boolean addTag(l lVar, w61 w61Var) {
        try {
            lVar.beginTransaction();
            if (realmGet$tagRefs() == null) {
                realmSet$tagRefs(new fr2());
            }
            realmGet$tagRefs().add(w61Var);
            w61Var.setBook(this);
            w61Var.setId(as2.increment(lVar.m0(w61.class).u()));
            lVar.k0(this);
            lVar.g();
            return true;
        } catch (Exception e) {
            pa.d(e);
            pa.i(e);
            lVar.a();
            e.printStackTrace();
            return false;
        }
    }

    public boolean areAudioFilesDownloaded() {
        return realmGet$areAudioFilesDownloaded();
    }

    public void clearDbFiles() {
        setPresentFileFilter(0);
        realmSet$fileRefs(new fr2());
        realmSet$tagRefs(new fr2());
        setOwnershipState(0);
        setRead(false);
        setHighlightVersionNumber("");
    }

    public void copyLastPosition(jp jpVar) {
        if (jpVar == null) {
            return;
        }
        setLastReadPage(jpVar.getLastReadPage());
        setEpubLastReadPage(jpVar.getEpubLastReadPage());
        setLastAudioFileIndex(jpVar.getLastAudioFileIndex());
        setLastAudioFilePosition(jpVar.getLastAudioFilePosition());
    }

    public void copyServerObject(jp jpVar) {
        setTitle(jpVar.getTitle());
        setDescription(jpVar.getDescription());
        setDestination(jpVar.getDestination());
        setPublisher(jpVar.getPublisher());
        setPublisherID(jpVar.getPublisherID());
        setRtl(jpVar.isRtl());
        setType(jpVar.getType());
        setNumberOfPages(jpVar.getNumberOfPages());
        realmSet$price(jpVar.realmGet$price());
        setPhysicalPrice(jpVar.getPhysicalPrice());
        setRating(jpVar.getRating());
        setISBN(jpVar.getISBN());
        setFirstPublishDate(jpVar.getFirstPublishDate());
        setPublishDate(jpVar.getPublishDate());
        setRates(jpVar.getRates());
        setRateDetails(jpVar.getRateDetails());
        setAuthors(jpVar.getAuthors());
        setCategories(jpVar.getCategories());
        setLabels(jpVar.getLabels());
        setFiles(jpVar.getFiles());
        setSubscriptionAvailable(jpVar.isSubscriptionAvailable());
        setSticker(jpVar.getSticker());
        setPriceColor(jpVar.getPriceColor());
        setHeaderColor(jpVar.getHeaderColor());
        setOffText(jpVar.getOffText());
        setBeforeOffPrice(jpVar.getBeforeOffPrice());
        setCoverUri(jpVar.getCoverUri());
        setShareText(jpVar.getShareText());
        setPhysical(jpVar.getPhysical());
        setState(jpVar.getState());
        setEncrypted(jpVar.isEncrypted());
        setCorrespondingBooks(jpVar.getCorrespondingBooks());
        setShowOverlay(jpVar.isShowOverlay());
        setReviews(jpVar.getReviews());
        setRefId(jpVar.getRefId());
    }

    public int delete(rt0 rt0Var) {
        boolean zIsAudioBook = isAudioBook();
        int id = getId();
        Integer[] numArrFindAllDownloadIds = findAllDownloadIds();
        ArrayList arrayList = new ArrayList();
        if (realmGet$fileRefs() != null) {
            while (realmGet$fileRefs().size() > 0) {
                if (((zn) realmGet$fileRefs().get(0)).getStoragePath() != null) {
                    arrayList.add(((zn) realmGet$fileRefs().get(0)).getStoragePath());
                }
                ((zn) realmGet$fileRefs().get(0)).delete();
            }
        }
        setPresentFileFilter(0);
        setHighlightVersionNumber("");
        setEpubLastReadPage("");
        setLastReadPage(0);
        setReadPortion(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        setLastAudioFilePosition(0);
        setLastAudioFileIndex(0);
        if (realmGet$tagRefs() != null) {
            realmGet$tagRefs().g();
        }
        deleteFromRealm();
        deleteFilesFromStorage(arrayList);
        rt0Var.d(new xn(id, numArrFindAllDownloadIds, zIsAudioBook));
        return arrayList.size();
    }

    public int deleteAudioFiles(rt0 rt0Var) {
        Integer[] numArrFindAllDownloadIds = findAllDownloadIds();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i < realmGet$fileRefs().size()) {
            if (((zn) realmGet$fileRefs().get(i)).getType() == 8) {
                if (((zn) realmGet$fileRefs().get(i)).getDownloadId() != -4) {
                    arrayList.add(((zn) realmGet$fileRefs().get(i)).getStoragePath());
                }
                ((zn) realmGet$fileRefs().get(i)).delete();
                i--;
            }
            i++;
        }
        setPresentFileFilter(0);
        setLastAudioFileIndex(0);
        setLastAudioFilePosition(0);
        deleteFilesFromStorage(arrayList);
        rt0Var.d(new xn(getId(), numArrFindAllDownloadIds, isAudioBook()));
        return arrayList.size();
    }

    public void deleteFrontCover() {
        ArrayList arrayList = new ArrayList();
        for (int size = realmGet$fileRefs().size() - 1; size >= 0; size--) {
            if (((zn) realmGet$fileRefs().get(size)).getType() == 6) {
                arrayList.add(((zn) realmGet$fileRefs().get(size)).getStoragePath());
                ((zn) realmGet$fileRefs().get(size)).delete();
            }
        }
        deleteFilesFromStorage(arrayList);
    }

    public int deleteReaderFiles(rt0 rt0Var) {
        Integer[] numArrFindAllDownloadIds = findAllDownloadIds();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i < realmGet$fileRefs().size()) {
            if (((zn) realmGet$fileRefs().get(i)).getType() != 6) {
                arrayList.add(((zn) realmGet$fileRefs().get(i)).getStoragePath());
                ((zn) realmGet$fileRefs().get(i)).delete();
                i--;
            }
            i++;
        }
        setPresentFileFilter(0);
        deleteFilesFromStorage(arrayList);
        rt0Var.d(new xn(getId(), numArrFindAllDownloadIds, isAudioBook()));
        return arrayList.size();
    }

    public boolean equals(Object obj) {
        return (obj instanceof jp) && getId() == ((jp) obj).getId();
    }

    public ArrayList<zn> getAudioFileOnServer() {
        ArrayList<zn> arrayList = new ArrayList<>();
        if (getFiles() != null) {
            int i = 0;
            for (zn znVar : getFiles()) {
                if (znVar.getType() == 8) {
                    znVar.setSequenceNo(i);
                    arrayList.add(znVar);
                    i++;
                }
            }
        }
        return arrayList;
    }

    public ArrayList<zn> getAudioFilesOnLocal() {
        if (realmGet$fileRefs() == null) {
            return null;
        }
        ArrayList<zn> arrayList = new ArrayList<>();
        for (zn znVar : realmGet$fileRefs()) {
            if (znVar.getType() == 8) {
                arrayList.add(znVar);
            }
        }
        return arrayList;
    }

    public ArrayList<bg> getAuthorList() {
        bg[] bgVarArr;
        if (getAuthors() == null && getAuthorsJSON() != null && (bgVarArr = (bg[]) new y71().c(getAuthorsJSON(), bg[].class)) != null) {
            setAuthors(new ArrayList<>(Arrays.asList(bgVarArr)));
        }
        if (getAuthors() == null) {
            setAuthors(new ArrayList<>());
        }
        return getAuthors();
    }

    public ArrayList<bg> getAuthorListByType(int i) {
        getAuthorList();
        ArrayList<bg> arrayList = new ArrayList<>();
        if (getAuthors() == null) {
            return arrayList;
        }
        for (bg bgVar : getAuthors()) {
            if (bgVar.type == i) {
                arrayList.add(bgVar);
            }
        }
        return arrayList;
    }

    public ArrayList<bg> getAuthors() {
        return this.authors;
    }

    public String getAuthorsJSON() {
        return realmGet$authorsJSON();
    }

    public String getAuthorsStringByType(int i) {
        getAuthorList();
        if (getAuthors() == null) {
            return null;
        }
        String string = "";
        for (bg bgVar : getAuthors()) {
            if (bgVar.type == i) {
                StringBuilder sbA = p12.a(string);
                sbA.append(bgVar.getFullName());
                sbA.append("، ");
                string = sbA.toString();
            }
        }
        if (string.equalsIgnoreCase("")) {
            return null;
        }
        return string.substring(0, string.length() - 2);
    }

    public int getBeforeOffPrice() {
        return this.beforeOffPrice;
    }

    public String getBookDetailsAuthorsStatement() {
        getAuthorList();
        if (getAuthors() == null || getAuthors().size() == 0) {
            return null;
        }
        String authorsStringByType = getAuthorsStringByType(1);
        String authorsStringByType2 = isAudioBook() ? getAuthorsStringByType(4) : getAuthorsStringByType(2);
        if (authorsStringByType == null) {
            authorsStringByType = "";
        }
        if (authorsStringByType2 == null) {
            authorsStringByType2 = authorsStringByType;
        } else if (authorsStringByType.length() != 0) {
            authorsStringByType2 = ze.d(authorsStringByType, "  |  ", authorsStringByType2);
        }
        if (je0.u(authorsStringByType2)) {
            return null;
        }
        return authorsStringByType2;
    }

    public ArrayList<hy> getCategories() {
        return this.categories;
    }

    public List<w61> getCategoryList() {
        ArrayList arrayList = new ArrayList();
        if (getCategories() != null) {
            for (hy hyVar : getCategories()) {
                String str = hyVar.title;
                if (str != null) {
                    arrayList.add(new w61(4, hyVar.id, str, this));
                }
            }
            return arrayList;
        }
        if (realmGet$tagRefs() != null) {
            for (w61 w61Var : realmGet$tagRefs()) {
                if (w61Var.getType() == 4) {
                    arrayList.add(w61Var);
                }
            }
        }
        return arrayList;
    }

    public ArrayList<an> getCorrespondingBooks() {
        return this.correspondingBooks;
    }

    public String getCoverUri() {
        return this.coverUri;
    }

    public long getCreationTime() {
        return realmGet$creationTime();
    }

    public float getCurrencyBeforeOffPrice() {
        return this.currencyBeforeOffPrice;
    }

    public float getCurrentBeforeOffPrice(boolean z) {
        return z ? getCurrencyBeforeOffPrice() : getBeforeOffPrice();
    }

    public float getCurrentPrice(boolean z) {
        return z ? realmGet$currencyPrice() : realmGet$price();
    }

    public int getDefaultTab() {
        return getDestination();
    }

    public String getDescription() {
        return realmGet$description();
    }

    public int getDestination() {
        return this.destination;
    }

    public String getDoneDate() {
        return realmGet$doneDate();
    }

    public long getDoneTime() {
        return realmGet$doneTime();
    }

    public Date getDownloadDate() {
        return realmGet$downloadDate();
    }

    public int getDownloadId(boolean z) {
        zn localFile = getLocalFile(z);
        if (localFile != null) {
            return localFile.getDownloadId();
        }
        return -1;
    }

    public String getEpubLastReadPage() {
        return realmGet$epubLastReadPage();
    }

    public fr2<zn> getFileRefs() {
        return realmGet$fileRefs();
    }

    public long getFileSizeOnServer(boolean z) {
        zn znVarSelectFileFromCollection = selectFileFromCollection(z, getFiles());
        if (znVarSelectFileFromCollection != null) {
            return znVarSelectFileFromCollection.getSize();
        }
        return 0L;
    }

    public ArrayList<zn> getFiles() {
        return this.files;
    }

    public String getFinishDate() {
        return this.finishDate;
    }

    public long getFinishTime() {
        return this.finishTime;
    }

    public String getFirstPublishDate() {
        return realmGet$firstPublishDate();
    }

    public boolean getHasPhysicalEdition() {
        return this.hasPhysicalEdition;
    }

    public String getHeaderColor() {
        return this.headerColor;
    }

    public String getHighlightVersionNumber() {
        return realmGet$highlightVersionNumber();
    }

    public int getHintColor() {
        return this.hintColor;
    }

    public String getHintText() {
        return this.hintText;
    }

    public String getHtmlDescription() {
        return this.htmlDescription;
    }

    public String getISBN() {
        return realmGet$ISBN();
    }

    public int getId() {
        return realmGet$id();
    }

    public List<w61> getLabelList() {
        ArrayList arrayList = new ArrayList();
        if (getLabels() != null) {
            for (w61 w61Var : getLabels()) {
                if (w61Var.getTag() != null) {
                    arrayList.add(w61Var);
                }
            }
            return arrayList;
        }
        if (realmGet$tagRefs() != null) {
            for (w61 w61Var2 : realmGet$tagRefs()) {
                if (w61Var2.getType() == 2) {
                    arrayList.add(w61Var2);
                }
            }
        }
        return arrayList;
    }

    public ArrayList<w61> getLabels() {
        return this.labels;
    }

    public long getLastActivityTime() {
        return realmGet$lastActivityTime();
    }

    public int getLastAudioFileIndex() {
        return realmGet$lastAudioFileIndex();
    }

    public int getLastAudioFilePosition() {
        return realmGet$lastAudioFilePosition();
    }

    public int getLastReadPage() {
        return realmGet$lastReadPage();
    }

    public long getLastReadingTime() {
        return realmGet$lastReadingTime();
    }

    public fr2<qs1> getLibraryUserCategories() {
        return realmGet$libraryUserCategories() == null ? new fr2<>() : realmGet$libraryUserCategories();
    }

    public zn getLocalFile(boolean z) {
        if (realmGet$fileRefs() == null) {
            return null;
        }
        return selectFileFromCollection(z, realmGet$fileRefs());
    }

    public String getNarrators() {
        String authorsStringByType;
        if (getAuthors() == null || getAuthors().size() == 0 || (authorsStringByType = getAuthorsStringByType(4)) == null) {
            return "";
        }
        return th3.a(authorsStringByType.contains("،") ? "گویندگان: " : "گوینده: ", authorsStringByType);
    }

    public String getNewsItemCreationDate() {
        return this.newsItemCreationDate;
    }

    public int getNewsletterId() {
        return this.newsletterId;
    }

    public int getNumberOfPages() {
        return realmGet$numberOfPages();
    }

    public String getOffText() {
        return this.offText;
    }

    public int getOriginFileTypeOnServer() {
        int i = 0;
        if (getFiles() == null) {
            zn localFile = getLocalFile(false);
            if (localFile == null) {
                return 0;
            }
            if (localFile.getType() == 1) {
                return 1;
            }
            if (localFile.getType() == 3) {
                return 3;
            }
            return localFile.getType() == 8 ? 8 : 0;
        }
        for (zn znVar : getFiles()) {
            if (znVar.getType() == 1) {
                i = 1;
            } else {
                if (znVar.getType() == 3) {
                    return 3;
                }
                if (znVar.getType() == 8) {
                    return 8;
                }
            }
        }
        return i;
    }

    public int getOwnershipState() {
        return realmGet$ownershipState();
    }

    public long getPassedDuration(int i) {
        long duration = 0;
        if (i <= 0) {
            return 0L;
        }
        ArrayList<zn> audioFilesOnLocal = getAudioFilesOnLocal().size() != 0 ? getAudioFilesOnLocal() : getAudioFileOnServer();
        if (audioFilesOnLocal != null) {
            for (zn znVar : audioFilesOnLocal) {
                if (znVar.getSequenceNo() <= i) {
                    duration += znVar.getDuration();
                }
            }
        }
        return duration;
    }

    public b getPhysical() {
        return this.physical;
    }

    public int getPhysicalPrice() {
        return realmGet$PhysicalPrice();
    }

    public int getPresentFileFilter() {
        return realmGet$presentFileFilter();
    }

    public int getPrice() {
        return realmGet$price();
    }

    public String getPriceColor() {
        return this.priceColor;
    }

    public String getPublishDate() {
        return realmGet$publishDate();
    }

    public String getPublisher() {
        return realmGet$publisher();
    }

    public int getPublisherID() {
        return realmGet$PublisherID();
    }

    public po2[] getRateDetails() {
        return this.rateDetails;
    }

    public ArrayList<qo2> getRateList() {
        if (getRates() == null && getRatesJSON() != null) {
            qo2[] qo2VarArr = (qo2[]) new y71().c(getRatesJSON(), qo2[].class);
            if (qo2VarArr != null) {
                setRates(new ArrayList<>(Arrays.asList(qo2VarArr)));
            } else {
                setRates(new ArrayList<>());
            }
        } else if (getRates() == null) {
            setRates(new ArrayList<>());
        }
        return getRates();
    }

    public ArrayList<qo2> getRates() {
        return this.rates;
    }

    public int[] getRatesCounts() {
        int[] iArr = {0, 0, 0, 0, 0, 0};
        for (qo2 qo2Var : getRateList()) {
            int i = (int) qo2Var.value;
            if (i >= 1 && i <= 5) {
                int i2 = qo2Var.count;
                iArr[i - 1] = i2;
                iArr[5] = iArr[5] + i2;
            }
        }
        return iArr;
    }

    public String getRatesJSON() {
        return realmGet$ratesJSON();
    }

    public float getRating() {
        return realmGet$rating();
    }

    public double getReadPortion() {
        return realmGet$readPortion();
    }

    public yd2 getReadPortionPage() {
        if (isOldEpubPortion()) {
            return null;
        }
        if (je0.u(getEpubLastReadPage())) {
            return new yd2(0, 0L, 0);
        }
        getEpubLastReadPage();
        try {
            String[] strArrSplit = getEpubLastReadPage().split(":");
            return strArrSplit.length == 3 ? new yd2(Integer.parseInt(strArrSplit[0]), Long.parseLong(strArrSplit[1]), Integer.parseInt(strArrSplit[2])) : (strArrSplit.length <= 0 || strArrSplit.length >= 3) ? new yd2(0) : new yd2(Integer.parseInt(strArrSplit[0]));
        } catch (Exception e) {
            pa.d(e);
            pa.i(e);
            e.printStackTrace();
            return new yd2(0);
        }
    }

    public int getRealBeforeOffPrice() {
        return getBeforeOffPrice();
    }

    public float getRealCurrencyBeforeOffPrice() {
        return getCurrencyBeforeOffPrice();
    }

    public float getRealCurrencyPrice() {
        return realmGet$currencyPrice();
    }

    public int getRealPrice() {
        return realmGet$price();
    }

    public String getRecommendation() {
        return this.recommendation;
    }

    public String getRefId() {
        return this.refId;
    }

    public ArrayList<vn> getReviews() {
        return this.reviews;
    }

    public ArrayList<zn> getSampleAudioFiles() {
        ArrayList<zn> arrayList = new ArrayList<>();
        if (getFiles() != null) {
            int i = 0;
            for (zn znVar : getFiles()) {
                if (znVar.getType() == 9) {
                    znVar.setSequenceNo(i);
                    arrayList.add(znVar);
                    i++;
                }
            }
        }
        return arrayList;
    }

    public String getShareText() {
        return this.shareText;
    }

    public String getShareUri() {
        return this.shareUri;
    }

    public int getState() {
        return this.state;
    }

    public int getStatus() {
        return this.status;
    }

    public String getSticker() {
        return this.sticker;
    }

    public String getTitle() {
        return realmGet$title();
    }

    public long getTotalDuration(boolean z) {
        ArrayList<zn> sampleAudioFiles = z ? getSampleAudioFiles() : getAudioFilesOnLocal().size() != 0 ? getAudioFilesOnLocal() : getAudioFileOnServer();
        long duration = 0;
        if (sampleAudioFiles != null) {
            Iterator<zn> it = sampleAudioFiles.iterator();
            while (it.hasNext()) {
                duration += it.next().getDuration();
            }
        }
        return duration;
    }

    public long getTotalRemainingDuration() {
        ArrayList<zn> audioFilesOnLocal = getAudioFilesOnLocal().size() != 0 ? getAudioFilesOnLocal() : getAudioFileOnServer();
        long duration = 0;
        if (audioFilesOnLocal != null) {
            for (zn znVar : audioFilesOnLocal) {
                if (znVar.getSequenceNo() >= getLastAudioFileIndex()) {
                    duration += znVar.getDuration();
                }
            }
        }
        return duration;
    }

    public long getTotalSize() {
        ArrayList<zn> audioFilesOnLocal = hasAudioFileOnLocal() ? getAudioFilesOnLocal() : getSampleAudioFiles();
        long size = 0;
        if (audioFilesOnLocal != null) {
            Iterator<zn> it = audioFilesOnLocal.iterator();
            while (it.hasNext()) {
                size += it.next().getSize();
            }
        }
        return size;
    }

    public String getType() {
        return realmGet$type();
    }

    public boolean hasAnyReaderFile() {
        return getPresentFileFilter() != 0;
    }

    public boolean hasAudioFileOnLocal() {
        if (realmGet$fileRefs() == null) {
            return false;
        }
        Iterator it = realmGet$fileRefs().iterator();
        while (it.hasNext()) {
            if (((zn) it.next()).isAudioFile()) {
                return true;
            }
        }
        return false;
    }

    public boolean hasAudioFileOnServer() {
        if (getFiles() == null) {
            return false;
        }
        Iterator<zn> it = getFiles().iterator();
        while (it.hasNext()) {
            if (it.next().isAudioFile()) {
                return true;
            }
        }
        return false;
    }

    public boolean hasAudioTypeBookFileOnLocal() {
        if (realmGet$fileRefs() == null) {
            return false;
        }
        Iterator it = realmGet$fileRefs().iterator();
        while (it.hasNext()) {
            if (((zn) it.next()).getType() == 8) {
                return true;
            }
        }
        return false;
    }

    public boolean hasOwner() {
        return getOwnershipState() != 0;
    }

    public boolean hasPreviewOnServer() {
        if (getFiles() == null) {
            return getLocalFile(true) != null;
        }
        for (zn znVar : getFiles()) {
            if (znVar.getType() == 4 || znVar.getType() == 2 || znVar.getType() == 9) {
                return true;
            }
        }
        return false;
    }

    public boolean isAudioBook() {
        return !je0.u(getType()) && getType().equalsIgnoreCase("Audio");
    }

    public boolean isBorrowed() {
        return getOwnershipState() == 11;
    }

    public boolean isCloudBook() {
        return this.cloudBook;
    }

    public boolean isEncrypted() {
        return this.encrypted;
    }

    public boolean isMine() {
        return getOwnershipState() == 10;
    }

    public boolean isOldEpubPortion() {
        return (je0.u(getEpubLastReadPage()) || getEpubLastReadPage().contains(":")) ? false : true;
    }

    public boolean isOnDesk() {
        return realmGet$isOnDesk();
    }

    public boolean isPinnedToDesk() {
        return realmGet$isPinnedToDesk();
    }

    public boolean isRead() {
        return realmGet$read();
    }

    public boolean isRtl() {
        return realmGet$isRtl();
    }

    public boolean isSample() {
        return isAudioBook() ? !hasAudioFileOnLocal() : !matchWithFilter(1) && matchWithFilter(2);
    }

    public boolean isShowOverlay() {
        return realmGet$showOverlay();
    }

    public boolean isSubscribed(int i) {
        return getOwnershipState() == 11;
    }

    public boolean isSubscribedToNewsletter() {
        return this.isSubscribedToNewsletter;
    }

    public boolean isSubscriptionAvailable() {
        return realmGet$subscriptionAvailable();
    }

    public boolean matchWithFilter(int i) {
        if (getPresentFileFilter() == i) {
            return true;
        }
        return 3 == i ? getPresentFileFilter() != 0 : (5 != i || getPresentFileFilter() == 0 || getPresentFileFilter() == 4) ? false : true;
    }

    public void prepareForSaveToDB(l lVar) {
        y71 y71Var = new y71();
        if (getAuthorsJSON() == null) {
            setAuthorsJSON(y71Var.h(getAuthors()));
        }
        if (getRatesJSON() == null) {
            setRatesJSON(y71Var.h(getRates()));
        }
        updateTags(lVar);
    }

    public String realmGet$ISBN() {
        return this.ISBN;
    }

    public int realmGet$PhysicalPrice() {
        return this.PhysicalPrice;
    }

    public int realmGet$PublisherID() {
        return this.PublisherID;
    }

    public boolean realmGet$areAudioFilesDownloaded() {
        return this.areAudioFilesDownloaded;
    }

    public String realmGet$authorsJSON() {
        return this.authorsJSON;
    }

    public long realmGet$creationTime() {
        return this.creationTime;
    }

    public float realmGet$currencyPrice() {
        return this.currencyPrice;
    }

    public String realmGet$description() {
        return this.description;
    }

    public String realmGet$doneDate() {
        return this.doneDate;
    }

    public long realmGet$doneTime() {
        return this.doneTime;
    }

    public Date realmGet$downloadDate() {
        return this.downloadDate;
    }

    public String realmGet$epubLastReadPage() {
        return this.epubLastReadPage;
    }

    public fr2 realmGet$fileRefs() {
        return this.fileRefs;
    }

    public String realmGet$firstPublishDate() {
        return this.firstPublishDate;
    }

    public String realmGet$highlightVersionNumber() {
        return this.highlightVersionNumber;
    }

    public int realmGet$id() {
        return this.id;
    }

    public boolean realmGet$isOnDesk() {
        return this.isOnDesk;
    }

    public boolean realmGet$isPinnedToDesk() {
        return this.isPinnedToDesk;
    }

    public boolean realmGet$isRtl() {
        return this.isRtl;
    }

    public long realmGet$lastActivityTime() {
        return this.lastActivityTime;
    }

    public int realmGet$lastAudioFileIndex() {
        return this.lastAudioFileIndex;
    }

    public int realmGet$lastAudioFilePosition() {
        return this.lastAudioFilePosition;
    }

    public int realmGet$lastReadPage() {
        return this.lastReadPage;
    }

    public long realmGet$lastReadingTime() {
        return this.lastReadingTime;
    }

    public fr2 realmGet$libraryUserCategories() {
        return this.libraryUserCategories;
    }

    public int realmGet$numberOfPages() {
        return this.numberOfPages;
    }

    public int realmGet$ownershipState() {
        return this.ownershipState;
    }

    public int realmGet$presentFileFilter() {
        return this.presentFileFilter;
    }

    public int realmGet$price() {
        return this.price;
    }

    public String realmGet$publishDate() {
        return this.publishDate;
    }

    public String realmGet$publisher() {
        return this.publisher;
    }

    public String realmGet$ratesJSON() {
        return this.ratesJSON;
    }

    public float realmGet$rating() {
        return this.rating;
    }

    public boolean realmGet$read() {
        return this.read;
    }

    public double realmGet$readPortion() {
        return this.readPortion;
    }

    public boolean realmGet$showOverlay() {
        return this.showOverlay;
    }

    public boolean realmGet$subscriptionAvailable() {
        return this.subscriptionAvailable;
    }

    public fr2 realmGet$tagRefs() {
        return this.tagRefs;
    }

    public String realmGet$title() {
        return this.title;
    }

    public String realmGet$type() {
        return this.type;
    }

    public void realmSet$ISBN(String str) {
        this.ISBN = str;
    }

    public void realmSet$PhysicalPrice(int i) {
        this.PhysicalPrice = i;
    }

    public void realmSet$PublisherID(int i) {
        this.PublisherID = i;
    }

    public void realmSet$areAudioFilesDownloaded(boolean z) {
        this.areAudioFilesDownloaded = z;
    }

    public void realmSet$authorsJSON(String str) {
        this.authorsJSON = str;
    }

    public void realmSet$creationTime(long j) {
        this.creationTime = j;
    }

    public void realmSet$currencyPrice(float f) {
        this.currencyPrice = f;
    }

    public void realmSet$description(String str) {
        this.description = str;
    }

    public void realmSet$doneDate(String str) {
        this.doneDate = str;
    }

    public void realmSet$doneTime(long j) {
        this.doneTime = j;
    }

    public void realmSet$downloadDate(Date date) {
        this.downloadDate = date;
    }

    public void realmSet$epubLastReadPage(String str) {
        this.epubLastReadPage = str;
    }

    public void realmSet$fileRefs(fr2 fr2Var) {
        this.fileRefs = fr2Var;
    }

    public void realmSet$firstPublishDate(String str) {
        this.firstPublishDate = str;
    }

    public void realmSet$highlightVersionNumber(String str) {
        this.highlightVersionNumber = str;
    }

    public void realmSet$id(int i) {
        this.id = i;
    }

    public void realmSet$isOnDesk(boolean z) {
        this.isOnDesk = z;
    }

    public void realmSet$isPinnedToDesk(boolean z) {
        this.isPinnedToDesk = z;
    }

    public void realmSet$isRtl(boolean z) {
        this.isRtl = z;
    }

    public void realmSet$lastActivityTime(long j) {
        this.lastActivityTime = j;
    }

    public void realmSet$lastAudioFileIndex(int i) {
        this.lastAudioFileIndex = i;
    }

    public void realmSet$lastAudioFilePosition(int i) {
        this.lastAudioFilePosition = i;
    }

    public void realmSet$lastReadPage(int i) {
        this.lastReadPage = i;
    }

    public void realmSet$lastReadingTime(long j) {
        this.lastReadingTime = j;
    }

    public void realmSet$libraryUserCategories(fr2 fr2Var) {
        this.libraryUserCategories = fr2Var;
    }

    public void realmSet$numberOfPages(int i) {
        this.numberOfPages = i;
    }

    public void realmSet$ownershipState(int i) {
        this.ownershipState = i;
    }

    public void realmSet$presentFileFilter(int i) {
        this.presentFileFilter = i;
    }

    public void realmSet$price(int i) {
        this.price = i;
    }

    public void realmSet$publishDate(String str) {
        this.publishDate = str;
    }

    public void realmSet$publisher(String str) {
        this.publisher = str;
    }

    public void realmSet$ratesJSON(String str) {
        this.ratesJSON = str;
    }

    public void realmSet$rating(float f) {
        this.rating = f;
    }

    public void realmSet$read(boolean z) {
        this.read = z;
    }

    public void realmSet$readPortion(double d) {
        this.readPortion = d;
    }

    public void realmSet$showOverlay(boolean z) {
        this.showOverlay = z;
    }

    public void realmSet$subscriptionAvailable(boolean z) {
        this.subscriptionAvailable = z;
    }

    public void realmSet$tagRefs(fr2 fr2Var) {
        this.tagRefs = fr2Var;
    }

    public void realmSet$title(String str) {
        this.title = str;
    }

    public void realmSet$type(String str) {
        this.type = str;
    }

    public void removeAllUserCategory() {
        if (realmGet$libraryUserCategories() == null) {
            realmSet$libraryUserCategories(new fr2());
        }
        realmGet$libraryUserCategories().clear();
    }

    public void removeLibraryUserCategory(qs1 qs1Var) {
        if (realmGet$libraryUserCategories() == null) {
            return;
        }
        for (qs1 qs1Var2 : realmGet$libraryUserCategories()) {
            if (qs1Var2.getId() == qs1Var.getId()) {
                realmGet$libraryUserCategories().remove(qs1Var2);
                return;
            }
        }
    }

    public boolean save(l lVar, zn znVar) {
        try {
            prepareForSaveToDB(lVar);
            setDownloadDate(new Date());
            if (znVar.getId() == 0) {
                znVar.setId(as2.increment(lVar.m0(zn.class).u()));
            }
            znVar.setBook(this);
            if (realmGet$fileRefs() == null) {
                realmSet$fileRefs(new fr2());
            }
            realmGet$fileRefs().add(znVar);
            refreshPresentFileFilter();
            lVar.k0(this);
            return true;
        } catch (Exception e) {
            pa.d(e);
            pa.i(e);
            e.printStackTrace();
            return false;
        }
    }

    public Bundle serialize(Bundle bundle) {
        z71 z71Var = new z71();
        z71Var.b(jp.class, new kp());
        z71Var.b(zn.class, new bo());
        bundle.putSerializable(BUNDLE_KEY, z71Var.a().h(this));
        return bundle;
    }

    public void setAreAudioFilesDownloaded(boolean z) {
        realmSet$areAudioFilesDownloaded(z);
    }

    public void setAuthors(ArrayList<bg> arrayList) {
        this.authors = arrayList;
    }

    public void setAuthorsJSON(String str) {
        realmSet$authorsJSON(str);
    }

    public void setBeforeOffPrice(int i) {
        this.beforeOffPrice = i;
    }

    public void setCategories(ArrayList<hy> arrayList) {
        this.categories = arrayList;
    }

    public void setCloudBook(boolean z) {
        this.cloudBook = z;
    }

    public void setCorrespondingBooks(ArrayList<an> arrayList) {
        this.correspondingBooks = arrayList;
    }

    public void setCoverUri(String str) {
        this.coverUri = str;
    }

    public void setCreationTime(long j) {
        realmSet$creationTime(j);
    }

    public void setCurrencyBeforeOffPrice(float f) {
        this.currencyBeforeOffPrice = f;
    }

    public void setDefaultTab(int i) {
        setDestination(i);
    }

    public void setDescription(String str) {
        realmSet$description(str);
    }

    public void setDestination(int i) {
        this.destination = i;
    }

    public void setDoneDate(String str) {
        realmSet$doneDate(str);
    }

    public void setDoneTime(long j) {
        realmSet$doneTime(j);
    }

    public void setDownloadDate(Date date) {
        realmSet$downloadDate(date);
    }

    public void setEncrypted(boolean z) {
        this.encrypted = z;
    }

    public void setEpubLastPage(yd2 yd2Var) {
        setEpubLastReadPage(yd2Var.g + ":" + yd2Var.b.b + ":" + yd2Var.b.c);
    }

    public void setEpubLastReadPage(String str) {
        realmSet$epubLastReadPage(str);
    }

    public void setFiles(ArrayList<zn> arrayList) {
        this.files = arrayList;
    }

    public void setFinishDate(String str) {
        this.finishDate = str;
    }

    public void setFinishTime(long j) {
        this.finishTime = j;
    }

    public void setFirstPublishDate(String str) {
        realmSet$firstPublishDate(str);
    }

    public void setHeaderColor(String str) {
        this.headerColor = str;
    }

    public void setHighlightVersionNumber(String str) {
        realmSet$highlightVersionNumber(str);
    }

    public void setHintColor(int i) {
        this.hintColor = i;
    }

    public void setHintText(String str) {
        this.hintText = str;
    }

    public void setHtmlDescription(String str) {
        this.htmlDescription = str;
    }

    public void setISBN(String str) {
        realmSet$ISBN(str);
    }

    public void setId(int i) {
        realmSet$id(i);
    }

    public void setLabels(ArrayList<w61> arrayList) {
        this.labels = arrayList;
    }

    public void setLastActivityTime(long j) {
        realmSet$lastActivityTime(j);
    }

    public void setLastAudioFileIndex(int i) {
        realmSet$lastAudioFileIndex(i);
    }

    public void setLastAudioFilePosition(int i) {
        realmSet$lastAudioFilePosition(i);
    }

    public void setLastOpenedDate() {
        setLastReadingTime(System.currentTimeMillis());
        setLastActivityTime(System.currentTimeMillis());
    }

    public boolean setLastPosition(String str, int i) {
        String[] strArrSplit;
        if (je0.u(str)) {
            return false;
        }
        try {
        } catch (Exception e) {
            pa.d(e);
            pa.i(e);
            e.printStackTrace();
        }
        if (i == 1) {
            setLastReadPage(Integer.valueOf(str).intValue());
            return true;
        }
        if (i == 3) {
            setEpubLastReadPage(str);
            return true;
        }
        if (i == 8 && (strArrSplit = str.split(":")) != null && strArrSplit.length == 2) {
            setLastAudioFileIndex(Integer.valueOf(strArrSplit[0]).intValue());
            setLastAudioFilePosition(Integer.valueOf(strArrSplit[1]).intValue());
            return true;
        }
        return false;
    }

    public void setLastReadPage(int i) {
        realmSet$lastReadPage(i);
    }

    public void setLastReadingTime(long j) {
        realmSet$lastReadingTime(j);
    }

    public void setLibraryUserCategories(List<qs1> list) {
        if (list == null) {
            list = new fr2<>();
        }
        realmGet$libraryUserCategories().clear();
        realmGet$libraryUserCategories().addAll(list);
    }

    public void setNewsItemCreationDate(String str) {
        this.newsItemCreationDate = str;
    }

    public void setNewsletterId(int i) {
        this.newsletterId = i;
    }

    public void setNumberOfPages(int i) {
        realmSet$numberOfPages(i);
    }

    public void setOffText(String str) {
        this.offText = str;
    }

    public void setOnDesk(boolean z) {
        realmSet$isOnDesk(z);
    }

    public void setOwnershipState(int i) {
        realmSet$ownershipState(i);
    }

    public void setPhysical(b bVar) {
        this.physical = bVar;
    }

    public void setPhysicalEdition(boolean z) {
        this.hasPhysicalEdition = z;
    }

    public void setPhysicalPrice(int i) {
        realmSet$PhysicalPrice(i);
    }

    public void setPinnedToDesk(boolean z) {
        realmSet$isPinnedToDesk(z);
    }

    public void setPresentFileFilter(int i) {
        realmSet$presentFileFilter(i);
    }

    public void setPrice(int i) {
        realmSet$price(i);
    }

    public void setPriceColor(String str) {
        this.priceColor = str;
    }

    public void setPublishDate(String str) {
        realmSet$publishDate(str);
    }

    public void setPublisher(String str) {
        realmSet$publisher(str);
    }

    public void setPublisherID(int i) {
        realmSet$PublisherID(i);
    }

    public void setRateDetails(po2[] po2VarArr) {
        this.rateDetails = po2VarArr;
    }

    public void setRates(ArrayList<qo2> arrayList) {
        this.rates = arrayList;
    }

    public void setRatesJSON(String str) {
        realmSet$ratesJSON(str);
    }

    public void setRating(float f) {
        realmSet$rating(f);
    }

    public void setRead(boolean z) {
        realmSet$read(z);
    }

    public void setReadPortion(double d) {
        realmSet$readPortion(d);
    }

    public void setRealBeforeOffPrice(int i) {
        setBeforeOffPrice(i);
    }

    public void setRealCurrencyBeforeOffPrice(float f) {
        setCurrencyBeforeOffPrice(f);
    }

    public void setRealCurrencyPrice(float f) {
        realmSet$currencyPrice(f);
    }

    public void setRealPrice(int i) {
        realmSet$price(i);
    }

    public void setRecommendation(String str) {
        this.recommendation = str;
    }

    public void setRefId(String str) {
        this.refId = str;
    }

    public void setReviews(ArrayList<vn> arrayList) {
        this.reviews = arrayList;
    }

    public void setRtl(boolean z) {
        realmSet$isRtl(z);
    }

    public void setShareText(String str) {
        this.shareText = str;
    }

    public void setShareUri(String str) {
        this.shareUri = str;
    }

    public void setShowOverlay(boolean z) {
        realmSet$showOverlay(z);
    }

    public void setState(int i) {
        this.state = i;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public void setSticker(String str) {
        this.sticker = str;
    }

    public void setSubscribedToNewsletter(boolean z) {
        this.isSubscribedToNewsletter = z;
    }

    public void setSubscriptionAvailable(boolean z) {
        realmSet$subscriptionAvailable(z);
    }

    public void setTitle(String str) {
        realmSet$title(str);
    }

    public void setType(String str) {
        realmSet$type(str);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public void swapAudioFilesOnLocal(ArrayList<zn> arrayList) {
        if (realmGet$fileRefs() == null) {
            realmSet$fileRefs(new fr2());
        }
        for (int i = 0; i < arrayList.size(); i++) {
            int iFindPosition = findPosition(arrayList.get(i).getId());
            if (iFindPosition == -1) {
                arrayList.get(i).setDownloadId(-4);
                realmGet$fileRefs().add(i, arrayList.get(i));
            } else if (iFindPosition != i) {
                ((zn) realmGet$fileRefs().get(iFindPosition)).setLink(arrayList.get(i).getLink());
                fr2 fr2VarRealmGet$fileRefs = realmGet$fileRefs();
                if (fr2VarRealmGet$fileRefs.k()) {
                    fr2VarRealmGet$fileRefs.f();
                    fr2VarRealmGet$fileRefs.c.b.y(iFindPosition, i);
                } else {
                    int size = fr2VarRealmGet$fileRefs.e.size();
                    if (iFindPosition < 0 || size <= iFindPosition) {
                        throw new IndexOutOfBoundsException("Invalid index " + iFindPosition + ", size is " + size);
                    }
                    if (i < 0 || size <= i) {
                        throw new IndexOutOfBoundsException("Invalid index " + i + ", size is " + size);
                    }
                    Object objRemove = fr2VarRealmGet$fileRefs.e.remove(iFindPosition);
                    if (i > iFindPosition) {
                        fr2VarRealmGet$fileRefs.e.add(i - 1, (E) objRemove);
                    } else {
                        fr2VarRealmGet$fileRefs.e.add(i, (E) objRemove);
                    }
                }
            } else {
                ((zn) realmGet$fileRefs().get(iFindPosition)).setLink(arrayList.get(i).getLink());
            }
        }
        for (int size2 = realmGet$fileRefs().size() - 1; size2 >= arrayList.size(); size2--) {
            zn znVar = (zn) realmGet$fileRefs().get(size2);
            if (znVar.getType() == 8) {
                realmGet$fileRefs().remove(znVar);
                if (znVar.getStoragePath() != null) {
                    File file = new File(znVar.getStoragePath());
                    if (file.exists()) {
                        file.delete();
                    }
                }
            }
        }
    }

    public void swapSampleAudioFiles(ArrayList<zn> arrayList) {
        if (this.files == null) {
            setFiles(new ArrayList<>());
        }
        this.files.removeAll(getSampleAudioFiles());
        this.files.addAll(arrayList);
    }

    public void swapServerAudioFiles(ArrayList<zn> arrayList) {
        if (this.files == null) {
            setFiles(new ArrayList<>());
        }
        this.files.removeAll(getAudioFileOnServer());
        this.files.addAll(arrayList);
    }

    public void updateLastReadPage(int i, int i2) {
        setLastReadPage(i);
        double d = i;
        double d2 = i2;
        Double.isNaN(d);
        Double.isNaN(d2);
        setReadPortion(d / d2);
        if (getReadPortion() < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || getReadPortion() == Double.NaN) {
            setReadPortion(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        } else if (getReadPortion() > 1.0d) {
            setReadPortion(1.0d);
        }
    }

    public boolean isSample(Context context) {
        if (isAudioBook()) {
            return !hasAudioFileOnLocal();
        }
        return isSample();
    }

    public boolean save(l lVar) {
        try {
            prepareForSaveToDB(lVar);
            setDownloadDate(new Date());
            refreshPresentFileFilter();
            lVar.k0(this);
            return true;
        } catch (Exception e) {
            pa.d(e);
            pa.i(e);
            e.printStackTrace();
            return false;
        }
    }

    public int deleteAudioFiles(rt0 rt0Var, a aVar, boolean z) {
        Integer[] numArrFindAllDownloadIds = findAllDownloadIds();
        ArrayList arrayList = new ArrayList();
        ArrayList<zn> audioFilesOnLocal = getAudioFilesOnLocal();
        Iterator<zn> it = audioFilesOnLocal.iterator();
        while (true) {
            if (it.hasNext()) {
                zn next = it.next();
                next.setDownloadId(-4);
                if (next.getStoragePath() != null) {
                    arrayList.add(next.getStoragePath());
                }
                next.setStoragePath(null);
                boolean z2 = audioFilesOnLocal.indexOf(next) == audioFilesOnLocal.size() - 1;
                if (aVar != null) {
                    aVar.onDeleteAudioFiles(next, z2);
                }
            } else {
                deleteFilesFromStorage(arrayList);
                rt0Var.d(new xn(getId(), numArrFindAllDownloadIds, true));
                return arrayList.size();
            }
        }
    }
}
