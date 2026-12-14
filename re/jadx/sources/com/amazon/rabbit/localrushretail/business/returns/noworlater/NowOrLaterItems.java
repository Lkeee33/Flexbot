package com.amazon.rabbit.localrushretail.business.returns.noworlater;

import com.amazon.rabbit.returns.business.returnsprovider.ReturnablesListItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NowOrLaterInteractor.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\u0018\u00002\u00020\u0001B]\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\n\u0012\u0006\u0010\u000e\u001a\u00020\n\u0012\u0006\u0010\u000f\u001a\u00020\n\u0012\u0006\u0010\u0010\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0017R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\f\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0011\u0010\r\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0011\u0010\u000e\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019R\u0011\u0010\u000f\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0019R\u0011\u0010\u0010\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0019¨\u0006 "}, d2 = {"Lcom/amazon/rabbit/localrushretail/business/returns/noworlater/NowOrLaterItems;", "", "returnableItems", "", "Lcom/amazon/rabbit/returns/business/returnsprovider/ReturnablesListItem;", "storeAvailability", "Lcom/amazon/rabbit/localrushretail/business/returns/noworlater/NowOrLaterStoreAvailability;", "isOpenTomorrow", "", "storeName", "", "nowOpeningTime", "nowClosingTime", "laterOpeningTime", "laterReturnByTime", "laterReminderTime", "laterDay", "<init>", "(Ljava/util/List;Lcom/amazon/rabbit/localrushretail/business/returns/noworlater/NowOrLaterStoreAvailability;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getReturnableItems", "()Ljava/util/List;", "getStoreAvailability", "()Lcom/amazon/rabbit/localrushretail/business/returns/noworlater/NowOrLaterStoreAvailability;", "()Z", "getStoreName", "()Ljava/lang/String;", "getNowOpeningTime", "getNowClosingTime", "getLaterOpeningTime", "getLaterReturnByTime", "getLaterReminderTime", "getLaterDay", "RabbitLocalRushRetail-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NowOrLaterItems {
    private final boolean isOpenTomorrow;
    private final String laterDay;
    private final String laterOpeningTime;
    private final String laterReminderTime;
    private final String laterReturnByTime;
    private final String nowClosingTime;
    private final String nowOpeningTime;
    private final List<ReturnablesListItem> returnableItems;
    private final NowOrLaterStoreAvailability storeAvailability;
    private final String storeName;

    public NowOrLaterItems(List<ReturnablesListItem> returnableItems, NowOrLaterStoreAvailability storeAvailability, boolean z2, String storeName, String nowOpeningTime, String nowClosingTime, String laterOpeningTime, String laterReturnByTime, String laterReminderTime, String laterDay) {
        Intrinsics.checkNotNullParameter(returnableItems, "returnableItems");
        Intrinsics.checkNotNullParameter(storeAvailability, "storeAvailability");
        Intrinsics.checkNotNullParameter(storeName, "storeName");
        Intrinsics.checkNotNullParameter(nowOpeningTime, "nowOpeningTime");
        Intrinsics.checkNotNullParameter(nowClosingTime, "nowClosingTime");
        Intrinsics.checkNotNullParameter(laterOpeningTime, "laterOpeningTime");
        Intrinsics.checkNotNullParameter(laterReturnByTime, "laterReturnByTime");
        Intrinsics.checkNotNullParameter(laterReminderTime, "laterReminderTime");
        Intrinsics.checkNotNullParameter(laterDay, "laterDay");
        this.returnableItems = returnableItems;
        this.storeAvailability = storeAvailability;
        this.isOpenTomorrow = z2;
        this.storeName = storeName;
        this.nowOpeningTime = nowOpeningTime;
        this.nowClosingTime = nowClosingTime;
        this.laterOpeningTime = laterOpeningTime;
        this.laterReturnByTime = laterReturnByTime;
        this.laterReminderTime = laterReminderTime;
        this.laterDay = laterDay;
    }

    public final String getLaterDay() {
        return this.laterDay;
    }

    public final String getLaterOpeningTime() {
        return this.laterOpeningTime;
    }

    public final String getLaterReminderTime() {
        return this.laterReminderTime;
    }

    public final String getLaterReturnByTime() {
        return this.laterReturnByTime;
    }

    public final String getNowClosingTime() {
        return this.nowClosingTime;
    }

    public final String getNowOpeningTime() {
        return this.nowOpeningTime;
    }

    public final List<ReturnablesListItem> getReturnableItems() {
        return this.returnableItems;
    }

    public final NowOrLaterStoreAvailability getStoreAvailability() {
        return this.storeAvailability;
    }

    public final String getStoreName() {
        return this.storeName;
    }

    /* JADX INFO: renamed from: isOpenTomorrow, reason: from getter */
    public final boolean getIsOpenTomorrow() {
        return this.isOpenTomorrow;
    }
}
