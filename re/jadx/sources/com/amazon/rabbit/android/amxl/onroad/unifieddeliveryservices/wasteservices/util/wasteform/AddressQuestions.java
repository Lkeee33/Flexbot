package com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.util.wasteform;

import com.amazon.geospatial.offline.ItineraryDownloadPriorityKt;
import com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.util.wasteform.constants.WasteFormQuestion;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TransportationWasteFormManager.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0080\b\u0018\u0000  2\u00020\u0001:\u0001 B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003JE\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006!"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/AddressQuestions;", "", "line", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormQuestion;", "city", "stateOrRegion", "districtOrCounty", "postcode", "country", "<init>", "(Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormQuestion;Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormQuestion;Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormQuestion;Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormQuestion;Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormQuestion;Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormQuestion;)V", "getLine", "()Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormQuestion;", "getCity", "getStateOrRegion", "getDistrictOrCounty", "getPostcode", "getCountry", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AddressQuestions {
    private final WasteFormQuestion city;
    private final WasteFormQuestion country;
    private final WasteFormQuestion districtOrCounty;
    private final WasteFormQuestion line;
    private final WasteFormQuestion postcode;
    private final WasteFormQuestion stateOrRegion;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final AddressQuestions CUSTOMER = new AddressQuestions(WasteFormQuestion.CUSTOMER_ADDRESS, WasteFormQuestion.CUSTOMER_CITY, WasteFormQuestion.CUSTOMER_STATE_OR_REGION, WasteFormQuestion.CUSTOMER_DISTRICT_OR_COUNTY, WasteFormQuestion.CUSTOMER_POSTCODE, WasteFormQuestion.CUSTOMER_COUNTRY);
    private static final AddressQuestions CUSTOMER_COMPANY = new AddressQuestions(WasteFormQuestion.CUSTOMER_COMPANY_ADDRESS, WasteFormQuestion.CUSTOMER_COMPANY_CITY, WasteFormQuestion.CUSTOMER_COMPANY_STATE_OR_REGION, WasteFormQuestion.CUSTOMER_COMPANY_DISTRICT_OR_COUNTY, WasteFormQuestion.CUSTOMER_COMPANY_POSTCODE, WasteFormQuestion.CUSTOMER_COMPANY_COUNTRY);
    private static final AddressQuestions DSP = new AddressQuestions(WasteFormQuestion.DSP_ADDRESS, WasteFormQuestion.DSP_CITY, WasteFormQuestion.DSP_STATE_OR_REGION, WasteFormQuestion.DSP_DISTRICT_OR_COUNTY, WasteFormQuestion.DSP_POSTCODE, WasteFormQuestion.DSP_COUNTRY);
    private static final AddressQuestions DS = new AddressQuestions(WasteFormQuestion.DS_ADDRESS, WasteFormQuestion.DS_CITY, WasteFormQuestion.DS_STATE_OR_REGION, WasteFormQuestion.DS_DISTRICT_OR_COUNTY, WasteFormQuestion.DS_POSTCODE, WasteFormQuestion.DS_COUNTRY);

    /* JADX INFO: compiled from: TransportationWasteFormManager.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/AddressQuestions$Companion;", "", "<init>", "()V", "CUSTOMER", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/AddressQuestions;", "getCUSTOMER", "()Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/AddressQuestions;", "CUSTOMER_COMPANY", "getCUSTOMER_COMPANY", ItineraryDownloadPriorityKt.DSP_TRANSPORTER_TYPE, "getDSP", "DS", "getDS", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AddressQuestions getCUSTOMER() {
            return AddressQuestions.CUSTOMER;
        }

        public final AddressQuestions getCUSTOMER_COMPANY() {
            return AddressQuestions.CUSTOMER_COMPANY;
        }

        public final AddressQuestions getDS() {
            return AddressQuestions.DS;
        }

        public final AddressQuestions getDSP() {
            return AddressQuestions.DSP;
        }
    }

    public AddressQuestions(WasteFormQuestion line, WasteFormQuestion city, WasteFormQuestion stateOrRegion, WasteFormQuestion districtOrCounty, WasteFormQuestion postcode, WasteFormQuestion country) {
        Intrinsics.checkNotNullParameter(line, "line");
        Intrinsics.checkNotNullParameter(city, "city");
        Intrinsics.checkNotNullParameter(stateOrRegion, "stateOrRegion");
        Intrinsics.checkNotNullParameter(districtOrCounty, "districtOrCounty");
        Intrinsics.checkNotNullParameter(postcode, "postcode");
        Intrinsics.checkNotNullParameter(country, "country");
        this.line = line;
        this.city = city;
        this.stateOrRegion = stateOrRegion;
        this.districtOrCounty = districtOrCounty;
        this.postcode = postcode;
        this.country = country;
    }

    public static /* synthetic */ AddressQuestions copy$default(AddressQuestions addressQuestions, WasteFormQuestion wasteFormQuestion, WasteFormQuestion wasteFormQuestion2, WasteFormQuestion wasteFormQuestion3, WasteFormQuestion wasteFormQuestion4, WasteFormQuestion wasteFormQuestion5, WasteFormQuestion wasteFormQuestion6, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            wasteFormQuestion = addressQuestions.line;
        }
        if ((i2 & 2) != 0) {
            wasteFormQuestion2 = addressQuestions.city;
        }
        if ((i2 & 4) != 0) {
            wasteFormQuestion3 = addressQuestions.stateOrRegion;
        }
        if ((i2 & 8) != 0) {
            wasteFormQuestion4 = addressQuestions.districtOrCounty;
        }
        if ((i2 & 16) != 0) {
            wasteFormQuestion5 = addressQuestions.postcode;
        }
        if ((i2 & 32) != 0) {
            wasteFormQuestion6 = addressQuestions.country;
        }
        WasteFormQuestion wasteFormQuestion7 = wasteFormQuestion5;
        WasteFormQuestion wasteFormQuestion8 = wasteFormQuestion6;
        return addressQuestions.copy(wasteFormQuestion, wasteFormQuestion2, wasteFormQuestion3, wasteFormQuestion4, wasteFormQuestion7, wasteFormQuestion8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final WasteFormQuestion getLine() {
        return this.line;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final WasteFormQuestion getCity() {
        return this.city;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final WasteFormQuestion getStateOrRegion() {
        return this.stateOrRegion;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final WasteFormQuestion getDistrictOrCounty() {
        return this.districtOrCounty;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final WasteFormQuestion getPostcode() {
        return this.postcode;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final WasteFormQuestion getCountry() {
        return this.country;
    }

    public final AddressQuestions copy(WasteFormQuestion line, WasteFormQuestion city, WasteFormQuestion stateOrRegion, WasteFormQuestion districtOrCounty, WasteFormQuestion postcode, WasteFormQuestion country) {
        Intrinsics.checkNotNullParameter(line, "line");
        Intrinsics.checkNotNullParameter(city, "city");
        Intrinsics.checkNotNullParameter(stateOrRegion, "stateOrRegion");
        Intrinsics.checkNotNullParameter(districtOrCounty, "districtOrCounty");
        Intrinsics.checkNotNullParameter(postcode, "postcode");
        Intrinsics.checkNotNullParameter(country, "country");
        return new AddressQuestions(line, city, stateOrRegion, districtOrCounty, postcode, country);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AddressQuestions)) {
            return false;
        }
        AddressQuestions addressQuestions = (AddressQuestions) other;
        return this.line == addressQuestions.line && this.city == addressQuestions.city && this.stateOrRegion == addressQuestions.stateOrRegion && this.districtOrCounty == addressQuestions.districtOrCounty && this.postcode == addressQuestions.postcode && this.country == addressQuestions.country;
    }

    public final WasteFormQuestion getCity() {
        return this.city;
    }

    public final WasteFormQuestion getCountry() {
        return this.country;
    }

    public final WasteFormQuestion getDistrictOrCounty() {
        return this.districtOrCounty;
    }

    public final WasteFormQuestion getLine() {
        return this.line;
    }

    public final WasteFormQuestion getPostcode() {
        return this.postcode;
    }

    public final WasteFormQuestion getStateOrRegion() {
        return this.stateOrRegion;
    }

    public int hashCode() {
        return this.country.hashCode() + ((this.postcode.hashCode() + ((this.districtOrCounty.hashCode() + ((this.stateOrRegion.hashCode() + ((this.city.hashCode() + (this.line.hashCode() * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public String toString() {
        return "AddressQuestions(line=" + this.line + ", city=" + this.city + ", stateOrRegion=" + this.stateOrRegion + ", districtOrCounty=" + this.districtOrCounty + ", postcode=" + this.postcode + ", country=" + this.country + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
