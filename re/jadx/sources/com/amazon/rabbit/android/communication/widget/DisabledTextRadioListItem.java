package com.amazon.rabbit.android.communication.widget;

import androidx.window.reflection.WindowExtensionsConstants;
import com.amazon.rabbit.android.communication.R;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.widget.RabbitRadioListItem;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DisabledTextRadioListItem.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/communication/widget/DisabledTextRadioListItem;", "Lcom/amazon/rabbit/android/presentation/widget/RabbitRadioListItem;", "topicText", "", "<init>", "(Ljava/lang/String;)V", "getTopicText", "()Ljava/lang/String;", WindowExtensionsConstants.LAYOUT_PACKAGE, "", "getLayout", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "RabbitCommunication-android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DisabledTextRadioListItem implements RabbitRadioListItem {
    private final String topicText;

    public DisabledTextRadioListItem(String topicText) {
        Intrinsics.checkNotNullParameter(topicText, "topicText");
        this.topicText = topicText;
    }

    public static /* synthetic */ DisabledTextRadioListItem copy$default(DisabledTextRadioListItem disabledTextRadioListItem, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = disabledTextRadioListItem.topicText;
        }
        return disabledTextRadioListItem.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTopicText() {
        return this.topicText;
    }

    public final DisabledTextRadioListItem copy(String topicText) {
        Intrinsics.checkNotNullParameter(topicText, "topicText");
        return new DisabledTextRadioListItem(topicText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DisabledTextRadioListItem) && Intrinsics.areEqual(this.topicText, ((DisabledTextRadioListItem) other).topicText);
    }

    @Override // com.amazon.rabbit.android.presentation.widget.RabbitRadioListItem
    public int getLayout() {
        return R.layout.radio_list_item_disabled_text;
    }

    public final String getTopicText() {
        return this.topicText;
    }

    public int hashCode() {
        return this.topicText.hashCode();
    }

    public String toString() {
        return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("DisabledTextRadioListItem(topicText=", this.topicText, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
