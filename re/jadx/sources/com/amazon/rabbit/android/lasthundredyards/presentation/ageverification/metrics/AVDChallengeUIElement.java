package com.amazon.rabbit.android.lasthundredyards.presentation.ageverification.metrics;

import androidx.room.AmbiguousColumnResolver$$ExternalSyntheticOutline0;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.slf4j.Logger;

/* JADX INFO: compiled from: AgeVerificationMetricsUIElements.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\u000f\u001a\u00020\u0010H\u0096\u0080\u0004j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/lasthundredyards/presentation/ageverification/metrics/AVDChallengeUIElement;", "", "<init>", "(Ljava/lang/String;I)V", "AVD_CHALLENGE_INPUT_RECIPIENT_BIRTH_YEAR", "AVD_CHALLENGE_INFO_RECIPIENT_OLD_ENOUGH", "AVD_CHALLENGE_INFO_RECIPIENT_OLD_ENOUGH_NEEDS_ID_CHECK", "AVD_CHALLENGE_INFO_RECIPIENT_UNDERAGE", "AVD_CHALLENGE_INFO_CONTINUE_TO_CHECK_ID", "AVD_CHALLENGE_SELECTION_CHALLENGE_BIRTH_YEAR", "AVD_CHALLENGE_BUTTON_CONTINUE", "AVD_CHALLENGE_BUTTON_RECIPIENT_WONT_SHARE_YEAR", "AVD_CHALLENGE_BUTTON_BACK", "AVD_CHALLENGE_RADIO_BUTTON_RECIPIENT_OLD_ENOUGH", "AVD_CHALLENGE_RADIO_BUTTON_RECIPIENT_NOT_OLD_ENOUGH", "toString", "", "LastHundredYardsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum AVDChallengeUIElement {
    AVD_CHALLENGE_INPUT_RECIPIENT_BIRTH_YEAR,
    AVD_CHALLENGE_INFO_RECIPIENT_OLD_ENOUGH,
    AVD_CHALLENGE_INFO_RECIPIENT_OLD_ENOUGH_NEEDS_ID_CHECK,
    AVD_CHALLENGE_INFO_RECIPIENT_UNDERAGE,
    AVD_CHALLENGE_INFO_CONTINUE_TO_CHECK_ID,
    AVD_CHALLENGE_SELECTION_CHALLENGE_BIRTH_YEAR,
    AVD_CHALLENGE_BUTTON_CONTINUE,
    AVD_CHALLENGE_BUTTON_RECIPIENT_WONT_SHARE_YEAR,
    AVD_CHALLENGE_BUTTON_BACK,
    AVD_CHALLENGE_RADIO_BUTTON_RECIPIENT_OLD_ENOUGH,
    AVD_CHALLENGE_RADIO_BUTTON_RECIPIENT_NOT_OLD_ENOUGH;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<AVDChallengeUIElement> getEntries() {
        return $ENTRIES;
    }

    @Override // java.lang.Enum
    public String toString() {
        String strName = name();
        Locale locale = Locale.ROOT;
        return AmbiguousColumnResolver$$ExternalSyntheticOutline0.m(locale, Logger.ROOT_LOGGER_NAME, strName, locale, "toLowerCase(...)");
    }
}
