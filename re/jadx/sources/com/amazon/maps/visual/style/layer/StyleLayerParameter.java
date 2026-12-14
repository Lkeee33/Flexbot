package com.amazon.maps.visual.style.layer;

import android.graphics.Color;
import androidx.annotation.ColorInt;
import androidx.exifinterface.media.ExifInterface;
import com.amazon.maps.visual.style.expression.StyleExpressionParameter;
import com.amazon.rabbit.android.securedelivery.getgarageopenmode.GetGarageOpenModeTaskKt;
import com.facebook.react.uimanager.ViewProps;
import com.honeywell.aidc.BarcodeReader;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StyleLayerParameter.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\bÆ\u0002\u0018\u00002\u00020\u0001:\u0015\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001dB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0001\u0010\u0007\u001a\u00020\u0006J\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b¨\u0006\u001e"}, d2 = {"Lcom/amazon/maps/visual/style/layer/StyleLayerParameter;", "", "<init>", "()V", "color", "Lcom/amazon/maps/visual/style/expression/StyleExpressionParameter;", "", "value", "", "StyleLayerParameterEnum", "Visibility", "TextAnchor", "IconAnchor", "LineJoin", "LineCap", "SymbolPlacement", "TextTransform", "IconTranslateAnchor", "TextTranslateAnchor", "CircleTranslateAnchor", "FillTranslateAnchor", "SymbolZOrder", "IconTextFit", "IconRotationAlignment", "IconPitchAlignment", "TextPitchAlignment", "TextRotationAlignment", "CirclePitchScale", "CirclePitchAlignment", "RasterResampling", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class StyleLayerParameter {
    public static final StyleLayerParameter INSTANCE = new StyleLayerParameter();

    /* JADX INFO: compiled from: StyleLayerParameter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/maps/visual/style/layer/StyleLayerParameter$CirclePitchAlignment;", "Lcom/amazon/maps/visual/style/layer/StyleLayerParameter$StyleLayerParameterEnum;", "", "stringValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getStringValue", "()Ljava/lang/String;", "MAP", "VIEWPORT", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum CirclePitchAlignment implements StyleLayerParameterEnum {
        MAP("map"),
        VIEWPORT("viewport");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String stringValue;

        CirclePitchAlignment(String str) {
            this.stringValue = str;
        }

        public static EnumEntries<CirclePitchAlignment> getEntries() {
            return $ENTRIES;
        }

        @Override // com.amazon.maps.visual.style.layer.StyleLayerParameter.StyleLayerParameterEnum
        public /* bridge */ <T> StyleExpressionParameter<T> getAsLayerParameter() {
            return super.getAsLayerParameter();
        }

        @Override // com.amazon.maps.visual.style.layer.StyleLayerParameter.StyleLayerParameterEnum
        public String getStringValue() {
            return this.stringValue;
        }
    }

    /* JADX INFO: compiled from: StyleLayerParameter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/maps/visual/style/layer/StyleLayerParameter$CirclePitchScale;", "Lcom/amazon/maps/visual/style/layer/StyleLayerParameter$StyleLayerParameterEnum;", "", "stringValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getStringValue", "()Ljava/lang/String;", "MAP", "VIEWPORT", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum CirclePitchScale implements StyleLayerParameterEnum {
        MAP("map"),
        VIEWPORT("viewport");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String stringValue;

        CirclePitchScale(String str) {
            this.stringValue = str;
        }

        public static EnumEntries<CirclePitchScale> getEntries() {
            return $ENTRIES;
        }

        @Override // com.amazon.maps.visual.style.layer.StyleLayerParameter.StyleLayerParameterEnum
        public /* bridge */ <T> StyleExpressionParameter<T> getAsLayerParameter() {
            return super.getAsLayerParameter();
        }

        @Override // com.amazon.maps.visual.style.layer.StyleLayerParameter.StyleLayerParameterEnum
        public String getStringValue() {
            return this.stringValue;
        }
    }

    /* JADX INFO: compiled from: StyleLayerParameter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/maps/visual/style/layer/StyleLayerParameter$CircleTranslateAnchor;", "Lcom/amazon/maps/visual/style/layer/StyleLayerParameter$StyleLayerParameterEnum;", "", "stringValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getStringValue", "()Ljava/lang/String;", "MAP", "VIEWPORT", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum CircleTranslateAnchor implements StyleLayerParameterEnum {
        MAP("map"),
        VIEWPORT("viewport");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String stringValue;

        CircleTranslateAnchor(String str) {
            this.stringValue = str;
        }

        public static EnumEntries<CircleTranslateAnchor> getEntries() {
            return $ENTRIES;
        }

        @Override // com.amazon.maps.visual.style.layer.StyleLayerParameter.StyleLayerParameterEnum
        public /* bridge */ <T> StyleExpressionParameter<T> getAsLayerParameter() {
            return super.getAsLayerParameter();
        }

        @Override // com.amazon.maps.visual.style.layer.StyleLayerParameter.StyleLayerParameterEnum
        public String getStringValue() {
            return this.stringValue;
        }
    }

    /* JADX INFO: compiled from: StyleLayerParameter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/maps/visual/style/layer/StyleLayerParameter$FillTranslateAnchor;", "Lcom/amazon/maps/visual/style/layer/StyleLayerParameter$StyleLayerParameterEnum;", "", "stringValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getStringValue", "()Ljava/lang/String;", "MAP", "VIEWPORT", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum FillTranslateAnchor implements StyleLayerParameterEnum {
        MAP("map"),
        VIEWPORT("viewport");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String stringValue;

        FillTranslateAnchor(String str) {
            this.stringValue = str;
        }

        public static EnumEntries<FillTranslateAnchor> getEntries() {
            return $ENTRIES;
        }

        @Override // com.amazon.maps.visual.style.layer.StyleLayerParameter.StyleLayerParameterEnum
        public /* bridge */ <T> StyleExpressionParameter<T> getAsLayerParameter() {
            return super.getAsLayerParameter();
        }

        @Override // com.amazon.maps.visual.style.layer.StyleLayerParameter.StyleLayerParameterEnum
        public String getStringValue() {
            return this.stringValue;
        }
    }

    /* JADX INFO: compiled from: StyleLayerParameter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/amazon/maps/visual/style/layer/StyleLayerParameter$IconAnchor;", "Lcom/amazon/maps/visual/style/layer/StyleLayerParameter$StyleLayerParameterEnum;", "", "stringValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getStringValue", "()Ljava/lang/String;", "CENTER", "LEFT", "RIGHT", "TOP", "BOTTOM", "TOP_LEFT", "TOP_RIGHT", "BOTTOM_LEFT", "BOTTOM_RIGHT", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum IconAnchor implements StyleLayerParameterEnum {
        CENTER(BarcodeReader.IMAGER_SAMPLE_METHOD_CENTER),
        LEFT(ViewProps.LEFT),
        RIGHT(ViewProps.RIGHT),
        TOP(ViewProps.TOP),
        BOTTOM(ViewProps.BOTTOM),
        TOP_LEFT("top-left"),
        TOP_RIGHT("top-right"),
        BOTTOM_LEFT("bottom-left"),
        BOTTOM_RIGHT("bottom-right");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String stringValue;

        IconAnchor(String str) {
            this.stringValue = str;
        }

        public static EnumEntries<IconAnchor> getEntries() {
            return $ENTRIES;
        }

        @Override // com.amazon.maps.visual.style.layer.StyleLayerParameter.StyleLayerParameterEnum
        public /* bridge */ <T> StyleExpressionParameter<T> getAsLayerParameter() {
            return super.getAsLayerParameter();
        }

        @Override // com.amazon.maps.visual.style.layer.StyleLayerParameter.StyleLayerParameterEnum
        public String getStringValue() {
            return this.stringValue;
        }
    }

    /* JADX INFO: compiled from: StyleLayerParameter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/maps/visual/style/layer/StyleLayerParameter$IconPitchAlignment;", "Lcom/amazon/maps/visual/style/layer/StyleLayerParameter$StyleLayerParameterEnum;", "", "stringValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getStringValue", "()Ljava/lang/String;", "MAP", "VIEWPORT", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum IconPitchAlignment implements StyleLayerParameterEnum {
        MAP("map"),
        VIEWPORT("viewport");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String stringValue;

        IconPitchAlignment(String str) {
            this.stringValue = str;
        }

        public static EnumEntries<IconPitchAlignment> getEntries() {
            return $ENTRIES;
        }

        @Override // com.amazon.maps.visual.style.layer.StyleLayerParameter.StyleLayerParameterEnum
        public /* bridge */ <T> StyleExpressionParameter<T> getAsLayerParameter() {
            return super.getAsLayerParameter();
        }

        @Override // com.amazon.maps.visual.style.layer.StyleLayerParameter.StyleLayerParameterEnum
        public String getStringValue() {
            return this.stringValue;
        }
    }

    /* JADX INFO: compiled from: StyleLayerParameter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/maps/visual/style/layer/StyleLayerParameter$IconRotationAlignment;", "Lcom/amazon/maps/visual/style/layer/StyleLayerParameter$StyleLayerParameterEnum;", "", "stringValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getStringValue", "()Ljava/lang/String;", "MAP", "VIEWPORT", GetGarageOpenModeTaskKt.OPEN_MODE_AUTO, "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum IconRotationAlignment implements StyleLayerParameterEnum {
        MAP("map"),
        VIEWPORT("viewport"),
        AUTO("auto");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String stringValue;

        IconRotationAlignment(String str) {
            this.stringValue = str;
        }

        public static EnumEntries<IconRotationAlignment> getEntries() {
            return $ENTRIES;
        }

        @Override // com.amazon.maps.visual.style.layer.StyleLayerParameter.StyleLayerParameterEnum
        public /* bridge */ <T> StyleExpressionParameter<T> getAsLayerParameter() {
            return super.getAsLayerParameter();
        }

        @Override // com.amazon.maps.visual.style.layer.StyleLayerParameter.StyleLayerParameterEnum
        public String getStringValue() {
            return this.stringValue;
        }
    }

    /* JADX INFO: compiled from: StyleLayerParameter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/amazon/maps/visual/style/layer/StyleLayerParameter$IconTextFit;", "Lcom/amazon/maps/visual/style/layer/StyleLayerParameter$StyleLayerParameterEnum;", "", "stringValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getStringValue", "()Ljava/lang/String;", "NONE", "BOTH", "WIDTH", "HEIGHT", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum IconTextFit implements StyleLayerParameterEnum {
        NONE("none"),
        BOTH("both"),
        WIDTH("width"),
        HEIGHT("height");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String stringValue;

        IconTextFit(String str) {
            this.stringValue = str;
        }

        public static EnumEntries<IconTextFit> getEntries() {
            return $ENTRIES;
        }

        @Override // com.amazon.maps.visual.style.layer.StyleLayerParameter.StyleLayerParameterEnum
        public /* bridge */ <T> StyleExpressionParameter<T> getAsLayerParameter() {
            return super.getAsLayerParameter();
        }

        @Override // com.amazon.maps.visual.style.layer.StyleLayerParameter.StyleLayerParameterEnum
        public String getStringValue() {
            return this.stringValue;
        }
    }

    /* JADX INFO: compiled from: StyleLayerParameter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/maps/visual/style/layer/StyleLayerParameter$IconTranslateAnchor;", "Lcom/amazon/maps/visual/style/layer/StyleLayerParameter$StyleLayerParameterEnum;", "", "stringValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getStringValue", "()Ljava/lang/String;", "MAP", "VIEWPORT", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum IconTranslateAnchor implements StyleLayerParameterEnum {
        MAP("map"),
        VIEWPORT("viewport");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String stringValue;

        IconTranslateAnchor(String str) {
            this.stringValue = str;
        }

        public static EnumEntries<IconTranslateAnchor> getEntries() {
            return $ENTRIES;
        }

        @Override // com.amazon.maps.visual.style.layer.StyleLayerParameter.StyleLayerParameterEnum
        public /* bridge */ <T> StyleExpressionParameter<T> getAsLayerParameter() {
            return super.getAsLayerParameter();
        }

        @Override // com.amazon.maps.visual.style.layer.StyleLayerParameter.StyleLayerParameterEnum
        public String getStringValue() {
            return this.stringValue;
        }
    }

    /* JADX INFO: compiled from: StyleLayerParameter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/maps/visual/style/layer/StyleLayerParameter$LineCap;", "Lcom/amazon/maps/visual/style/layer/StyleLayerParameter$StyleLayerParameterEnum;", "", "stringValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getStringValue", "()Ljava/lang/String;", "BUTT", "ROUND", "SQUARE", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum LineCap implements StyleLayerParameterEnum {
        BUTT("butt"),
        ROUND("round"),
        SQUARE("square");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String stringValue;

        LineCap(String str) {
            this.stringValue = str;
        }

        public static EnumEntries<LineCap> getEntries() {
            return $ENTRIES;
        }

        @Override // com.amazon.maps.visual.style.layer.StyleLayerParameter.StyleLayerParameterEnum
        public /* bridge */ <T> StyleExpressionParameter<T> getAsLayerParameter() {
            return super.getAsLayerParameter();
        }

        @Override // com.amazon.maps.visual.style.layer.StyleLayerParameter.StyleLayerParameterEnum
        public String getStringValue() {
            return this.stringValue;
        }
    }

    /* JADX INFO: compiled from: StyleLayerParameter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/maps/visual/style/layer/StyleLayerParameter$LineJoin;", "Lcom/amazon/maps/visual/style/layer/StyleLayerParameter$StyleLayerParameterEnum;", "", "stringValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getStringValue", "()Ljava/lang/String;", "BEVEL", "ROUND", "MITER", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum LineJoin implements StyleLayerParameterEnum {
        BEVEL("bevel"),
        ROUND("round"),
        MITER("miter");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String stringValue;

        LineJoin(String str) {
            this.stringValue = str;
        }

        public static EnumEntries<LineJoin> getEntries() {
            return $ENTRIES;
        }

        @Override // com.amazon.maps.visual.style.layer.StyleLayerParameter.StyleLayerParameterEnum
        public /* bridge */ <T> StyleExpressionParameter<T> getAsLayerParameter() {
            return super.getAsLayerParameter();
        }

        @Override // com.amazon.maps.visual.style.layer.StyleLayerParameter.StyleLayerParameterEnum
        public String getStringValue() {
            return this.stringValue;
        }
    }

    /* JADX INFO: compiled from: StyleLayerParameter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/maps/visual/style/layer/StyleLayerParameter$RasterResampling;", "Lcom/amazon/maps/visual/style/layer/StyleLayerParameter$StyleLayerParameterEnum;", "", "stringValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getStringValue", "()Ljava/lang/String;", "LINEAR", "NEAREST", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum RasterResampling implements StyleLayerParameterEnum {
        LINEAR("linear"),
        NEAREST("nearest");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String stringValue;

        RasterResampling(String str) {
            this.stringValue = str;
        }

        public static EnumEntries<RasterResampling> getEntries() {
            return $ENTRIES;
        }

        @Override // com.amazon.maps.visual.style.layer.StyleLayerParameter.StyleLayerParameterEnum
        public /* bridge */ <T> StyleExpressionParameter<T> getAsLayerParameter() {
            return super.getAsLayerParameter();
        }

        @Override // com.amazon.maps.visual.style.layer.StyleLayerParameter.StyleLayerParameterEnum
        public String getStringValue() {
            return this.stringValue;
        }
    }

    /* JADX INFO: compiled from: StyleLayerParameter.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\b0\u0007\"\u0004\b\u0000\u0010\bH\u0016R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/maps/visual/style/layer/StyleLayerParameter$StyleLayerParameterEnum;", "", "stringValue", "", "getStringValue", "()Ljava/lang/String;", "getAsLayerParameter", "Lcom/amazon/maps/visual/style/expression/StyleExpressionParameter;", ExifInterface.GPS_DIRECTION_TRUE, "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface StyleLayerParameterEnum {

        /* JADX INFO: compiled from: StyleLayerParameter.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class DefaultImpls {
            @Deprecated
            public static <T> StyleExpressionParameter<T> getAsLayerParameter(StyleLayerParameterEnum styleLayerParameterEnum) {
                return StyleLayerParameterEnum.super.getAsLayerParameter();
            }
        }

        default <T> StyleExpressionParameter<T> getAsLayerParameter() {
            return new StyleExpressionParameter.Value(this);
        }

        String getStringValue();
    }

    /* JADX INFO: compiled from: StyleLayerParameter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/maps/visual/style/layer/StyleLayerParameter$SymbolPlacement;", "Lcom/amazon/maps/visual/style/layer/StyleLayerParameter$StyleLayerParameterEnum;", "", "stringValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getStringValue", "()Ljava/lang/String;", "POINT", "LINE", "LINE_CENTER", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum SymbolPlacement implements StyleLayerParameterEnum {
        POINT("point"),
        LINE("line"),
        LINE_CENTER("line-center");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String stringValue;

        SymbolPlacement(String str) {
            this.stringValue = str;
        }

        public static EnumEntries<SymbolPlacement> getEntries() {
            return $ENTRIES;
        }

        @Override // com.amazon.maps.visual.style.layer.StyleLayerParameter.StyleLayerParameterEnum
        public /* bridge */ <T> StyleExpressionParameter<T> getAsLayerParameter() {
            return super.getAsLayerParameter();
        }

        @Override // com.amazon.maps.visual.style.layer.StyleLayerParameter.StyleLayerParameterEnum
        public String getStringValue() {
            return this.stringValue;
        }
    }

    /* JADX INFO: compiled from: StyleLayerParameter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/maps/visual/style/layer/StyleLayerParameter$SymbolZOrder;", "Lcom/amazon/maps/visual/style/layer/StyleLayerParameter$StyleLayerParameterEnum;", "", "stringValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getStringValue", "()Ljava/lang/String;", GetGarageOpenModeTaskKt.OPEN_MODE_AUTO, "VIEWPORT_Y", "SOURCE", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum SymbolZOrder implements StyleLayerParameterEnum {
        AUTO("auto"),
        VIEWPORT_Y("viewport-y"),
        SOURCE("source");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String stringValue;

        SymbolZOrder(String str) {
            this.stringValue = str;
        }

        public static EnumEntries<SymbolZOrder> getEntries() {
            return $ENTRIES;
        }

        @Override // com.amazon.maps.visual.style.layer.StyleLayerParameter.StyleLayerParameterEnum
        public /* bridge */ <T> StyleExpressionParameter<T> getAsLayerParameter() {
            return super.getAsLayerParameter();
        }

        @Override // com.amazon.maps.visual.style.layer.StyleLayerParameter.StyleLayerParameterEnum
        public String getStringValue() {
            return this.stringValue;
        }
    }

    /* JADX INFO: compiled from: StyleLayerParameter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/amazon/maps/visual/style/layer/StyleLayerParameter$TextAnchor;", "Lcom/amazon/maps/visual/style/layer/StyleLayerParameter$StyleLayerParameterEnum;", "", "stringValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getStringValue", "()Ljava/lang/String;", "CENTER", "LEFT", "RIGHT", "TOP", "BOTTOM", "TOP_LEFT", "TOP_RIGHT", "BOTTOM_LEFT", "BOTTOM_RIGHT", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum TextAnchor implements StyleLayerParameterEnum {
        CENTER(BarcodeReader.IMAGER_SAMPLE_METHOD_CENTER),
        LEFT(ViewProps.LEFT),
        RIGHT(ViewProps.RIGHT),
        TOP(ViewProps.TOP),
        BOTTOM(ViewProps.BOTTOM),
        TOP_LEFT("top-left"),
        TOP_RIGHT("top-right"),
        BOTTOM_LEFT("bottom-left"),
        BOTTOM_RIGHT("bottom-right");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String stringValue;

        TextAnchor(String str) {
            this.stringValue = str;
        }

        public static EnumEntries<TextAnchor> getEntries() {
            return $ENTRIES;
        }

        @Override // com.amazon.maps.visual.style.layer.StyleLayerParameter.StyleLayerParameterEnum
        public /* bridge */ <T> StyleExpressionParameter<T> getAsLayerParameter() {
            return super.getAsLayerParameter();
        }

        @Override // com.amazon.maps.visual.style.layer.StyleLayerParameter.StyleLayerParameterEnum
        public String getStringValue() {
            return this.stringValue;
        }
    }

    /* JADX INFO: compiled from: StyleLayerParameter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/maps/visual/style/layer/StyleLayerParameter$TextPitchAlignment;", "Lcom/amazon/maps/visual/style/layer/StyleLayerParameter$StyleLayerParameterEnum;", "", "stringValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getStringValue", "()Ljava/lang/String;", "MAP", "VIEWPORT", GetGarageOpenModeTaskKt.OPEN_MODE_AUTO, "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum TextPitchAlignment implements StyleLayerParameterEnum {
        MAP("map"),
        VIEWPORT("viewport"),
        AUTO("auto");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String stringValue;

        TextPitchAlignment(String str) {
            this.stringValue = str;
        }

        public static EnumEntries<TextPitchAlignment> getEntries() {
            return $ENTRIES;
        }

        @Override // com.amazon.maps.visual.style.layer.StyleLayerParameter.StyleLayerParameterEnum
        public /* bridge */ <T> StyleExpressionParameter<T> getAsLayerParameter() {
            return super.getAsLayerParameter();
        }

        @Override // com.amazon.maps.visual.style.layer.StyleLayerParameter.StyleLayerParameterEnum
        public String getStringValue() {
            return this.stringValue;
        }
    }

    /* JADX INFO: compiled from: StyleLayerParameter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/maps/visual/style/layer/StyleLayerParameter$TextRotationAlignment;", "Lcom/amazon/maps/visual/style/layer/StyleLayerParameter$StyleLayerParameterEnum;", "", "stringValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getStringValue", "()Ljava/lang/String;", "MAP", "VIEWPORT", GetGarageOpenModeTaskKt.OPEN_MODE_AUTO, "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum TextRotationAlignment implements StyleLayerParameterEnum {
        MAP("map"),
        VIEWPORT("viewport"),
        AUTO("auto");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String stringValue;

        TextRotationAlignment(String str) {
            this.stringValue = str;
        }

        public static EnumEntries<TextRotationAlignment> getEntries() {
            return $ENTRIES;
        }

        @Override // com.amazon.maps.visual.style.layer.StyleLayerParameter.StyleLayerParameterEnum
        public /* bridge */ <T> StyleExpressionParameter<T> getAsLayerParameter() {
            return super.getAsLayerParameter();
        }

        @Override // com.amazon.maps.visual.style.layer.StyleLayerParameter.StyleLayerParameterEnum
        public String getStringValue() {
            return this.stringValue;
        }
    }

    /* JADX INFO: compiled from: StyleLayerParameter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/maps/visual/style/layer/StyleLayerParameter$TextTransform;", "Lcom/amazon/maps/visual/style/layer/StyleLayerParameter$StyleLayerParameterEnum;", "", "stringValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getStringValue", "()Ljava/lang/String;", "NONE", "UPPERCASE", "LOWERCASE", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum TextTransform implements StyleLayerParameterEnum {
        NONE("none"),
        UPPERCASE("uppercase"),
        LOWERCASE("lowercase");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String stringValue;

        TextTransform(String str) {
            this.stringValue = str;
        }

        public static EnumEntries<TextTransform> getEntries() {
            return $ENTRIES;
        }

        @Override // com.amazon.maps.visual.style.layer.StyleLayerParameter.StyleLayerParameterEnum
        public /* bridge */ <T> StyleExpressionParameter<T> getAsLayerParameter() {
            return super.getAsLayerParameter();
        }

        @Override // com.amazon.maps.visual.style.layer.StyleLayerParameter.StyleLayerParameterEnum
        public String getStringValue() {
            return this.stringValue;
        }
    }

    /* JADX INFO: compiled from: StyleLayerParameter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/maps/visual/style/layer/StyleLayerParameter$TextTranslateAnchor;", "Lcom/amazon/maps/visual/style/layer/StyleLayerParameter$StyleLayerParameterEnum;", "", "stringValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getStringValue", "()Ljava/lang/String;", "MAP", "VIEWPORT", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum TextTranslateAnchor implements StyleLayerParameterEnum {
        MAP("map"),
        VIEWPORT("viewport");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String stringValue;

        TextTranslateAnchor(String str) {
            this.stringValue = str;
        }

        public static EnumEntries<TextTranslateAnchor> getEntries() {
            return $ENTRIES;
        }

        @Override // com.amazon.maps.visual.style.layer.StyleLayerParameter.StyleLayerParameterEnum
        public /* bridge */ <T> StyleExpressionParameter<T> getAsLayerParameter() {
            return super.getAsLayerParameter();
        }

        @Override // com.amazon.maps.visual.style.layer.StyleLayerParameter.StyleLayerParameterEnum
        public String getStringValue() {
            return this.stringValue;
        }
    }

    /* JADX INFO: compiled from: StyleLayerParameter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/maps/visual/style/layer/StyleLayerParameter$Visibility;", "Lcom/amazon/maps/visual/style/layer/StyleLayerParameter$StyleLayerParameterEnum;", "", "stringValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getStringValue", "()Ljava/lang/String;", "VISIBLE", "NONE", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Visibility implements StyleLayerParameterEnum {
        VISIBLE(ViewProps.VISIBLE),
        NONE("none");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String stringValue;

        Visibility(String str) {
            this.stringValue = str;
        }

        public static EnumEntries<Visibility> getEntries() {
            return $ENTRIES;
        }

        @Override // com.amazon.maps.visual.style.layer.StyleLayerParameter.StyleLayerParameterEnum
        public /* bridge */ <T> StyleExpressionParameter<T> getAsLayerParameter() {
            return super.getAsLayerParameter();
        }

        @Override // com.amazon.maps.visual.style.layer.StyleLayerParameter.StyleLayerParameterEnum
        public String getStringValue() {
            return this.stringValue;
        }
    }

    private StyleLayerParameter() {
    }

    public final StyleExpressionParameter<Integer> color(@ColorInt int value) {
        return new StyleExpressionParameter.Value(Integer.valueOf(value));
    }

    public final StyleExpressionParameter<Integer> color(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return color(Color.parseColor(value));
    }
}
