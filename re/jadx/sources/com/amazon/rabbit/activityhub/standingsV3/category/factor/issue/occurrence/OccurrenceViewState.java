package com.amazon.rabbit.activityhub.standingsV3.category.factor.issue.occurrence;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.accesspointdx.common.constants.MetricsConstants;
import com.amazon.rabbit.activityhub.R;
import com.amazon.rabbit.activityhub.standingsV3.model.Severity;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.lapin.presentation.view.ViewUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OccurrenceViewState.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u0011\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0012\u001a\u00020\u0013¢\u0006\u0002\u0010\u0014J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\rHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcom/amazon/rabbit/activityhub/standingsV3/category/factor/issue/occurrence/OccurrenceViewState;", "", "severity", "Lcom/amazon/rabbit/activityhub/standingsV3/model/Severity;", MetricsConstants.DESCRIPTION, "", "<init>", "(Lcom/amazon/rabbit/activityhub/standingsV3/model/Severity;Ljava/lang/String;)V", "getSeverity", "()Lcom/amazon/rabbit/activityhub/standingsV3/model/Severity;", "getDescription", "()Ljava/lang/String;", "iconDrawableResourceId", "", "getIconDrawableResourceId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getOccurrenceTextColorResourceId", "context", "Landroid/content/Context;", "(Landroid/content/Context;)Ljava/lang/Integer;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class OccurrenceViewState {
    public static final int $stable = 0;
    private final String description;
    private final Integer iconDrawableResourceId;
    private final Severity severity;

    /* JADX INFO: compiled from: OccurrenceViewState.kt */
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
                iArr[Severity.PAST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Severity.IMPROVING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public OccurrenceViewState(Severity severity, String description) {
        Intrinsics.checkNotNullParameter(severity, "severity");
        Intrinsics.checkNotNullParameter(description, "description");
        this.severity = severity;
        this.description = description;
        int i2 = WhenMappings.$EnumSwitchMapping$0[severity.ordinal()];
        this.iconDrawableResourceId = i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? null : Integer.valueOf(R.drawable.alert_notice) : Integer.valueOf(R.drawable.alert_disabled) : Integer.valueOf(R.drawable.alert_attention) : Integer.valueOf(R.drawable.alert_critical);
    }

    public static /* synthetic */ OccurrenceViewState copy$default(OccurrenceViewState occurrenceViewState, Severity severity, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            severity = occurrenceViewState.severity;
        }
        if ((i2 & 2) != 0) {
            str = occurrenceViewState.description;
        }
        return occurrenceViewState.copy(severity, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Severity getSeverity() {
        return this.severity;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    public final OccurrenceViewState copy(Severity severity, String description) {
        Intrinsics.checkNotNullParameter(severity, "severity");
        Intrinsics.checkNotNullParameter(description, "description");
        return new OccurrenceViewState(severity, description);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OccurrenceViewState)) {
            return false;
        }
        OccurrenceViewState occurrenceViewState = (OccurrenceViewState) other;
        return this.severity == occurrenceViewState.severity && Intrinsics.areEqual(this.description, occurrenceViewState.description);
    }

    public final String getDescription() {
        return this.description;
    }

    public final Integer getIconDrawableResourceId() {
        return this.iconDrawableResourceId;
    }

    public final Integer getOccurrenceTextColorResourceId(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (WhenMappings.$EnumSwitchMapping$0[this.severity.ordinal()] == 1) {
            return Integer.valueOf(ViewUtils.INSTANCE.resolveAttribute(context, R.attr.meridianThemeForegroundPrimaryError).resourceId);
        }
        return null;
    }

    public final Severity getSeverity() {
        return this.severity;
    }

    public int hashCode() {
        return this.description.hashCode() + (this.severity.hashCode() * 31);
    }

    public String toString() {
        return "OccurrenceViewState(severity=" + this.severity + ", description=" + this.description + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
