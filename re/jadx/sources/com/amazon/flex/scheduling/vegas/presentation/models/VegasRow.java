package com.amazon.flex.scheduling.vegas.presentation.models;

import a.D$$ExternalSyntheticOutline0;
import a.G$$ExternalSyntheticOutline0;
import a.J$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.collection.FloatFloatMap$$ExternalSyntheticOutline1;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.AppLaunchChecker$$ExternalSyntheticOutline0;
import androidx.fragment.app.FragmentTransaction$$ExternalSyntheticOutline0;
import com.amazon.flex.scheduling.offers.common.model.DeliveryRequestFilter;
import com.amazon.flex.scheduling.offers.common.model.ServiceAreaFilter;
import com.amazon.flex.scheduling.offers.common.model.TimeFilter;
import com.amazon.flex.scheduling.vegas.models.ContainerView;
import com.amazon.flex.scheduling.vegas.presentation.views.model.NavigationDestination;
import com.amazon.nav.triprequest.GraphLocation$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import com.amazon.rabbit.android.guidance.carousel.bric.views.ViewGuidanceCarouselImageHelperKt;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.facebook.react.runtime.ReactInstance$$ExternalSyntheticLambda1;
import com.withpersona.sdk2.inquiry.network.dto.InquiryField;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VegasRow.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\bf\u0018\u00002\u00020\u0001:\r\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011R\u0014\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0004¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/vegas/presentation/models/VegasRow;", "", "isSticky", "", "()Z", "AlertModel", "BoxModel", "CardModel", "CategoryHeaderModel", "DateHeaderModel", "ToastModel", "ExpanderModel", "FullScreenImageAndLabelModel", "ImageWithHeaderAndBodyLabelModel", "SimpleHeaderRowModel", "SimpleLabelRowModel", "ContainerFilterHeaderRow", "IONavigationButtonRow", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface VegasRow {

    /* JADX INFO: compiled from: VegasRow.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/flex/scheduling/vegas/presentation/models/VegasRow$AlertModel;", "Lcom/amazon/flex/scheduling/vegas/presentation/models/VegasRow;", "message", "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class AlertModel implements VegasRow {
        public static final int $stable = 0;
        private final String message;

        public AlertModel(String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            this.message = message;
        }

        public static /* synthetic */ AlertModel copy$default(AlertModel alertModel, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = alertModel.message;
            }
            return alertModel.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        public final AlertModel copy(String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            return new AlertModel(message);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AlertModel) && Intrinsics.areEqual(this.message, ((AlertModel) other).message);
        }

        public final String getMessage() {
            return this.message;
        }

        public int hashCode() {
            return this.message.hashCode();
        }

        @Override // com.amazon.flex.scheduling.vegas.presentation.models.VegasRow
        public /* bridge */ boolean isSticky() {
            return super.isSticky();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("AlertModel(message=", this.message, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: VegasRow.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/amazon/flex/scheduling/vegas/presentation/models/VegasRow$BoxModel;", "Lcom/amazon/flex/scheduling/vegas/presentation/models/VegasRow;", "boxId", "", "containerViews", "", "Lcom/amazon/flex/scheduling/vegas/models/ContainerView;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getBoxId", "()Ljava/lang/String;", "getContainerViews", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class BoxModel implements VegasRow {
        public static final int $stable = 8;
        private final String boxId;
        private final List<ContainerView> containerViews;

        /* JADX WARN: Multi-variable type inference failed */
        public BoxModel(String boxId, List<? extends ContainerView> containerViews) {
            Intrinsics.checkNotNullParameter(boxId, "boxId");
            Intrinsics.checkNotNullParameter(containerViews, "containerViews");
            this.boxId = boxId;
            this.containerViews = containerViews;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ BoxModel copy$default(BoxModel boxModel, String str, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = boxModel.boxId;
            }
            if ((i2 & 2) != 0) {
                list = boxModel.containerViews;
            }
            return boxModel.copy(str, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getBoxId() {
            return this.boxId;
        }

        public final List<ContainerView> component2() {
            return this.containerViews;
        }

        public final BoxModel copy(String boxId, List<? extends ContainerView> containerViews) {
            Intrinsics.checkNotNullParameter(boxId, "boxId");
            Intrinsics.checkNotNullParameter(containerViews, "containerViews");
            return new BoxModel(boxId, containerViews);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BoxModel)) {
                return false;
            }
            BoxModel boxModel = (BoxModel) other;
            return Intrinsics.areEqual(this.boxId, boxModel.boxId) && Intrinsics.areEqual(this.containerViews, boxModel.containerViews);
        }

        public final String getBoxId() {
            return this.boxId;
        }

        public final List<ContainerView> getContainerViews() {
            return this.containerViews;
        }

        public int hashCode() {
            return this.containerViews.hashCode() + (this.boxId.hashCode() * 31);
        }

        @Override // com.amazon.flex.scheduling.vegas.presentation.models.VegasRow
        public /* bridge */ boolean isSticky() {
            return super.isSticky();
        }

        public String toString() {
            return FragmentTransaction$$ExternalSyntheticOutline0.m("BoxModel(boxId=", this.boxId, ", containerViews=", CrashDetailKeys.CLOSED_PARENTHESIS, this.containerViews);
        }
    }

    /* JADX INFO: compiled from: VegasRow.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/amazon/flex/scheduling/vegas/presentation/models/VegasRow$CardModel;", "Lcom/amazon/flex/scheduling/vegas/presentation/models/VegasRow;", "cardId", "", "containerViews", "", "Lcom/amazon/flex/scheduling/vegas/models/ContainerView;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getCardId", "()Ljava/lang/String;", "getContainerViews", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class CardModel implements VegasRow {
        public static final int $stable = 8;
        private final String cardId;
        private final List<ContainerView> containerViews;

        /* JADX WARN: Multi-variable type inference failed */
        public CardModel(String cardId, List<? extends ContainerView> containerViews) {
            Intrinsics.checkNotNullParameter(cardId, "cardId");
            Intrinsics.checkNotNullParameter(containerViews, "containerViews");
            this.cardId = cardId;
            this.containerViews = containerViews;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CardModel copy$default(CardModel cardModel, String str, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = cardModel.cardId;
            }
            if ((i2 & 2) != 0) {
                list = cardModel.containerViews;
            }
            return cardModel.copy(str, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCardId() {
            return this.cardId;
        }

        public final List<ContainerView> component2() {
            return this.containerViews;
        }

        public final CardModel copy(String cardId, List<? extends ContainerView> containerViews) {
            Intrinsics.checkNotNullParameter(cardId, "cardId");
            Intrinsics.checkNotNullParameter(containerViews, "containerViews");
            return new CardModel(cardId, containerViews);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CardModel)) {
                return false;
            }
            CardModel cardModel = (CardModel) other;
            return Intrinsics.areEqual(this.cardId, cardModel.cardId) && Intrinsics.areEqual(this.containerViews, cardModel.containerViews);
        }

        public final String getCardId() {
            return this.cardId;
        }

        public final List<ContainerView> getContainerViews() {
            return this.containerViews;
        }

        public int hashCode() {
            return this.containerViews.hashCode() + (this.cardId.hashCode() * 31);
        }

        @Override // com.amazon.flex.scheduling.vegas.presentation.models.VegasRow
        public /* bridge */ boolean isSticky() {
            return super.isSticky();
        }

        public String toString() {
            return FragmentTransaction$$ExternalSyntheticOutline0.m("CardModel(cardId=", this.cardId, ", containerViews=", CrashDetailKeys.CLOSED_PARENTHESIS, this.containerViews);
        }
    }

    /* JADX INFO: compiled from: VegasRow.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/flex/scheduling/vegas/presentation/models/VegasRow$CategoryHeaderModel;", "Lcom/amazon/flex/scheduling/vegas/presentation/models/VegasRow;", "text", "", "<init>", "(Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class CategoryHeaderModel implements VegasRow {
        public static final int $stable = 0;
        private final String text;

        public CategoryHeaderModel(String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
        }

        public static /* synthetic */ CategoryHeaderModel copy$default(CategoryHeaderModel categoryHeaderModel, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = categoryHeaderModel.text;
            }
            return categoryHeaderModel.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public final CategoryHeaderModel copy(String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            return new CategoryHeaderModel(text);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CategoryHeaderModel) && Intrinsics.areEqual(this.text, ((CategoryHeaderModel) other).text);
        }

        public final String getText() {
            return this.text;
        }

        public int hashCode() {
            return this.text.hashCode();
        }

        @Override // com.amazon.flex.scheduling.vegas.presentation.models.VegasRow
        public /* bridge */ boolean isSticky() {
            return super.isSticky();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("CategoryHeaderModel(text=", this.text, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: VegasRow.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\nHÆ\u0003J?\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0014\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0083\u0004J\n\u0010 \u001a\u00020!HÖ\u0081\u0004J\n\u0010\"\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006#"}, d2 = {"Lcom/amazon/flex/scheduling/vegas/presentation/models/VegasRow$ContainerFilterHeaderRow;", "Lcom/amazon/flex/scheduling/vegas/presentation/models/VegasRow;", "filterButtonText", "", "primaryText", "timeFilter", "Lcom/amazon/flex/scheduling/offers/common/model/TimeFilter;", "serviceAreaFilter", "Lcom/amazon/flex/scheduling/offers/common/model/ServiceAreaFilter;", "deliveryRequestFilter", "Lcom/amazon/flex/scheduling/offers/common/model/DeliveryRequestFilter;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/flex/scheduling/offers/common/model/TimeFilter;Lcom/amazon/flex/scheduling/offers/common/model/ServiceAreaFilter;Lcom/amazon/flex/scheduling/offers/common/model/DeliveryRequestFilter;)V", "getFilterButtonText", "()Ljava/lang/String;", "getPrimaryText", "getTimeFilter", "()Lcom/amazon/flex/scheduling/offers/common/model/TimeFilter;", "getServiceAreaFilter", "()Lcom/amazon/flex/scheduling/offers/common/model/ServiceAreaFilter;", "getDeliveryRequestFilter", "()Lcom/amazon/flex/scheduling/offers/common/model/DeliveryRequestFilter;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ContainerFilterHeaderRow implements VegasRow {
        public static final int $stable = 8;
        private final DeliveryRequestFilter deliveryRequestFilter;
        private final String filterButtonText;
        private final String primaryText;
        private final ServiceAreaFilter serviceAreaFilter;
        private final TimeFilter timeFilter;

        public ContainerFilterHeaderRow(String filterButtonText, String primaryText, TimeFilter timeFilter, ServiceAreaFilter serviceAreaFilter, DeliveryRequestFilter deliveryRequestFilter) {
            Intrinsics.checkNotNullParameter(filterButtonText, "filterButtonText");
            Intrinsics.checkNotNullParameter(primaryText, "primaryText");
            Intrinsics.checkNotNullParameter(timeFilter, "timeFilter");
            this.filterButtonText = filterButtonText;
            this.primaryText = primaryText;
            this.timeFilter = timeFilter;
            this.serviceAreaFilter = serviceAreaFilter;
            this.deliveryRequestFilter = deliveryRequestFilter;
        }

        public static /* synthetic */ ContainerFilterHeaderRow copy$default(ContainerFilterHeaderRow containerFilterHeaderRow, String str, String str2, TimeFilter timeFilter, ServiceAreaFilter serviceAreaFilter, DeliveryRequestFilter deliveryRequestFilter, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = containerFilterHeaderRow.filterButtonText;
            }
            if ((i2 & 2) != 0) {
                str2 = containerFilterHeaderRow.primaryText;
            }
            if ((i2 & 4) != 0) {
                timeFilter = containerFilterHeaderRow.timeFilter;
            }
            if ((i2 & 8) != 0) {
                serviceAreaFilter = containerFilterHeaderRow.serviceAreaFilter;
            }
            if ((i2 & 16) != 0) {
                deliveryRequestFilter = containerFilterHeaderRow.deliveryRequestFilter;
            }
            DeliveryRequestFilter deliveryRequestFilter2 = deliveryRequestFilter;
            TimeFilter timeFilter2 = timeFilter;
            return containerFilterHeaderRow.copy(str, str2, timeFilter2, serviceAreaFilter, deliveryRequestFilter2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getFilterButtonText() {
            return this.filterButtonText;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getPrimaryText() {
            return this.primaryText;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final TimeFilter getTimeFilter() {
            return this.timeFilter;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final ServiceAreaFilter getServiceAreaFilter() {
            return this.serviceAreaFilter;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final DeliveryRequestFilter getDeliveryRequestFilter() {
            return this.deliveryRequestFilter;
        }

        public final ContainerFilterHeaderRow copy(String filterButtonText, String primaryText, TimeFilter timeFilter, ServiceAreaFilter serviceAreaFilter, DeliveryRequestFilter deliveryRequestFilter) {
            Intrinsics.checkNotNullParameter(filterButtonText, "filterButtonText");
            Intrinsics.checkNotNullParameter(primaryText, "primaryText");
            Intrinsics.checkNotNullParameter(timeFilter, "timeFilter");
            return new ContainerFilterHeaderRow(filterButtonText, primaryText, timeFilter, serviceAreaFilter, deliveryRequestFilter);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ContainerFilterHeaderRow)) {
                return false;
            }
            ContainerFilterHeaderRow containerFilterHeaderRow = (ContainerFilterHeaderRow) other;
            return Intrinsics.areEqual(this.filterButtonText, containerFilterHeaderRow.filterButtonText) && Intrinsics.areEqual(this.primaryText, containerFilterHeaderRow.primaryText) && Intrinsics.areEqual(this.timeFilter, containerFilterHeaderRow.timeFilter) && Intrinsics.areEqual(this.serviceAreaFilter, containerFilterHeaderRow.serviceAreaFilter) && Intrinsics.areEqual(this.deliveryRequestFilter, containerFilterHeaderRow.deliveryRequestFilter);
        }

        public final DeliveryRequestFilter getDeliveryRequestFilter() {
            return this.deliveryRequestFilter;
        }

        public final String getFilterButtonText() {
            return this.filterButtonText;
        }

        public final String getPrimaryText() {
            return this.primaryText;
        }

        public final ServiceAreaFilter getServiceAreaFilter() {
            return this.serviceAreaFilter;
        }

        public final TimeFilter getTimeFilter() {
            return this.timeFilter;
        }

        public int hashCode() {
            int iHashCode = (this.timeFilter.hashCode() + c$$ExternalSyntheticOutline0.m(this.filterButtonText.hashCode() * 31, 31, this.primaryText)) * 31;
            ServiceAreaFilter serviceAreaFilter = this.serviceAreaFilter;
            int iHashCode2 = (iHashCode + (serviceAreaFilter == null ? 0 : serviceAreaFilter.hashCode())) * 31;
            DeliveryRequestFilter deliveryRequestFilter = this.deliveryRequestFilter;
            return iHashCode2 + (deliveryRequestFilter != null ? deliveryRequestFilter.hashCode() : 0);
        }

        @Override // com.amazon.flex.scheduling.vegas.presentation.models.VegasRow
        public /* bridge */ boolean isSticky() {
            return super.isSticky();
        }

        public String toString() {
            String str = this.filterButtonText;
            String str2 = this.primaryText;
            TimeFilter timeFilter = this.timeFilter;
            ServiceAreaFilter serviceAreaFilter = this.serviceAreaFilter;
            DeliveryRequestFilter deliveryRequestFilter = this.deliveryRequestFilter;
            StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("ContainerFilterHeaderRow(filterButtonText=", str, ", primaryText=", str2, ", timeFilter=");
            sbM.append(timeFilter);
            sbM.append(", serviceAreaFilter=");
            sbM.append(serviceAreaFilter);
            sbM.append(", deliveryRequestFilter=");
            sbM.append(deliveryRequestFilter);
            sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
            return sbM.toString();
        }
    }

    /* JADX INFO: compiled from: VegasRow.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÂ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/flex/scheduling/vegas/presentation/models/VegasRow$DateHeaderModel;", "Lcom/amazon/flex/scheduling/vegas/presentation/models/VegasRow;", InquiryField.DateField.TYPE, "", "isModelSticky", "", "<init>", "(Ljava/lang/String;Z)V", "getDate", "()Ljava/lang/String;", "isSticky", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DateHeaderModel implements VegasRow {
        public static final int $stable = 0;
        private final String date;
        private final boolean isModelSticky;

        public DateHeaderModel(String date, boolean z2) {
            Intrinsics.checkNotNullParameter(date, "date");
            this.date = date;
            this.isModelSticky = z2;
        }

        public /* synthetic */ DateHeaderModel(String str, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i2 & 2) != 0 ? true : z2);
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        private final boolean getIsModelSticky() {
            return this.isModelSticky;
        }

        public static /* synthetic */ DateHeaderModel copy$default(DateHeaderModel dateHeaderModel, String str, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = dateHeaderModel.date;
            }
            if ((i2 & 2) != 0) {
                z2 = dateHeaderModel.isModelSticky;
            }
            return dateHeaderModel.copy(str, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDate() {
            return this.date;
        }

        public final DateHeaderModel copy(String date, boolean isModelSticky) {
            Intrinsics.checkNotNullParameter(date, "date");
            return new DateHeaderModel(date, isModelSticky);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DateHeaderModel)) {
                return false;
            }
            DateHeaderModel dateHeaderModel = (DateHeaderModel) other;
            return Intrinsics.areEqual(this.date, dateHeaderModel.date) && this.isModelSticky == dateHeaderModel.isModelSticky;
        }

        public final String getDate() {
            return this.date;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isModelSticky) + (this.date.hashCode() * 31);
        }

        @Override // com.amazon.flex.scheduling.vegas.presentation.models.VegasRow
        public boolean isSticky() {
            return this.isModelSticky;
        }

        public String toString() {
            return FloatFloatMap$$ExternalSyntheticOutline1.m("DateHeaderModel(date=", this.date, ", isModelSticky=", CrashDetailKeys.CLOSED_PARENTHESIS, this.isModelSticky);
        }
    }

    /* JADX INFO: compiled from: VegasRow.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static boolean isSticky(VegasRow vegasRow) {
            return VegasRow.super.isSticky();
        }
    }

    /* JADX INFO: compiled from: VegasRow.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/amazon/flex/scheduling/vegas/presentation/models/VegasRow$ExpanderModel;", "Lcom/amazon/flex/scheduling/vegas/presentation/models/VegasRow;", "expanderTitle", "", "isOpen", "", "expanderContent", "", "<init>", "(Ljava/lang/String;ZLjava/util/List;)V", "getExpanderTitle", "()Ljava/lang/String;", "()Z", "getExpanderContent", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ExpanderModel implements VegasRow {
        public static final int $stable = 8;
        private final List<VegasRow> expanderContent;
        private final String expanderTitle;
        private final boolean isOpen;

        /* JADX WARN: Multi-variable type inference failed */
        public ExpanderModel(String expanderTitle, boolean z2, List<? extends VegasRow> expanderContent) {
            Intrinsics.checkNotNullParameter(expanderTitle, "expanderTitle");
            Intrinsics.checkNotNullParameter(expanderContent, "expanderContent");
            this.expanderTitle = expanderTitle;
            this.isOpen = z2;
            this.expanderContent = expanderContent;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ExpanderModel copy$default(ExpanderModel expanderModel, String str, boolean z2, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = expanderModel.expanderTitle;
            }
            if ((i2 & 2) != 0) {
                z2 = expanderModel.isOpen;
            }
            if ((i2 & 4) != 0) {
                list = expanderModel.expanderContent;
            }
            return expanderModel.copy(str, z2, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getExpanderTitle() {
            return this.expanderTitle;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getIsOpen() {
            return this.isOpen;
        }

        public final List<VegasRow> component3() {
            return this.expanderContent;
        }

        public final ExpanderModel copy(String expanderTitle, boolean isOpen, List<? extends VegasRow> expanderContent) {
            Intrinsics.checkNotNullParameter(expanderTitle, "expanderTitle");
            Intrinsics.checkNotNullParameter(expanderContent, "expanderContent");
            return new ExpanderModel(expanderTitle, isOpen, expanderContent);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ExpanderModel)) {
                return false;
            }
            ExpanderModel expanderModel = (ExpanderModel) other;
            return Intrinsics.areEqual(this.expanderTitle, expanderModel.expanderTitle) && this.isOpen == expanderModel.isOpen && Intrinsics.areEqual(this.expanderContent, expanderModel.expanderContent);
        }

        public final List<VegasRow> getExpanderContent() {
            return this.expanderContent;
        }

        public final String getExpanderTitle() {
            return this.expanderTitle;
        }

        public int hashCode() {
            return this.expanderContent.hashCode() + J$$ExternalSyntheticOutline0.m(this.expanderTitle.hashCode() * 31, 31, this.isOpen);
        }

        public final boolean isOpen() {
            return this.isOpen;
        }

        @Override // com.amazon.flex.scheduling.vegas.presentation.models.VegasRow
        public /* bridge */ boolean isSticky() {
            return super.isSticky();
        }

        public String toString() {
            String str = this.expanderTitle;
            boolean z2 = this.isOpen;
            return D$$ExternalSyntheticOutline0.m(AppLaunchChecker$$ExternalSyntheticOutline0.m("ExpanderModel(expanderTitle=", str, ", isOpen=", ", expanderContent=", z2), this.expanderContent, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: VegasRow.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/amazon/flex/scheduling/vegas/presentation/models/VegasRow$FullScreenImageAndLabelModel;", "Lcom/amazon/flex/scheduling/vegas/presentation/models/VegasRow;", ViewGuidanceCarouselImageHelperKt.RESOURCE_DEF_TYPE_DRAWABLE, "", "messagePayload", "", "secondaryLabel", "<init>", "(ILjava/lang/String;Ljava/lang/String;)V", "getDrawable", "()I", "getMessagePayload", "()Ljava/lang/String;", "getSecondaryLabel", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class FullScreenImageAndLabelModel implements VegasRow {
        public static final int $stable = 0;
        private final int drawable;
        private final String messagePayload;
        private final String secondaryLabel;

        public FullScreenImageAndLabelModel(int i2, String messagePayload, String str) {
            Intrinsics.checkNotNullParameter(messagePayload, "messagePayload");
            this.drawable = i2;
            this.messagePayload = messagePayload;
            this.secondaryLabel = str;
        }

        public /* synthetic */ FullScreenImageAndLabelModel(int i2, String str, String str2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2, str, (i3 & 4) != 0 ? null : str2);
        }

        public static /* synthetic */ FullScreenImageAndLabelModel copy$default(FullScreenImageAndLabelModel fullScreenImageAndLabelModel, int i2, String str, String str2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = fullScreenImageAndLabelModel.drawable;
            }
            if ((i3 & 2) != 0) {
                str = fullScreenImageAndLabelModel.messagePayload;
            }
            if ((i3 & 4) != 0) {
                str2 = fullScreenImageAndLabelModel.secondaryLabel;
            }
            return fullScreenImageAndLabelModel.copy(i2, str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getDrawable() {
            return this.drawable;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMessagePayload() {
            return this.messagePayload;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getSecondaryLabel() {
            return this.secondaryLabel;
        }

        public final FullScreenImageAndLabelModel copy(int drawable, String messagePayload, String secondaryLabel) {
            Intrinsics.checkNotNullParameter(messagePayload, "messagePayload");
            return new FullScreenImageAndLabelModel(drawable, messagePayload, secondaryLabel);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FullScreenImageAndLabelModel)) {
                return false;
            }
            FullScreenImageAndLabelModel fullScreenImageAndLabelModel = (FullScreenImageAndLabelModel) other;
            return this.drawable == fullScreenImageAndLabelModel.drawable && Intrinsics.areEqual(this.messagePayload, fullScreenImageAndLabelModel.messagePayload) && Intrinsics.areEqual(this.secondaryLabel, fullScreenImageAndLabelModel.secondaryLabel);
        }

        public final int getDrawable() {
            return this.drawable;
        }

        public final String getMessagePayload() {
            return this.messagePayload;
        }

        public final String getSecondaryLabel() {
            return this.secondaryLabel;
        }

        public int hashCode() {
            int iM = c$$ExternalSyntheticOutline0.m(Integer.hashCode(this.drawable) * 31, 31, this.messagePayload);
            String str = this.secondaryLabel;
            return iM + (str == null ? 0 : str.hashCode());
        }

        @Override // com.amazon.flex.scheduling.vegas.presentation.models.VegasRow
        public /* bridge */ boolean isSticky() {
            return super.isSticky();
        }

        public String toString() {
            int i2 = this.drawable;
            String str = this.messagePayload;
            return G$$ExternalSyntheticOutline0.m(ReactInstance$$ExternalSyntheticLambda1.m(i2, "FullScreenImageAndLabelModel(drawable=", ", messagePayload=", str, ", secondaryLabel="), this.secondaryLabel, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: VegasRow.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u000bHÆ\u0003JO\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0014\u0010\u001f\u001a\u00020\u00032\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0083\u0004J\n\u0010\"\u001a\u00020#HÖ\u0081\u0004J\n\u0010$\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006%"}, d2 = {"Lcom/amazon/flex/scheduling/vegas/presentation/models/VegasRow$IONavigationButtonRow;", "Lcom/amazon/flex/scheduling/vegas/presentation/models/VegasRow;", ExecutionEventDaoConstants.COLUMN_IS_ONLINE, "", "imageID", "", "primaryText", "secondaryText", "availableText", "unavailableText", "buttonDestination", "Lcom/amazon/flex/scheduling/vegas/presentation/views/model/NavigationDestination;", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/flex/scheduling/vegas/presentation/views/model/NavigationDestination;)V", "()Z", "getImageID", "()Ljava/lang/String;", "getPrimaryText", "getSecondaryText", "getAvailableText", "getUnavailableText", "getButtonDestination", "()Lcom/amazon/flex/scheduling/vegas/presentation/views/model/NavigationDestination;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "", "hashCode", "", "toString", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class IONavigationButtonRow implements VegasRow {
        public static final int $stable = 0;
        private final String availableText;
        private final NavigationDestination buttonDestination;
        private final String imageID;
        private final boolean isOnline;
        private final String primaryText;
        private final String secondaryText;
        private final String unavailableText;

        public IONavigationButtonRow(boolean z2, String imageID, String primaryText, String secondaryText, String availableText, String unavailableText, NavigationDestination buttonDestination) {
            Intrinsics.checkNotNullParameter(imageID, "imageID");
            Intrinsics.checkNotNullParameter(primaryText, "primaryText");
            Intrinsics.checkNotNullParameter(secondaryText, "secondaryText");
            Intrinsics.checkNotNullParameter(availableText, "availableText");
            Intrinsics.checkNotNullParameter(unavailableText, "unavailableText");
            Intrinsics.checkNotNullParameter(buttonDestination, "buttonDestination");
            this.isOnline = z2;
            this.imageID = imageID;
            this.primaryText = primaryText;
            this.secondaryText = secondaryText;
            this.availableText = availableText;
            this.unavailableText = unavailableText;
            this.buttonDestination = buttonDestination;
        }

        public static /* synthetic */ IONavigationButtonRow copy$default(IONavigationButtonRow iONavigationButtonRow, boolean z2, String str, String str2, String str3, String str4, String str5, NavigationDestination navigationDestination, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = iONavigationButtonRow.isOnline;
            }
            if ((i2 & 2) != 0) {
                str = iONavigationButtonRow.imageID;
            }
            if ((i2 & 4) != 0) {
                str2 = iONavigationButtonRow.primaryText;
            }
            if ((i2 & 8) != 0) {
                str3 = iONavigationButtonRow.secondaryText;
            }
            if ((i2 & 16) != 0) {
                str4 = iONavigationButtonRow.availableText;
            }
            if ((i2 & 32) != 0) {
                str5 = iONavigationButtonRow.unavailableText;
            }
            if ((i2 & 64) != 0) {
                navigationDestination = iONavigationButtonRow.buttonDestination;
            }
            String str6 = str5;
            NavigationDestination navigationDestination2 = navigationDestination;
            String str7 = str4;
            String str8 = str2;
            return iONavigationButtonRow.copy(z2, str, str8, str3, str7, str6, navigationDestination2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getIsOnline() {
            return this.isOnline;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getImageID() {
            return this.imageID;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getPrimaryText() {
            return this.primaryText;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getSecondaryText() {
            return this.secondaryText;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getAvailableText() {
            return this.availableText;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getUnavailableText() {
            return this.unavailableText;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final NavigationDestination getButtonDestination() {
            return this.buttonDestination;
        }

        public final IONavigationButtonRow copy(boolean isOnline, String imageID, String primaryText, String secondaryText, String availableText, String unavailableText, NavigationDestination buttonDestination) {
            Intrinsics.checkNotNullParameter(imageID, "imageID");
            Intrinsics.checkNotNullParameter(primaryText, "primaryText");
            Intrinsics.checkNotNullParameter(secondaryText, "secondaryText");
            Intrinsics.checkNotNullParameter(availableText, "availableText");
            Intrinsics.checkNotNullParameter(unavailableText, "unavailableText");
            Intrinsics.checkNotNullParameter(buttonDestination, "buttonDestination");
            return new IONavigationButtonRow(isOnline, imageID, primaryText, secondaryText, availableText, unavailableText, buttonDestination);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof IONavigationButtonRow)) {
                return false;
            }
            IONavigationButtonRow iONavigationButtonRow = (IONavigationButtonRow) other;
            return this.isOnline == iONavigationButtonRow.isOnline && Intrinsics.areEqual(this.imageID, iONavigationButtonRow.imageID) && Intrinsics.areEqual(this.primaryText, iONavigationButtonRow.primaryText) && Intrinsics.areEqual(this.secondaryText, iONavigationButtonRow.secondaryText) && Intrinsics.areEqual(this.availableText, iONavigationButtonRow.availableText) && Intrinsics.areEqual(this.unavailableText, iONavigationButtonRow.unavailableText) && this.buttonDestination == iONavigationButtonRow.buttonDestination;
        }

        public final String getAvailableText() {
            return this.availableText;
        }

        public final NavigationDestination getButtonDestination() {
            return this.buttonDestination;
        }

        public final String getImageID() {
            return this.imageID;
        }

        public final String getPrimaryText() {
            return this.primaryText;
        }

        public final String getSecondaryText() {
            return this.secondaryText;
        }

        public final String getUnavailableText() {
            return this.unavailableText;
        }

        public int hashCode() {
            return this.buttonDestination.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.isOnline) * 31, 31, this.imageID), 31, this.primaryText), 31, this.secondaryText), 31, this.availableText), 31, this.unavailableText);
        }

        public final boolean isOnline() {
            return this.isOnline;
        }

        @Override // com.amazon.flex.scheduling.vegas.presentation.models.VegasRow
        public /* bridge */ boolean isSticky() {
            return super.isSticky();
        }

        public String toString() {
            boolean z2 = this.isOnline;
            String str = this.imageID;
            String str2 = this.primaryText;
            String str3 = this.secondaryText;
            String str4 = this.availableText;
            String str5 = this.unavailableText;
            NavigationDestination navigationDestination = this.buttonDestination;
            StringBuilder sbM = GraphLocation$$ExternalSyntheticOutline0.m("IONavigationButtonRow(isOnline=", ", imageID=", str, ", primaryText=", z2);
            MetricSchema$$ExternalSyntheticOutline3.m(sbM, str2, ", secondaryText=", str3, ", availableText=");
            MetricSchema$$ExternalSyntheticOutline3.m(sbM, str4, ", unavailableText=", str5, ", buttonDestination=");
            sbM.append(navigationDestination);
            sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
            return sbM.toString();
        }
    }

    /* JADX INFO: compiled from: VegasRow.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/amazon/flex/scheduling/vegas/presentation/models/VegasRow$ImageWithHeaderAndBodyLabelModel;", "Lcom/amazon/flex/scheduling/vegas/presentation/models/VegasRow;", ViewGuidanceCarouselImageHelperKt.RESOURCE_DEF_TYPE_DRAWABLE, "", "headerLabel", "", "bodyLabel", "<init>", "(ILjava/lang/String;Ljava/lang/String;)V", "getDrawable", "()I", "getHeaderLabel", "()Ljava/lang/String;", "getBodyLabel", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ImageWithHeaderAndBodyLabelModel implements VegasRow {
        public static final int $stable = 0;
        private final String bodyLabel;
        private final int drawable;
        private final String headerLabel;

        public ImageWithHeaderAndBodyLabelModel(int i2, String headerLabel, String str) {
            Intrinsics.checkNotNullParameter(headerLabel, "headerLabel");
            this.drawable = i2;
            this.headerLabel = headerLabel;
            this.bodyLabel = str;
        }

        public /* synthetic */ ImageWithHeaderAndBodyLabelModel(int i2, String str, String str2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2, str, (i3 & 4) != 0 ? null : str2);
        }

        public static /* synthetic */ ImageWithHeaderAndBodyLabelModel copy$default(ImageWithHeaderAndBodyLabelModel imageWithHeaderAndBodyLabelModel, int i2, String str, String str2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = imageWithHeaderAndBodyLabelModel.drawable;
            }
            if ((i3 & 2) != 0) {
                str = imageWithHeaderAndBodyLabelModel.headerLabel;
            }
            if ((i3 & 4) != 0) {
                str2 = imageWithHeaderAndBodyLabelModel.bodyLabel;
            }
            return imageWithHeaderAndBodyLabelModel.copy(i2, str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getDrawable() {
            return this.drawable;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getHeaderLabel() {
            return this.headerLabel;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getBodyLabel() {
            return this.bodyLabel;
        }

        public final ImageWithHeaderAndBodyLabelModel copy(int drawable, String headerLabel, String bodyLabel) {
            Intrinsics.checkNotNullParameter(headerLabel, "headerLabel");
            return new ImageWithHeaderAndBodyLabelModel(drawable, headerLabel, bodyLabel);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ImageWithHeaderAndBodyLabelModel)) {
                return false;
            }
            ImageWithHeaderAndBodyLabelModel imageWithHeaderAndBodyLabelModel = (ImageWithHeaderAndBodyLabelModel) other;
            return this.drawable == imageWithHeaderAndBodyLabelModel.drawable && Intrinsics.areEqual(this.headerLabel, imageWithHeaderAndBodyLabelModel.headerLabel) && Intrinsics.areEqual(this.bodyLabel, imageWithHeaderAndBodyLabelModel.bodyLabel);
        }

        public final String getBodyLabel() {
            return this.bodyLabel;
        }

        public final int getDrawable() {
            return this.drawable;
        }

        public final String getHeaderLabel() {
            return this.headerLabel;
        }

        public int hashCode() {
            int iM = c$$ExternalSyntheticOutline0.m(Integer.hashCode(this.drawable) * 31, 31, this.headerLabel);
            String str = this.bodyLabel;
            return iM + (str == null ? 0 : str.hashCode());
        }

        @Override // com.amazon.flex.scheduling.vegas.presentation.models.VegasRow
        public /* bridge */ boolean isSticky() {
            return super.isSticky();
        }

        public String toString() {
            int i2 = this.drawable;
            String str = this.headerLabel;
            return G$$ExternalSyntheticOutline0.m(ReactInstance$$ExternalSyntheticLambda1.m(i2, "ImageWithHeaderAndBodyLabelModel(drawable=", ", headerLabel=", str, ", bodyLabel="), this.bodyLabel, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: VegasRow.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/flex/scheduling/vegas/presentation/models/VegasRow$SimpleHeaderRowModel;", "Lcom/amazon/flex/scheduling/vegas/presentation/models/VegasRow;", "headerText", "", "<init>", "(Ljava/lang/String;)V", "getHeaderText", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SimpleHeaderRowModel implements VegasRow {
        public static final int $stable = 0;
        private final String headerText;

        public SimpleHeaderRowModel(String headerText) {
            Intrinsics.checkNotNullParameter(headerText, "headerText");
            this.headerText = headerText;
        }

        public static /* synthetic */ SimpleHeaderRowModel copy$default(SimpleHeaderRowModel simpleHeaderRowModel, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = simpleHeaderRowModel.headerText;
            }
            return simpleHeaderRowModel.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getHeaderText() {
            return this.headerText;
        }

        public final SimpleHeaderRowModel copy(String headerText) {
            Intrinsics.checkNotNullParameter(headerText, "headerText");
            return new SimpleHeaderRowModel(headerText);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SimpleHeaderRowModel) && Intrinsics.areEqual(this.headerText, ((SimpleHeaderRowModel) other).headerText);
        }

        public final String getHeaderText() {
            return this.headerText;
        }

        public int hashCode() {
            return this.headerText.hashCode();
        }

        @Override // com.amazon.flex.scheduling.vegas.presentation.models.VegasRow
        public /* bridge */ boolean isSticky() {
            return super.isSticky();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("SimpleHeaderRowModel(headerText=", this.headerText, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: VegasRow.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/flex/scheduling/vegas/presentation/models/VegasRow$SimpleLabelRowModel;", "Lcom/amazon/flex/scheduling/vegas/presentation/models/VegasRow;", "labelText", "", "<init>", "(Ljava/lang/String;)V", "getLabelText", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SimpleLabelRowModel implements VegasRow {
        public static final int $stable = 0;
        private final String labelText;

        public SimpleLabelRowModel(String labelText) {
            Intrinsics.checkNotNullParameter(labelText, "labelText");
            this.labelText = labelText;
        }

        public static /* synthetic */ SimpleLabelRowModel copy$default(SimpleLabelRowModel simpleLabelRowModel, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = simpleLabelRowModel.labelText;
            }
            return simpleLabelRowModel.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getLabelText() {
            return this.labelText;
        }

        public final SimpleLabelRowModel copy(String labelText) {
            Intrinsics.checkNotNullParameter(labelText, "labelText");
            return new SimpleLabelRowModel(labelText);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SimpleLabelRowModel) && Intrinsics.areEqual(this.labelText, ((SimpleLabelRowModel) other).labelText);
        }

        public final String getLabelText() {
            return this.labelText;
        }

        public int hashCode() {
            return this.labelText.hashCode();
        }

        @Override // com.amazon.flex.scheduling.vegas.presentation.models.VegasRow
        public /* bridge */ boolean isSticky() {
            return super.isSticky();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("SimpleLabelRowModel(labelText=", this.labelText, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: VegasRow.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/flex/scheduling/vegas/presentation/models/VegasRow$ToastModel;", "Lcom/amazon/flex/scheduling/vegas/presentation/models/VegasRow;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ToastModel implements VegasRow {
        public static final int $stable = 0;
        public static final ToastModel INSTANCE = new ToastModel();

        private ToastModel() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ToastModel);
        }

        public int hashCode() {
            return 728993610;
        }

        @Override // com.amazon.flex.scheduling.vegas.presentation.models.VegasRow
        public /* bridge */ boolean isSticky() {
            return super.isSticky();
        }

        public String toString() {
            return "ToastModel";
        }
    }

    default boolean isSticky() {
        return false;
    }
}
