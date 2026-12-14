package com.withpersona.sdk2.inquiry.ui.network;

import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.scandit.djinni.ext.ResultOrError$$ExternalSyntheticLambda4;
import com.withpersona.sdk2.inquiry.shared.data_collection.StepData;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UiStepData.kt */
/* JADX INFO: loaded from: classes19.dex */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/ui/network/UiStepData;", "Lcom/withpersona/sdk2/inquiry/shared/data_collection/StepData;", "ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class UiStepData implements StepData {
    public static final Parcelable.Creator<UiStepData> CREATOR = new Creator();
    public final Map<String, ComponentParam> componentParams;
    public final String stepName;

    /* JADX INFO: compiled from: UiStepData.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<UiStepData> {
        @Override // android.os.Parcelable.Creator
        public final UiStepData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            int i2 = parcel.readInt();
            LinkedHashMap linkedHashMap = new LinkedHashMap(i2);
            for (int i3 = 0; i3 != i2; i3++) {
                linkedHashMap.put(parcel.readString(), parcel.readParcelable(UiStepData.class.getClassLoader()));
            }
            return new UiStepData(string, linkedHashMap);
        }

        @Override // android.os.Parcelable.Creator
        public final UiStepData[] newArray(int i2) {
            return new UiStepData[i2];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public UiStepData(String stepName, Map<String, ? extends ComponentParam> componentParams) {
        Intrinsics.checkNotNullParameter(stepName, "stepName");
        Intrinsics.checkNotNullParameter(componentParams, "componentParams");
        this.stepName = stepName;
        this.componentParams = componentParams;
    }

    public static UiStepData copy$default(UiStepData uiStepData, String stepName, Map componentParams, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            stepName = uiStepData.stepName;
        }
        if ((i2 & 2) != 0) {
            componentParams = uiStepData.componentParams;
        }
        uiStepData.getClass();
        Intrinsics.checkNotNullParameter(stepName, "stepName");
        Intrinsics.checkNotNullParameter(componentParams, "componentParams");
        return new UiStepData(stepName, componentParams);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UiStepData)) {
            return false;
        }
        UiStepData uiStepData = (UiStepData) obj;
        return Intrinsics.areEqual(this.stepName, uiStepData.stepName) && Intrinsics.areEqual(this.componentParams, uiStepData.componentParams);
    }

    public final int hashCode() {
        return this.componentParams.hashCode() + (this.stepName.hashCode() * 31);
    }

    public final String toString() {
        return "UiStepData(stepName=" + this.stepName + ", componentParams=" + this.componentParams + CrashDetailKeys.CLOSED_PARENTHESIS;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.stepName);
        Iterator itM = ResultOrError$$ExternalSyntheticLambda4.m(dest, this.componentParams);
        while (itM.hasNext()) {
            Map.Entry entry = (Map.Entry) itM.next();
            dest.writeString((String) entry.getKey());
            dest.writeParcelable((Parcelable) entry.getValue(), i2);
        }
    }
}
