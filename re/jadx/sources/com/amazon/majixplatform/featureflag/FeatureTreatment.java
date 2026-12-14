package com.amazon.majixplatform.featureflag;

import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import com.amazon.geo.mapsv2.util.PlatformExtensionsKt;
import com.amazon.majixplatform.log.MLog;
import com.amazon.rabbit.android.business.weblabs.WeblabId;
import com.amazon.rabbit.lmp.earnings.presentation.common.model.config.constants.TenantSpecificationWidgetConstants;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeatureTreatment.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u0000 \u00152\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0015B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010\u000e\u001a\u00020\rJ\u000e\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0000J\u001f\u0010\u0011\u001a\u00020\r2\u0012\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000\u0013\"\u00020\u0000¢\u0006\u0002\u0010\u0014j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/majixplatform/featureflag/FeatureTreatment;", "", "<init>", "(Ljava/lang/String;I)V", "C", "T1", "T2", "T3", "T4", "T5", WeblabId.TREATMENT_SIXTH_VARIATION, WeblabId.TREATMENT_SEVENTH_VARIATION, "isEnabled", "", "isControl", "isValue", "value", "isAnyOf", "values", "", "([Lcom/amazon/majixplatform/featureflag/FeatureTreatment;)Z", "Companion", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum FeatureTreatment {
    C,
    T1,
    T2,
    T3,
    T4,
    T5,
    T6,
    T7;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: FeatureTreatment.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/majixplatform/featureflag/FeatureTreatment$Companion;", "", "<init>", "()V", "getValueOf", "Lcom/amazon/majixplatform/featureflag/FeatureTreatment;", TenantSpecificationWidgetConstants.ADDITIONAL_LOOKUP_KEY_TREATMENT, "", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final FeatureTreatment getValueOf(String treatment) {
            Intrinsics.checkNotNullParameter(treatment, "treatment");
            try {
                return FeatureTreatment.valueOf(treatment);
            } catch (IllegalArgumentException unused) {
                MLog.e$default(MLog.INSTANCE, PlatformExtensionsKt.getLOG_TAG(this), TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Invalid Feature Treatment: ", treatment), null, null, 12, null);
                return FeatureTreatment.C;
            }
        }
    }

    public static EnumEntries<FeatureTreatment> getEntries() {
        return $ENTRIES;
    }

    public final boolean isAnyOf(FeatureTreatment... values) {
        Intrinsics.checkNotNullParameter(values, "values");
        return ArraysKt___ArraysKt.contains(values, this);
    }

    public final boolean isControl() {
        return this == C;
    }

    public final boolean isEnabled() {
        return this != C;
    }

    public final boolean isValue(FeatureTreatment value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return this == value;
    }
}
