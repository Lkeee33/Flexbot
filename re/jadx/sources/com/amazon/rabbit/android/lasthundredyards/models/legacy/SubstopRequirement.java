package com.amazon.rabbit.android.lasthundredyards.models.legacy;

import com.amazon.transportstops.model.TransportVectorInstruction;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: SubstopRequirement.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0013\b\u0002\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/lasthundredyards/models/legacy/SubstopRequirement;", "", "showAsPillBadge", "", "<init>", "(Ljava/lang/String;IZ)V", "getShowAsPillBadge", "()Z", "NEEDS_ACCESSIBILITY", "REQUIRE_BOX_CUTTERS", TransportVectorInstruction.VERIFY_AGE, "COLLECT_CASH", "GET_SIGNATURE", "VERIFY_OTP", "RECIPIENT_REQUIRED", "NO_RECIPIENT_REQUIRED", "DONT_KNOCK_OR_RING", "EDV_VERIFY_BAG_ID", "LastHundredYardsAndroid-Shared_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum SubstopRequirement {
    NEEDS_ACCESSIBILITY(false, 1, null),
    REQUIRE_BOX_CUTTERS(false, 1, null),
    VERIFY_AGE(true),
    COLLECT_CASH(true),
    GET_SIGNATURE(true),
    VERIFY_OTP(true),
    RECIPIENT_REQUIRED(true),
    NO_RECIPIENT_REQUIRED(false, 1, null),
    DONT_KNOCK_OR_RING(false, 1, null),
    EDV_VERIFY_BAG_ID(false, 1, null);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final boolean showAsPillBadge;

    SubstopRequirement(boolean z2) {
        this.showAsPillBadge = z2;
    }

    /* synthetic */ SubstopRequirement(boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z2);
    }

    public static EnumEntries<SubstopRequirement> getEntries() {
        return $ENTRIES;
    }

    public final boolean getShowAsPillBadge() {
        return this.showAsPillBadge;
    }
}
