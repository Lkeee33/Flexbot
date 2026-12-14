package com.amazon.rabbit.returns.business.returnsreminderservice;

import a.D$$ExternalSyntheticOutline0;
import a.G$$ExternalSyntheticOutline0;
import a.Z$$ExternalSyntheticOutline0;
import androidx.autofill.HintConstants;
import com.amazon.lux.instrumentation.event.GlanceViewTracker;
import com.amazon.rabbit.android.bunny.BunnyControllerImpl;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.itinerarycontract.tr.TRObjectBoxSize;
import com.amazon.rabbit.itinerarycontract.tr.TRObjectBoxType;
import com.google.android.datatransport.runtime.TransportImpl$$ExternalSyntheticLambda0;
import com.google.gson.Gson;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RTSGetRemindersResponse.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0007\b\t\n\u000b\fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H&\u0082\u0001\u0001\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/returns/business/returnsreminderservice/RTSGetRemindersResponse;", "", "<init>", "()V", "getReminderList", "", "Lcom/amazon/rabbit/returns/business/returnsreminderservice/RTSGetRemindersResponse$Reminders;", BunnyControllerImpl.METRIC_ITINERARY_SYNC_FLOW_TYPE_V1, "Reminders", "ReturnLocation", "GeoCoordinates", "ReturnableItem", "ReturnableItemAttributes", "Lcom/amazon/rabbit/returns/business/returnsreminderservice/RTSGetRemindersResponse$V1;", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class RTSGetRemindersResponse {

    /* JADX INFO: compiled from: RTSGetRemindersResponse.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ&\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000b\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000b\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/returns/business/returnsreminderservice/RTSGetRemindersResponse$GeoCoordinates;", "", "latitude", "", "longitude", "<init>", "(Ljava/lang/Double;Ljava/lang/Double;)V", "getLatitude", "()Ljava/lang/Double;", "setLatitude", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "getLongitude", "setLongitude", "component1", "component2", "copy", "(Ljava/lang/Double;Ljava/lang/Double;)Lcom/amazon/rabbit/returns/business/returnsreminderservice/RTSGetRemindersResponse$GeoCoordinates;", "equals", "", "other", "hashCode", "", "toString", "", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class GeoCoordinates {
        private Double latitude;
        private Double longitude;

        public GeoCoordinates(Double d2, Double d3) {
            this.latitude = d2;
            this.longitude = d3;
        }

        public static /* synthetic */ GeoCoordinates copy$default(GeoCoordinates geoCoordinates, Double d2, Double d3, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                d2 = geoCoordinates.latitude;
            }
            if ((i2 & 2) != 0) {
                d3 = geoCoordinates.longitude;
            }
            return geoCoordinates.copy(d2, d3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Double getLatitude() {
            return this.latitude;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Double getLongitude() {
            return this.longitude;
        }

        public final GeoCoordinates copy(Double latitude, Double longitude) {
            return new GeoCoordinates(latitude, longitude);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GeoCoordinates)) {
                return false;
            }
            GeoCoordinates geoCoordinates = (GeoCoordinates) other;
            return Intrinsics.areEqual((Object) this.latitude, (Object) geoCoordinates.latitude) && Intrinsics.areEqual((Object) this.longitude, (Object) geoCoordinates.longitude);
        }

        public final Double getLatitude() {
            return this.latitude;
        }

        public final Double getLongitude() {
            return this.longitude;
        }

        public int hashCode() {
            Double d2 = this.latitude;
            int iHashCode = (d2 == null ? 0 : d2.hashCode()) * 31;
            Double d3 = this.longitude;
            return iHashCode + (d3 != null ? d3.hashCode() : 0);
        }

        public final void setLatitude(Double d2) {
            this.latitude = d2;
        }

        public final void setLongitude(Double d2) {
            this.longitude = d2;
        }

        public String toString() {
            return "GeoCoordinates(latitude=" + this.latitude + ", longitude=" + this.longitude + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: RTSGetRemindersResponse.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010$\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003JK\u0010%\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0001J\u0014\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010)\u001a\u00020*HÖ\u0081\u0004J\n\u0010+\u001a\u00020\u0005HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0013\"\u0004\b\u001b\u0010\u0015R\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006,"}, d2 = {"Lcom/amazon/rabbit/returns/business/returnsreminderservice/RTSGetRemindersResponse$Reminders;", "", "returnLocation", "Lcom/amazon/rabbit/returns/business/returnsreminderservice/RTSGetRemindersResponse$ReturnLocation;", "returnLocationId", "", "returnLocationRoadsideGeoCoordinates", "Lcom/amazon/rabbit/returns/business/returnsreminderservice/RTSGetRemindersResponse$GeoCoordinates;", "operatingEntity", "returnableItems", "", "Lcom/amazon/rabbit/returns/business/returnsreminderservice/RTSGetRemindersResponse$ReturnableItem;", "<init>", "(Lcom/amazon/rabbit/returns/business/returnsreminderservice/RTSGetRemindersResponse$ReturnLocation;Ljava/lang/String;Lcom/amazon/rabbit/returns/business/returnsreminderservice/RTSGetRemindersResponse$GeoCoordinates;Ljava/lang/String;Ljava/util/List;)V", "getReturnLocation", "()Lcom/amazon/rabbit/returns/business/returnsreminderservice/RTSGetRemindersResponse$ReturnLocation;", "setReturnLocation", "(Lcom/amazon/rabbit/returns/business/returnsreminderservice/RTSGetRemindersResponse$ReturnLocation;)V", "getReturnLocationId", "()Ljava/lang/String;", "setReturnLocationId", "(Ljava/lang/String;)V", "getReturnLocationRoadsideGeoCoordinates", "()Lcom/amazon/rabbit/returns/business/returnsreminderservice/RTSGetRemindersResponse$GeoCoordinates;", "setReturnLocationRoadsideGeoCoordinates", "(Lcom/amazon/rabbit/returns/business/returnsreminderservice/RTSGetRemindersResponse$GeoCoordinates;)V", "getOperatingEntity", "setOperatingEntity", "getReturnableItems", "()Ljava/util/List;", "setReturnableItems", "(Ljava/util/List;)V", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Reminders {
        private String operatingEntity;
        private ReturnLocation returnLocation;
        private String returnLocationId;
        private GeoCoordinates returnLocationRoadsideGeoCoordinates;
        private List<ReturnableItem> returnableItems;

        public Reminders(ReturnLocation returnLocation, String str, GeoCoordinates geoCoordinates, String str2, List<ReturnableItem> list) {
            this.returnLocation = returnLocation;
            this.returnLocationId = str;
            this.returnLocationRoadsideGeoCoordinates = geoCoordinates;
            this.operatingEntity = str2;
            this.returnableItems = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Reminders copy$default(Reminders reminders, ReturnLocation returnLocation, String str, GeoCoordinates geoCoordinates, String str2, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                returnLocation = reminders.returnLocation;
            }
            if ((i2 & 2) != 0) {
                str = reminders.returnLocationId;
            }
            if ((i2 & 4) != 0) {
                geoCoordinates = reminders.returnLocationRoadsideGeoCoordinates;
            }
            if ((i2 & 8) != 0) {
                str2 = reminders.operatingEntity;
            }
            if ((i2 & 16) != 0) {
                list = reminders.returnableItems;
            }
            List list2 = list;
            GeoCoordinates geoCoordinates2 = geoCoordinates;
            return reminders.copy(returnLocation, str, geoCoordinates2, str2, list2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ReturnLocation getReturnLocation() {
            return this.returnLocation;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getReturnLocationId() {
            return this.returnLocationId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final GeoCoordinates getReturnLocationRoadsideGeoCoordinates() {
            return this.returnLocationRoadsideGeoCoordinates;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getOperatingEntity() {
            return this.operatingEntity;
        }

        public final List<ReturnableItem> component5() {
            return this.returnableItems;
        }

        public final Reminders copy(ReturnLocation returnLocation, String returnLocationId, GeoCoordinates returnLocationRoadsideGeoCoordinates, String operatingEntity, List<ReturnableItem> returnableItems) {
            return new Reminders(returnLocation, returnLocationId, returnLocationRoadsideGeoCoordinates, operatingEntity, returnableItems);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Reminders)) {
                return false;
            }
            Reminders reminders = (Reminders) other;
            return Intrinsics.areEqual(this.returnLocation, reminders.returnLocation) && Intrinsics.areEqual(this.returnLocationId, reminders.returnLocationId) && Intrinsics.areEqual(this.returnLocationRoadsideGeoCoordinates, reminders.returnLocationRoadsideGeoCoordinates) && Intrinsics.areEqual(this.operatingEntity, reminders.operatingEntity) && Intrinsics.areEqual(this.returnableItems, reminders.returnableItems);
        }

        public final String getOperatingEntity() {
            return this.operatingEntity;
        }

        public final ReturnLocation getReturnLocation() {
            return this.returnLocation;
        }

        public final String getReturnLocationId() {
            return this.returnLocationId;
        }

        public final GeoCoordinates getReturnLocationRoadsideGeoCoordinates() {
            return this.returnLocationRoadsideGeoCoordinates;
        }

        public final List<ReturnableItem> getReturnableItems() {
            return this.returnableItems;
        }

        public int hashCode() {
            ReturnLocation returnLocation = this.returnLocation;
            int iHashCode = (returnLocation == null ? 0 : returnLocation.hashCode()) * 31;
            String str = this.returnLocationId;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            GeoCoordinates geoCoordinates = this.returnLocationRoadsideGeoCoordinates;
            int iHashCode3 = (iHashCode2 + (geoCoordinates == null ? 0 : geoCoordinates.hashCode())) * 31;
            String str2 = this.operatingEntity;
            int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
            List<ReturnableItem> list = this.returnableItems;
            return iHashCode4 + (list != null ? list.hashCode() : 0);
        }

        public final void setOperatingEntity(String str) {
            this.operatingEntity = str;
        }

        public final void setReturnLocation(ReturnLocation returnLocation) {
            this.returnLocation = returnLocation;
        }

        public final void setReturnLocationId(String str) {
            this.returnLocationId = str;
        }

        public final void setReturnLocationRoadsideGeoCoordinates(GeoCoordinates geoCoordinates) {
            this.returnLocationRoadsideGeoCoordinates = geoCoordinates;
        }

        public final void setReturnableItems(List<ReturnableItem> list) {
            this.returnableItems = list;
        }

        public String toString() {
            ReturnLocation returnLocation = this.returnLocation;
            String str = this.returnLocationId;
            GeoCoordinates geoCoordinates = this.returnLocationRoadsideGeoCoordinates;
            String str2 = this.operatingEntity;
            List<ReturnableItem> list = this.returnableItems;
            StringBuilder sb = new StringBuilder("Reminders(returnLocation=");
            sb.append(returnLocation);
            sb.append(", returnLocationId=");
            sb.append(str);
            sb.append(", returnLocationRoadsideGeoCoordinates=");
            sb.append(geoCoordinates);
            sb.append(", operatingEntity=");
            sb.append(str2);
            sb.append(", returnableItems=");
            return D$$ExternalSyntheticOutline0.m(sb, list, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: RTSGetRemindersResponse.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003Ju\u0010.\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00102\u001a\u000203HÖ\u0081\u0004J\n\u00104\u001a\u00020\u0003HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0010\"\u0004\b\u001a\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0010\"\u0004\b\u001c\u0010\u0012R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0010\"\u0004\b\u001e\u0010\u0012R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0010\"\u0004\b \u0010\u0012R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0010\"\u0004\b\"\u0010\u0012R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0010\"\u0004\b$\u0010\u0012¨\u00065"}, d2 = {"Lcom/amazon/rabbit/returns/business/returnsreminderservice/RTSGetRemindersResponse$ReturnLocation;", "", "name", "", "geoCoordinates", "Lcom/amazon/rabbit/returns/business/returnsreminderservice/RTSGetRemindersResponse$GeoCoordinates;", "addressLine1", "addressLine2", "addressLine3", "city", "state", HintConstants.AUTOFILL_HINT_POSTAL_CODE, "country", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/returns/business/returnsreminderservice/RTSGetRemindersResponse$GeoCoordinates;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "getGeoCoordinates", "()Lcom/amazon/rabbit/returns/business/returnsreminderservice/RTSGetRemindersResponse$GeoCoordinates;", "setGeoCoordinates", "(Lcom/amazon/rabbit/returns/business/returnsreminderservice/RTSGetRemindersResponse$GeoCoordinates;)V", "getAddressLine1", "setAddressLine1", "getAddressLine2", "setAddressLine2", "getAddressLine3", "setAddressLine3", "getCity", "setCity", "getState", "setState", "getPostalCode", "setPostalCode", "getCountry", "setCountry", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ReturnLocation {
        private String addressLine1;
        private String addressLine2;
        private String addressLine3;
        private String city;
        private String country;
        private GeoCoordinates geoCoordinates;
        private String name;
        private String postalCode;
        private String state;

        public ReturnLocation(String str, GeoCoordinates geoCoordinates, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
            this.name = str;
            this.geoCoordinates = geoCoordinates;
            this.addressLine1 = str2;
            this.addressLine2 = str3;
            this.addressLine3 = str4;
            this.city = str5;
            this.state = str6;
            this.postalCode = str7;
            this.country = str8;
        }

        public static /* synthetic */ ReturnLocation copy$default(ReturnLocation returnLocation, String str, GeoCoordinates geoCoordinates, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = returnLocation.name;
            }
            if ((i2 & 2) != 0) {
                geoCoordinates = returnLocation.geoCoordinates;
            }
            if ((i2 & 4) != 0) {
                str2 = returnLocation.addressLine1;
            }
            if ((i2 & 8) != 0) {
                str3 = returnLocation.addressLine2;
            }
            if ((i2 & 16) != 0) {
                str4 = returnLocation.addressLine3;
            }
            if ((i2 & 32) != 0) {
                str5 = returnLocation.city;
            }
            if ((i2 & 64) != 0) {
                str6 = returnLocation.state;
            }
            if ((i2 & 128) != 0) {
                str7 = returnLocation.postalCode;
            }
            if ((i2 & 256) != 0) {
                str8 = returnLocation.country;
            }
            String str9 = str7;
            String str10 = str8;
            String str11 = str5;
            String str12 = str6;
            String str13 = str4;
            String str14 = str2;
            return returnLocation.copy(str, geoCoordinates, str14, str3, str13, str11, str12, str9, str10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final GeoCoordinates getGeoCoordinates() {
            return this.geoCoordinates;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getAddressLine1() {
            return this.addressLine1;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getAddressLine2() {
            return this.addressLine2;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getAddressLine3() {
            return this.addressLine3;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getCity() {
            return this.city;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getState() {
            return this.state;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getPostalCode() {
            return this.postalCode;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getCountry() {
            return this.country;
        }

        public final ReturnLocation copy(String name, GeoCoordinates geoCoordinates, String addressLine1, String addressLine2, String addressLine3, String city, String state, String postalCode, String country) {
            return new ReturnLocation(name, geoCoordinates, addressLine1, addressLine2, addressLine3, city, state, postalCode, country);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ReturnLocation)) {
                return false;
            }
            ReturnLocation returnLocation = (ReturnLocation) other;
            return Intrinsics.areEqual(this.name, returnLocation.name) && Intrinsics.areEqual(this.geoCoordinates, returnLocation.geoCoordinates) && Intrinsics.areEqual(this.addressLine1, returnLocation.addressLine1) && Intrinsics.areEqual(this.addressLine2, returnLocation.addressLine2) && Intrinsics.areEqual(this.addressLine3, returnLocation.addressLine3) && Intrinsics.areEqual(this.city, returnLocation.city) && Intrinsics.areEqual(this.state, returnLocation.state) && Intrinsics.areEqual(this.postalCode, returnLocation.postalCode) && Intrinsics.areEqual(this.country, returnLocation.country);
        }

        public final String getAddressLine1() {
            return this.addressLine1;
        }

        public final String getAddressLine2() {
            return this.addressLine2;
        }

        public final String getAddressLine3() {
            return this.addressLine3;
        }

        public final String getCity() {
            return this.city;
        }

        public final String getCountry() {
            return this.country;
        }

        public final GeoCoordinates getGeoCoordinates() {
            return this.geoCoordinates;
        }

        public final String getName() {
            return this.name;
        }

        public final String getPostalCode() {
            return this.postalCode;
        }

        public final String getState() {
            return this.state;
        }

        public int hashCode() {
            String str = this.name;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            GeoCoordinates geoCoordinates = this.geoCoordinates;
            int iHashCode2 = (iHashCode + (geoCoordinates == null ? 0 : geoCoordinates.hashCode())) * 31;
            String str2 = this.addressLine1;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.addressLine2;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.addressLine3;
            int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.city;
            int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.state;
            int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.postalCode;
            int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
            String str8 = this.country;
            return iHashCode8 + (str8 != null ? str8.hashCode() : 0);
        }

        public final void setAddressLine1(String str) {
            this.addressLine1 = str;
        }

        public final void setAddressLine2(String str) {
            this.addressLine2 = str;
        }

        public final void setAddressLine3(String str) {
            this.addressLine3 = str;
        }

        public final void setCity(String str) {
            this.city = str;
        }

        public final void setCountry(String str) {
            this.country = str;
        }

        public final void setGeoCoordinates(GeoCoordinates geoCoordinates) {
            this.geoCoordinates = geoCoordinates;
        }

        public final void setName(String str) {
            this.name = str;
        }

        public final void setPostalCode(String str) {
            this.postalCode = str;
        }

        public final void setState(String str) {
            this.state = str;
        }

        public String toString() {
            String str = this.name;
            GeoCoordinates geoCoordinates = this.geoCoordinates;
            String str2 = this.addressLine1;
            String str3 = this.addressLine2;
            String str4 = this.addressLine3;
            String str5 = this.city;
            String str6 = this.state;
            String str7 = this.postalCode;
            String str8 = this.country;
            StringBuilder sb = new StringBuilder("ReturnLocation(name=");
            sb.append(str);
            sb.append(", geoCoordinates=");
            sb.append(geoCoordinates);
            sb.append(", addressLine1=");
            MetricSchema$$ExternalSyntheticOutline3.m(sb, str2, ", addressLine2=", str3, ", addressLine3=");
            MetricSchema$$ExternalSyntheticOutline3.m(sb, str4, ", city=", str5, ", state=");
            MetricSchema$$ExternalSyntheticOutline3.m(sb, str6, ", postalCode=", str7, ", country=");
            return G$$ExternalSyntheticOutline0.m(sb, str8, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: RTSGetRemindersResponse.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b0\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001Bq\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010;\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010)J\u000b\u0010<\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010>\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0011HÆ\u0003J\u008c\u0001\u0010?\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0011HÆ\u0001¢\u0006\u0002\u0010@J\u0014\u0010A\u001a\u00020B2\b\u0010C\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010D\u001a\u00020\rHÖ\u0081\u0004J\n\u0010E\u001a\u00020\u0005HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0019\"\u0004\b%\u0010\u001bR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0019\"\u0004\b'\u0010\u001bR\u001e\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u0010\n\u0002\u0010,\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u0019\"\u0004\b.\u0010\u001bR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0019\"\u0004\b0\u0010\u001bR\"\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104¨\u0006F"}, d2 = {"Lcom/amazon/rabbit/returns/business/returnsreminderservice/RTSGetRemindersResponse$ReturnableItem;", "", "itemAttributes", "Lcom/amazon/rabbit/returns/business/returnsreminderservice/RTSGetRemindersResponse$ReturnableItemAttributes;", GlanceViewTracker.JSON_KEY_ITEM_ID, "", "trObjectBoxSize", "Lcom/amazon/rabbit/itinerarycontract/tr/TRObjectBoxSize;", "trObjectBoxType", "Lcom/amazon/rabbit/itinerarycontract/tr/TRObjectBoxType;", "scannableId", "driverAssist", "minimumRequiredAge", "", "returnDeadline", "reservationId", "alternativeIds", "", "<init>", "(Lcom/amazon/rabbit/returns/business/returnsreminderservice/RTSGetRemindersResponse$ReturnableItemAttributes;Ljava/lang/String;Lcom/amazon/rabbit/itinerarycontract/tr/TRObjectBoxSize;Lcom/amazon/rabbit/itinerarycontract/tr/TRObjectBoxType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getItemAttributes", "()Lcom/amazon/rabbit/returns/business/returnsreminderservice/RTSGetRemindersResponse$ReturnableItemAttributes;", "setItemAttributes", "(Lcom/amazon/rabbit/returns/business/returnsreminderservice/RTSGetRemindersResponse$ReturnableItemAttributes;)V", "getItemId", "()Ljava/lang/String;", "setItemId", "(Ljava/lang/String;)V", "getTrObjectBoxSize", "()Lcom/amazon/rabbit/itinerarycontract/tr/TRObjectBoxSize;", "setTrObjectBoxSize", "(Lcom/amazon/rabbit/itinerarycontract/tr/TRObjectBoxSize;)V", "getTrObjectBoxType", "()Lcom/amazon/rabbit/itinerarycontract/tr/TRObjectBoxType;", "setTrObjectBoxType", "(Lcom/amazon/rabbit/itinerarycontract/tr/TRObjectBoxType;)V", "getScannableId", "setScannableId", "getDriverAssist", "setDriverAssist", "getMinimumRequiredAge", "()Ljava/lang/Integer;", "setMinimumRequiredAge", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getReturnDeadline", "setReturnDeadline", "getReservationId", "setReservationId", "getAlternativeIds", "()Ljava/util/List;", "setAlternativeIds", "(Ljava/util/List;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Lcom/amazon/rabbit/returns/business/returnsreminderservice/RTSGetRemindersResponse$ReturnableItemAttributes;Ljava/lang/String;Lcom/amazon/rabbit/itinerarycontract/tr/TRObjectBoxSize;Lcom/amazon/rabbit/itinerarycontract/tr/TRObjectBoxType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lcom/amazon/rabbit/returns/business/returnsreminderservice/RTSGetRemindersResponse$ReturnableItem;", "equals", "", "other", "hashCode", "toString", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ReturnableItem {
        private List<String> alternativeIds;
        private String driverAssist;
        private ReturnableItemAttributes itemAttributes;
        private String itemId;
        private Integer minimumRequiredAge;
        private String reservationId;
        private String returnDeadline;
        private String scannableId;
        private TRObjectBoxSize trObjectBoxSize;
        private TRObjectBoxType trObjectBoxType;

        public ReturnableItem(ReturnableItemAttributes returnableItemAttributes, String str, TRObjectBoxSize tRObjectBoxSize, TRObjectBoxType tRObjectBoxType, String str2, String str3, Integer num, String str4, String str5, List<String> list) {
            this.itemAttributes = returnableItemAttributes;
            this.itemId = str;
            this.trObjectBoxSize = tRObjectBoxSize;
            this.trObjectBoxType = tRObjectBoxType;
            this.scannableId = str2;
            this.driverAssist = str3;
            this.minimumRequiredAge = num;
            this.returnDeadline = str4;
            this.reservationId = str5;
            this.alternativeIds = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ReturnableItem copy$default(ReturnableItem returnableItem, ReturnableItemAttributes returnableItemAttributes, String str, TRObjectBoxSize tRObjectBoxSize, TRObjectBoxType tRObjectBoxType, String str2, String str3, Integer num, String str4, String str5, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                returnableItemAttributes = returnableItem.itemAttributes;
            }
            if ((i2 & 2) != 0) {
                str = returnableItem.itemId;
            }
            if ((i2 & 4) != 0) {
                tRObjectBoxSize = returnableItem.trObjectBoxSize;
            }
            if ((i2 & 8) != 0) {
                tRObjectBoxType = returnableItem.trObjectBoxType;
            }
            if ((i2 & 16) != 0) {
                str2 = returnableItem.scannableId;
            }
            if ((i2 & 32) != 0) {
                str3 = returnableItem.driverAssist;
            }
            if ((i2 & 64) != 0) {
                num = returnableItem.minimumRequiredAge;
            }
            if ((i2 & 128) != 0) {
                str4 = returnableItem.returnDeadline;
            }
            if ((i2 & 256) != 0) {
                str5 = returnableItem.reservationId;
            }
            if ((i2 & 512) != 0) {
                list = returnableItem.alternativeIds;
            }
            String str6 = str5;
            List list2 = list;
            Integer num2 = num;
            String str7 = str4;
            String str8 = str2;
            String str9 = str3;
            return returnableItem.copy(returnableItemAttributes, str, tRObjectBoxSize, tRObjectBoxType, str8, str9, num2, str7, str6, list2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ReturnableItemAttributes getItemAttributes() {
            return this.itemAttributes;
        }

        public final List<String> component10() {
            return this.alternativeIds;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getItemId() {
            return this.itemId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final TRObjectBoxSize getTrObjectBoxSize() {
            return this.trObjectBoxSize;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final TRObjectBoxType getTrObjectBoxType() {
            return this.trObjectBoxType;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getScannableId() {
            return this.scannableId;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getDriverAssist() {
            return this.driverAssist;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final Integer getMinimumRequiredAge() {
            return this.minimumRequiredAge;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getReturnDeadline() {
            return this.returnDeadline;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getReservationId() {
            return this.reservationId;
        }

        public final ReturnableItem copy(ReturnableItemAttributes itemAttributes, String itemId, TRObjectBoxSize trObjectBoxSize, TRObjectBoxType trObjectBoxType, String scannableId, String driverAssist, Integer minimumRequiredAge, String returnDeadline, String reservationId, List<String> alternativeIds) {
            return new ReturnableItem(itemAttributes, itemId, trObjectBoxSize, trObjectBoxType, scannableId, driverAssist, minimumRequiredAge, returnDeadline, reservationId, alternativeIds);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ReturnableItem)) {
                return false;
            }
            ReturnableItem returnableItem = (ReturnableItem) other;
            return Intrinsics.areEqual(this.itemAttributes, returnableItem.itemAttributes) && Intrinsics.areEqual(this.itemId, returnableItem.itemId) && this.trObjectBoxSize == returnableItem.trObjectBoxSize && this.trObjectBoxType == returnableItem.trObjectBoxType && Intrinsics.areEqual(this.scannableId, returnableItem.scannableId) && Intrinsics.areEqual(this.driverAssist, returnableItem.driverAssist) && Intrinsics.areEqual(this.minimumRequiredAge, returnableItem.minimumRequiredAge) && Intrinsics.areEqual(this.returnDeadline, returnableItem.returnDeadline) && Intrinsics.areEqual(this.reservationId, returnableItem.reservationId) && Intrinsics.areEqual(this.alternativeIds, returnableItem.alternativeIds);
        }

        public final List<String> getAlternativeIds() {
            return this.alternativeIds;
        }

        public final String getDriverAssist() {
            return this.driverAssist;
        }

        public final ReturnableItemAttributes getItemAttributes() {
            return this.itemAttributes;
        }

        public final String getItemId() {
            return this.itemId;
        }

        public final Integer getMinimumRequiredAge() {
            return this.minimumRequiredAge;
        }

        public final String getReservationId() {
            return this.reservationId;
        }

        public final String getReturnDeadline() {
            return this.returnDeadline;
        }

        public final String getScannableId() {
            return this.scannableId;
        }

        public final TRObjectBoxSize getTrObjectBoxSize() {
            return this.trObjectBoxSize;
        }

        public final TRObjectBoxType getTrObjectBoxType() {
            return this.trObjectBoxType;
        }

        public int hashCode() {
            ReturnableItemAttributes returnableItemAttributes = this.itemAttributes;
            int iHashCode = (returnableItemAttributes == null ? 0 : returnableItemAttributes.hashCode()) * 31;
            String str = this.itemId;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            TRObjectBoxSize tRObjectBoxSize = this.trObjectBoxSize;
            int iHashCode3 = (iHashCode2 + (tRObjectBoxSize == null ? 0 : tRObjectBoxSize.hashCode())) * 31;
            TRObjectBoxType tRObjectBoxType = this.trObjectBoxType;
            int iHashCode4 = (iHashCode3 + (tRObjectBoxType == null ? 0 : tRObjectBoxType.hashCode())) * 31;
            String str2 = this.scannableId;
            int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.driverAssist;
            int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Integer num = this.minimumRequiredAge;
            int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
            String str4 = this.returnDeadline;
            int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.reservationId;
            int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
            List<String> list = this.alternativeIds;
            return iHashCode9 + (list != null ? list.hashCode() : 0);
        }

        public final void setAlternativeIds(List<String> list) {
            this.alternativeIds = list;
        }

        public final void setDriverAssist(String str) {
            this.driverAssist = str;
        }

        public final void setItemAttributes(ReturnableItemAttributes returnableItemAttributes) {
            this.itemAttributes = returnableItemAttributes;
        }

        public final void setItemId(String str) {
            this.itemId = str;
        }

        public final void setMinimumRequiredAge(Integer num) {
            this.minimumRequiredAge = num;
        }

        public final void setReservationId(String str) {
            this.reservationId = str;
        }

        public final void setReturnDeadline(String str) {
            this.returnDeadline = str;
        }

        public final void setScannableId(String str) {
            this.scannableId = str;
        }

        public final void setTrObjectBoxSize(TRObjectBoxSize tRObjectBoxSize) {
            this.trObjectBoxSize = tRObjectBoxSize;
        }

        public final void setTrObjectBoxType(TRObjectBoxType tRObjectBoxType) {
            this.trObjectBoxType = tRObjectBoxType;
        }

        public String toString() {
            ReturnableItemAttributes returnableItemAttributes = this.itemAttributes;
            String str = this.itemId;
            TRObjectBoxSize tRObjectBoxSize = this.trObjectBoxSize;
            TRObjectBoxType tRObjectBoxType = this.trObjectBoxType;
            String str2 = this.scannableId;
            String str3 = this.driverAssist;
            Integer num = this.minimumRequiredAge;
            String str4 = this.returnDeadline;
            String str5 = this.reservationId;
            List<String> list = this.alternativeIds;
            StringBuilder sb = new StringBuilder("ReturnableItem(itemAttributes=");
            sb.append(returnableItemAttributes);
            sb.append(", itemId=");
            sb.append(str);
            sb.append(", trObjectBoxSize=");
            sb.append(tRObjectBoxSize);
            sb.append(", trObjectBoxType=");
            sb.append(tRObjectBoxType);
            sb.append(", scannableId=");
            MetricSchema$$ExternalSyntheticOutline3.m(sb, str2, ", driverAssist=", str3, ", minimumRequiredAge=");
            TransportImpl$$ExternalSyntheticLambda0.m(num, ", returnDeadline=", str4, ", reservationId=", sb);
            return Z$$ExternalSyntheticOutline0.m(str5, ", alternativeIds=", CrashDetailKeys.CLOSED_PARENTHESIS, sb, list);
        }
    }

    /* JADX INFO: compiled from: RTSGetRemindersResponse.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0012B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/returns/business/returnsreminderservice/RTSGetRemindersResponse$ReturnableItemAttributes;", "", "itemType", "Lcom/amazon/rabbit/returns/business/returnsreminderservice/RTSGetRemindersResponse$ReturnableItemAttributes$ItemType;", "<init>", "(Lcom/amazon/rabbit/returns/business/returnsreminderservice/RTSGetRemindersResponse$ReturnableItemAttributes$ItemType;)V", "getItemType", "()Lcom/amazon/rabbit/returns/business/returnsreminderservice/RTSGetRemindersResponse$ReturnableItemAttributes$ItemType;", "setItemType", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ItemType", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ReturnableItemAttributes {
        private ItemType itemType;

        /* JADX INFO: compiled from: RTSGetRemindersResponse.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/returns/business/returnsreminderservice/RTSGetRemindersResponse$ReturnableItemAttributes$ItemType;", "", "stringValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getStringValue", "()Ljava/lang/String;", "TR", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public enum ItemType {
            TR("TR");

            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
            private final String stringValue;

            ItemType(String str) {
                this.stringValue = str;
            }

            public static EnumEntries<ItemType> getEntries() {
                return $ENTRIES;
            }

            public final String getStringValue() {
                return this.stringValue;
            }
        }

        public ReturnableItemAttributes(ItemType itemType) {
            this.itemType = itemType;
        }

        public static /* synthetic */ ReturnableItemAttributes copy$default(ReturnableItemAttributes returnableItemAttributes, ItemType itemType, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                itemType = returnableItemAttributes.itemType;
            }
            return returnableItemAttributes.copy(itemType);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ItemType getItemType() {
            return this.itemType;
        }

        public final ReturnableItemAttributes copy(ItemType itemType) {
            return new ReturnableItemAttributes(itemType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ReturnableItemAttributes) && this.itemType == ((ReturnableItemAttributes) other).itemType;
        }

        public final ItemType getItemType() {
            return this.itemType;
        }

        public int hashCode() {
            ItemType itemType = this.itemType;
            if (itemType == null) {
                return 0;
            }
            return itemType.hashCode();
        }

        public final void setItemType(ItemType itemType) {
            this.itemType = itemType;
        }

        public String toString() {
            return "ReturnableItemAttributes(itemType=" + this.itemType + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: RTSGetRemindersResponse.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0017\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\u0016J\n\u0010\u000b\u001a\u00020\fH\u0096\u0080\u0004J\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\u000e\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\"\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0006¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/returns/business/returnsreminderservice/RTSGetRemindersResponse$V1;", "Lcom/amazon/rabbit/returns/business/returnsreminderservice/RTSGetRemindersResponse;", "reminders", "", "Lcom/amazon/rabbit/returns/business/returnsreminderservice/RTSGetRemindersResponse$Reminders;", "<init>", "(Ljava/util/List;)V", "getReminders", "()Ljava/util/List;", "setReminders", "getReminderList", "toString", "", "component1", "copy", "equals", "", "other", "", "hashCode", "", "Companion", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class V1 extends RTSGetRemindersResponse {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final String topicName = "RTSGetRemindersResponseTopic";
        private List<Reminders> reminders;

        /* JADX INFO: compiled from: RTSGetRemindersResponse.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/returns/business/returnsreminderservice/RTSGetRemindersResponse$V1$Companion;", "", "<init>", "()V", "topicName", "", "getTopicName", "()Ljava/lang/String;", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final String getTopicName() {
                return V1.topicName;
            }
        }

        public V1(List<Reminders> list) {
            super(null);
            this.reminders = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ V1 copy$default(V1 v1, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = v1.reminders;
            }
            return v1.copy(list);
        }

        public final List<Reminders> component1() {
            return this.reminders;
        }

        public final V1 copy(List<Reminders> reminders) {
            return new V1(reminders);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof V1) && Intrinsics.areEqual(this.reminders, ((V1) other).reminders);
        }

        @Override // com.amazon.rabbit.returns.business.returnsreminderservice.RTSGetRemindersResponse
        public List<Reminders> getReminderList() {
            return this.reminders;
        }

        public final List<Reminders> getReminders() {
            return this.reminders;
        }

        public int hashCode() {
            List<Reminders> list = this.reminders;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        public final void setReminders(List<Reminders> list) {
            this.reminders = list;
        }

        public String toString() {
            String json = new Gson().toJson(getReminderList());
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            return json;
        }
    }

    private RTSGetRemindersResponse() {
    }

    public /* synthetic */ RTSGetRemindersResponse(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract List<Reminders> getReminderList();
}
