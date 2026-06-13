package defpackage;

import defpackage.wo3;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes3.dex */
public final class kp implements nn1<jp> {
    @Override // defpackage.nn1
    public hn1 serialize(jp jpVar, Type type, mn1 mn1Var) {
        jn1 jn1Var = new jn1();
        jn1Var.h("id", Integer.valueOf(jpVar.getId()));
        jn1Var.i("type", jpVar.getType());
        jn1Var.i("title", jpVar.getTitle());
        jn1Var.i("description", jpVar.getDescription());
        jn1Var.h(jp.COL_PUBLISHER_ID, Integer.valueOf(jpVar.getPublisherID()));
        jn1Var.i(jp.COL_PUBLISHER, jpVar.getPublisher());
        jn1Var.g(jp.COL_IS_RTL, Boolean.valueOf(jpVar.isRtl()));
        jn1Var.h(jp.COL_NUMBER_OF_PAGES, Integer.valueOf(jpVar.getNumberOfPages()));
        jn1Var.h("price", Integer.valueOf(jpVar.getRealPrice()));
        jn1Var.h(jp.COL_CURRENCY_PRICE, Float.valueOf(jpVar.getRealCurrencyPrice()));
        jn1Var.h(jp.COL_PHYSICAL_PRICE, Integer.valueOf(jpVar.getPhysicalPrice()));
        jn1Var.h(jp.COL_RATING, Float.valueOf(jpVar.getRating()));
        jn1Var.i(jp.COL_ISBN, jpVar.getISBN());
        jn1Var.i(jp.COL_FIRST_PUBLISH_DATE, jpVar.getFirstPublishDate());
        jn1Var.i(jp.COL_PUBLISH_DATE, jpVar.getPublishDate());
        jn1Var.h("destination", Integer.valueOf(jpVar.getDestination()));
        jn1Var.i(jp.COL_COVER_URI, jpVar.getCoverUri());
        jn1Var.i(jp.COL_SHARE_URI, jpVar.getShareUri());
        jn1Var.i(jp.COL_STICKER, jpVar.getSticker());
        jn1Var.i(jp.COL_PRICE_COLOR, jpVar.getPriceColor());
        jn1Var.i(jp.COL_HEADER_COLOR, jpVar.getHeaderColor());
        jn1Var.i(jp.COL_OFF_TEXT, jpVar.getOffText());
        jn1Var.h(jp.COL_BEFORE_OFF_PRICE, Integer.valueOf(jpVar.getRealBeforeOffPrice()));
        jn1Var.h(jp.COL_CURRENCY_BEFORE_OFF_PRICE, Float.valueOf(jpVar.getRealCurrencyBeforeOffPrice()));
        jn1Var.g(jp.COL_CLOUD_BOOK, Boolean.valueOf(jpVar.isCloudBook()));
        jn1Var.h(jp.COL_PRESENT_FILE_FILTER, Integer.valueOf(jpVar.getPresentFileFilter()));
        jn1Var.g(jp.COL_IS_SUBSCRIPTION_AVAILABLE, Boolean.valueOf(jpVar.isSubscriptionAvailable()));
        jn1Var.i("recommendation", jpVar.getRecommendation());
        jn1Var.i(jp.COL_NEWSLETTER_DATE, jpVar.getNewsItemCreationDate());
        jn1Var.h(jp.COL_NEWSLETTER_ID, Integer.valueOf(jpVar.getNewsletterId()));
        jn1Var.g(jp.COL_NEWSLETTER_SUBSCRIBED, Boolean.valueOf(jpVar.isSubscribedToNewsletter()));
        jn1Var.i(jp.COL_REF_ID, jpVar.getRefId());
        jn1Var.g(jp.COL_SHOW_OVERLAY, Boolean.valueOf(jpVar.isShowOverlay()));
        jn1Var.i(jp.COL_HIGHLIGHT_VERSION_NUMBER, jpVar.getHighlightVersionNumber());
        jn1Var.g(jp.COL_READ, Boolean.valueOf(jpVar.isRead()));
        jn1Var.i(jp.COL_DONE_DATE, jpVar.getDoneDate());
        jn1Var.h(jp.COL_DONE_TIME, Long.valueOf(jpVar.getDoneTime()));
        jn1Var.h(jp.COL_CREATION_TIME, Long.valueOf(jpVar.getCreationTime()));
        jn1Var.h(jp.COL_LAST_READING_TIME, Long.valueOf(jpVar.getLastReadingTime()));
        jn1Var.g(jp.COL_IS_PINNED_TO_DESK, Boolean.valueOf(jpVar.isPinnedToDesk()));
        jn1Var.g(jp.COL_IS_ON_DESK, Boolean.valueOf(jpVar.isOnDesk()));
        jn1Var.g(jp.COL_ARE_AUDIO_FILSE_DOWNLOADED, Boolean.valueOf(jpVar.areAudioFilesDownloaded()));
        jn1Var.h(jp.COL_OWNERSHIP_STATE, Integer.valueOf(jpVar.getOwnershipState()));
        wo3.a aVar = (wo3.a) mn1Var;
        jn1Var.f(jp.COL_FILES, aVar.a(jpVar.getFiles()));
        jn1Var.f(jp.COL_FILE_REFS, aVar.a(jpVar.getFileRefs()));
        jn1Var.f(jp.COL_RATES, aVar.a(jpVar.getRates()));
        jn1Var.f(jp.COL_LABELS, aVar.a(jpVar.getLabels()));
        jn1Var.f(jp.COL_AUTHORS, aVar.a(jpVar.getAuthors()));
        jn1Var.f(jp.COL_CATEGORIES, aVar.a(jpVar.getCategories()));
        jn1Var.f("physical", aVar.a(jpVar.getPhysical()));
        jn1Var.f("state", aVar.a(Integer.valueOf(jpVar.getState())));
        jn1Var.f("encrypted", aVar.a(Boolean.valueOf(jpVar.isEncrypted())));
        jn1Var.f("correspondingBooks", aVar.a(jpVar.getCorrespondingBooks()));
        jn1Var.f("reviews", aVar.a(jpVar.getReviews()));
        jn1Var.f("rateDetails", aVar.a(jpVar.getRateDetails()));
        return jn1Var;
    }
}
