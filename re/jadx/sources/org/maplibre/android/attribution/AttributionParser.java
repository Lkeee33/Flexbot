package org.maplibre.android.attribution;

import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.style.URLSpan;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes21.dex */
public final class AttributionParser {
    public final String attributionData;
    public final boolean withCopyrightSign;
    public final boolean withImproveMap;
    public final LinkedHashSet attributions = new LinkedHashSet();
    public final boolean withMapboxAttribution = true;

    public AttributionParser(String str, boolean z2, boolean z3) {
        this.attributionData = str;
        this.withImproveMap = z2;
        this.withCopyrightSign = z3;
    }

    private static Spanned fromHtml(String str) {
        return Html.fromHtml(str, 0);
    }

    public final void parse() {
        SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) fromHtml(this.attributionData);
        for (URLSpan uRLSpan : (URLSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), URLSpan.class)) {
            String url = uRLSpan.getURL();
            if ((this.withImproveMap || !Attribution.IMPROVE_MAP_URLS.contains(url)) && (this.withMapboxAttribution || !url.equals("https://www.mapbox.com/about/maps/"))) {
                int spanStart = spannableStringBuilder.getSpanStart(uRLSpan);
                int spanEnd = spannableStringBuilder.getSpanEnd(uRLSpan);
                char[] cArr = new char[spanEnd - spanStart];
                spannableStringBuilder.getChars(spanStart, spanEnd, cArr, 0);
                String strValueOf = String.valueOf(cArr);
                if (!this.withCopyrightSign && strValueOf.startsWith("© ")) {
                    strValueOf = strValueOf.substring(2, strValueOf.length());
                }
                Attribution attribution = new Attribution();
                attribution.title = strValueOf;
                attribution.url = url;
                this.attributions.add(attribution);
            }
        }
    }
}
