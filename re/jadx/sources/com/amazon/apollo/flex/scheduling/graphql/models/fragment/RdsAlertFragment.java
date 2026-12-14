package com.amazon.apollo.flex.scheduling.graphql.models.fragment;

import androidx.compose.animation.AnimatedContentKt$$ExternalSyntheticOutline0;
import com.amazon.apollo.flex.scheduling.graphql.models.type.RDSAlertSize;
import com.amazon.apollo.flex.scheduling.graphql.models.type.RDSAlertType;
import com.amazon.client.metrics.thirdparty.configuration.MetricsConfigurationConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RdsAlertFragment.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J:\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0011J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010\u000fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b\"\u0010\u0011R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010#\u001a\u0004\b$\u0010\u0013¨\u0006%"}, d2 = {"Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/RdsAlertFragment;", "", "Lcom/amazon/apollo/flex/scheduling/graphql/models/type/RDSAlertType;", "type", "Lcom/amazon/apollo/flex/scheduling/graphql/models/type/RDSAlertSize;", MetricsConfigurationConstants.SIZE_KEY, "", "message", "", "dismissible", "<init>", "(Lcom/amazon/apollo/flex/scheduling/graphql/models/type/RDSAlertType;Lcom/amazon/apollo/flex/scheduling/graphql/models/type/RDSAlertSize;Ljava/lang/String;Z)V", "component1", "()Lcom/amazon/apollo/flex/scheduling/graphql/models/type/RDSAlertType;", "component2", "()Lcom/amazon/apollo/flex/scheduling/graphql/models/type/RDSAlertSize;", "component3", "()Ljava/lang/String;", "component4", "()Z", "copy", "(Lcom/amazon/apollo/flex/scheduling/graphql/models/type/RDSAlertType;Lcom/amazon/apollo/flex/scheduling/graphql/models/type/RDSAlertSize;Ljava/lang/String;Z)Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/RdsAlertFragment;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/amazon/apollo/flex/scheduling/graphql/models/type/RDSAlertType;", "getType", "Lcom/amazon/apollo/flex/scheduling/graphql/models/type/RDSAlertSize;", "getSize", "Ljava/lang/String;", "getMessage", "Z", "getDismissible", "FlexGraphQL-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RdsAlertFragment {
    private final boolean dismissible;
    private final String message;
    private final RDSAlertSize size;
    private final RDSAlertType type;

    public RdsAlertFragment(RDSAlertType type, RDSAlertSize size, String str, boolean z2) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(size, "size");
        this.type = type;
        this.size = size;
        this.message = str;
        this.dismissible = z2;
    }

    public static /* synthetic */ RdsAlertFragment copy$default(RdsAlertFragment rdsAlertFragment, RDSAlertType rDSAlertType, RDSAlertSize rDSAlertSize, String str, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            rDSAlertType = rdsAlertFragment.type;
        }
        if ((i2 & 2) != 0) {
            rDSAlertSize = rdsAlertFragment.size;
        }
        if ((i2 & 4) != 0) {
            str = rdsAlertFragment.message;
        }
        if ((i2 & 8) != 0) {
            z2 = rdsAlertFragment.dismissible;
        }
        return rdsAlertFragment.copy(rDSAlertType, rDSAlertSize, str, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final RDSAlertType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final RDSAlertSize getSize() {
        return this.size;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getDismissible() {
        return this.dismissible;
    }

    public final RdsAlertFragment copy(RDSAlertType type, RDSAlertSize size, String message, boolean dismissible) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(size, "size");
        return new RdsAlertFragment(type, size, message, dismissible);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RdsAlertFragment)) {
            return false;
        }
        RdsAlertFragment rdsAlertFragment = (RdsAlertFragment) other;
        return this.type == rdsAlertFragment.type && this.size == rdsAlertFragment.size && Intrinsics.areEqual(this.message, rdsAlertFragment.message) && this.dismissible == rdsAlertFragment.dismissible;
    }

    public final boolean getDismissible() {
        return this.dismissible;
    }

    public final String getMessage() {
        return this.message;
    }

    public final RDSAlertSize getSize() {
        return this.size;
    }

    public final RDSAlertType getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = (this.size.hashCode() + (this.type.hashCode() * 31)) * 31;
        String str = this.message;
        return Boolean.hashCode(this.dismissible) + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public String toString() {
        RDSAlertType rDSAlertType = this.type;
        RDSAlertSize rDSAlertSize = this.size;
        String str = this.message;
        boolean z2 = this.dismissible;
        StringBuilder sb = new StringBuilder("RdsAlertFragment(type=");
        sb.append(rDSAlertType);
        sb.append(", size=");
        sb.append(rDSAlertSize);
        sb.append(", message=");
        return AnimatedContentKt$$ExternalSyntheticOutline0.m(str, ", dismissible=", CrashDetailKeys.CLOSED_PARENTHESIS, sb, z2);
    }
}
