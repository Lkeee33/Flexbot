package org.slf4j.helpers;

/* JADX INFO: loaded from: classes21.dex */
public final class FormattingTuple {
    public static FormattingTuple NULL = new FormattingTuple(null, null);
    public final Object[] argArray;
    public final String message;

    public FormattingTuple(String str, Object[] objArr) {
        this.message = str;
        this.argArray = objArr;
    }
}
