package com.amazon.rabbit.pickup.util;

/* JADX INFO: loaded from: classes16.dex */
public class StringUtils {

    public static class SpannedTextModel {
        public int endIndex;
        public int startIndex;
        public String unformattedString;

        public SpannedTextModel(int i2, int i3) {
            this.startIndex = i2;
            this.endIndex = i3;
        }
    }

    public static SpannedTextModel getUnformattedTextAndSpanningIndices(String str) throws IllegalArgumentException {
        int iIndexOf = str.indexOf("<span>");
        int iIndexOf2 = str.indexOf("</span>");
        if (iIndexOf == -1 || iIndexOf2 == -1 || iIndexOf > iIndexOf2) {
            throw new IllegalArgumentException("Wrong format of string. Check method description");
        }
        SpannedTextModel spannedTextModel = new SpannedTextModel(iIndexOf, iIndexOf2 - 6);
        spannedTextModel.unformattedString = str.replace("<span>", "").replace("</span>", "");
        return spannedTextModel;
    }

    public static String removeBoldTags(String str) {
        return str.replace("<b>", "").replace("</b>", "");
    }
}
