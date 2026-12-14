package com.withpersona.sdk2.inquiry.network.dto.ui.styling;

import android.os.Parcel;
import android.os.Parcelable;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TextBasedComponentStyle.kt */
/* JADX INFO: loaded from: classes19.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/TextBasedComponentStyle;", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/TextViewStyle;", "Landroid/os/Parcelable;", "network-inquiry_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TextBasedComponentStyle implements TextViewStyle, Parcelable {
    public static final Parcelable.Creator<TextBasedComponentStyle> CREATOR = new Creator();
    public final AttributeStyles$TextBasedFontFamilyStyle fontFamily;
    public final AttributeStyles$TextBasedFontSizeStyle fontSize;
    public final AttributeStyles$TextBasedFontWeightStyle fontWeight;
    public final AttributeStyles$TextBasedJustifyStyle justify;
    public final AttributeStyles$TextBasedLetterSpacingStyle letterSpacing;
    public final AttributeStyles$TextBasedLineHeightStyle lineHeight;
    public final AttributeStyles$TextBasedMarginStyle margin;
    public final AttributeStyles$TextBasedTextColorStyle textColor;
    public final AttributeStyles$TextBasedTextColorStyle textColorHighlight;

    /* JADX INFO: compiled from: TextBasedComponentStyle.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<TextBasedComponentStyle> {
        @Override // android.os.Parcelable.Creator
        public final TextBasedComponentStyle createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new TextBasedComponentStyle(parcel.readInt() == 0 ? null : AttributeStyles$TextBasedMarginStyle.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : AttributeStyles$TextBasedJustifyStyle.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : AttributeStyles$TextBasedFontFamilyStyle.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : AttributeStyles$TextBasedFontSizeStyle.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : AttributeStyles$TextBasedFontWeightStyle.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : AttributeStyles$TextBasedLetterSpacingStyle.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : AttributeStyles$TextBasedLineHeightStyle.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : AttributeStyles$TextBasedTextColorStyle.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? AttributeStyles$TextBasedTextColorStyle.CREATOR.createFromParcel(parcel) : null);
        }

        @Override // android.os.Parcelable.Creator
        public final TextBasedComponentStyle[] newArray(int i2) {
            return new TextBasedComponentStyle[i2];
        }
    }

    public TextBasedComponentStyle(AttributeStyles$TextBasedMarginStyle attributeStyles$TextBasedMarginStyle, AttributeStyles$TextBasedJustifyStyle attributeStyles$TextBasedJustifyStyle, AttributeStyles$TextBasedFontFamilyStyle attributeStyles$TextBasedFontFamilyStyle, AttributeStyles$TextBasedFontSizeStyle attributeStyles$TextBasedFontSizeStyle, AttributeStyles$TextBasedFontWeightStyle attributeStyles$TextBasedFontWeightStyle, AttributeStyles$TextBasedLetterSpacingStyle attributeStyles$TextBasedLetterSpacingStyle, AttributeStyles$TextBasedLineHeightStyle attributeStyles$TextBasedLineHeightStyle, AttributeStyles$TextBasedTextColorStyle attributeStyles$TextBasedTextColorStyle, AttributeStyles$TextBasedTextColorStyle attributeStyles$TextBasedTextColorStyle2) {
        this.margin = attributeStyles$TextBasedMarginStyle;
        this.justify = attributeStyles$TextBasedJustifyStyle;
        this.fontFamily = attributeStyles$TextBasedFontFamilyStyle;
        this.fontSize = attributeStyles$TextBasedFontSizeStyle;
        this.fontWeight = attributeStyles$TextBasedFontWeightStyle;
        this.letterSpacing = attributeStyles$TextBasedLetterSpacingStyle;
        this.lineHeight = attributeStyles$TextBasedLineHeightStyle;
        this.textColor = attributeStyles$TextBasedTextColorStyle;
        this.textColorHighlight = attributeStyles$TextBasedTextColorStyle2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.withpersona.sdk2.inquiry.network.dto.ui.styling.TextViewStyle
    public final String getFontNameValue() {
        StyleElements.FontName fontName;
        AttributeStyles$TextBasedFontFamilyStyle attributeStyles$TextBasedFontFamilyStyle = this.fontFamily;
        if (attributeStyles$TextBasedFontFamilyStyle == null || (fontName = attributeStyles$TextBasedFontFamilyStyle.base) == null) {
            return null;
        }
        return fontName.fontName;
    }

    @Override // com.withpersona.sdk2.inquiry.network.dto.ui.styling.TextViewStyle
    public final Double getFontSizeValue() {
        StyleElements.Measurement measurement;
        StyleElements.Size size;
        AttributeStyles$TextBasedFontSizeStyle attributeStyles$TextBasedFontSizeStyle = this.fontSize;
        if (attributeStyles$TextBasedFontSizeStyle == null || (measurement = attributeStyles$TextBasedFontSizeStyle.base) == null || (size = measurement.base) == null) {
            return null;
        }
        return size.getDp();
    }

    @Override // com.withpersona.sdk2.inquiry.network.dto.ui.styling.TextViewStyle
    public final StyleElements.FontWeight getFontWeightValue() {
        StyleElements.FontWeightContainer fontWeightContainer;
        AttributeStyles$TextBasedFontWeightStyle attributeStyles$TextBasedFontWeightStyle = this.fontWeight;
        if (attributeStyles$TextBasedFontWeightStyle == null || (fontWeightContainer = attributeStyles$TextBasedFontWeightStyle.base) == null) {
            return null;
        }
        return fontWeightContainer.base;
    }

    @Override // com.withpersona.sdk2.inquiry.network.dto.ui.styling.TextViewStyle
    public final StyleElements.PositionType getJustificationValue() {
        StyleElements.Position position;
        AttributeStyles$TextBasedJustifyStyle attributeStyles$TextBasedJustifyStyle = this.justify;
        if (attributeStyles$TextBasedJustifyStyle == null || (position = attributeStyles$TextBasedJustifyStyle.base) == null) {
            return null;
        }
        return position.base;
    }

    @Override // com.withpersona.sdk2.inquiry.network.dto.ui.styling.TextViewStyle
    public final Double getLetterSpacingValue() {
        StyleElements.Measurement measurement;
        StyleElements.Size size;
        AttributeStyles$TextBasedLetterSpacingStyle attributeStyles$TextBasedLetterSpacingStyle = this.letterSpacing;
        if (attributeStyles$TextBasedLetterSpacingStyle == null || (measurement = attributeStyles$TextBasedLetterSpacingStyle.base) == null || (size = measurement.base) == null) {
            return null;
        }
        return size.getDp();
    }

    @Override // com.withpersona.sdk2.inquiry.network.dto.ui.styling.TextViewStyle
    public final Double getLineHeightValue() {
        StyleElements.Measurement measurement;
        StyleElements.Size size;
        AttributeStyles$TextBasedLineHeightStyle attributeStyles$TextBasedLineHeightStyle = this.lineHeight;
        if (attributeStyles$TextBasedLineHeightStyle == null || (measurement = attributeStyles$TextBasedLineHeightStyle.base) == null || (size = measurement.base) == null) {
            return null;
        }
        return size.getDp();
    }

    @Override // com.withpersona.sdk2.inquiry.network.dto.ui.styling.TextViewStyle
    public final StyleElements.SizeSet getMarginValue() {
        StyleElements.MeasurementSet measurementSet;
        AttributeStyles$TextBasedMarginStyle attributeStyles$TextBasedMarginStyle = this.margin;
        if (attributeStyles$TextBasedMarginStyle == null || (measurementSet = attributeStyles$TextBasedMarginStyle.base) == null) {
            return null;
        }
        return measurementSet.base;
    }

    @Override // com.withpersona.sdk2.inquiry.network.dto.ui.styling.TextViewStyle
    public final Integer getTextColorHighlightValue() {
        StyleElements.SimpleElementColor simpleElementColor;
        StyleElements.SimpleElementColorValue simpleElementColorValue;
        AttributeStyles$TextBasedTextColorStyle attributeStyles$TextBasedTextColorStyle = this.textColorHighlight;
        if (attributeStyles$TextBasedTextColorStyle == null || (simpleElementColor = attributeStyles$TextBasedTextColorStyle.base) == null || (simpleElementColorValue = simpleElementColor.base) == null) {
            return null;
        }
        return simpleElementColorValue.value;
    }

    @Override // com.withpersona.sdk2.inquiry.network.dto.ui.styling.TextViewStyle
    public final Integer getTextColorValue() {
        StyleElements.SimpleElementColor simpleElementColor;
        StyleElements.SimpleElementColorValue simpleElementColorValue;
        AttributeStyles$TextBasedTextColorStyle attributeStyles$TextBasedTextColorStyle = this.textColor;
        if (attributeStyles$TextBasedTextColorStyle == null || (simpleElementColor = attributeStyles$TextBasedTextColorStyle.base) == null || (simpleElementColorValue = simpleElementColor.base) == null) {
            return null;
        }
        return simpleElementColorValue.value;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        AttributeStyles$TextBasedMarginStyle attributeStyles$TextBasedMarginStyle = this.margin;
        if (attributeStyles$TextBasedMarginStyle == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            attributeStyles$TextBasedMarginStyle.writeToParcel(dest, i2);
        }
        AttributeStyles$TextBasedJustifyStyle attributeStyles$TextBasedJustifyStyle = this.justify;
        if (attributeStyles$TextBasedJustifyStyle == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            attributeStyles$TextBasedJustifyStyle.writeToParcel(dest, i2);
        }
        AttributeStyles$TextBasedFontFamilyStyle attributeStyles$TextBasedFontFamilyStyle = this.fontFamily;
        if (attributeStyles$TextBasedFontFamilyStyle == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            attributeStyles$TextBasedFontFamilyStyle.writeToParcel(dest, i2);
        }
        AttributeStyles$TextBasedFontSizeStyle attributeStyles$TextBasedFontSizeStyle = this.fontSize;
        if (attributeStyles$TextBasedFontSizeStyle == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            attributeStyles$TextBasedFontSizeStyle.writeToParcel(dest, i2);
        }
        AttributeStyles$TextBasedFontWeightStyle attributeStyles$TextBasedFontWeightStyle = this.fontWeight;
        if (attributeStyles$TextBasedFontWeightStyle == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            attributeStyles$TextBasedFontWeightStyle.writeToParcel(dest, i2);
        }
        AttributeStyles$TextBasedLetterSpacingStyle attributeStyles$TextBasedLetterSpacingStyle = this.letterSpacing;
        if (attributeStyles$TextBasedLetterSpacingStyle == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            attributeStyles$TextBasedLetterSpacingStyle.writeToParcel(dest, i2);
        }
        AttributeStyles$TextBasedLineHeightStyle attributeStyles$TextBasedLineHeightStyle = this.lineHeight;
        if (attributeStyles$TextBasedLineHeightStyle == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            attributeStyles$TextBasedLineHeightStyle.writeToParcel(dest, i2);
        }
        AttributeStyles$TextBasedTextColorStyle attributeStyles$TextBasedTextColorStyle = this.textColor;
        if (attributeStyles$TextBasedTextColorStyle == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            attributeStyles$TextBasedTextColorStyle.writeToParcel(dest, i2);
        }
        AttributeStyles$TextBasedTextColorStyle attributeStyles$TextBasedTextColorStyle2 = this.textColorHighlight;
        if (attributeStyles$TextBasedTextColorStyle2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            attributeStyles$TextBasedTextColorStyle2.writeToParcel(dest, i2);
        }
    }
}
