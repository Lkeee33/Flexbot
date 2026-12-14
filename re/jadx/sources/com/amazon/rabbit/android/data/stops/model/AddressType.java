package com.amazon.rabbit.android.data.stops.model;

import com.amazon.feedback.models.LoopConstants;
import com.amazon.rabbit.android.data.feedback.dao.FeedbackDaoConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AddressType.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u0000 \u00062\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/android/data/stops/model/AddressType;", "", "<init>", "(Ljava/lang/String;I)V", LoopConstants.COMMERCIAL, "RESIDENTIAL", "Companion", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum AddressType {
    COMMERCIAL,
    RESIDENTIAL;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: AddressType.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/data/stops/model/AddressType$Companion;", "", "<init>", "()V", "of", "Lcom/amazon/rabbit/android/data/stops/model/AddressType;", FeedbackDaoConstants.COL_ADDRESS_TYPE, "", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final AddressType of(String addressType) {
            return Intrinsics.areEqual(addressType, LoopConstants.COMMERCIAL) ? AddressType.COMMERCIAL : AddressType.RESIDENTIAL;
        }
    }

    public static EnumEntries<AddressType> getEntries() {
        return $ENTRIES;
    }

    @JvmStatic
    public static final AddressType of(String str) {
        return INSTANCE.of(str);
    }
}
