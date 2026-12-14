package com.amazon.rabbit.android.onroad.core.wayfinding;

import a.L$$ExternalSyntheticOutline0;
import android.content.Context;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.onroad.core.R;
import com.amazon.rabbitjj.locationProvider.LocationFusionMetricConstants;
import com.amazon.rds.alert.RDSAlertType;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WayfindingToastData.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÂ\u0003J\u0019\u0010\u0014\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0004HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\fX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/wayfinding/GroupingChangedToastData;", "Lcom/amazon/rabbit/android/onroad/core/wayfinding/WayfindingToastData;", LocationFusionMetricConstants.KEY_SUBSTOP_IDS, "", "", "<init>", "(Ljava/util/Set;)V", "type", "Lcom/amazon/rds/alert/RDSAlertType;", "getType", "()Lcom/amazon/rds/alert/RDSAlertType;", "autoDismiss", "", "getAutoDismiss", "()Z", "getTitle", "context", "Landroid/content/Context;", "getMessage", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GroupingChangedToastData implements WayfindingToastData {
    private final boolean autoDismiss;
    private final Set<String> substopIds;
    private final RDSAlertType type;

    public GroupingChangedToastData(Set<String> substopIds) {
        Intrinsics.checkNotNullParameter(substopIds, "substopIds");
        this.substopIds = substopIds;
        this.type = RDSAlertType.Success;
        this.autoDismiss = true;
    }

    private final Set<String> component1() {
        return this.substopIds;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GroupingChangedToastData copy$default(GroupingChangedToastData groupingChangedToastData, Set set, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            set = groupingChangedToastData.substopIds;
        }
        return groupingChangedToastData.copy(set);
    }

    public final GroupingChangedToastData copy(Set<String> substopIds) {
        Intrinsics.checkNotNullParameter(substopIds, "substopIds");
        return new GroupingChangedToastData(substopIds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof GroupingChangedToastData) && Intrinsics.areEqual(this.substopIds, ((GroupingChangedToastData) other).substopIds);
    }

    @Override // com.amazon.rabbit.android.onroad.core.wayfinding.WayfindingToastData
    public boolean getAutoDismiss() {
        return this.autoDismiss;
    }

    @Override // com.amazon.rabbit.android.onroad.core.wayfinding.WayfindingToastData
    public String getMessage(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    @Override // com.amazon.rabbit.android.onroad.core.wayfinding.WayfindingToastData
    public /* bridge */ Integer getThumbnail() {
        return super.getThumbnail();
    }

    @Override // com.amazon.rabbit.android.onroad.core.wayfinding.WayfindingToastData
    public String getTitle(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getResources().getQuantityString(R.plurals.toast_current_stop_count, this.substopIds.size(), Integer.valueOf(this.substopIds.size()));
    }

    @Override // com.amazon.rabbit.android.onroad.core.wayfinding.WayfindingToastData
    public RDSAlertType getType() {
        return this.type;
    }

    public int hashCode() {
        return this.substopIds.hashCode();
    }

    public String toString() {
        return L$$ExternalSyntheticOutline0.m("GroupingChangedToastData(substopIds=", CrashDetailKeys.CLOSED_PARENTHESIS, this.substopIds);
    }
}
