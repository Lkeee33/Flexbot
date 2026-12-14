package com.amazon.flex.scheduling.offers.offerlist.data;

import a.F$$ExternalSyntheticOutline0;
import a.J$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.scheduling.R;
import com.amazon.flex.scheduling.data.offer.model.Offer;
import com.amazon.flex.scheduling.offers.common.model.OfferFilterModel;
import com.amazon.flex.scheduling.offers.requestoffers.data.OfferGroupModel;
import com.amazon.flex.scheduling.reservations.workschedule.data.ScheduledAssignmentModel;
import com.amazon.identity.auth.accounts.MultipleAccountsCommunication;
import com.amazon.meridian.alert.MeridianAlert;
import com.amazon.rabbit.android.data.feedback.dao.FeedbackDaoConstants;
import com.amazon.rabbit.android.guidance.carousel.bric.views.ViewGuidanceCarouselImageHelperKt;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.platform.MessageBusConstant;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* JADX INFO: compiled from: OffersListDataModel.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0017\b\u0017\u0018\u00002\u00020\u0001:\u0014\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\n\u0010\u000b\u001a\u00020\fH\u0096\u0080\u0004J\u0014\u0010\r\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\n¨\u0006#"}, d2 = {"Lcom/amazon/flex/scheduling/offers/offerlist/data/OffersListDataModel;", "", "type", "", "isSticky", "", "<init>", "(IZ)V", "getType", "()I", "()Z", "toString", "", "equals", "other", "Type", "OfferProviderViewModel", "ScheduleAssignmentProviderViewModel", "OfferListSplashViewModel", "OfferDayViewModel", "OfferViewModel", "StylizedOfferViewModel", "OfferInfoBannerModel", "JustForYouOffersBannerModel", "OfferHistoryBannerModel", "OfferFilterHeaderModel", "OffersFilteredInfoBannerModel", "AlertRowModel", "HiddenOffersExpandableModel", "RequestedOffersExpandableModel", "ScheduledAssignmentViewModel", "StylizedScheduledAssignmentViewModel", "IOPopularityView", "RequestStatusBannerModel", "ListLoader", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class OffersListDataModel {
    public static final int $stable = 0;
    private final boolean isSticky;
    private final int type;

    /* JADX INFO: compiled from: OffersListDataModel.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0017\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f¢\u0006\u0004\b\r\u0010\u000eJ\n\u0010\u001a\u001a\u00020\u0003H\u0096\u0080\u0004J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001e\u001a\u00020\bHÆ\u0003J\t\u0010\u001f\u001a\u00020\nHÆ\u0003J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00030\fHÆ\u0003JM\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\fHÆ\u0001J\u0014\u0010\"\u001a\u00020\u00062\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0083\u0004J\n\u0010%\u001a\u00020\nHÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006&"}, d2 = {"Lcom/amazon/flex/scheduling/offers/offerlist/data/OffersListDataModel$AlertRowModel;", "Lcom/amazon/flex/scheduling/offers/offerlist/data/OffersListDataModel;", "title", "", "message", "closeable", "", "meridianAlertSize", "Lcom/amazon/meridian/alert/MeridianAlert$Size;", MessageBusConstant.MESSAGE_ID, "", "messagePayload", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLcom/amazon/meridian/alert/MeridianAlert$Size;ILjava/util/List;)V", "getTitle", "()Ljava/lang/String;", "getMessage", "getCloseable", "()Z", "getMeridianAlertSize", "()Lcom/amazon/meridian/alert/MeridianAlert$Size;", "getMessageId", "()I", "getMessagePayload", "()Ljava/util/List;", "toString", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "", "hashCode", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class AlertRowModel extends OffersListDataModel {
        public static final int $stable = 8;
        private final boolean closeable;
        private final MeridianAlert.Size meridianAlertSize;
        private final String message;
        private final int messageId;
        private final List<String> messagePayload;
        private final String title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AlertRowModel(String str, String message, boolean z2, MeridianAlert.Size meridianAlertSize, int i2, List<String> messagePayload) {
            super(Type.AlertRow.getType(), false, 2, null);
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(meridianAlertSize, "meridianAlertSize");
            Intrinsics.checkNotNullParameter(messagePayload, "messagePayload");
            this.title = str;
            this.message = message;
            this.closeable = z2;
            this.meridianAlertSize = meridianAlertSize;
            this.messageId = i2;
            this.messagePayload = messagePayload;
        }

        public /* synthetic */ AlertRowModel(String str, String str2, boolean z2, MeridianAlert.Size size, int i2, List list, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? null : str, (i3 & 2) != 0 ? "" : str2, (i3 & 4) != 0 ? false : z2, size, (i3 & 16) != 0 ? 0 : i2, (i3 & 32) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ AlertRowModel copy$default(AlertRowModel alertRowModel, String str, String str2, boolean z2, MeridianAlert.Size size, int i2, List list, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = alertRowModel.title;
            }
            if ((i3 & 2) != 0) {
                str2 = alertRowModel.message;
            }
            if ((i3 & 4) != 0) {
                z2 = alertRowModel.closeable;
            }
            if ((i3 & 8) != 0) {
                size = alertRowModel.meridianAlertSize;
            }
            if ((i3 & 16) != 0) {
                i2 = alertRowModel.messageId;
            }
            if ((i3 & 32) != 0) {
                list = alertRowModel.messagePayload;
            }
            int i4 = i2;
            List list2 = list;
            return alertRowModel.copy(str, str2, z2, size, i4, list2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getCloseable() {
            return this.closeable;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final MeridianAlert.Size getMeridianAlertSize() {
            return this.meridianAlertSize;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getMessageId() {
            return this.messageId;
        }

        public final List<String> component6() {
            return this.messagePayload;
        }

        public final AlertRowModel copy(String title, String message, boolean closeable, MeridianAlert.Size meridianAlertSize, int messageId, List<String> messagePayload) {
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(meridianAlertSize, "meridianAlertSize");
            Intrinsics.checkNotNullParameter(messagePayload, "messagePayload");
            return new AlertRowModel(title, message, closeable, meridianAlertSize, messageId, messagePayload);
        }

        @Override // com.amazon.flex.scheduling.offers.offerlist.data.OffersListDataModel
        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AlertRowModel)) {
                return false;
            }
            AlertRowModel alertRowModel = (AlertRowModel) other;
            return Intrinsics.areEqual(this.title, alertRowModel.title) && Intrinsics.areEqual(this.message, alertRowModel.message) && this.closeable == alertRowModel.closeable && this.meridianAlertSize == alertRowModel.meridianAlertSize && this.messageId == alertRowModel.messageId && Intrinsics.areEqual(this.messagePayload, alertRowModel.messagePayload);
        }

        public final boolean getCloseable() {
            return this.closeable;
        }

        public final MeridianAlert.Size getMeridianAlertSize() {
            return this.meridianAlertSize;
        }

        public final String getMessage() {
            return this.message;
        }

        public final int getMessageId() {
            return this.messageId;
        }

        public final List<String> getMessagePayload() {
            return this.messagePayload;
        }

        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            String str = this.title;
            return this.messagePayload.hashCode() + F$$ExternalSyntheticOutline0.m(this.messageId, (this.meridianAlertSize.hashCode() + J$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m((str == null ? 0 : str.hashCode()) * 31, 31, this.message), 31, this.closeable)) * 31, 31);
        }

        @Override // com.amazon.flex.scheduling.offers.offerlist.data.OffersListDataModel
        public String toString() {
            String simpleName = AlertRowModel.class.getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            return simpleName;
        }
    }

    /* JADX INFO: compiled from: OffersListDataModel.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/offers/offerlist/data/OffersListDataModel$HiddenOffersExpandableModel;", "Lcom/amazon/flex/scheduling/offers/offerlist/data/OffersListDataModel;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class HiddenOffersExpandableModel extends OffersListDataModel {
        public static final int $stable = 0;
        public static final HiddenOffersExpandableModel INSTANCE = new HiddenOffersExpandableModel();

        private HiddenOffersExpandableModel() {
            super(Type.ShowHideHiddenOffersExpandable.getType(), false, 2, null);
        }
    }

    /* JADX INFO: compiled from: OffersListDataModel.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\n\u0010\r\u001a\u00020\u000eH\u0096\u0080\u0004J\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ&\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0012J\u0014\u0010\u0013\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0002\u0010\bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/amazon/flex/scheduling/offers/offerlist/data/OffersListDataModel$IOPopularityView;", "Lcom/amazon/flex/scheduling/offers/offerlist/data/OffersListDataModel;", "isOnlineForIO", "", "onlineUntil", "", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Long;)V", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getOnlineUntil", "()Ljava/lang/Long;", "Ljava/lang/Long;", "toString", "", "component1", "component2", "copy", "(Ljava/lang/Boolean;Ljava/lang/Long;)Lcom/amazon/flex/scheduling/offers/offerlist/data/OffersListDataModel$IOPopularityView;", "equals", "other", "", "hashCode", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class IOPopularityView extends OffersListDataModel {
        public static final int $stable = 0;
        private final Boolean isOnlineForIO;
        private final Long onlineUntil;

        public IOPopularityView(Boolean bool, Long l2) {
            super(Type.IOPopularityView.getType(), false, 2, null);
            this.isOnlineForIO = bool;
            this.onlineUntil = l2;
        }

        public /* synthetic */ IOPopularityView(Boolean bool, Long l2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(bool, (i2 & 2) != 0 ? null : l2);
        }

        public static /* synthetic */ IOPopularityView copy$default(IOPopularityView iOPopularityView, Boolean bool, Long l2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                bool = iOPopularityView.isOnlineForIO;
            }
            if ((i2 & 2) != 0) {
                l2 = iOPopularityView.onlineUntil;
            }
            return iOPopularityView.copy(bool, l2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Boolean getIsOnlineForIO() {
            return this.isOnlineForIO;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Long getOnlineUntil() {
            return this.onlineUntil;
        }

        public final IOPopularityView copy(Boolean isOnlineForIO, Long onlineUntil) {
            return new IOPopularityView(isOnlineForIO, onlineUntil);
        }

        @Override // com.amazon.flex.scheduling.offers.offerlist.data.OffersListDataModel
        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof IOPopularityView)) {
                return false;
            }
            IOPopularityView iOPopularityView = (IOPopularityView) other;
            return Intrinsics.areEqual(this.isOnlineForIO, iOPopularityView.isOnlineForIO) && Intrinsics.areEqual(this.onlineUntil, iOPopularityView.onlineUntil);
        }

        public final Long getOnlineUntil() {
            return this.onlineUntil;
        }

        public int hashCode() {
            Boolean bool = this.isOnlineForIO;
            int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
            Long l2 = this.onlineUntil;
            return iHashCode + (l2 != null ? l2.hashCode() : 0);
        }

        public final Boolean isOnlineForIO() {
            return this.isOnlineForIO;
        }

        @Override // com.amazon.flex.scheduling.offers.offerlist.data.OffersListDataModel
        public String toString() {
            String simpleName = IOPopularityView.class.getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            return simpleName;
        }
    }

    /* JADX INFO: compiled from: OffersListDataModel.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\u0004\u001a\u00020\u0005H\u0096\u0080\u0004¨\u0006\u0006"}, d2 = {"Lcom/amazon/flex/scheduling/offers/offerlist/data/OffersListDataModel$JustForYouOffersBannerModel;", "Lcom/amazon/flex/scheduling/offers/offerlist/data/OffersListDataModel;", "<init>", "()V", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class JustForYouOffersBannerModel extends OffersListDataModel {
        public static final int $stable = 0;
        public static final JustForYouOffersBannerModel INSTANCE = new JustForYouOffersBannerModel();

        private JustForYouOffersBannerModel() {
            super(Type.JustForYouOffersBanner.getType(), false, 2, null);
        }

        @Override // com.amazon.flex.scheduling.offers.offerlist.data.OffersListDataModel
        public String toString() {
            String simpleName = JustForYouOffersBannerModel.class.getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            return simpleName;
        }
    }

    /* JADX INFO: compiled from: OffersListDataModel.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/flex/scheduling/offers/offerlist/data/OffersListDataModel$ListLoader;", "Lcom/amazon/flex/scheduling/offers/offerlist/data/OffersListDataModel;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ListLoader extends OffersListDataModel {
        public static final int $stable = 0;
        public static final ListLoader INSTANCE = new ListLoader();

        private ListLoader() {
            super(Type.ListLoader.getType(), false, 2, null);
        }

        @Override // com.amazon.flex.scheduling.offers.offerlist.data.OffersListDataModel
        public boolean equals(Object other) {
            return this == other || (other instanceof ListLoader);
        }

        public int hashCode() {
            return -1478922416;
        }

        @Override // com.amazon.flex.scheduling.offers.offerlist.data.OffersListDataModel
        public String toString() {
            return "ListLoader";
        }
    }

    /* JADX INFO: compiled from: OffersListDataModel.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\n\u0010\n\u001a\u00020\u0003H\u0096\u0080\u0004J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÂ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/amazon/flex/scheduling/offers/offerlist/data/OffersListDataModel$OfferDayViewModel;", "Lcom/amazon/flex/scheduling/offers/offerlist/data/OffersListDataModel;", FeedbackDaoConstants.COL_OPERATING_HOURS_DAY, "", "isModelSticky", "", "<init>", "(Ljava/lang/String;Z)V", "getDay", "()Ljava/lang/String;", "toString", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class OfferDayViewModel extends OffersListDataModel {
        public static final int $stable = 0;
        private final String day;
        private final boolean isModelSticky;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OfferDayViewModel(String day, boolean z2) {
            super(Type.OfferDayView.getType(), z2);
            Intrinsics.checkNotNullParameter(day, "day");
            this.day = day;
            this.isModelSticky = z2;
        }

        public /* synthetic */ OfferDayViewModel(String str, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i2 & 2) != 0 ? true : z2);
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        private final boolean getIsModelSticky() {
            return this.isModelSticky;
        }

        public static /* synthetic */ OfferDayViewModel copy$default(OfferDayViewModel offerDayViewModel, String str, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = offerDayViewModel.day;
            }
            if ((i2 & 2) != 0) {
                z2 = offerDayViewModel.isModelSticky;
            }
            return offerDayViewModel.copy(str, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDay() {
            return this.day;
        }

        public final OfferDayViewModel copy(String day, boolean isModelSticky) {
            Intrinsics.checkNotNullParameter(day, "day");
            return new OfferDayViewModel(day, isModelSticky);
        }

        @Override // com.amazon.flex.scheduling.offers.offerlist.data.OffersListDataModel
        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OfferDayViewModel)) {
                return false;
            }
            OfferDayViewModel offerDayViewModel = (OfferDayViewModel) other;
            return Intrinsics.areEqual(this.day, offerDayViewModel.day) && this.isModelSticky == offerDayViewModel.isModelSticky;
        }

        public final String getDay() {
            return this.day;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isModelSticky) + (this.day.hashCode() * 31);
        }

        @Override // com.amazon.flex.scheduling.offers.offerlist.data.OffersListDataModel
        public String toString() {
            String simpleName = OfferDayViewModel.class.getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            return simpleName;
        }
    }

    /* JADX INFO: compiled from: OffersListDataModel.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\n\u0010\u0013\u001a\u00020\u0014H\u0096\u0080\u0004J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000eJ\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J8\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0014\u0010\u001b\u001a\u00020\b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/amazon/flex/scheduling/offers/offerlist/data/OffersListDataModel$OfferFilterHeaderModel;", "Lcom/amazon/flex/scheduling/offers/offerlist/data/OffersListDataModel;", "offerFilterModel", "Lcom/amazon/flex/scheduling/offers/common/model/OfferFilterModel;", "matchedOffers", "", "offerCount", "isLoading", "", "<init>", "(Lcom/amazon/flex/scheduling/offers/common/model/OfferFilterModel;Ljava/lang/Integer;IZ)V", "getOfferFilterModel", "()Lcom/amazon/flex/scheduling/offers/common/model/OfferFilterModel;", "getMatchedOffers", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getOfferCount", "()I", "()Z", "toString", "", "component1", "component2", "component3", "component4", "copy", "(Lcom/amazon/flex/scheduling/offers/common/model/OfferFilterModel;Ljava/lang/Integer;IZ)Lcom/amazon/flex/scheduling/offers/offerlist/data/OffersListDataModel$OfferFilterHeaderModel;", "equals", "other", "", "hashCode", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class OfferFilterHeaderModel extends OffersListDataModel {
        public static final int $stable = 8;
        private final boolean isLoading;
        private final Integer matchedOffers;
        private final int offerCount;
        private final OfferFilterModel offerFilterModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OfferFilterHeaderModel(OfferFilterModel offerFilterModel, Integer num, int i2, boolean z2) {
            super(Type.OfferFilterRow.getType(), false, 2, null);
            Intrinsics.checkNotNullParameter(offerFilterModel, "offerFilterModel");
            this.offerFilterModel = offerFilterModel;
            this.matchedOffers = num;
            this.offerCount = i2;
            this.isLoading = z2;
        }

        public /* synthetic */ OfferFilterHeaderModel(OfferFilterModel offerFilterModel, Integer num, int i2, boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(offerFilterModel, (i3 & 2) != 0 ? null : num, i2, (i3 & 8) != 0 ? false : z2);
        }

        public static /* synthetic */ OfferFilterHeaderModel copy$default(OfferFilterHeaderModel offerFilterHeaderModel, OfferFilterModel offerFilterModel, Integer num, int i2, boolean z2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                offerFilterModel = offerFilterHeaderModel.offerFilterModel;
            }
            if ((i3 & 2) != 0) {
                num = offerFilterHeaderModel.matchedOffers;
            }
            if ((i3 & 4) != 0) {
                i2 = offerFilterHeaderModel.offerCount;
            }
            if ((i3 & 8) != 0) {
                z2 = offerFilterHeaderModel.isLoading;
            }
            return offerFilterHeaderModel.copy(offerFilterModel, num, i2, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OfferFilterModel getOfferFilterModel() {
            return this.offerFilterModel;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Integer getMatchedOffers() {
            return this.matchedOffers;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getOfferCount() {
            return this.offerCount;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getIsLoading() {
            return this.isLoading;
        }

        public final OfferFilterHeaderModel copy(OfferFilterModel offerFilterModel, Integer matchedOffers, int offerCount, boolean isLoading) {
            Intrinsics.checkNotNullParameter(offerFilterModel, "offerFilterModel");
            return new OfferFilterHeaderModel(offerFilterModel, matchedOffers, offerCount, isLoading);
        }

        @Override // com.amazon.flex.scheduling.offers.offerlist.data.OffersListDataModel
        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OfferFilterHeaderModel)) {
                return false;
            }
            OfferFilterHeaderModel offerFilterHeaderModel = (OfferFilterHeaderModel) other;
            return Intrinsics.areEqual(this.offerFilterModel, offerFilterHeaderModel.offerFilterModel) && Intrinsics.areEqual(this.matchedOffers, offerFilterHeaderModel.matchedOffers) && this.offerCount == offerFilterHeaderModel.offerCount && this.isLoading == offerFilterHeaderModel.isLoading;
        }

        public final Integer getMatchedOffers() {
            return this.matchedOffers;
        }

        public final int getOfferCount() {
            return this.offerCount;
        }

        public final OfferFilterModel getOfferFilterModel() {
            return this.offerFilterModel;
        }

        public int hashCode() {
            int iHashCode = this.offerFilterModel.hashCode() * 31;
            Integer num = this.matchedOffers;
            return Boolean.hashCode(this.isLoading) + F$$ExternalSyntheticOutline0.m(this.offerCount, (iHashCode + (num == null ? 0 : num.hashCode())) * 31, 31);
        }

        public final boolean isLoading() {
            return this.isLoading;
        }

        @Override // com.amazon.flex.scheduling.offers.offerlist.data.OffersListDataModel
        public String toString() {
            String simpleName = OfferFilterHeaderModel.class.getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            return simpleName;
        }
    }

    /* JADX INFO: compiled from: OffersListDataModel.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/flex/scheduling/offers/offerlist/data/OffersListDataModel$OfferHistoryBannerModel;", "Lcom/amazon/flex/scheduling/offers/offerlist/data/OffersListDataModel;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class OfferHistoryBannerModel extends OffersListDataModel {
        public static final int $stable = 0;
        public static final OfferHistoryBannerModel INSTANCE = new OfferHistoryBannerModel();

        private OfferHistoryBannerModel() {
            super(Type.OfferHistoryBanner.getType(), false, 2, null);
        }

        @Override // com.amazon.flex.scheduling.offers.offerlist.data.OffersListDataModel
        public boolean equals(Object other) {
            return this == other || (other instanceof OfferHistoryBannerModel);
        }

        public int hashCode() {
            return 797262598;
        }

        @Override // com.amazon.flex.scheduling.offers.offerlist.data.OffersListDataModel
        public String toString() {
            return "OfferHistoryBannerModel";
        }
    }

    /* JADX INFO: compiled from: OffersListDataModel.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\n\u0010\b\u001a\u00020\tH\u0096\u0080\u0004J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/flex/scheduling/offers/offerlist/data/OffersListDataModel$OfferInfoBannerModel;", "Lcom/amazon/flex/scheduling/offers/offerlist/data/OffersListDataModel;", "offerGroup", "Lcom/amazon/flex/scheduling/offers/requestoffers/data/OfferGroupModel;", "<init>", "(Lcom/amazon/flex/scheduling/offers/requestoffers/data/OfferGroupModel;)V", "getOfferGroup", "()Lcom/amazon/flex/scheduling/offers/requestoffers/data/OfferGroupModel;", "toString", "", "component1", "copy", "equals", "", "other", "", "hashCode", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class OfferInfoBannerModel extends OffersListDataModel {
        public static final int $stable = 8;
        private final OfferGroupModel offerGroup;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OfferInfoBannerModel(OfferGroupModel offerGroup) {
            super(Type.OfferInfoBanner.getType(), false, 2, null);
            Intrinsics.checkNotNullParameter(offerGroup, "offerGroup");
            this.offerGroup = offerGroup;
        }

        public static /* synthetic */ OfferInfoBannerModel copy$default(OfferInfoBannerModel offerInfoBannerModel, OfferGroupModel offerGroupModel, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                offerGroupModel = offerInfoBannerModel.offerGroup;
            }
            return offerInfoBannerModel.copy(offerGroupModel);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OfferGroupModel getOfferGroup() {
            return this.offerGroup;
        }

        public final OfferInfoBannerModel copy(OfferGroupModel offerGroup) {
            Intrinsics.checkNotNullParameter(offerGroup, "offerGroup");
            return new OfferInfoBannerModel(offerGroup);
        }

        @Override // com.amazon.flex.scheduling.offers.offerlist.data.OffersListDataModel
        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OfferInfoBannerModel) && Intrinsics.areEqual(this.offerGroup, ((OfferInfoBannerModel) other).offerGroup);
        }

        public final OfferGroupModel getOfferGroup() {
            return this.offerGroup;
        }

        public int hashCode() {
            return this.offerGroup.hashCode();
        }

        @Override // com.amazon.flex.scheduling.offers.offerlist.data.OffersListDataModel
        public String toString() {
            String simpleName = OfferInfoBannerModel.class.getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            return simpleName;
        }
    }

    /* JADX INFO: compiled from: OffersListDataModel.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\n\u0010\u000f\u001a\u00020\u0007H\u0096\u0080\u0004J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/amazon/flex/scheduling/offers/offerlist/data/OffersListDataModel$OfferListSplashViewModel;", "Lcom/amazon/flex/scheduling/offers/offerlist/data/OffersListDataModel;", ViewGuidanceCarouselImageHelperKt.RESOURCE_DEF_TYPE_DRAWABLE, "", MessageBusConstant.MESSAGE_ID, "messagePayload", "", "", "<init>", "(IILjava/util/List;)V", "getDrawable", "()I", "getMessageId", "getMessagePayload", "()Ljava/util/List;", "toString", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class OfferListSplashViewModel extends OffersListDataModel {
        public static final int $stable = 8;
        private final int drawable;
        private final int messageId;
        private final List<String> messagePayload;

        public OfferListSplashViewModel() {
            this(0, 0, null, 7, null);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OfferListSplashViewModel(int i2, int i3, List<String> messagePayload) {
            super(Type.OfferListSplashView.getType(), false, 2, null);
            Intrinsics.checkNotNullParameter(messagePayload, "messagePayload");
            this.drawable = i2;
            this.messageId = i3;
            this.messagePayload = messagePayload;
        }

        public /* synthetic */ OfferListSplashViewModel(int i2, int i3, List list, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            this((i4 & 1) != 0 ? R.drawable.ic_no_offers_empty_icon : i2, (i4 & 2) != 0 ? R.string.OL_no_offers_empty_view_text : i3, (i4 & 4) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OfferListSplashViewModel copy$default(OfferListSplashViewModel offerListSplashViewModel, int i2, int i3, List list, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i2 = offerListSplashViewModel.drawable;
            }
            if ((i4 & 2) != 0) {
                i3 = offerListSplashViewModel.messageId;
            }
            if ((i4 & 4) != 0) {
                list = offerListSplashViewModel.messagePayload;
            }
            return offerListSplashViewModel.copy(i2, i3, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getDrawable() {
            return this.drawable;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getMessageId() {
            return this.messageId;
        }

        public final List<String> component3() {
            return this.messagePayload;
        }

        public final OfferListSplashViewModel copy(int drawable, int messageId, List<String> messagePayload) {
            Intrinsics.checkNotNullParameter(messagePayload, "messagePayload");
            return new OfferListSplashViewModel(drawable, messageId, messagePayload);
        }

        @Override // com.amazon.flex.scheduling.offers.offerlist.data.OffersListDataModel
        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OfferListSplashViewModel)) {
                return false;
            }
            OfferListSplashViewModel offerListSplashViewModel = (OfferListSplashViewModel) other;
            return this.drawable == offerListSplashViewModel.drawable && this.messageId == offerListSplashViewModel.messageId && Intrinsics.areEqual(this.messagePayload, offerListSplashViewModel.messagePayload);
        }

        public final int getDrawable() {
            return this.drawable;
        }

        public final int getMessageId() {
            return this.messageId;
        }

        public final List<String> getMessagePayload() {
            return this.messagePayload;
        }

        public int hashCode() {
            return this.messagePayload.hashCode() + F$$ExternalSyntheticOutline0.m(this.messageId, Integer.hashCode(this.drawable) * 31, 31);
        }

        @Override // com.amazon.flex.scheduling.offers.offerlist.data.OffersListDataModel
        public String toString() {
            String simpleName = OfferListSplashViewModel.class.getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            return simpleName;
        }
    }

    /* JADX INFO: compiled from: OffersListDataModel.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/offers/offerlist/data/OffersListDataModel$OfferProviderViewModel;", "", "offer", "Lcom/amazon/flex/scheduling/data/offer/model/Offer;", "getOffer", "()Lcom/amazon/flex/scheduling/data/offer/model/Offer;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface OfferProviderViewModel {
        Offer getOffer();
    }

    /* JADX INFO: compiled from: OffersListDataModel.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\n\u0010\t\u001a\u00020\nH\u0096\u0080\u0004J\t\u0010\u000b\u001a\u00020\u0004HÆ\u0003J\u0013\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0004HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/flex/scheduling/offers/offerlist/data/OffersListDataModel$OfferViewModel;", "Lcom/amazon/flex/scheduling/offers/offerlist/data/OffersListDataModel$OfferProviderViewModel;", "Lcom/amazon/flex/scheduling/offers/offerlist/data/OffersListDataModel;", "offer", "Lcom/amazon/flex/scheduling/data/offer/model/Offer;", "<init>", "(Lcom/amazon/flex/scheduling/data/offer/model/Offer;)V", "getOffer", "()Lcom/amazon/flex/scheduling/data/offer/model/Offer;", "toString", "", "component1", "copy", "equals", "", "other", "", "hashCode", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class OfferViewModel extends OffersListDataModel implements OfferProviderViewModel {
        public static final int $stable = 8;
        private final Offer offer;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OfferViewModel(Offer offer) {
            super(Type.OfferView.getType(), false, 2, null);
            Intrinsics.checkNotNullParameter(offer, "offer");
            this.offer = offer;
        }

        public static /* synthetic */ OfferViewModel copy$default(OfferViewModel offerViewModel, Offer offer, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                offer = offerViewModel.offer;
            }
            return offerViewModel.copy(offer);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Offer getOffer() {
            return this.offer;
        }

        public final OfferViewModel copy(Offer offer) {
            Intrinsics.checkNotNullParameter(offer, "offer");
            return new OfferViewModel(offer);
        }

        @Override // com.amazon.flex.scheduling.offers.offerlist.data.OffersListDataModel
        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OfferViewModel) && Intrinsics.areEqual(this.offer, ((OfferViewModel) other).offer);
        }

        @Override // com.amazon.flex.scheduling.offers.offerlist.data.OffersListDataModel.OfferProviderViewModel
        public Offer getOffer() {
            return this.offer;
        }

        public int hashCode() {
            return this.offer.hashCode();
        }

        @Override // com.amazon.flex.scheduling.offers.offerlist.data.OffersListDataModel
        public String toString() {
            String simpleName = OfferViewModel.class.getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            return simpleName;
        }
    }

    /* JADX INFO: compiled from: OffersListDataModel.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/offers/offerlist/data/OffersListDataModel$OffersFilteredInfoBannerModel;", "Lcom/amazon/flex/scheduling/offers/offerlist/data/OffersListDataModel;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OffersFilteredInfoBannerModel extends OffersListDataModel {
        public static final int $stable = 0;
        public static final OffersFilteredInfoBannerModel INSTANCE = new OffersFilteredInfoBannerModel();

        private OffersFilteredInfoBannerModel() {
            super(Type.FilteredOffersInfoBanner.getType(), false, 2, null);
        }
    }

    /* JADX INFO: compiled from: OffersListDataModel.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\n\u0010\n\u001a\u00020\u0003H\u0096\u0080\u0004J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/amazon/flex/scheduling/offers/offerlist/data/OffersListDataModel$RequestStatusBannerModel;", "Lcom/amazon/flex/scheduling/offers/offerlist/data/OffersListDataModel;", "requestUsageSummary", "", "submitByTextBannerMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getRequestUsageSummary", "()Ljava/lang/String;", "getSubmitByTextBannerMessage", "toString", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class RequestStatusBannerModel extends OffersListDataModel {
        public static final int $stable = 0;
        private final String requestUsageSummary;
        private final String submitByTextBannerMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RequestStatusBannerModel(String requestUsageSummary, String submitByTextBannerMessage) {
            super(Type.RequestStatusBanner.getType(), false, 2, null);
            Intrinsics.checkNotNullParameter(requestUsageSummary, "requestUsageSummary");
            Intrinsics.checkNotNullParameter(submitByTextBannerMessage, "submitByTextBannerMessage");
            this.requestUsageSummary = requestUsageSummary;
            this.submitByTextBannerMessage = submitByTextBannerMessage;
        }

        public static /* synthetic */ RequestStatusBannerModel copy$default(RequestStatusBannerModel requestStatusBannerModel, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = requestStatusBannerModel.requestUsageSummary;
            }
            if ((i2 & 2) != 0) {
                str2 = requestStatusBannerModel.submitByTextBannerMessage;
            }
            return requestStatusBannerModel.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getRequestUsageSummary() {
            return this.requestUsageSummary;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getSubmitByTextBannerMessage() {
            return this.submitByTextBannerMessage;
        }

        public final RequestStatusBannerModel copy(String requestUsageSummary, String submitByTextBannerMessage) {
            Intrinsics.checkNotNullParameter(requestUsageSummary, "requestUsageSummary");
            Intrinsics.checkNotNullParameter(submitByTextBannerMessage, "submitByTextBannerMessage");
            return new RequestStatusBannerModel(requestUsageSummary, submitByTextBannerMessage);
        }

        @Override // com.amazon.flex.scheduling.offers.offerlist.data.OffersListDataModel
        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RequestStatusBannerModel)) {
                return false;
            }
            RequestStatusBannerModel requestStatusBannerModel = (RequestStatusBannerModel) other;
            return Intrinsics.areEqual(this.requestUsageSummary, requestStatusBannerModel.requestUsageSummary) && Intrinsics.areEqual(this.submitByTextBannerMessage, requestStatusBannerModel.submitByTextBannerMessage);
        }

        public final String getRequestUsageSummary() {
            return this.requestUsageSummary;
        }

        public final String getSubmitByTextBannerMessage() {
            return this.submitByTextBannerMessage;
        }

        public int hashCode() {
            return this.submitByTextBannerMessage.hashCode() + (this.requestUsageSummary.hashCode() * 31);
        }

        @Override // com.amazon.flex.scheduling.offers.offerlist.data.OffersListDataModel
        public String toString() {
            String simpleName = RequestStatusBannerModel.class.getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            return simpleName;
        }
    }

    /* JADX INFO: compiled from: OffersListDataModel.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/flex/scheduling/offers/offerlist/data/OffersListDataModel$RequestedOffersExpandableModel;", "Lcom/amazon/flex/scheduling/offers/offerlist/data/OffersListDataModel;", "expanderTitle", "", "<init>", "(Ljava/lang/String;)V", "getExpanderTitle", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class RequestedOffersExpandableModel extends OffersListDataModel {
        public static final int $stable = 0;
        private final String expanderTitle;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RequestedOffersExpandableModel(String expanderTitle) {
            super(Type.ShowRequestedOffersExpandable.getType(), false, 2, null);
            Intrinsics.checkNotNullParameter(expanderTitle, "expanderTitle");
            this.expanderTitle = expanderTitle;
        }

        public static /* synthetic */ RequestedOffersExpandableModel copy$default(RequestedOffersExpandableModel requestedOffersExpandableModel, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = requestedOffersExpandableModel.expanderTitle;
            }
            return requestedOffersExpandableModel.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getExpanderTitle() {
            return this.expanderTitle;
        }

        public final RequestedOffersExpandableModel copy(String expanderTitle) {
            Intrinsics.checkNotNullParameter(expanderTitle, "expanderTitle");
            return new RequestedOffersExpandableModel(expanderTitle);
        }

        @Override // com.amazon.flex.scheduling.offers.offerlist.data.OffersListDataModel
        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RequestedOffersExpandableModel) && Intrinsics.areEqual(this.expanderTitle, ((RequestedOffersExpandableModel) other).expanderTitle);
        }

        public final String getExpanderTitle() {
            return this.expanderTitle;
        }

        public int hashCode() {
            return this.expanderTitle.hashCode();
        }

        @Override // com.amazon.flex.scheduling.offers.offerlist.data.OffersListDataModel
        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("RequestedOffersExpandableModel(expanderTitle=", this.expanderTitle, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: OffersListDataModel.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/offers/offerlist/data/OffersListDataModel$ScheduleAssignmentProviderViewModel;", "", "assignment", "Lcom/amazon/flex/scheduling/reservations/workschedule/data/ScheduledAssignmentModel;", "getAssignment", "()Lcom/amazon/flex/scheduling/reservations/workschedule/data/ScheduledAssignmentModel;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface ScheduleAssignmentProviderViewModel {
        ScheduledAssignmentModel getAssignment();
    }

    /* JADX INFO: compiled from: OffersListDataModel.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\t\u001a\u00020\u0004HÆ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0004HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/flex/scheduling/offers/offerlist/data/OffersListDataModel$ScheduledAssignmentViewModel;", "Lcom/amazon/flex/scheduling/offers/offerlist/data/OffersListDataModel$ScheduleAssignmentProviderViewModel;", "Lcom/amazon/flex/scheduling/offers/offerlist/data/OffersListDataModel;", "assignment", "Lcom/amazon/flex/scheduling/reservations/workschedule/data/ScheduledAssignmentModel;", "<init>", "(Lcom/amazon/flex/scheduling/reservations/workschedule/data/ScheduledAssignmentModel;)V", "getAssignment", "()Lcom/amazon/flex/scheduling/reservations/workschedule/data/ScheduledAssignmentModel;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ScheduledAssignmentViewModel extends OffersListDataModel implements ScheduleAssignmentProviderViewModel {
        public static final int $stable = 8;
        private final ScheduledAssignmentModel assignment;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ScheduledAssignmentViewModel(ScheduledAssignmentModel assignment) {
            super(Type.ScheduledAssignmentView.getType(), false, 2, null);
            Intrinsics.checkNotNullParameter(assignment, "assignment");
            this.assignment = assignment;
        }

        public static /* synthetic */ ScheduledAssignmentViewModel copy$default(ScheduledAssignmentViewModel scheduledAssignmentViewModel, ScheduledAssignmentModel scheduledAssignmentModel, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                scheduledAssignmentModel = scheduledAssignmentViewModel.assignment;
            }
            return scheduledAssignmentViewModel.copy(scheduledAssignmentModel);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ScheduledAssignmentModel getAssignment() {
            return this.assignment;
        }

        public final ScheduledAssignmentViewModel copy(ScheduledAssignmentModel assignment) {
            Intrinsics.checkNotNullParameter(assignment, "assignment");
            return new ScheduledAssignmentViewModel(assignment);
        }

        @Override // com.amazon.flex.scheduling.offers.offerlist.data.OffersListDataModel
        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ScheduledAssignmentViewModel) && Intrinsics.areEqual(this.assignment, ((ScheduledAssignmentViewModel) other).assignment);
        }

        @Override // com.amazon.flex.scheduling.offers.offerlist.data.OffersListDataModel.ScheduleAssignmentProviderViewModel
        public ScheduledAssignmentModel getAssignment() {
            return this.assignment;
        }

        public int hashCode() {
            return this.assignment.hashCode();
        }

        @Override // com.amazon.flex.scheduling.offers.offerlist.data.OffersListDataModel
        public String toString() {
            return "ScheduledAssignmentViewModel(assignment=" + this.assignment + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: OffersListDataModel.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\n\u0010\t\u001a\u00020\nH\u0096\u0080\u0004J\t\u0010\u000b\u001a\u00020\u0004HÆ\u0003J\u0013\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0004HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/flex/scheduling/offers/offerlist/data/OffersListDataModel$StylizedOfferViewModel;", "Lcom/amazon/flex/scheduling/offers/offerlist/data/OffersListDataModel$OfferProviderViewModel;", "Lcom/amazon/flex/scheduling/offers/offerlist/data/OffersListDataModel;", "offer", "Lcom/amazon/flex/scheduling/data/offer/model/Offer;", "<init>", "(Lcom/amazon/flex/scheduling/data/offer/model/Offer;)V", "getOffer", "()Lcom/amazon/flex/scheduling/data/offer/model/Offer;", "toString", "", "component1", "copy", "equals", "", "other", "", "hashCode", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class StylizedOfferViewModel extends OffersListDataModel implements OfferProviderViewModel {
        public static final int $stable = 8;
        private final Offer offer;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StylizedOfferViewModel(Offer offer) {
            super(Type.StylizedOfferView.getType(), false, 2, null);
            Intrinsics.checkNotNullParameter(offer, "offer");
            this.offer = offer;
        }

        public static /* synthetic */ StylizedOfferViewModel copy$default(StylizedOfferViewModel stylizedOfferViewModel, Offer offer, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                offer = stylizedOfferViewModel.offer;
            }
            return stylizedOfferViewModel.copy(offer);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Offer getOffer() {
            return this.offer;
        }

        public final StylizedOfferViewModel copy(Offer offer) {
            Intrinsics.checkNotNullParameter(offer, "offer");
            return new StylizedOfferViewModel(offer);
        }

        @Override // com.amazon.flex.scheduling.offers.offerlist.data.OffersListDataModel
        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof StylizedOfferViewModel) && Intrinsics.areEqual(this.offer, ((StylizedOfferViewModel) other).offer);
        }

        @Override // com.amazon.flex.scheduling.offers.offerlist.data.OffersListDataModel.OfferProviderViewModel
        public Offer getOffer() {
            return this.offer;
        }

        public int hashCode() {
            return this.offer.hashCode();
        }

        @Override // com.amazon.flex.scheduling.offers.offerlist.data.OffersListDataModel
        public String toString() {
            String simpleName = StylizedOfferViewModel.class.getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            return simpleName;
        }
    }

    /* JADX INFO: compiled from: OffersListDataModel.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\t\u001a\u00020\u0004HÆ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0004HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/flex/scheduling/offers/offerlist/data/OffersListDataModel$StylizedScheduledAssignmentViewModel;", "Lcom/amazon/flex/scheduling/offers/offerlist/data/OffersListDataModel$ScheduleAssignmentProviderViewModel;", "Lcom/amazon/flex/scheduling/offers/offerlist/data/OffersListDataModel;", "assignment", "Lcom/amazon/flex/scheduling/reservations/workschedule/data/ScheduledAssignmentModel;", "<init>", "(Lcom/amazon/flex/scheduling/reservations/workschedule/data/ScheduledAssignmentModel;)V", "getAssignment", "()Lcom/amazon/flex/scheduling/reservations/workschedule/data/ScheduledAssignmentModel;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class StylizedScheduledAssignmentViewModel extends OffersListDataModel implements ScheduleAssignmentProviderViewModel {
        public static final int $stable = 8;
        private final ScheduledAssignmentModel assignment;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StylizedScheduledAssignmentViewModel(ScheduledAssignmentModel assignment) {
            super(Type.StylizedScheduledAssignmentView.getType(), false, 2, null);
            Intrinsics.checkNotNullParameter(assignment, "assignment");
            this.assignment = assignment;
        }

        public static /* synthetic */ StylizedScheduledAssignmentViewModel copy$default(StylizedScheduledAssignmentViewModel stylizedScheduledAssignmentViewModel, ScheduledAssignmentModel scheduledAssignmentModel, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                scheduledAssignmentModel = stylizedScheduledAssignmentViewModel.assignment;
            }
            return stylizedScheduledAssignmentViewModel.copy(scheduledAssignmentModel);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ScheduledAssignmentModel getAssignment() {
            return this.assignment;
        }

        public final StylizedScheduledAssignmentViewModel copy(ScheduledAssignmentModel assignment) {
            Intrinsics.checkNotNullParameter(assignment, "assignment");
            return new StylizedScheduledAssignmentViewModel(assignment);
        }

        @Override // com.amazon.flex.scheduling.offers.offerlist.data.OffersListDataModel
        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof StylizedScheduledAssignmentViewModel) && Intrinsics.areEqual(this.assignment, ((StylizedScheduledAssignmentViewModel) other).assignment);
        }

        @Override // com.amazon.flex.scheduling.offers.offerlist.data.OffersListDataModel.ScheduleAssignmentProviderViewModel
        public ScheduledAssignmentModel getAssignment() {
            return this.assignment;
        }

        public int hashCode() {
            return this.assignment.hashCode();
        }

        @Override // com.amazon.flex.scheduling.offers.offerlist.data.OffersListDataModel
        public String toString() {
            return "StylizedScheduledAssignmentViewModel(assignment=" + this.assignment + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: OffersListDataModel.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0017\b\u0086\u0081\u0002\u0018\u0000 \u00192\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0019B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018¨\u0006\u001a"}, d2 = {"Lcom/amazon/flex/scheduling/offers/offerlist/data/OffersListDataModel$Type;", "", "type", "", "<init>", "(Ljava/lang/String;II)V", "getType", "()I", "OfferDayView", "OfferView", "OfferInfoBanner", "JustForYouOffersBanner", "OfferFilterRow", "FilteredOffersInfoBanner", "ShowHideHiddenOffersExpandable", "AlertRow", "OfferListSplashView", "OfferHistoryBanner", "ScheduledAssignmentView", "IOPopularityView", "RequestStatusBanner", "ShowRequestedOffersExpandable", "ListLoader", "StylizedOfferView", "StylizedScheduledAssignmentView", "Companion", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Type {
        OfferDayView(0),
        OfferView(1),
        OfferInfoBanner(2),
        JustForYouOffersBanner(3),
        OfferFilterRow(4),
        FilteredOffersInfoBanner(5),
        ShowHideHiddenOffersExpandable(6),
        AlertRow(7),
        OfferListSplashView(8),
        OfferHistoryBanner(9),
        ScheduledAssignmentView(10),
        IOPopularityView(11),
        RequestStatusBanner(12),
        ShowRequestedOffersExpandable(13),
        ListLoader(14),
        StylizedOfferView(15),
        StylizedScheduledAssignmentView(16);

        private static final Map<Integer, Type> mapping;
        private final int type;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: compiled from: OffersListDataModel.kt */
        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0006R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/amazon/flex/scheduling/offers/offerlist/data/OffersListDataModel$Type$Companion;", "", "<init>", "()V", MultipleAccountsCommunication.DoesAccountHaveMappingAction.KEY_ACCOUNT_MAPPING, "", "", "Lcom/amazon/flex/scheduling/offers/offerlist/data/OffersListDataModel$Type;", "fromTypeInt", "type", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final Type fromTypeInt(int type) {
                Object obj = Type.mapping.get(Integer.valueOf(type));
                Intrinsics.checkNotNull(obj);
                return (Type) obj;
            }
        }

        static {
            Type[] typeArrValues = values();
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(typeArrValues.length), 16));
            for (Type type : typeArrValues) {
                linkedHashMap.put(Integer.valueOf(type.type), type);
            }
            mapping = linkedHashMap;
        }

        Type(int i2) {
            this.type = i2;
        }

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public final int getType() {
            return this.type;
        }
    }

    public OffersListDataModel(int i2, boolean z2) {
        this.type = i2;
        this.isSticky = z2;
    }

    public /* synthetic */ OffersListDataModel(int i2, boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, (i3 & 2) != 0 ? false : z2);
    }

    public boolean equals(Object other) {
        return Intrinsics.areEqual(getClass(), other != null ? other.getClass() : null);
    }

    public final int getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: isSticky, reason: from getter */
    public final boolean getIsSticky() {
        return this.isSticky;
    }

    public String toString() {
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }
}
