package com.amazon.flex.scheduling.vegas.models;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.scheduling.vegas.presentation.views.MeridianTypographyStyle;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VegasModels.kt */
/* JADX INFO: loaded from: classes24.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/amazon/flex/scheduling/vegas/models/BackgroundTextRow;", "Lcom/amazon/flex/scheduling/vegas/models/ContainerView;", "labelText", "", "typeStyle", "Lcom/amazon/flex/scheduling/vegas/presentation/views/MeridianTypographyStyle;", "<init>", "(Ljava/lang/String;Lcom/amazon/flex/scheduling/vegas/presentation/views/MeridianTypographyStyle;)V", "getLabelText", "()Ljava/lang/String;", "setLabelText", "(Ljava/lang/String;)V", "getTypeStyle", "()Lcom/amazon/flex/scheduling/vegas/presentation/views/MeridianTypographyStyle;", "setTypeStyle", "(Lcom/amazon/flex/scheduling/vegas/presentation/views/MeridianTypographyStyle;)V", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BackgroundTextRow implements ContainerView {
    public static final int $stable = 8;
    private String labelText;
    private MeridianTypographyStyle typeStyle;

    /* JADX WARN: Multi-variable type inference failed */
    public BackgroundTextRow() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public BackgroundTextRow(String str, MeridianTypographyStyle meridianTypographyStyle) {
        this.labelText = str;
        this.typeStyle = meridianTypographyStyle;
    }

    public /* synthetic */ BackgroundTextRow(String str, MeridianTypographyStyle meridianTypographyStyle, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : meridianTypographyStyle);
    }

    public static /* synthetic */ BackgroundTextRow copy$default(BackgroundTextRow backgroundTextRow, String str, MeridianTypographyStyle meridianTypographyStyle, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = backgroundTextRow.labelText;
        }
        if ((i2 & 2) != 0) {
            meridianTypographyStyle = backgroundTextRow.typeStyle;
        }
        return backgroundTextRow.copy(str, meridianTypographyStyle);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLabelText() {
        return this.labelText;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MeridianTypographyStyle getTypeStyle() {
        return this.typeStyle;
    }

    public final BackgroundTextRow copy(String labelText, MeridianTypographyStyle typeStyle) {
        return new BackgroundTextRow(labelText, typeStyle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BackgroundTextRow)) {
            return false;
        }
        BackgroundTextRow backgroundTextRow = (BackgroundTextRow) other;
        return Intrinsics.areEqual(this.labelText, backgroundTextRow.labelText) && this.typeStyle == backgroundTextRow.typeStyle;
    }

    public final String getLabelText() {
        return this.labelText;
    }

    public final MeridianTypographyStyle getTypeStyle() {
        return this.typeStyle;
    }

    public int hashCode() {
        String str = this.labelText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        MeridianTypographyStyle meridianTypographyStyle = this.typeStyle;
        return iHashCode + (meridianTypographyStyle != null ? meridianTypographyStyle.hashCode() : 0);
    }

    public final void setLabelText(String str) {
        this.labelText = str;
    }

    public final void setTypeStyle(MeridianTypographyStyle meridianTypographyStyle) {
        this.typeStyle = meridianTypographyStyle;
    }

    public String toString() {
        return "BackgroundTextRow(labelText=" + this.labelText + ", typeStyle=" + this.typeStyle + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
