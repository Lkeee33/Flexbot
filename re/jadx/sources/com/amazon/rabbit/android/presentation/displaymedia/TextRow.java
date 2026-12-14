package com.amazon.rabbit.android.presentation.displaymedia;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.treeadapter.TreeNodeValue;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DisplayMediaTreeRows.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/presentation/displaymedia/TextRow;", "Lcom/amazon/treeadapter/TreeNodeValue;", "text", "", "type", "Lcom/amazon/meridian/text/MeridianText$Type;", "<init>", "(Ljava/lang/String;Lcom/amazon/meridian/text/MeridianText$Type;)V", "getText", "()Ljava/lang/String;", "getType", "()Lcom/amazon/meridian/text/MeridianText$Type;", "isSameItemAs", "", "other", "", "component1", "component2", "copy", "equals", "hashCode", "", "toString", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TextRow implements TreeNodeValue {
    public static final int $stable = 0;
    private final String text;
    private final MeridianText.Type type;

    public TextRow(String text, MeridianText.Type type) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(type, "type");
        this.text = text;
        this.type = type;
    }

    public static /* synthetic */ TextRow copy$default(TextRow textRow, String str, MeridianText.Type type, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = textRow.text;
        }
        if ((i2 & 2) != 0) {
            type = textRow.type;
        }
        return textRow.copy(str, type);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MeridianText.Type getType() {
        return this.type;
    }

    public final TextRow copy(String text, MeridianText.Type type) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(type, "type");
        return new TextRow(text, type);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TextRow)) {
            return false;
        }
        TextRow textRow = (TextRow) other;
        return Intrinsics.areEqual(this.text, textRow.text) && this.type == textRow.type;
    }

    public final String getText() {
        return this.text;
    }

    public final MeridianText.Type getType() {
        return this.type;
    }

    public int hashCode() {
        return this.type.hashCode() + (this.text.hashCode() * 31);
    }

    @Override // com.amazon.treeadapter.TreeNodeValue
    public boolean isSameItemAs(Object other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (!(other instanceof TextRow)) {
            return false;
        }
        TextRow textRow = (TextRow) other;
        return Intrinsics.areEqual(this.text, textRow.text) && this.type == textRow.type;
    }

    public String toString() {
        return "TextRow(text=" + this.text + ", type=" + this.type + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
