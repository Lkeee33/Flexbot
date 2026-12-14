package com.amazon.rabbit.android.presentation.itinerary.adapter;

import a.F$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline3;
import a.J$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.camera.core.impl.AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0;
import androidx.camera.video.internal.config.AudioConfigUtil$$ExternalSyntheticOutline1;
import androidx.core.graphics.CanvasKt$$ExternalSyntheticOutline0;
import androidx.fragment.app.FragmentTransaction$$ExternalSyntheticOutline0;
import com.amazon.geospatial.poi.LoadCdaPoiRequest$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import com.amazon.rabbit.android.data.stops.model.Stop;
import com.amazon.rabbit.android.data.stops.model.SubstopType;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.itinerary.bulkdelivery.BulkDeliveryCardData;
import com.amazon.rabbit.itinerarycontract.PlaceSubType;
import com.amazon.rds.bagid.RDSBagId;
import com.google.crypto.tink.aead.AesGcmSivProtoSerialization$$ExternalSyntheticLambda1;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ItineraryListItem.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\t\b\t\n\u000b\f\r\u000e\u000f\u0010B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\b\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/presentation/itinerary/adapter/ItineraryListItem;", "", "<init>", "()V", "id", "", "getId", "()Ljava/lang/String;", "SearchBoxPadding", "HeaderCard", "Continue", "ScannableIdMatch", "SearchDivider", "ContainerHeader", "ContainerBadgeInfo", "StopItem", "SubStopItem", "Lcom/amazon/rabbit/android/presentation/itinerary/adapter/ItineraryListItem$ContainerHeader;", "Lcom/amazon/rabbit/android/presentation/itinerary/adapter/ItineraryListItem$Continue;", "Lcom/amazon/rabbit/android/presentation/itinerary/adapter/ItineraryListItem$HeaderCard;", "Lcom/amazon/rabbit/android/presentation/itinerary/adapter/ItineraryListItem$ScannableIdMatch;", "Lcom/amazon/rabbit/android/presentation/itinerary/adapter/ItineraryListItem$SearchBoxPadding;", "Lcom/amazon/rabbit/android/presentation/itinerary/adapter/ItineraryListItem$SearchDivider;", "Lcom/amazon/rabbit/android/presentation/itinerary/adapter/ItineraryListItem$StopItem;", "Lcom/amazon/rabbit/android/presentation/itinerary/adapter/ItineraryListItem$SubStopItem;", "RabbitAndroidItinerary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ItineraryListItem {

    /* JADX INFO: compiled from: ItineraryListItem.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/presentation/itinerary/adapter/ItineraryListItem$ContainerBadgeInfo;", "", "label", "", "bagIdColor", "Lcom/amazon/rds/bagid/RDSBagId$BagIdColor;", "<init>", "(Ljava/lang/String;Lcom/amazon/rds/bagid/RDSBagId$BagIdColor;)V", "getLabel", "()Ljava/lang/String;", "getBagIdColor", "()Lcom/amazon/rds/bagid/RDSBagId$BagIdColor;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidItinerary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ContainerBadgeInfo {
        private final RDSBagId.BagIdColor bagIdColor;
        private final String label;

        public ContainerBadgeInfo(String label, RDSBagId.BagIdColor bagIdColor) {
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(bagIdColor, "bagIdColor");
            this.label = label;
            this.bagIdColor = bagIdColor;
        }

        public static /* synthetic */ ContainerBadgeInfo copy$default(ContainerBadgeInfo containerBadgeInfo, String str, RDSBagId.BagIdColor bagIdColor, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = containerBadgeInfo.label;
            }
            if ((i2 & 2) != 0) {
                bagIdColor = containerBadgeInfo.bagIdColor;
            }
            return containerBadgeInfo.copy(str, bagIdColor);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final RDSBagId.BagIdColor getBagIdColor() {
            return this.bagIdColor;
        }

        public final ContainerBadgeInfo copy(String label, RDSBagId.BagIdColor bagIdColor) {
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(bagIdColor, "bagIdColor");
            return new ContainerBadgeInfo(label, bagIdColor);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ContainerBadgeInfo)) {
                return false;
            }
            ContainerBadgeInfo containerBadgeInfo = (ContainerBadgeInfo) other;
            return Intrinsics.areEqual(this.label, containerBadgeInfo.label) && this.bagIdColor == containerBadgeInfo.bagIdColor;
        }

        public final RDSBagId.BagIdColor getBagIdColor() {
            return this.bagIdColor;
        }

        public final String getLabel() {
            return this.label;
        }

        public int hashCode() {
            return this.bagIdColor.hashCode() + (this.label.hashCode() * 31);
        }

        public String toString() {
            return "ContainerBadgeInfo(label=" + this.label + ", bagIdColor=" + this.bagIdColor + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: ItineraryListItem.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/presentation/itinerary/adapter/ItineraryListItem$ContainerHeader;", "Lcom/amazon/rabbit/android/presentation/itinerary/adapter/ItineraryListItem;", "id", "", "containers", "", "Lcom/amazon/rabbit/android/presentation/itinerary/adapter/ItineraryListItem$ContainerBadgeInfo;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getContainers", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidItinerary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ContainerHeader extends ItineraryListItem {
        private final List<ContainerBadgeInfo> containers;
        private final String id;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ContainerHeader(String id, List<ContainerBadgeInfo> containers) {
            super(null);
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(containers, "containers");
            this.id = id;
            this.containers = containers;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ContainerHeader copy$default(ContainerHeader containerHeader, String str, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = containerHeader.id;
            }
            if ((i2 & 2) != 0) {
                list = containerHeader.containers;
            }
            return containerHeader.copy(str, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        public final List<ContainerBadgeInfo> component2() {
            return this.containers;
        }

        public final ContainerHeader copy(String id, List<ContainerBadgeInfo> containers) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(containers, "containers");
            return new ContainerHeader(id, containers);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ContainerHeader)) {
                return false;
            }
            ContainerHeader containerHeader = (ContainerHeader) other;
            return Intrinsics.areEqual(this.id, containerHeader.id) && Intrinsics.areEqual(this.containers, containerHeader.containers);
        }

        public final List<ContainerBadgeInfo> getContainers() {
            return this.containers;
        }

        @Override // com.amazon.rabbit.android.presentation.itinerary.adapter.ItineraryListItem
        public String getId() {
            return this.id;
        }

        public int hashCode() {
            return this.containers.hashCode() + (this.id.hashCode() * 31);
        }

        public String toString() {
            return FragmentTransaction$$ExternalSyntheticOutline0.m("ContainerHeader(id=", this.id, ", containers=", CrashDetailKeys.CLOSED_PARENTHESIS, this.containers);
        }
    }

    /* JADX INFO: compiled from: ItineraryListItem.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/presentation/itinerary/adapter/ItineraryListItem$Continue;", "Lcom/amazon/rabbit/android/presentation/itinerary/adapter/ItineraryListItem;", "id", "", "<init>", "(Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidItinerary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Continue extends ItineraryListItem {
        private final String id;

        /* JADX WARN: Multi-variable type inference failed */
        public Continue() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Continue(String id) {
            super(null);
            Intrinsics.checkNotNullParameter(id, "id");
            this.id = id;
        }

        public /* synthetic */ Continue(String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "continue_row" : str);
        }

        public static /* synthetic */ Continue copy$default(Continue r0, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = r0.id;
            }
            return r0.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        public final Continue copy(String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            return new Continue(id);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Continue) && Intrinsics.areEqual(this.id, ((Continue) other).id);
        }

        @Override // com.amazon.rabbit.android.presentation.itinerary.adapter.ItineraryListItem
        public String getId() {
            return this.id;
        }

        public int hashCode() {
            return this.id.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Continue(id=", this.id, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: ItineraryListItem.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/presentation/itinerary/adapter/ItineraryListItem$HeaderCard;", "Lcom/amazon/rabbit/android/presentation/itinerary/adapter/ItineraryListItem;", "id", "", "<init>", "(Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidItinerary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class HeaderCard extends ItineraryListItem {
        private final String id;

        /* JADX WARN: Multi-variable type inference failed */
        public HeaderCard() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HeaderCard(String id) {
            super(null);
            Intrinsics.checkNotNullParameter(id, "id");
            this.id = id;
        }

        public /* synthetic */ HeaderCard(String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "header_card" : str);
        }

        public static /* synthetic */ HeaderCard copy$default(HeaderCard headerCard, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = headerCard.id;
            }
            return headerCard.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        public final HeaderCard copy(String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            return new HeaderCard(id);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof HeaderCard) && Intrinsics.areEqual(this.id, ((HeaderCard) other).id);
        }

        @Override // com.amazon.rabbit.android.presentation.itinerary.adapter.ItineraryListItem
        public String getId() {
            return this.id;
        }

        public int hashCode() {
            return this.id.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("HeaderCard(id=", this.id, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: ItineraryListItem.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/android/presentation/itinerary/adapter/ItineraryListItem$ScannableIdMatch;", "Lcom/amazon/rabbit/android/presentation/itinerary/adapter/ItineraryListItem;", "id", "", "scannableId", "filter", "matchingPosition", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getId", "()Ljava/lang/String;", "getScannableId", "getFilter", "getMatchingPosition", "()I", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "RabbitAndroidItinerary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ScannableIdMatch extends ItineraryListItem {
        private final String filter;
        private final String id;
        private final int matchingPosition;
        private final String scannableId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ScannableIdMatch(String id, String scannableId, String filter, int i2) {
            super(null);
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(scannableId, "scannableId");
            Intrinsics.checkNotNullParameter(filter, "filter");
            this.id = id;
            this.scannableId = scannableId;
            this.filter = filter;
            this.matchingPosition = i2;
        }

        public static /* synthetic */ ScannableIdMatch copy$default(ScannableIdMatch scannableIdMatch, String str, String str2, String str3, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = scannableIdMatch.id;
            }
            if ((i3 & 2) != 0) {
                str2 = scannableIdMatch.scannableId;
            }
            if ((i3 & 4) != 0) {
                str3 = scannableIdMatch.filter;
            }
            if ((i3 & 8) != 0) {
                i2 = scannableIdMatch.matchingPosition;
            }
            return scannableIdMatch.copy(str, str2, str3, i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getScannableId() {
            return this.scannableId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getFilter() {
            return this.filter;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getMatchingPosition() {
            return this.matchingPosition;
        }

        public final ScannableIdMatch copy(String id, String scannableId, String filter, int matchingPosition) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(scannableId, "scannableId");
            Intrinsics.checkNotNullParameter(filter, "filter");
            return new ScannableIdMatch(id, scannableId, filter, matchingPosition);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ScannableIdMatch)) {
                return false;
            }
            ScannableIdMatch scannableIdMatch = (ScannableIdMatch) other;
            return Intrinsics.areEqual(this.id, scannableIdMatch.id) && Intrinsics.areEqual(this.scannableId, scannableIdMatch.scannableId) && Intrinsics.areEqual(this.filter, scannableIdMatch.filter) && this.matchingPosition == scannableIdMatch.matchingPosition;
        }

        public final String getFilter() {
            return this.filter;
        }

        @Override // com.amazon.rabbit.android.presentation.itinerary.adapter.ItineraryListItem
        public String getId() {
            return this.id;
        }

        public final int getMatchingPosition() {
            return this.matchingPosition;
        }

        public final String getScannableId() {
            return this.scannableId;
        }

        public int hashCode() {
            return Integer.hashCode(this.matchingPosition) + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.id.hashCode() * 31, 31, this.scannableId), 31, this.filter);
        }

        public String toString() {
            String str = this.id;
            String str2 = this.scannableId;
            String str3 = this.filter;
            int i2 = this.matchingPosition;
            StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("ScannableIdMatch(id=", str, ", scannableId=", str2, ", filter=");
            sbM.append(str3);
            sbM.append(", matchingPosition=");
            sbM.append(i2);
            sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
            return sbM.toString();
        }
    }

    /* JADX INFO: compiled from: ItineraryListItem.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/presentation/itinerary/adapter/ItineraryListItem$SearchBoxPadding;", "Lcom/amazon/rabbit/android/presentation/itinerary/adapter/ItineraryListItem;", "id", "", "<init>", "(Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidItinerary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SearchBoxPadding extends ItineraryListItem {
        private final String id;

        /* JADX WARN: Multi-variable type inference failed */
        public SearchBoxPadding() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SearchBoxPadding(String id) {
            super(null);
            Intrinsics.checkNotNullParameter(id, "id");
            this.id = id;
        }

        public /* synthetic */ SearchBoxPadding(String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "search_box_padding" : str);
        }

        public static /* synthetic */ SearchBoxPadding copy$default(SearchBoxPadding searchBoxPadding, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = searchBoxPadding.id;
            }
            return searchBoxPadding.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        public final SearchBoxPadding copy(String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            return new SearchBoxPadding(id);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SearchBoxPadding) && Intrinsics.areEqual(this.id, ((SearchBoxPadding) other).id);
        }

        @Override // com.amazon.rabbit.android.presentation.itinerary.adapter.ItineraryListItem
        public String getId() {
            return this.id;
        }

        public int hashCode() {
            return this.id.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("SearchBoxPadding(id=", this.id, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: ItineraryListItem.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/presentation/itinerary/adapter/ItineraryListItem$SearchDivider;", "Lcom/amazon/rabbit/android/presentation/itinerary/adapter/ItineraryListItem;", "id", "", "<init>", "(Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidItinerary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SearchDivider extends ItineraryListItem {
        private final String id;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SearchDivider(String id) {
            super(null);
            Intrinsics.checkNotNullParameter(id, "id");
            this.id = id;
        }

        public static /* synthetic */ SearchDivider copy$default(SearchDivider searchDivider, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = searchDivider.id;
            }
            return searchDivider.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        public final SearchDivider copy(String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            return new SearchDivider(id);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SearchDivider) && Intrinsics.areEqual(this.id, ((SearchDivider) other).id);
        }

        @Override // com.amazon.rabbit.android.presentation.itinerary.adapter.ItineraryListItem
        public String getId() {
            return this.id;
        }

        public int hashCode() {
            return this.id.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("SearchDivider(id=", this.id, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: ItineraryListItem.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\t\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\t\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003J\t\u0010 \u001a\u00020\tHÆ\u0003J\t\u0010!\u001a\u00020\tHÆ\u0003J\t\u0010\"\u001a\u00020\tHÆ\u0003J\t\u0010#\u001a\u00020\tHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010%\u001a\u00020\tHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0010HÆ\u0003Jq\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000e\u001a\u00020\t2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÆ\u0001J\u0014\u0010(\u001a\u00020\t2\b\u0010)\u001a\u0004\u0018\u00010*HÖ\u0083\u0004J\n\u0010+\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010,\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0019R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0019R\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0019R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0011\u0010\u000e\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0019R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006-"}, d2 = {"Lcom/amazon/rabbit/android/presentation/itinerary/adapter/ItineraryListItem$StopItem;", "Lcom/amazon/rabbit/android/presentation/itinerary/adapter/ItineraryListItem;", "id", "", "stop", "Lcom/amazon/rabbit/android/data/stops/model/Stop;", "stopNumberInList", "", "isNext", "", "isCompleted", "isMLS", "isExpanded", "containerId", "isBlocked", "bulkDeliveryCardData", "Lcom/amazon/rabbit/android/presentation/itinerary/bulkdelivery/BulkDeliveryCardData;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/data/stops/model/Stop;IZZZZLjava/lang/String;ZLcom/amazon/rabbit/android/presentation/itinerary/bulkdelivery/BulkDeliveryCardData;)V", "getId", "()Ljava/lang/String;", "getStop", "()Lcom/amazon/rabbit/android/data/stops/model/Stop;", "getStopNumberInList", "()I", "()Z", "getContainerId", "getBulkDeliveryCardData", "()Lcom/amazon/rabbit/android/presentation/itinerary/bulkdelivery/BulkDeliveryCardData;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "", "hashCode", "toString", "RabbitAndroidItinerary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class StopItem extends ItineraryListItem {
        private final BulkDeliveryCardData bulkDeliveryCardData;
        private final String containerId;
        private final String id;
        private final boolean isBlocked;
        private final boolean isCompleted;
        private final boolean isExpanded;
        private final boolean isMLS;
        private final boolean isNext;
        private final Stop stop;
        private final int stopNumberInList;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StopItem(String id, Stop stop, int i2, boolean z2, boolean z3, boolean z4, boolean z5, String str, boolean z6, BulkDeliveryCardData bulkDeliveryCardData) {
            super(null);
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(stop, "stop");
            this.id = id;
            this.stop = stop;
            this.stopNumberInList = i2;
            this.isNext = z2;
            this.isCompleted = z3;
            this.isMLS = z4;
            this.isExpanded = z5;
            this.containerId = str;
            this.isBlocked = z6;
            this.bulkDeliveryCardData = bulkDeliveryCardData;
        }

        public /* synthetic */ StopItem(String str, Stop stop, int i2, boolean z2, boolean z3, boolean z4, boolean z5, String str2, boolean z6, BulkDeliveryCardData bulkDeliveryCardData, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, stop, i2, z2, z3, z4, z5, str2, (i3 & 256) != 0 ? false : z6, (i3 & 512) != 0 ? null : bulkDeliveryCardData);
        }

        public static /* synthetic */ StopItem copy$default(StopItem stopItem, String str, Stop stop, int i2, boolean z2, boolean z3, boolean z4, boolean z5, String str2, boolean z6, BulkDeliveryCardData bulkDeliveryCardData, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = stopItem.id;
            }
            if ((i3 & 2) != 0) {
                stop = stopItem.stop;
            }
            if ((i3 & 4) != 0) {
                i2 = stopItem.stopNumberInList;
            }
            if ((i3 & 8) != 0) {
                z2 = stopItem.isNext;
            }
            if ((i3 & 16) != 0) {
                z3 = stopItem.isCompleted;
            }
            if ((i3 & 32) != 0) {
                z4 = stopItem.isMLS;
            }
            if ((i3 & 64) != 0) {
                z5 = stopItem.isExpanded;
            }
            if ((i3 & 128) != 0) {
                str2 = stopItem.containerId;
            }
            if ((i3 & 256) != 0) {
                z6 = stopItem.isBlocked;
            }
            if ((i3 & 512) != 0) {
                bulkDeliveryCardData = stopItem.bulkDeliveryCardData;
            }
            boolean z7 = z6;
            BulkDeliveryCardData bulkDeliveryCardData2 = bulkDeliveryCardData;
            boolean z8 = z5;
            String str3 = str2;
            boolean z9 = z3;
            boolean z10 = z4;
            return stopItem.copy(str, stop, i2, z2, z9, z10, z8, str3, z7, bulkDeliveryCardData2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final BulkDeliveryCardData getBulkDeliveryCardData() {
            return this.bulkDeliveryCardData;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Stop getStop() {
            return this.stop;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getStopNumberInList() {
            return this.stopNumberInList;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getIsNext() {
            return this.isNext;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getIsCompleted() {
            return this.isCompleted;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final boolean getIsMLS() {
            return this.isMLS;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final boolean getIsExpanded() {
            return this.isExpanded;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getContainerId() {
            return this.containerId;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final boolean getIsBlocked() {
            return this.isBlocked;
        }

        public final StopItem copy(String id, Stop stop, int stopNumberInList, boolean isNext, boolean isCompleted, boolean isMLS, boolean isExpanded, String containerId, boolean isBlocked, BulkDeliveryCardData bulkDeliveryCardData) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(stop, "stop");
            return new StopItem(id, stop, stopNumberInList, isNext, isCompleted, isMLS, isExpanded, containerId, isBlocked, bulkDeliveryCardData);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StopItem)) {
                return false;
            }
            StopItem stopItem = (StopItem) other;
            return Intrinsics.areEqual(this.id, stopItem.id) && Intrinsics.areEqual(this.stop, stopItem.stop) && this.stopNumberInList == stopItem.stopNumberInList && this.isNext == stopItem.isNext && this.isCompleted == stopItem.isCompleted && this.isMLS == stopItem.isMLS && this.isExpanded == stopItem.isExpanded && Intrinsics.areEqual(this.containerId, stopItem.containerId) && this.isBlocked == stopItem.isBlocked && Intrinsics.areEqual(this.bulkDeliveryCardData, stopItem.bulkDeliveryCardData);
        }

        public final BulkDeliveryCardData getBulkDeliveryCardData() {
            return this.bulkDeliveryCardData;
        }

        public final String getContainerId() {
            return this.containerId;
        }

        @Override // com.amazon.rabbit.android.presentation.itinerary.adapter.ItineraryListItem
        public String getId() {
            return this.id;
        }

        public final Stop getStop() {
            return this.stop;
        }

        public final int getStopNumberInList() {
            return this.stopNumberInList;
        }

        public int hashCode() {
            int iM = J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(F$$ExternalSyntheticOutline0.m(this.stopNumberInList, (this.stop.hashCode() + (this.id.hashCode() * 31)) * 31, 31), 31, this.isNext), 31, this.isCompleted), 31, this.isMLS), 31, this.isExpanded);
            String str = this.containerId;
            int iM2 = J$$ExternalSyntheticOutline0.m((iM + (str == null ? 0 : str.hashCode())) * 31, 31, this.isBlocked);
            BulkDeliveryCardData bulkDeliveryCardData = this.bulkDeliveryCardData;
            return iM2 + (bulkDeliveryCardData != null ? bulkDeliveryCardData.hashCode() : 0);
        }

        public final boolean isBlocked() {
            return this.isBlocked;
        }

        public final boolean isCompleted() {
            return this.isCompleted;
        }

        public final boolean isExpanded() {
            return this.isExpanded;
        }

        public final boolean isMLS() {
            return this.isMLS;
        }

        public final boolean isNext() {
            return this.isNext;
        }

        public String toString() {
            String str = this.id;
            Stop stop = this.stop;
            int i2 = this.stopNumberInList;
            boolean z2 = this.isNext;
            boolean z3 = this.isCompleted;
            boolean z4 = this.isMLS;
            boolean z5 = this.isExpanded;
            String str2 = this.containerId;
            boolean z6 = this.isBlocked;
            BulkDeliveryCardData bulkDeliveryCardData = this.bulkDeliveryCardData;
            StringBuilder sb = new StringBuilder("StopItem(id=");
            sb.append(str);
            sb.append(", stop=");
            sb.append(stop);
            sb.append(", stopNumberInList=");
            LoadCdaPoiRequest$$ExternalSyntheticOutline0.m(i2, ", isNext=", ", isCompleted=", sb, z2);
            AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(sb, z3, ", isMLS=", z4, ", isExpanded=");
            CanvasKt$$ExternalSyntheticOutline0.m(", containerId=", str2, ", isBlocked=", sb, z5);
            sb.append(z6);
            sb.append(", bulkDeliveryCardData=");
            sb.append(bulkDeliveryCardData);
            sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
            return sb.toString();
        }
    }

    /* JADX INFO: compiled from: ItineraryListItem.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u000b\u0012\u0006\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\tHÆ\u0003J\t\u0010#\u001a\u00020\u000bHÆ\u0003J\t\u0010$\u001a\u00020\u000bHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\t\u0010&\u001a\u00020\u000bHÆ\u0003J\t\u0010'\u001a\u00020\u000bHÆ\u0003Jo\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u000bHÆ\u0001J\u0014\u0010)\u001a\u00020\u000b2\b\u0010*\u001a\u0004\u0018\u00010+HÖ\u0083\u0004J\n\u0010,\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010-\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u001bR\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u001bR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u000f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u001bR\u0011\u0010\u0010\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u001b¨\u0006."}, d2 = {"Lcom/amazon/rabbit/android/presentation/itinerary/adapter/ItineraryListItem$SubStopItem;", "Lcom/amazon/rabbit/android/presentation/itinerary/adapter/ItineraryListItem;", "id", "", "subStopIndex", "", PlaceEnrichmentDaoImpl.COL_PLACE_ADDRESS, "packageCount", "subStopType", "Lcom/amazon/rabbit/android/data/stops/model/SubstopType;", "isForecastedSWAPickupStop", "", "isExtraPickupActive", "stopPlaceSubType", "Lcom/amazon/rabbit/itinerarycontract/PlaceSubType;", "isLastSubStop", "isCurrentStopSubStop", "<init>", "(Ljava/lang/String;ILjava/lang/String;ILcom/amazon/rabbit/android/data/stops/model/SubstopType;ZZLcom/amazon/rabbit/itinerarycontract/PlaceSubType;ZZ)V", "getId", "()Ljava/lang/String;", "getSubStopIndex", "()I", "getAddress", "getPackageCount", "getSubStopType", "()Lcom/amazon/rabbit/android/data/stops/model/SubstopType;", "()Z", "getStopPlaceSubType", "()Lcom/amazon/rabbit/itinerarycontract/PlaceSubType;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "", "hashCode", "toString", "RabbitAndroidItinerary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SubStopItem extends ItineraryListItem {
        private final String address;
        private final String id;
        private final boolean isCurrentStopSubStop;
        private final boolean isExtraPickupActive;
        private final boolean isForecastedSWAPickupStop;
        private final boolean isLastSubStop;
        private final int packageCount;
        private final PlaceSubType stopPlaceSubType;
        private final int subStopIndex;
        private final SubstopType subStopType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SubStopItem(String id, int i2, String address, int i3, SubstopType subStopType, boolean z2, boolean z3, PlaceSubType placeSubType, boolean z4, boolean z5) {
            super(null);
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(address, "address");
            Intrinsics.checkNotNullParameter(subStopType, "subStopType");
            this.id = id;
            this.subStopIndex = i2;
            this.address = address;
            this.packageCount = i3;
            this.subStopType = subStopType;
            this.isForecastedSWAPickupStop = z2;
            this.isExtraPickupActive = z3;
            this.stopPlaceSubType = placeSubType;
            this.isLastSubStop = z4;
            this.isCurrentStopSubStop = z5;
        }

        public static /* synthetic */ SubStopItem copy$default(SubStopItem subStopItem, String str, int i2, String str2, int i3, SubstopType substopType, boolean z2, boolean z3, PlaceSubType placeSubType, boolean z4, boolean z5, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                str = subStopItem.id;
            }
            if ((i4 & 2) != 0) {
                i2 = subStopItem.subStopIndex;
            }
            if ((i4 & 4) != 0) {
                str2 = subStopItem.address;
            }
            if ((i4 & 8) != 0) {
                i3 = subStopItem.packageCount;
            }
            if ((i4 & 16) != 0) {
                substopType = subStopItem.subStopType;
            }
            if ((i4 & 32) != 0) {
                z2 = subStopItem.isForecastedSWAPickupStop;
            }
            if ((i4 & 64) != 0) {
                z3 = subStopItem.isExtraPickupActive;
            }
            if ((i4 & 128) != 0) {
                placeSubType = subStopItem.stopPlaceSubType;
            }
            if ((i4 & 256) != 0) {
                z4 = subStopItem.isLastSubStop;
            }
            if ((i4 & 512) != 0) {
                z5 = subStopItem.isCurrentStopSubStop;
            }
            boolean z6 = z4;
            boolean z7 = z5;
            boolean z8 = z3;
            PlaceSubType placeSubType2 = placeSubType;
            SubstopType substopType2 = substopType;
            boolean z9 = z2;
            return subStopItem.copy(str, i2, str2, i3, substopType2, z9, z8, placeSubType2, z6, z7);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final boolean getIsCurrentStopSubStop() {
            return this.isCurrentStopSubStop;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getSubStopIndex() {
            return this.subStopIndex;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getAddress() {
            return this.address;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getPackageCount() {
            return this.packageCount;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final SubstopType getSubStopType() {
            return this.subStopType;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final boolean getIsForecastedSWAPickupStop() {
            return this.isForecastedSWAPickupStop;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final boolean getIsExtraPickupActive() {
            return this.isExtraPickupActive;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final PlaceSubType getStopPlaceSubType() {
            return this.stopPlaceSubType;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final boolean getIsLastSubStop() {
            return this.isLastSubStop;
        }

        public final SubStopItem copy(String id, int subStopIndex, String address, int packageCount, SubstopType subStopType, boolean isForecastedSWAPickupStop, boolean isExtraPickupActive, PlaceSubType stopPlaceSubType, boolean isLastSubStop, boolean isCurrentStopSubStop) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(address, "address");
            Intrinsics.checkNotNullParameter(subStopType, "subStopType");
            return new SubStopItem(id, subStopIndex, address, packageCount, subStopType, isForecastedSWAPickupStop, isExtraPickupActive, stopPlaceSubType, isLastSubStop, isCurrentStopSubStop);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SubStopItem)) {
                return false;
            }
            SubStopItem subStopItem = (SubStopItem) other;
            return Intrinsics.areEqual(this.id, subStopItem.id) && this.subStopIndex == subStopItem.subStopIndex && Intrinsics.areEqual(this.address, subStopItem.address) && this.packageCount == subStopItem.packageCount && this.subStopType == subStopItem.subStopType && this.isForecastedSWAPickupStop == subStopItem.isForecastedSWAPickupStop && this.isExtraPickupActive == subStopItem.isExtraPickupActive && this.stopPlaceSubType == subStopItem.stopPlaceSubType && this.isLastSubStop == subStopItem.isLastSubStop && this.isCurrentStopSubStop == subStopItem.isCurrentStopSubStop;
        }

        public final String getAddress() {
            return this.address;
        }

        @Override // com.amazon.rabbit.android.presentation.itinerary.adapter.ItineraryListItem
        public String getId() {
            return this.id;
        }

        public final int getPackageCount() {
            return this.packageCount;
        }

        public final PlaceSubType getStopPlaceSubType() {
            return this.stopPlaceSubType;
        }

        public final int getSubStopIndex() {
            return this.subStopIndex;
        }

        public final SubstopType getSubStopType() {
            return this.subStopType;
        }

        public int hashCode() {
            int iM = J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m((this.subStopType.hashCode() + F$$ExternalSyntheticOutline0.m(this.packageCount, c$$ExternalSyntheticOutline0.m(F$$ExternalSyntheticOutline0.m(this.subStopIndex, this.id.hashCode() * 31, 31), 31, this.address), 31)) * 31, 31, this.isForecastedSWAPickupStop), 31, this.isExtraPickupActive);
            PlaceSubType placeSubType = this.stopPlaceSubType;
            return Boolean.hashCode(this.isCurrentStopSubStop) + J$$ExternalSyntheticOutline0.m((iM + (placeSubType == null ? 0 : placeSubType.hashCode())) * 31, 31, this.isLastSubStop);
        }

        public final boolean isCurrentStopSubStop() {
            return this.isCurrentStopSubStop;
        }

        public final boolean isExtraPickupActive() {
            return this.isExtraPickupActive;
        }

        public final boolean isForecastedSWAPickupStop() {
            return this.isForecastedSWAPickupStop;
        }

        public final boolean isLastSubStop() {
            return this.isLastSubStop;
        }

        public String toString() {
            String str = this.id;
            int i2 = this.subStopIndex;
            String str2 = this.address;
            int i3 = this.packageCount;
            SubstopType substopType = this.subStopType;
            boolean z2 = this.isForecastedSWAPickupStop;
            boolean z3 = this.isExtraPickupActive;
            PlaceSubType placeSubType = this.stopPlaceSubType;
            boolean z4 = this.isLastSubStop;
            boolean z5 = this.isCurrentStopSubStop;
            StringBuilder sbM = AudioConfigUtil$$ExternalSyntheticOutline1.m(i2, "SubStopItem(id=", str, ", subStopIndex=", ", address=");
            F$$ExternalSyntheticOutline3.m(i3, str2, ", packageCount=", ", subStopType=", sbM);
            sbM.append(substopType);
            sbM.append(", isForecastedSWAPickupStop=");
            sbM.append(z2);
            sbM.append(", isExtraPickupActive=");
            sbM.append(z3);
            sbM.append(", stopPlaceSubType=");
            sbM.append(placeSubType);
            sbM.append(", isLastSubStop=");
            return AesGcmSivProtoSerialization$$ExternalSyntheticLambda1.m(sbM, z4, ", isCurrentStopSubStop=", z5, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private ItineraryListItem() {
    }

    public /* synthetic */ ItineraryListItem(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract String getId();
}
