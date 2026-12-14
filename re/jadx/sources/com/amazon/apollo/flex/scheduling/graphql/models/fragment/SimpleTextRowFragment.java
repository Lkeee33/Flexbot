package com.amazon.apollo.flex.scheduling.graphql.models.fragment;

import com.amazon.apollo.flex.scheduling.graphql.models.type.MeridianTypographyStyle;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SimpleTextRowFragment.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/SimpleTextRowFragment;", "", "", "labelText", "Lcom/amazon/apollo/flex/scheduling/graphql/models/type/MeridianTypographyStyle;", "typeStyle", "<init>", "(Ljava/lang/String;Lcom/amazon/apollo/flex/scheduling/graphql/models/type/MeridianTypographyStyle;)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/amazon/apollo/flex/scheduling/graphql/models/type/MeridianTypographyStyle;", "copy", "(Ljava/lang/String;Lcom/amazon/apollo/flex/scheduling/graphql/models/type/MeridianTypographyStyle;)Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/SimpleTextRowFragment;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getLabelText", "Lcom/amazon/apollo/flex/scheduling/graphql/models/type/MeridianTypographyStyle;", "getTypeStyle", "FlexGraphQL-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SimpleTextRowFragment {
    private final String labelText;
    private final MeridianTypographyStyle typeStyle;

    public SimpleTextRowFragment(String labelText, MeridianTypographyStyle meridianTypographyStyle) {
        Intrinsics.checkNotNullParameter(labelText, "labelText");
        this.labelText = labelText;
        this.typeStyle = meridianTypographyStyle;
    }

    public static /* synthetic */ SimpleTextRowFragment copy$default(SimpleTextRowFragment simpleTextRowFragment, String str, MeridianTypographyStyle meridianTypographyStyle, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = simpleTextRowFragment.labelText;
        }
        if ((i2 & 2) != 0) {
            meridianTypographyStyle = simpleTextRowFragment.typeStyle;
        }
        return simpleTextRowFragment.copy(str, meridianTypographyStyle);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLabelText() {
        return this.labelText;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MeridianTypographyStyle getTypeStyle() {
        return this.typeStyle;
    }

    public final SimpleTextRowFragment copy(String labelText, MeridianTypographyStyle typeStyle) {
        Intrinsics.checkNotNullParameter(labelText, "labelText");
        return new SimpleTextRowFragment(labelText, typeStyle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SimpleTextRowFragment)) {
            return false;
        }
        SimpleTextRowFragment simpleTextRowFragment = (SimpleTextRowFragment) other;
        return Intrinsics.areEqual(this.labelText, simpleTextRowFragment.labelText) && this.typeStyle == simpleTextRowFragment.typeStyle;
    }

    public final String getLabelText() {
        return this.labelText;
    }

    public final MeridianTypographyStyle getTypeStyle() {
        return this.typeStyle;
    }

    public int hashCode() {
        int iHashCode = this.labelText.hashCode() * 31;
        MeridianTypographyStyle meridianTypographyStyle = this.typeStyle;
        return iHashCode + (meridianTypographyStyle == null ? 0 : meridianTypographyStyle.hashCode());
    }

    public String toString() {
        return "SimpleTextRowFragment(labelText=" + this.labelText + ", typeStyle=" + this.typeStyle + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
