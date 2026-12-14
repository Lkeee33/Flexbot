package com.amazon.rabbit.android.adaptiveguardrails.weblab;

import com.amazon.rabbit.android.business.weblabs.WeblabClientType;
import com.amazon.rabbit.android.business.weblabs.WeblabId;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'DISABLE_SCAN_EVIDENCE_PACKAGE_TRANSFER_DELIVERY' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: AdaptiveGuardrailsWeblabs.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u001b\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u0019\u001a\u00020\u0004H\u0016J\b\u0010\u001a\u001a\u00020\u0006H\u0016J\b\u0010\u001b\u001a\u00020\u0004H\u0016J\b\u0010\u001c\u001a\u00020\u0004H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018¨\u0006\u001d"}, d2 = {"Lcom/amazon/rabbit/android/adaptiveguardrails/weblab/AdaptiveGuardrailsWeblabs;", "Lcom/amazon/rabbit/android/business/weblabs/WeblabId;", "", "id", "", "type", "Lcom/amazon/rabbit/android/business/weblabs/WeblabClientType;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Lcom/amazon/rabbit/android/business/weblabs/WeblabClientType;)V", "PHOTO_FEEDBACK_ADAPTIVE_GUARDRAIL", "GEOFENCE_GUARDRAIL_MCF", "ADAPTIVE_INCIDENT_LIMIT_GUARDRAIL", "GEOFENCE_GUARDRAIL_ITINERARY_REASON_CODES", "GEOFENCE_GUARDRAIL_DIVERGENT_EVENT", "DISABLE_SCAN_EVIDENCE_FULFILLMENT_PACKAGE_RESTORATION", "SCAN_EVIDENCE_PACKAGE_TRANSFER_GUARDRAIL", "DISABLE_SCAN_EVIDENCE_PACKAGE_TRANSFER_DELIVERY", "SCAN_EVIDENCE_GUARDRAIL_AND_PACKAGE_TRANSFER", "DISABLE_SCAN_EVIDENCE_ITINERARY_SEARCH_SCAN", "ADAPTIVE_GUARDRAILS_PHONE_NUMBER_VERIFICATION", "DISABLE_SCAN_EVIDENCE_UPLOAD", "NOTES_ACK_GUARDRAIL", "ATTENDED_POD_NO_BUSINESS_HOURS", "DISABLE_ADAPTIVE_GEOFENCE_GUARDRAIL_DISTANCE_TO_CENTER_CHECK", "CDP_MAILROOM_VALIDATION", "getDefaultTreatment", "getType", "getTag", "getName", "RabbitAdaptiveGuardrails-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AdaptiveGuardrailsWeblabs implements WeblabId {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AdaptiveGuardrailsWeblabs[] $VALUES;
    public static final AdaptiveGuardrailsWeblabs CDP_MAILROOM_VALIDATION;
    public static final AdaptiveGuardrailsWeblabs DISABLE_SCAN_EVIDENCE_PACKAGE_TRANSFER_DELIVERY;
    private final String id;
    private final WeblabClientType type;
    public static final AdaptiveGuardrailsWeblabs PHOTO_FEEDBACK_ADAPTIVE_GUARDRAIL = new AdaptiveGuardrailsWeblabs("PHOTO_FEEDBACK_ADAPTIVE_GUARDRAIL", 0, "RABBIT_ANDROID_PHOTO_FEEDBACK_ADAPTIVE_GUARDRAIL_1435002", null, 2, null);
    public static final AdaptiveGuardrailsWeblabs GEOFENCE_GUARDRAIL_MCF = new AdaptiveGuardrailsWeblabs("GEOFENCE_GUARDRAIL_MCF", 1, "RABBIT_ANDROID_ADAPTIVE_GEOFENCE_GUARDRAIL_MCF_1433459", null, 2, null);
    public static final AdaptiveGuardrailsWeblabs ADAPTIVE_INCIDENT_LIMIT_GUARDRAIL = new AdaptiveGuardrailsWeblabs("ADAPTIVE_INCIDENT_LIMIT_GUARDRAIL", 2, "RABBIT_ANDROID_ADAPTIVE_INCIDENT_LIMIT_GUARDRAIL_1440780", null, 2, null);
    public static final AdaptiveGuardrailsWeblabs GEOFENCE_GUARDRAIL_ITINERARY_REASON_CODES = new AdaptiveGuardrailsWeblabs("GEOFENCE_GUARDRAIL_ITINERARY_REASON_CODES", 3, "RABBIT_ANDROID_GEOFENCE_GUARDRAIL_ITINERARY_REASON_CODES_1438292", null, 2, null);
    public static final AdaptiveGuardrailsWeblabs GEOFENCE_GUARDRAIL_DIVERGENT_EVENT = new AdaptiveGuardrailsWeblabs("GEOFENCE_GUARDRAIL_DIVERGENT_EVENT", 4, "RABBIT_ANDROID_ADAPTIVE_GEOFENCE_GUARDRAIL_DIVERGENT_EVENT_1465006", null, 2, null);
    public static final AdaptiveGuardrailsWeblabs DISABLE_SCAN_EVIDENCE_FULFILLMENT_PACKAGE_RESTORATION = new AdaptiveGuardrailsWeblabs("DISABLE_SCAN_EVIDENCE_FULFILLMENT_PACKAGE_RESTORATION", 5, "RABBIT_ANDROID_DISABLE_SCAN_EVIDENCE_FULFILLMENT_PACKAGE_RESTORATION_1441439", null, 2, null);
    public static final AdaptiveGuardrailsWeblabs SCAN_EVIDENCE_PACKAGE_TRANSFER_GUARDRAIL = new AdaptiveGuardrailsWeblabs("SCAN_EVIDENCE_PACKAGE_TRANSFER_GUARDRAIL", 6, "RABBIT_ANDROID_SCAN_EVIDENCE_PACKAGE_TRANSFER_GUARDRAIL_1441434", null, 2, null);
    public static final AdaptiveGuardrailsWeblabs SCAN_EVIDENCE_GUARDRAIL_AND_PACKAGE_TRANSFER = new AdaptiveGuardrailsWeblabs("SCAN_EVIDENCE_GUARDRAIL_AND_PACKAGE_TRANSFER", 8, "RABBIT_ANDROID_SCAN_EVIDENCE_GUARDRAIL_AND_PACKAGE_TRANSFER_1441444", null, 2, null);
    public static final AdaptiveGuardrailsWeblabs DISABLE_SCAN_EVIDENCE_ITINERARY_SEARCH_SCAN = new AdaptiveGuardrailsWeblabs("DISABLE_SCAN_EVIDENCE_ITINERARY_SEARCH_SCAN", 9, "RABBIT_ANDROID_DISABLE_SCAN_EVIDENCE_ITINERARY_SEARCH_SCAN_1446881", null, 2, null);
    public static final AdaptiveGuardrailsWeblabs ADAPTIVE_GUARDRAILS_PHONE_NUMBER_VERIFICATION = new AdaptiveGuardrailsWeblabs("ADAPTIVE_GUARDRAILS_PHONE_NUMBER_VERIFICATION", 10, "RABBIT_ANDROID_ADAPTIVE_GUARDRAILS_PHONE_NUMBER_VERIFICATION_1449157", null, 2, null);
    public static final AdaptiveGuardrailsWeblabs DISABLE_SCAN_EVIDENCE_UPLOAD = new AdaptiveGuardrailsWeblabs("DISABLE_SCAN_EVIDENCE_UPLOAD", 11, "RABBIT_ANDROID_DISABLE_SCAN_EVIDENCE_UPLOAD_1452493", null, 2, null);
    public static final AdaptiveGuardrailsWeblabs NOTES_ACK_GUARDRAIL = new AdaptiveGuardrailsWeblabs("NOTES_ACK_GUARDRAIL", 12, "RABBIT_ANDROID_NOTES_ACK_GUARDRAIL_EXPERIMENT_1468574", null, 2, null);
    public static final AdaptiveGuardrailsWeblabs ATTENDED_POD_NO_BUSINESS_HOURS = new AdaptiveGuardrailsWeblabs("ATTENDED_POD_NO_BUSINESS_HOURS", 13, "RABBIT_ANDROID_ADAPTIVE_GUARDRAILS_ATTENDED_POD_NO_BUSINESS_HOURS_1467739", null, 2, 0 == true ? 1 : 0);
    public static final AdaptiveGuardrailsWeblabs DISABLE_ADAPTIVE_GEOFENCE_GUARDRAIL_DISTANCE_TO_CENTER_CHECK = new AdaptiveGuardrailsWeblabs("DISABLE_ADAPTIVE_GEOFENCE_GUARDRAIL_DISTANCE_TO_CENTER_CHECK", 14, "RABBIT_ANDROID_DISABLE_ADAPTIVE_GEOFENCE_GUARDRAIL_DISTANCE_TO_CENTER_CHECK_1470024", null, 2, null);

    private static final /* synthetic */ AdaptiveGuardrailsWeblabs[] $values() {
        return new AdaptiveGuardrailsWeblabs[]{PHOTO_FEEDBACK_ADAPTIVE_GUARDRAIL, GEOFENCE_GUARDRAIL_MCF, ADAPTIVE_INCIDENT_LIMIT_GUARDRAIL, GEOFENCE_GUARDRAIL_ITINERARY_REASON_CODES, GEOFENCE_GUARDRAIL_DIVERGENT_EVENT, DISABLE_SCAN_EVIDENCE_FULFILLMENT_PACKAGE_RESTORATION, SCAN_EVIDENCE_PACKAGE_TRANSFER_GUARDRAIL, DISABLE_SCAN_EVIDENCE_PACKAGE_TRANSFER_DELIVERY, SCAN_EVIDENCE_GUARDRAIL_AND_PACKAGE_TRANSFER, DISABLE_SCAN_EVIDENCE_ITINERARY_SEARCH_SCAN, ADAPTIVE_GUARDRAILS_PHONE_NUMBER_VERIFICATION, DISABLE_SCAN_EVIDENCE_UPLOAD, NOTES_ACK_GUARDRAIL, ATTENDED_POD_NO_BUSINESS_HOURS, DISABLE_ADAPTIVE_GEOFENCE_GUARDRAIL_DISTANCE_TO_CENTER_CHECK, CDP_MAILROOM_VALIDATION};
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        DISABLE_SCAN_EVIDENCE_PACKAGE_TRANSFER_DELIVERY = new AdaptiveGuardrailsWeblabs("DISABLE_SCAN_EVIDENCE_PACKAGE_TRANSFER_DELIVERY", 7, "RABBIT_ANDROID_DISABLE_SCAN_EVIDENCE_PACKAGE_TRANSFER_DELIVERY_1441442", null, 2, defaultConstructorMarker);
        CDP_MAILROOM_VALIDATION = new AdaptiveGuardrailsWeblabs("CDP_MAILROOM_VALIDATION", 15, "RABBIT_ANDROID_ADAPTIVE_GUARDRAILS_CDP_MAILROOM_VALIDATION_1473744", null, 2, defaultConstructorMarker);
        AdaptiveGuardrailsWeblabs[] adaptiveGuardrailsWeblabsArr$values = $values();
        $VALUES = adaptiveGuardrailsWeblabsArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(adaptiveGuardrailsWeblabsArr$values);
    }

    private AdaptiveGuardrailsWeblabs(String str, int i2, String str2, WeblabClientType weblabClientType) {
        super(str, i2);
        this.id = str2;
        this.type = weblabClientType;
    }

    public /* synthetic */ AdaptiveGuardrailsWeblabs(String str, int i2, String str2, WeblabClientType weblabClientType, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i2, str2, (i3 & 2) != 0 ? WeblabClientType.LEGACY : weblabClientType);
    }

    public static EnumEntries<AdaptiveGuardrailsWeblabs> getEntries() {
        return $ENTRIES;
    }

    public static AdaptiveGuardrailsWeblabs valueOf(String str) {
        return (AdaptiveGuardrailsWeblabs) Enum.valueOf(AdaptiveGuardrailsWeblabs.class, str);
    }

    public static AdaptiveGuardrailsWeblabs[] values() {
        return (AdaptiveGuardrailsWeblabs[]) $VALUES.clone();
    }

    @Override // com.amazon.rabbit.android.business.weblabs.WeblabId
    public String getDefaultTreatment() {
        return "C";
    }

    @Override // com.amazon.rabbit.android.business.weblabs.WeblabId
    /* JADX INFO: renamed from: getName, reason: from getter */
    public String getId() {
        return this.id;
    }

    @Override // com.amazon.rabbit.android.business.weblabs.WeblabId
    public String getTag() {
        return name();
    }

    @Override // com.amazon.rabbit.android.business.weblabs.WeblabId
    public WeblabClientType getType() {
        return this.type;
    }
}
