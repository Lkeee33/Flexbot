package com.amazon.apollo.flex.scheduling.graphql.models.fragment;

import a.Z$$ExternalSyntheticOutline0;
import com.amazon.apollo.flex.scheduling.graphql.models.type.TypographyPresentation;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PayDetailRowFragment.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0018\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010JD\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\fJ\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001d\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001e\u0010\fR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b \u0010\u0010¨\u0006!"}, d2 = {"Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/PayDetailRowFragment;", "", "", "payText", "tipsText", "descriptionText", "", "Lcom/amazon/apollo/flex/scheduling/graphql/models/type/TypographyPresentation;", "presentations", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/PayDetailRowFragment;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPayText", "getTipsText", "getDescriptionText", "Ljava/util/List;", "getPresentations", "FlexGraphQL-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PayDetailRowFragment {
    private final String descriptionText;
    private final String payText;
    private final List<TypographyPresentation> presentations;
    private final String tipsText;

    /* JADX WARN: Multi-variable type inference failed */
    public PayDetailRowFragment(String payText, String str, String str2, List<? extends TypographyPresentation> list) {
        Intrinsics.checkNotNullParameter(payText, "payText");
        this.payText = payText;
        this.tipsText = str;
        this.descriptionText = str2;
        this.presentations = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PayDetailRowFragment copy$default(PayDetailRowFragment payDetailRowFragment, String str, String str2, String str3, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = payDetailRowFragment.payText;
        }
        if ((i2 & 2) != 0) {
            str2 = payDetailRowFragment.tipsText;
        }
        if ((i2 & 4) != 0) {
            str3 = payDetailRowFragment.descriptionText;
        }
        if ((i2 & 8) != 0) {
            list = payDetailRowFragment.presentations;
        }
        return payDetailRowFragment.copy(str, str2, str3, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPayText() {
        return this.payText;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTipsText() {
        return this.tipsText;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDescriptionText() {
        return this.descriptionText;
    }

    public final List<TypographyPresentation> component4() {
        return this.presentations;
    }

    public final PayDetailRowFragment copy(String payText, String tipsText, String descriptionText, List<? extends TypographyPresentation> presentations) {
        Intrinsics.checkNotNullParameter(payText, "payText");
        return new PayDetailRowFragment(payText, tipsText, descriptionText, presentations);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PayDetailRowFragment)) {
            return false;
        }
        PayDetailRowFragment payDetailRowFragment = (PayDetailRowFragment) other;
        return Intrinsics.areEqual(this.payText, payDetailRowFragment.payText) && Intrinsics.areEqual(this.tipsText, payDetailRowFragment.tipsText) && Intrinsics.areEqual(this.descriptionText, payDetailRowFragment.descriptionText) && Intrinsics.areEqual(this.presentations, payDetailRowFragment.presentations);
    }

    public final String getDescriptionText() {
        return this.descriptionText;
    }

    public final String getPayText() {
        return this.payText;
    }

    public final List<TypographyPresentation> getPresentations() {
        return this.presentations;
    }

    public final String getTipsText() {
        return this.tipsText;
    }

    public int hashCode() {
        int iHashCode = this.payText.hashCode() * 31;
        String str = this.tipsText;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.descriptionText;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<TypographyPresentation> list = this.presentations;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        String str = this.payText;
        String str2 = this.tipsText;
        return Z$$ExternalSyntheticOutline0.m(this.descriptionText, ", presentations=", CrashDetailKeys.CLOSED_PARENTHESIS, MetricSchema$$ExternalSyntheticOutline2.m("PayDetailRowFragment(payText=", str, ", tipsText=", str2, ", descriptionText="), this.presentations);
    }
}
