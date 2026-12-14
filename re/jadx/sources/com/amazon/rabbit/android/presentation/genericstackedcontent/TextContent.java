package com.amazon.rabbit.android.presentation.genericstackedcontent;

import androidx.annotation.StringRes;
import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TextContent.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b'\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\u0002\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\tR\u001e\u0010\u000e\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0006¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/presentation/genericstackedcontent/TextContent;", "Lcom/amazon/rabbit/android/presentation/genericstackedcontent/GenericContent;", "<init>", "()V", "stringResourceId", "", "(I)V", "text", "", "(Ljava/lang/String;)V", "textString", "getTextString", "()Ljava/lang/String;", "setTextString", "textResource", "getTextResource", "()I", "setTextResource", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class TextContent implements GenericContent {
    public static final int $stable = 8;

    @StringRes
    private int textResource;
    private String textString;

    private TextContent() {
        this.textResource = -1;
    }

    public TextContent(int i2) {
        this();
        this.textResource = i2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TextContent(String text) {
        this();
        Intrinsics.checkNotNullParameter(text, "text");
        this.textString = text;
    }

    public final int getTextResource() {
        return this.textResource;
    }

    public final String getTextString() {
        return this.textString;
    }

    public final void setTextResource(int i2) {
        this.textResource = i2;
    }

    public final void setTextString(String str) {
        this.textString = str;
    }
}
