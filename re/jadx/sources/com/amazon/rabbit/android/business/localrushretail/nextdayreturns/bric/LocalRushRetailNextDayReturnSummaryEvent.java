package com.amazon.rabbit.android.business.localrushretail.nextdayreturns.bric;

import a.C0742g$$ExternalSyntheticOutline0;
import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocalRushRetailNextDayReturnSummaryInteractor.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/business/localrushretail/nextdayreturns/bric/LocalRushRetailNextDayReturnSummaryEvent;", "", "<init>", "()V", "CloseButtonClicked", "RescheduleNotificationButtonClicked", "AddressHyperlinkClicked", "ScreenShown", "ScreenDismissed", "Lcom/amazon/rabbit/android/business/localrushretail/nextdayreturns/bric/LocalRushRetailNextDayReturnSummaryEvent$AddressHyperlinkClicked;", "Lcom/amazon/rabbit/android/business/localrushretail/nextdayreturns/bric/LocalRushRetailNextDayReturnSummaryEvent$CloseButtonClicked;", "Lcom/amazon/rabbit/android/business/localrushretail/nextdayreturns/bric/LocalRushRetailNextDayReturnSummaryEvent$RescheduleNotificationButtonClicked;", "Lcom/amazon/rabbit/android/business/localrushretail/nextdayreturns/bric/LocalRushRetailNextDayReturnSummaryEvent$ScreenDismissed;", "Lcom/amazon/rabbit/android/business/localrushretail/nextdayreturns/bric/LocalRushRetailNextDayReturnSummaryEvent$ScreenShown;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class LocalRushRetailNextDayReturnSummaryEvent {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: LocalRushRetailNextDayReturnSummaryInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J7\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/android/business/localrushretail/nextdayreturns/bric/LocalRushRetailNextDayReturnSummaryEvent$AddressHyperlinkClicked;", "Lcom/amazon/rabbit/android/business/localrushretail/nextdayreturns/bric/LocalRushRetailNextDayReturnSummaryEvent;", "context", "Landroid/content/Context;", PlaceEnrichmentDaoImpl.COL_PLACE_ADDRESS, "", "latitude", "longitude", "<init>", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getContext", "()Landroid/content/Context;", "getAddress", "()Ljava/lang/String;", "getLatitude", "getLongitude", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class AddressHyperlinkClicked extends LocalRushRetailNextDayReturnSummaryEvent {
        public static final int $stable = 8;
        private final String address;
        private final Context context;
        private final String latitude;
        private final String longitude;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AddressHyperlinkClicked(Context context, String str, String str2, String str3) {
            super(null);
            Intrinsics.checkNotNullParameter(context, "context");
            this.context = context;
            this.address = str;
            this.latitude = str2;
            this.longitude = str3;
        }

        public static /* synthetic */ AddressHyperlinkClicked copy$default(AddressHyperlinkClicked addressHyperlinkClicked, Context context, String str, String str2, String str3, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                context = addressHyperlinkClicked.context;
            }
            if ((i2 & 2) != 0) {
                str = addressHyperlinkClicked.address;
            }
            if ((i2 & 4) != 0) {
                str2 = addressHyperlinkClicked.latitude;
            }
            if ((i2 & 8) != 0) {
                str3 = addressHyperlinkClicked.longitude;
            }
            return addressHyperlinkClicked.copy(context, str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Context getContext() {
            return this.context;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getAddress() {
            return this.address;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getLatitude() {
            return this.latitude;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getLongitude() {
            return this.longitude;
        }

        public final AddressHyperlinkClicked copy(Context context, String address, String latitude, String longitude) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new AddressHyperlinkClicked(context, address, latitude, longitude);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AddressHyperlinkClicked)) {
                return false;
            }
            AddressHyperlinkClicked addressHyperlinkClicked = (AddressHyperlinkClicked) other;
            return Intrinsics.areEqual(this.context, addressHyperlinkClicked.context) && Intrinsics.areEqual(this.address, addressHyperlinkClicked.address) && Intrinsics.areEqual(this.latitude, addressHyperlinkClicked.latitude) && Intrinsics.areEqual(this.longitude, addressHyperlinkClicked.longitude);
        }

        public final String getAddress() {
            return this.address;
        }

        public final Context getContext() {
            return this.context;
        }

        public final String getLatitude() {
            return this.latitude;
        }

        public final String getLongitude() {
            return this.longitude;
        }

        public int hashCode() {
            int iHashCode = this.context.hashCode() * 31;
            String str = this.address;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.latitude;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.longitude;
            return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
        }

        public String toString() {
            Context context = this.context;
            String str = this.address;
            String str2 = this.latitude;
            String str3 = this.longitude;
            StringBuilder sb = new StringBuilder("AddressHyperlinkClicked(context=");
            sb.append(context);
            sb.append(", address=");
            sb.append(str);
            sb.append(", latitude=");
            return C0742g$$ExternalSyntheticOutline0.m(sb, str2, ", longitude=", str3, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: LocalRushRetailNextDayReturnSummaryInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/business/localrushretail/nextdayreturns/bric/LocalRushRetailNextDayReturnSummaryEvent$CloseButtonClicked;", "Lcom/amazon/rabbit/android/business/localrushretail/nextdayreturns/bric/LocalRushRetailNextDayReturnSummaryEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class CloseButtonClicked extends LocalRushRetailNextDayReturnSummaryEvent {
        public static final int $stable = 0;
        public static final CloseButtonClicked INSTANCE = new CloseButtonClicked();

        private CloseButtonClicked() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: LocalRushRetailNextDayReturnSummaryInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/business/localrushretail/nextdayreturns/bric/LocalRushRetailNextDayReturnSummaryEvent$RescheduleNotificationButtonClicked;", "Lcom/amazon/rabbit/android/business/localrushretail/nextdayreturns/bric/LocalRushRetailNextDayReturnSummaryEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class RescheduleNotificationButtonClicked extends LocalRushRetailNextDayReturnSummaryEvent {
        public static final int $stable = 0;
        public static final RescheduleNotificationButtonClicked INSTANCE = new RescheduleNotificationButtonClicked();

        private RescheduleNotificationButtonClicked() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: LocalRushRetailNextDayReturnSummaryInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/business/localrushretail/nextdayreturns/bric/LocalRushRetailNextDayReturnSummaryEvent$ScreenDismissed;", "Lcom/amazon/rabbit/android/business/localrushretail/nextdayreturns/bric/LocalRushRetailNextDayReturnSummaryEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ScreenDismissed extends LocalRushRetailNextDayReturnSummaryEvent {
        public static final int $stable = 0;
        public static final ScreenDismissed INSTANCE = new ScreenDismissed();

        private ScreenDismissed() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: LocalRushRetailNextDayReturnSummaryInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/business/localrushretail/nextdayreturns/bric/LocalRushRetailNextDayReturnSummaryEvent$ScreenShown;", "Lcom/amazon/rabbit/android/business/localrushretail/nextdayreturns/bric/LocalRushRetailNextDayReturnSummaryEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ScreenShown extends LocalRushRetailNextDayReturnSummaryEvent {
        public static final int $stable = 0;
        public static final ScreenShown INSTANCE = new ScreenShown();

        private ScreenShown() {
            super(null);
        }
    }

    private LocalRushRetailNextDayReturnSummaryEvent() {
    }

    public /* synthetic */ LocalRushRetailNextDayReturnSummaryEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
