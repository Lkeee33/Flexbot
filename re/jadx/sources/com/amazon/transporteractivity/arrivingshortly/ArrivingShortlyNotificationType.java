package com.amazon.transporteractivity.arrivingshortly;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: ArrivingShortlyNotificationType.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/transporteractivity/arrivingshortly/ArrivingShortlyNotificationType;", "", "<init>", "(Ljava/lang/String;I)V", "TRANSPORTER_IS_NEAR_DESTINATION", "TRANSPORTER_PARKED", "RabbitAndroidMapsIntegration_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum ArrivingShortlyNotificationType {
    TRANSPORTER_IS_NEAR_DESTINATION,
    TRANSPORTER_PARKED;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<ArrivingShortlyNotificationType> getEntries() {
        return $ENTRIES;
    }
}
