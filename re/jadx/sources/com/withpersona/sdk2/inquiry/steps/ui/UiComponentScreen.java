package com.withpersona.sdk2.inquiry.steps.ui;

import a.B$$ExternalSyntheticOutline0;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.runtime.CompositionImpl$$ExternalSyntheticOutline0;
import com.amazon.driversafety.enforcement.models.EnforcementSummary$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.withpersona.sdk2.inquiry.network.dto.ui.components.UiComponentConfig;
import com.withpersona.sdk2.inquiry.network.dto.ui.styling.StepStyles$StepBackgroundColorStyle;
import com.withpersona.sdk2.inquiry.network.dto.ui.styling.StepStyles$UiStepStyle;
import com.withpersona.sdk2.inquiry.network.dto.ui.styling.StyleElements;
import com.withpersona.sdk2.inquiry.steps.ui.components.UiComponent;
import com.withpersona.sdk2.inquiry.steps.ui.utils.StepStyleUtilsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.pqc.asn1.GMSSPrivateKey$$ExternalSyntheticOutline0;
import org.bouncycastle.pqc.crypto.lms.LMSigParameters$1$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: UiStepUtils.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/steps/ui/UiComponentScreen;", "Landroid/os/Parcelable;", "ui-step-renderer_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class UiComponentScreen implements Parcelable {
    public static final Parcelable.Creator<UiComponentScreen> CREATOR = new Creator();
    public final List<UiComponentConfig> componentConfigs;
    public final List<UiComponent> components;
    public final StepStyles$UiStepStyle styles;

    /* JADX INFO: compiled from: UiStepUtils.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<UiComponentScreen> {
        @Override // android.os.Parcelable.Creator
        public final UiComponentScreen createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int iM = 0;
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i2 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i2);
                int iM2 = 0;
                while (iM2 != i2) {
                    iM2 = LMSigParameters$1$$ExternalSyntheticOutline0.m(UiComponentScreen.class, parcel, arrayList2, iM2, 1);
                }
                arrayList = arrayList2;
            }
            int i3 = parcel.readInt();
            ArrayList arrayList3 = new ArrayList(i3);
            while (iM != i3) {
                iM = LMSigParameters$1$$ExternalSyntheticOutline0.m(UiComponentScreen.class, parcel, arrayList3, iM, 1);
            }
            return new UiComponentScreen(arrayList, arrayList3, (StepStyles$UiStepStyle) parcel.readParcelable(UiComponentScreen.class.getClassLoader()));
        }

        @Override // android.os.Parcelable.Creator
        public final UiComponentScreen[] newArray(int i2) {
            return new UiComponentScreen[i2];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public UiComponentScreen(List<? extends UiComponent> list, List<? extends UiComponentConfig> componentConfigs, StepStyles$UiStepStyle stepStyles$UiStepStyle) {
        Intrinsics.checkNotNullParameter(componentConfigs, "componentConfigs");
        this.components = list;
        this.componentConfigs = componentConfigs;
        this.styles = stepStyles$UiStepStyle;
    }

    public static UiComponentScreen copy$default(UiComponentScreen uiComponentScreen, List list, List componentConfigs, StepStyles$UiStepStyle stepStyles$UiStepStyle, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = uiComponentScreen.components;
        }
        if ((i2 & 2) != 0) {
            componentConfigs = uiComponentScreen.componentConfigs;
        }
        if ((i2 & 4) != 0) {
            stepStyles$UiStepStyle = uiComponentScreen.styles;
        }
        uiComponentScreen.getClass();
        Intrinsics.checkNotNullParameter(componentConfigs, "componentConfigs");
        return new UiComponentScreen(list, componentConfigs, stepStyles$UiStepStyle);
    }

    public final Drawable backgroundImageDrawable(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        StepStyles$UiStepStyle stepStyles$UiStepStyle = this.styles;
        if (stepStyles$UiStepStyle != null) {
            return StepStyleUtilsKt.backgroundImageDrawable(stepStyles$UiStepStyle, context);
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UiComponentScreen)) {
            return false;
        }
        UiComponentScreen uiComponentScreen = (UiComponentScreen) obj;
        return Intrinsics.areEqual(this.components, uiComponentScreen.components) && Intrinsics.areEqual(this.componentConfigs, uiComponentScreen.componentConfigs) && Intrinsics.areEqual(this.styles, uiComponentScreen.styles);
    }

    public final Integer getBackgroundColor() {
        StepStyles$StepBackgroundColorStyle stepStyles$StepBackgroundColorStyle;
        StyleElements.SimpleElementColor simpleElementColor;
        StyleElements.SimpleElementColorValue simpleElementColorValue;
        StepStyles$UiStepStyle stepStyles$UiStepStyle = this.styles;
        if (stepStyles$UiStepStyle == null || (stepStyles$StepBackgroundColorStyle = stepStyles$UiStepStyle.backgroundColor) == null || (simpleElementColor = stepStyles$StepBackgroundColorStyle.base) == null || (simpleElementColorValue = simpleElementColor.base) == null) {
            return null;
        }
        return simpleElementColorValue.value;
    }

    public final int hashCode() {
        List<UiComponent> list = this.components;
        int iM = B$$ExternalSyntheticOutline0.m((list == null ? 0 : list.hashCode()) * 31, 31, this.componentConfigs);
        StepStyles$UiStepStyle stepStyles$UiStepStyle = this.styles;
        return iM + (stepStyles$UiStepStyle != null ? stepStyles$UiStepStyle.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM = CompositionImpl$$ExternalSyntheticOutline0.m("UiComponentScreen(components=", ", componentConfigs=", ", styles=", this.components, this.componentConfigs);
        sbM.append(this.styles);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        List<UiComponent> list = this.components;
        if (list == null) {
            dest.writeInt(0);
        } else {
            Iterator itM = GMSSPrivateKey$$ExternalSyntheticOutline0.m(dest, list, 1);
            while (itM.hasNext()) {
                dest.writeParcelable((Parcelable) itM.next(), i2);
            }
        }
        Iterator itM2 = EnforcementSummary$$ExternalSyntheticOutline0.m(this.componentConfigs, dest);
        while (itM2.hasNext()) {
            dest.writeParcelable((Parcelable) itM2.next(), i2);
        }
        dest.writeParcelable(this.styles, i2);
    }
}
