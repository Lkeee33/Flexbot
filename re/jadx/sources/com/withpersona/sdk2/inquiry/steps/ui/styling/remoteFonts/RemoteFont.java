package com.withpersona.sdk2.inquiry.steps.ui.styling.remoteFonts;

import com.withpersona.sdk2.inquiry.network.dto.ui.styling.StyleElements;

/* JADX INFO: compiled from: RemoteFont.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class RemoteFont {
    public final String fontFamilyName;
    public final StyleElements.FontStyle fontStyle;
    public final StyleElements.FontWeight fontWeight;
    public final String url;

    public RemoteFont(StyleElements.FontStyle fontStyle, StyleElements.FontWeight fontWeight, String str, String str2) {
        this.fontFamilyName = str;
        this.url = str2;
        this.fontWeight = fontWeight;
        this.fontStyle = fontStyle;
    }
}
