package com.amazon.rabbit.android.displaysummary;

import a.F$$ExternalSyntheticOutline0;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.camera.camera2.internal.Camera2CapturePipeline$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.genericmessages.R;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.shared.util.TypefaceUtils;
import com.facebook.react.uimanager.ViewProps;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DisplayRejectedItemsContract.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0003\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/displaysummary/TextDisplayResources;", "", "colorRes", "", ViewProps.FONT_SIZE, "typefaceType", "Lcom/amazon/rabbit/android/shared/util/TypefaceUtils$TypefaceType;", "<init>", "(IILcom/amazon/rabbit/android/shared/util/TypefaceUtils$TypefaceType;)V", "getColorRes", "()I", "getFontSize", "getTypefaceType", "()Lcom/amazon/rabbit/android/shared/util/TypefaceUtils$TypefaceType;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "RabbitAndroidGenericMessages_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TextDisplayResources {
    private final int colorRes;
    private final int fontSize;
    private final TypefaceUtils.TypefaceType typefaceType;

    public TextDisplayResources() {
        this(0, 0, null, 7, null);
    }

    public TextDisplayResources(@ColorRes int i2, @DimenRes int i3, TypefaceUtils.TypefaceType typefaceType) {
        Intrinsics.checkNotNullParameter(typefaceType, "typefaceType");
        this.colorRes = i2;
        this.fontSize = i3;
        this.typefaceType = typefaceType;
    }

    public /* synthetic */ TextDisplayResources(int i2, int i3, TypefaceUtils.TypefaceType typefaceType, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? R.color.black : i2, (i4 & 2) != 0 ? R.dimen.kratos_text_size_body : i3, (i4 & 4) != 0 ? TypefaceUtils.TypefaceType.REGULAR : typefaceType);
    }

    public static /* synthetic */ TextDisplayResources copy$default(TextDisplayResources textDisplayResources, int i2, int i3, TypefaceUtils.TypefaceType typefaceType, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = textDisplayResources.colorRes;
        }
        if ((i4 & 2) != 0) {
            i3 = textDisplayResources.fontSize;
        }
        if ((i4 & 4) != 0) {
            typefaceType = textDisplayResources.typefaceType;
        }
        return textDisplayResources.copy(i2, i3, typefaceType);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getColorRes() {
        return this.colorRes;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getFontSize() {
        return this.fontSize;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TypefaceUtils.TypefaceType getTypefaceType() {
        return this.typefaceType;
    }

    public final TextDisplayResources copy(@ColorRes int colorRes, @DimenRes int fontSize, TypefaceUtils.TypefaceType typefaceType) {
        Intrinsics.checkNotNullParameter(typefaceType, "typefaceType");
        return new TextDisplayResources(colorRes, fontSize, typefaceType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TextDisplayResources)) {
            return false;
        }
        TextDisplayResources textDisplayResources = (TextDisplayResources) other;
        return this.colorRes == textDisplayResources.colorRes && this.fontSize == textDisplayResources.fontSize && this.typefaceType == textDisplayResources.typefaceType;
    }

    public final int getColorRes() {
        return this.colorRes;
    }

    public final int getFontSize() {
        return this.fontSize;
    }

    public final TypefaceUtils.TypefaceType getTypefaceType() {
        return this.typefaceType;
    }

    public int hashCode() {
        return this.typefaceType.hashCode() + F$$ExternalSyntheticOutline0.m(this.fontSize, Integer.hashCode(this.colorRes) * 31, 31);
    }

    public String toString() {
        int i2 = this.colorRes;
        int i3 = this.fontSize;
        TypefaceUtils.TypefaceType typefaceType = this.typefaceType;
        StringBuilder sbM = Camera2CapturePipeline$$ExternalSyntheticOutline0.m("TextDisplayResources(colorRes=", i2, ", fontSize=", i3, ", typefaceType=");
        sbM.append(typefaceType);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
