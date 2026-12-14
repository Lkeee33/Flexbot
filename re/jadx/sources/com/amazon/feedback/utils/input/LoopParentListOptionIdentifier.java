package com.amazon.feedback.utils.input;

import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: LoopParentListWithStatusInput.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/amazon/feedback/utils/input/LoopParentListOptionIdentifier;", "", "identifier", "", ExtendedNewsfeedRow.ICON, "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getIdentifier", "()Ljava/lang/String;", "getIcon", "HOURS", "ACCESS", "DELIVERY_INSTRUCTIONS", "RabbitDeliveryInstructionFeedbackIngress-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum LoopParentListOptionIdentifier {
    HOURS("hours", "CLOCK"),
    ACCESS("access", "KEY_LARGE"),
    DELIVERY_INSTRUCTIONS("deliveryInstructions", "NOTES_LARGE");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String icon;
    private final String identifier;

    LoopParentListOptionIdentifier(String str, String str2) {
        this.identifier = str;
        this.icon = str2;
    }

    public static EnumEntries<LoopParentListOptionIdentifier> getEntries() {
        return $ENTRIES;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final String getIdentifier() {
        return this.identifier;
    }
}
