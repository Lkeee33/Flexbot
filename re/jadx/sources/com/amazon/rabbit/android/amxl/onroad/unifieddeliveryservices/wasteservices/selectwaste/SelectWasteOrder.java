package com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.selectwaste;

import a.c$$ExternalSyntheticOutline0;
import androidx.collection.DoubleList$$ExternalSyntheticOutline1;
import androidx.compose.ui.text.TextInclusionStrategy$Companion$$ExternalSyntheticLambda0;
import com.amazon.accesspointdx.common.constants.MetricsConstants;
import com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.util.EWCCode;
import com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.util.wasteform.WasteFormDataManager;
import com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.util.wasteform.tree.WasteFormData;
import com.amazon.rabbit.android.data.ptrs.model.Item;
import com.amazon.rabbit.android.data.ptrs.model.TransportRequest;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import com.google.android.gms.internal.clearcut.zzbe$$ExternalSyntheticOutline0;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.joda.time.DateTime;

/* JADX INFO: compiled from: SelectWasteOrder.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 *2\u00020\u0001:\u0001*B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\tHÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\fHÆ\u0003JO\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0014\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010'\u001a\u00020(HÖ\u0081\u0004J\n\u0010)\u001a\u00020\u0003HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006+"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/selectwaste/SelectWasteOrder;", "", "trId", "", "scannableId", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "Lorg/joda/time/DateTime;", MetricsConstants.DESCRIPTION, "ewcCode", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/EWCCode;", "referenceId", "weight", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lorg/joda/time/DateTime;Ljava/lang/String;Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/EWCCode;Ljava/lang/String;D)V", "getTrId$annotations", "()V", "getTrId", "()Ljava/lang/String;", "getScannableId", "getTimestamp", "()Lorg/joda/time/DateTime;", "getDescription", "getEwcCode", "()Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/EWCCode;", "getReferenceId", "getWeight", "()D", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SelectWasteOrder {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String description;
    private final EWCCode ewcCode;
    private final String referenceId;
    private final String scannableId;
    private final DateTime timestamp;
    private final String trId;
    private final double weight;

    /* JADX INFO: compiled from: SelectWasteOrder.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/selectwaste/SelectWasteOrder$Companion;", "", "<init>", "()V", "createFromTR", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/selectwaste/SelectWasteOrder;", "tr", "Lcom/amazon/rabbit/android/data/ptrs/model/TransportRequest;", "wasteFormDataManager", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/WasteFormDataManager;", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SelectWasteOrder createFromTR(TransportRequest tr, WasteFormDataManager wasteFormDataManager) {
            String description;
            Intrinsics.checkNotNullParameter(tr, "tr");
            Intrinsics.checkNotNullParameter(wasteFormDataManager, "wasteFormDataManager");
            String scannableId = tr.getScannableId();
            WasteFormData wasteFormDataLoadForm = wasteFormDataManager.loadForm(scannableId);
            if (wasteFormDataLoadForm == null) {
                TextInclusionStrategy$Companion$$ExternalSyntheticLambda0.m("SelectWaste WADM Error: TR ", scannableId, " missing waste form data", (Throwable) null, Companion.class.getSimpleName());
                return null;
            }
            Double weightKg = wasteFormDataLoadForm.getWeightKg();
            if (weightKg == null) {
                TextInclusionStrategy$Companion$$ExternalSyntheticLambda0.m("SelectWaste WADM Error: TR ", scannableId, " missing or invalid weight in form", (Throwable) null, Companion.class.getSimpleName());
                return null;
            }
            String transportRequestId = tr.getTransportRequestId();
            DateTime trStateUpdateTimestamp = tr.getTrStateUpdateTimestamp();
            Item item = (Item) CollectionsKt___CollectionsKt.firstOrNull((List) tr.getItems());
            return new SelectWasteOrder(transportRequestId, scannableId, trStateUpdateTimestamp, (item == null || (description = item.getDescription()) == null) ? scannableId : description, wasteFormDataLoadForm.getEwcCode(), wasteFormDataLoadForm.getFormId(), weightKg.doubleValue());
        }
    }

    public SelectWasteOrder(String trId, String scannableId, DateTime timestamp, String description, EWCCode ewcCode, String referenceId, double d2) {
        Intrinsics.checkNotNullParameter(trId, "trId");
        Intrinsics.checkNotNullParameter(scannableId, "scannableId");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(ewcCode, "ewcCode");
        Intrinsics.checkNotNullParameter(referenceId, "referenceId");
        this.trId = trId;
        this.scannableId = scannableId;
        this.timestamp = timestamp;
        this.description = description;
        this.ewcCode = ewcCode;
        this.referenceId = referenceId;
        this.weight = d2;
    }

    public static /* synthetic */ SelectWasteOrder copy$default(SelectWasteOrder selectWasteOrder, String str, String str2, DateTime dateTime, String str3, EWCCode eWCCode, String str4, double d2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = selectWasteOrder.trId;
        }
        if ((i2 & 2) != 0) {
            str2 = selectWasteOrder.scannableId;
        }
        if ((i2 & 4) != 0) {
            dateTime = selectWasteOrder.timestamp;
        }
        if ((i2 & 8) != 0) {
            str3 = selectWasteOrder.description;
        }
        if ((i2 & 16) != 0) {
            eWCCode = selectWasteOrder.ewcCode;
        }
        if ((i2 & 32) != 0) {
            str4 = selectWasteOrder.referenceId;
        }
        if ((i2 & 64) != 0) {
            d2 = selectWasteOrder.weight;
        }
        double d3 = d2;
        EWCCode eWCCode2 = eWCCode;
        String str5 = str4;
        return selectWasteOrder.copy(str, str2, dateTime, str3, eWCCode2, str5, d3);
    }

    @Deprecated
    public static /* synthetic */ void getTrId$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTrId() {
        return this.trId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getScannableId() {
        return this.scannableId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final DateTime getTimestamp() {
        return this.timestamp;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final EWCCode getEwcCode() {
        return this.ewcCode;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getReferenceId() {
        return this.referenceId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final double getWeight() {
        return this.weight;
    }

    public final SelectWasteOrder copy(String trId, String scannableId, DateTime timestamp, String description, EWCCode ewcCode, String referenceId, double weight) {
        Intrinsics.checkNotNullParameter(trId, "trId");
        Intrinsics.checkNotNullParameter(scannableId, "scannableId");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(ewcCode, "ewcCode");
        Intrinsics.checkNotNullParameter(referenceId, "referenceId");
        return new SelectWasteOrder(trId, scannableId, timestamp, description, ewcCode, referenceId, weight);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectWasteOrder)) {
            return false;
        }
        SelectWasteOrder selectWasteOrder = (SelectWasteOrder) other;
        return Intrinsics.areEqual(this.trId, selectWasteOrder.trId) && Intrinsics.areEqual(this.scannableId, selectWasteOrder.scannableId) && Intrinsics.areEqual(this.timestamp, selectWasteOrder.timestamp) && Intrinsics.areEqual(this.description, selectWasteOrder.description) && Intrinsics.areEqual(this.ewcCode, selectWasteOrder.ewcCode) && Intrinsics.areEqual(this.referenceId, selectWasteOrder.referenceId) && Double.compare(this.weight, selectWasteOrder.weight) == 0;
    }

    public final String getDescription() {
        return this.description;
    }

    public final EWCCode getEwcCode() {
        return this.ewcCode;
    }

    public final String getReferenceId() {
        return this.referenceId;
    }

    public final String getScannableId() {
        return this.scannableId;
    }

    public final DateTime getTimestamp() {
        return this.timestamp;
    }

    public final String getTrId() {
        return this.trId;
    }

    public final double getWeight() {
        return this.weight;
    }

    public int hashCode() {
        return Double.hashCode(this.weight) + c$$ExternalSyntheticOutline0.m((this.ewcCode.hashCode() + c$$ExternalSyntheticOutline0.m(DoubleList$$ExternalSyntheticOutline1.m(this.timestamp, c$$ExternalSyntheticOutline0.m(this.trId.hashCode() * 31, 31, this.scannableId), 31), 31, this.description)) * 31, 31, this.referenceId);
    }

    public String toString() {
        String str = this.trId;
        String str2 = this.scannableId;
        DateTime dateTime = this.timestamp;
        String str3 = this.description;
        EWCCode eWCCode = this.ewcCode;
        String str4 = this.referenceId;
        double d2 = this.weight;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("SelectWasteOrder(trId=", str, ", scannableId=", str2, ", timestamp=");
        sbM.append(dateTime);
        sbM.append(", description=");
        sbM.append(str3);
        sbM.append(", ewcCode=");
        sbM.append(eWCCode);
        sbM.append(", referenceId=");
        sbM.append(str4);
        sbM.append(", weight=");
        return zzbe$$ExternalSyntheticOutline0.m(sbM, d2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
