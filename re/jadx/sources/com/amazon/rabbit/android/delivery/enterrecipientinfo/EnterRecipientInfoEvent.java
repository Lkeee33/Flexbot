package com.amazon.rabbit.android.delivery.enterrecipientinfo;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EnterRecipientInfoInteractor.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/delivery/enterrecipientinfo/EnterRecipientInfoEvent;", "", "<init>", "()V", "AddAccessCodes", "AddBusinessHours", "PrimaryButtonClicked", "EditReasonButtonClicked", "Lcom/amazon/rabbit/android/delivery/enterrecipientinfo/EnterRecipientInfoEvent$AddAccessCodes;", "Lcom/amazon/rabbit/android/delivery/enterrecipientinfo/EnterRecipientInfoEvent$AddBusinessHours;", "Lcom/amazon/rabbit/android/delivery/enterrecipientinfo/EnterRecipientInfoEvent$EditReasonButtonClicked;", "Lcom/amazon/rabbit/android/delivery/enterrecipientinfo/EnterRecipientInfoEvent$PrimaryButtonClicked;", "RabbitAndroidStandardDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class EnterRecipientInfoEvent {

    /* JADX INFO: compiled from: EnterRecipientInfoInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/delivery/enterrecipientinfo/EnterRecipientInfoEvent$AddAccessCodes;", "Lcom/amazon/rabbit/android/delivery/enterrecipientinfo/EnterRecipientInfoEvent;", "<init>", "()V", "RabbitAndroidStandardDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class AddAccessCodes extends EnterRecipientInfoEvent {
        public static final AddAccessCodes INSTANCE = new AddAccessCodes();

        private AddAccessCodes() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: EnterRecipientInfoInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/delivery/enterrecipientinfo/EnterRecipientInfoEvent$AddBusinessHours;", "Lcom/amazon/rabbit/android/delivery/enterrecipientinfo/EnterRecipientInfoEvent;", "<init>", "()V", "RabbitAndroidStandardDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class AddBusinessHours extends EnterRecipientInfoEvent {
        public static final AddBusinessHours INSTANCE = new AddBusinessHours();

        private AddBusinessHours() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: EnterRecipientInfoInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/delivery/enterrecipientinfo/EnterRecipientInfoEvent$EditReasonButtonClicked;", "Lcom/amazon/rabbit/android/delivery/enterrecipientinfo/EnterRecipientInfoEvent;", "<init>", "()V", "RabbitAndroidStandardDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class EditReasonButtonClicked extends EnterRecipientInfoEvent {
        public static final EditReasonButtonClicked INSTANCE = new EditReasonButtonClicked();

        private EditReasonButtonClicked() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: EnterRecipientInfoInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/delivery/enterrecipientinfo/EnterRecipientInfoEvent$PrimaryButtonClicked;", "Lcom/amazon/rabbit/android/delivery/enterrecipientinfo/EnterRecipientInfoEvent;", "recipientInfo", "", "<init>", "(Ljava/lang/String;)V", "getRecipientInfo$RabbitAndroidStandardDelivery_release", "()Ljava/lang/String;", "component1", "component1$RabbitAndroidStandardDelivery_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidStandardDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class PrimaryButtonClicked extends EnterRecipientInfoEvent {
        private final String recipientInfo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PrimaryButtonClicked(String recipientInfo) {
            super(null);
            Intrinsics.checkNotNullParameter(recipientInfo, "recipientInfo");
            this.recipientInfo = recipientInfo;
        }

        public static /* synthetic */ PrimaryButtonClicked copy$default(PrimaryButtonClicked primaryButtonClicked, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = primaryButtonClicked.recipientInfo;
            }
            return primaryButtonClicked.copy(str);
        }

        /* JADX INFO: renamed from: component1$RabbitAndroidStandardDelivery_release, reason: from getter */
        public final String getRecipientInfo() {
            return this.recipientInfo;
        }

        public final PrimaryButtonClicked copy(String recipientInfo) {
            Intrinsics.checkNotNullParameter(recipientInfo, "recipientInfo");
            return new PrimaryButtonClicked(recipientInfo);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PrimaryButtonClicked) && Intrinsics.areEqual(this.recipientInfo, ((PrimaryButtonClicked) other).recipientInfo);
        }

        public final String getRecipientInfo$RabbitAndroidStandardDelivery_release() {
            return this.recipientInfo;
        }

        public int hashCode() {
            return this.recipientInfo.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("PrimaryButtonClicked(recipientInfo=", this.recipientInfo, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private EnterRecipientInfoEvent() {
    }

    public /* synthetic */ EnterRecipientInfoEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
