package com.amazon.rabbit.activityhub.standingsV3.category.utils;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.activityhub.R;
import com.amazon.rabbit.activityhub.standingsV3.model.Severity;
import com.amazon.rds.pillbadge.RDSPillBadge;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CategoryViewStateUtils.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0006\u001a\u00020\u0007J\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/activityhub/standingsV3/category/utils/CategoryViewStateUtils;", "", "<init>", "()V", "getIssueColorResourceId", "", "severity", "Lcom/amazon/rabbit/activityhub/standingsV3/model/Severity;", "(Lcom/amazon/rabbit/activityhub/standingsV3/model/Severity;)Ljava/lang/Integer;", "issueTextColorResourceId", "Lcom/amazon/rds/pillbadge/RDSPillBadge$LabelColor;", "issueIconResourceId", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CategoryViewStateUtils {
    public static final int $stable = 0;
    public static final CategoryViewStateUtils INSTANCE = new CategoryViewStateUtils();

    /* JADX INFO: compiled from: CategoryViewStateUtils.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Severity.values().length];
            try {
                iArr[Severity.HIGH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Severity.LOW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Severity.IMPROVING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Severity.PAST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private CategoryViewStateUtils() {
    }

    public final Integer getIssueColorResourceId(Severity severity) {
        Intrinsics.checkNotNullParameter(severity, "severity");
        int i2 = WhenMappings.$EnumSwitchMapping$0[severity.ordinal()];
        if (i2 == 1) {
            return Integer.valueOf(R.color.meridianRed400);
        }
        if (i2 == 2) {
            return Integer.valueOf(R.color.meridianGold400);
        }
        if (i2 == 3) {
            return Integer.valueOf(R.color.meridianBlue400);
        }
        if (i2 != 4) {
            return null;
        }
        return Integer.valueOf(R.color.meridianGray200);
    }

    public final Integer issueIconResourceId(Severity severity) {
        Intrinsics.checkNotNullParameter(severity, "severity");
        int i2 = WhenMappings.$EnumSwitchMapping$0[severity.ordinal()];
        if (i2 == 1) {
            return Integer.valueOf(R.drawable.rds_alert_critical);
        }
        if (i2 == 2) {
            return Integer.valueOf(R.drawable.meridian_alert);
        }
        if (i2 != 3) {
            return null;
        }
        return Integer.valueOf(R.drawable.meridian_arrow_up_large);
    }

    public final RDSPillBadge.LabelColor issueTextColorResourceId(Severity severity) {
        Intrinsics.checkNotNullParameter(severity, "severity");
        int i2 = WhenMappings.$EnumSwitchMapping$0[severity.ordinal()];
        if (i2 == 1) {
            return RDSPillBadge.LabelColor.GRAY_O;
        }
        if (i2 == 2) {
            return RDSPillBadge.LabelColor.SQUID_INK;
        }
        if (i2 == 3) {
            return RDSPillBadge.LabelColor.GRAY_O;
        }
        if (i2 != 4) {
            return null;
        }
        return RDSPillBadge.LabelColor.SQUID_INK;
    }
}
