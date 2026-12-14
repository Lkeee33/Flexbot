package com.amazon.rabbit.sessionmanagement.endsession;

import com.amazon.rabbit.android.presentation.multiturn.MultiTurnMetricsHelper;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: EndSessionTaskBuilder.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/sessionmanagement/endsession/EndSessionTaskOutput;", "", "<init>", "(Ljava/lang/String;I)V", MultiTurnMetricsHelper.DESCRIPTION_SESSION_ENDED, "SESSION_END_FAILURE", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum EndSessionTaskOutput {
    SESSION_ENDED_UTR_CANCEL,
    SESSION_END_FAILURE;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<EndSessionTaskOutput> getEntries() {
        return $ENTRIES;
    }
}
