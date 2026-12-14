package com.amazon.rabbit.returns.business.revy.notification;

import com.amazon.rabbit.android.guidance.carousel.bric.views.ViewGuidanceCarouselVideoHelperKt;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RevyADOLCapacityExpiryManagerImpl.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0080\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/returns/business/revy/notification/AdolAlarmType;", "", "requestCode", "", "<init>", "(Ljava/lang/String;II)V", "getRequestCode", "()I", "DEADLINE", "REMINDER", "Companion", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum AdolAlarmType {
    DEADLINE(RevyADOLCapacityExpiryManagerImpl.REQUEST_CODE),
    REMINDER(RevyADOLCapacityExpiryManagerImpl.REMINDER_REQUEST_CODE);

    private final int requestCode;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: RevyADOLCapacityExpiryManagerImpl.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/returns/business/revy/notification/AdolAlarmType$Companion;", "", "<init>", "()V", "fromIntentExtra", "Lcom/amazon/rabbit/returns/business/revy/notification/AdolAlarmType;", ViewGuidanceCarouselVideoHelperKt.RESOURCE_DEF_TYPE_RAW, "", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AdolAlarmType fromIntentExtra(String raw) {
            AdolAlarmType next;
            Iterator<AdolAlarmType> it = AdolAlarmType.getEntries().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(next.name(), raw));
            AdolAlarmType adolAlarmType = next;
            return adolAlarmType == null ? AdolAlarmType.DEADLINE : adolAlarmType;
        }
    }

    AdolAlarmType(int i2) {
        this.requestCode = i2;
    }

    public static EnumEntries<AdolAlarmType> getEntries() {
        return $ENTRIES;
    }

    public final int getRequestCode() {
        return this.requestCode;
    }
}
