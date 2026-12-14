package com.amazon.maps.visual.style.expression;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.reactcommunity.rndatetimepicker.Common;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StyleExpression.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J+\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/amazon/maps/visual/style/expression/StyleExpressionFormatEntry;", "", "text", "Lcom/amazon/maps/visual/style/expression/StyleExpression;", "fontScale", Common.TEXT_COLOR, "Lcom/amazon/maps/visual/style/expression/StyleExpression$LiteralColor;", "<init>", "(Lcom/amazon/maps/visual/style/expression/StyleExpression;Lcom/amazon/maps/visual/style/expression/StyleExpression;Lcom/amazon/maps/visual/style/expression/StyleExpression$LiteralColor;)V", "getText", "()Lcom/amazon/maps/visual/style/expression/StyleExpression;", "getFontScale", "getTextColor", "()Lcom/amazon/maps/visual/style/expression/StyleExpression$LiteralColor;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class StyleExpressionFormatEntry {
    private final StyleExpression fontScale;
    private final StyleExpression text;
    private final StyleExpression.LiteralColor textColor;

    public StyleExpressionFormatEntry(StyleExpression text, StyleExpression styleExpression, StyleExpression.LiteralColor literalColor) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.text = text;
        this.fontScale = styleExpression;
        this.textColor = literalColor;
    }

    public /* synthetic */ StyleExpressionFormatEntry(StyleExpression styleExpression, StyleExpression styleExpression2, StyleExpression.LiteralColor literalColor, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(styleExpression, (i2 & 2) != 0 ? null : styleExpression2, (i2 & 4) != 0 ? null : literalColor);
    }

    public static /* synthetic */ StyleExpressionFormatEntry copy$default(StyleExpressionFormatEntry styleExpressionFormatEntry, StyleExpression styleExpression, StyleExpression styleExpression2, StyleExpression.LiteralColor literalColor, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            styleExpression = styleExpressionFormatEntry.text;
        }
        if ((i2 & 2) != 0) {
            styleExpression2 = styleExpressionFormatEntry.fontScale;
        }
        if ((i2 & 4) != 0) {
            literalColor = styleExpressionFormatEntry.textColor;
        }
        return styleExpressionFormatEntry.copy(styleExpression, styleExpression2, literalColor);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final StyleExpression getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final StyleExpression getFontScale() {
        return this.fontScale;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final StyleExpression.LiteralColor getTextColor() {
        return this.textColor;
    }

    public final StyleExpressionFormatEntry copy(StyleExpression text, StyleExpression fontScale, StyleExpression.LiteralColor textColor) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new StyleExpressionFormatEntry(text, fontScale, textColor);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StyleExpressionFormatEntry)) {
            return false;
        }
        StyleExpressionFormatEntry styleExpressionFormatEntry = (StyleExpressionFormatEntry) other;
        return Intrinsics.areEqual(this.text, styleExpressionFormatEntry.text) && Intrinsics.areEqual(this.fontScale, styleExpressionFormatEntry.fontScale) && Intrinsics.areEqual(this.textColor, styleExpressionFormatEntry.textColor);
    }

    public final StyleExpression getFontScale() {
        return this.fontScale;
    }

    public final StyleExpression getText() {
        return this.text;
    }

    public final StyleExpression.LiteralColor getTextColor() {
        return this.textColor;
    }

    public int hashCode() {
        int iHashCode = this.text.hashCode() * 31;
        StyleExpression styleExpression = this.fontScale;
        int iHashCode2 = (iHashCode + (styleExpression == null ? 0 : styleExpression.hashCode())) * 31;
        StyleExpression.LiteralColor literalColor = this.textColor;
        return iHashCode2 + (literalColor != null ? literalColor.hashCode() : 0);
    }

    public String toString() {
        return "StyleExpressionFormatEntry(text=" + this.text + ", fontScale=" + this.fontScale + ", textColor=" + this.textColor + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
