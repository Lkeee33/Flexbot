package com.amazon.rabbit.android.auth.constants;

import com.amazon.identity.auth.device.api.MAPAgeClassificationManager;
import com.amazon.rabbit.geostudio.gateway.RabbitIncidentContextProvider;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: AgeRange.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/android/auth/constants/AgeRange;", "", "<init>", "(Ljava/lang/String;I)V", "ADULT", "CHILD", "UNKNOWN", RabbitIncidentContextProvider.NOT_SET, "Companion", "RabbitAndroidAuth_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum AgeRange {
    ADULT,
    CHILD,
    UNKNOWN,
    NOT_SET;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: AgeRange.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/auth/constants/AgeRange$Companion;", "", "<init>", "()V", "from", "Lcom/amazon/rabbit/android/auth/constants/AgeRange;", "classification", "Lcom/amazon/identity/auth/device/api/MAPAgeClassificationManager$AgeClassification;", "RabbitAndroidAuth_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: AgeRange.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[MAPAgeClassificationManager.AgeClassification.values().length];
                try {
                    iArr[MAPAgeClassificationManager.AgeClassification.ADULT.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[MAPAgeClassificationManager.AgeClassification.CHILD.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[MAPAgeClassificationManager.AgeClassification.TEEN.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AgeRange from(MAPAgeClassificationManager.AgeClassification classification) {
            int i2 = classification == null ? -1 : WhenMappings.$EnumSwitchMapping$0[classification.ordinal()];
            if (i2 == -1) {
                return AgeRange.UNKNOWN;
            }
            if (i2 == 1) {
                return AgeRange.ADULT;
            }
            if (i2 == 2 || i2 == 3) {
                return AgeRange.CHILD;
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    public static EnumEntries<AgeRange> getEntries() {
        return $ENTRIES;
    }
}
