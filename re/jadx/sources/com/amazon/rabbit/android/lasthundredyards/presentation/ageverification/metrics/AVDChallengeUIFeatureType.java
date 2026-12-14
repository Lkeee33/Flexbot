package com.amazon.rabbit.android.lasthundredyards.presentation.ageverification.metrics;

import androidx.room.AmbiguousColumnResolver$$ExternalSyntheticOutline0;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.slf4j.Logger;

/* JADX INFO: compiled from: AgeVerificationMetricsTypes.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\u0006\u001a\u00020\u0007H\u0096\u0080\u0004j\u0002\b\u0004j\u0002\b\u0005¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/lasthundredyards/presentation/ageverification/metrics/AVDChallengeUIFeatureType;", "", "<init>", "(Ljava/lang/String;I)V", "CHALLENGE_25", "CHALLENGE_25_PLUS", "toString", "", "LastHundredYardsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum AVDChallengeUIFeatureType {
    CHALLENGE_25,
    CHALLENGE_25_PLUS;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<AVDChallengeUIFeatureType> getEntries() {
        return $ENTRIES;
    }

    @Override // java.lang.Enum
    public String toString() {
        String strName = name();
        Locale locale = Locale.ROOT;
        return AmbiguousColumnResolver$$ExternalSyntheticOutline0.m(locale, Logger.ROOT_LOGGER_NAME, strName, locale, "toLowerCase(...)");
    }
}
