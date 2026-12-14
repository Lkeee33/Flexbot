package com.withpersona.sdk2.inquiry.internal;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.driversafety.enforcement.models.EnforcementSummary$$ExternalSyntheticOutline0;
import com.withpersona.sdk2.inquiry.network.dto.ui.components.UiComponentConfig;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.bouncycastle.pqc.crypto.lms.LMSigParameters$1$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: UiStepSavedStateHelper.kt */
/* JADX INFO: loaded from: classes19.dex */
@Singleton
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \b2\u00020\u0001:\u0002\b\tB\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/withpersona/sdk2/inquiry/internal/UiStepSavedStateHelper;", "", "Landroid/content/Context;", "applicationContext", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "<init>", "(Landroid/content/Context;Lkotlinx/coroutines/CoroutineScope;)V", "Companion", "UiStepUiComponentConfig", "inquiry-internal_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class UiStepSavedStateHelper {
    private static final String KEY_DATA = "data";
    public final File configFile;
    public final CoroutineScope coroutineScope;
    public UiStepUiComponentConfig savedData;

    /* JADX INFO: compiled from: UiStepSavedStateHelper.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/internal/UiStepSavedStateHelper$UiStepUiComponentConfig;", "Landroid/os/Parcelable;", "inquiry-internal_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class UiStepUiComponentConfig implements Parcelable {
        public static final Parcelable.Creator<UiStepUiComponentConfig> CREATOR = new Creator();
        public final String inquiryId;
        public final String sessionToken;
        public final String stepName;
        public final List<UiComponentConfig> uiComponentConfig;

        /* JADX INFO: compiled from: UiStepSavedStateHelper.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<UiStepUiComponentConfig> {
            @Override // android.os.Parcelable.Creator
            public final UiStepUiComponentConfig createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                String string = parcel.readString();
                String string2 = parcel.readString();
                String string3 = parcel.readString();
                int i2 = parcel.readInt();
                ArrayList arrayList = new ArrayList(i2);
                int iM = 0;
                while (iM != i2) {
                    iM = LMSigParameters$1$$ExternalSyntheticOutline0.m(UiStepUiComponentConfig.class, parcel, arrayList, iM, 1);
                }
                return new UiStepUiComponentConfig(string, string2, string3, arrayList);
            }

            @Override // android.os.Parcelable.Creator
            public final UiStepUiComponentConfig[] newArray(int i2) {
                return new UiStepUiComponentConfig[i2];
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public UiStepUiComponentConfig(String sessionToken, String inquiryId, String stepName, List<? extends UiComponentConfig> uiComponentConfig) {
            Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
            Intrinsics.checkNotNullParameter(inquiryId, "inquiryId");
            Intrinsics.checkNotNullParameter(stepName, "stepName");
            Intrinsics.checkNotNullParameter(uiComponentConfig, "uiComponentConfig");
            this.sessionToken = sessionToken;
            this.inquiryId = inquiryId;
            this.stepName = stepName;
            this.uiComponentConfig = uiComponentConfig;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i2) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.sessionToken);
            dest.writeString(this.inquiryId);
            dest.writeString(this.stepName);
            Iterator itM = EnforcementSummary$$ExternalSyntheticOutline0.m(this.uiComponentConfig, dest);
            while (itM.hasNext()) {
                dest.writeParcelable((Parcelable) itM.next(), i2);
            }
        }
    }

    @Inject
    public UiStepSavedStateHelper(Context applicationContext, CoroutineScope coroutineScope) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.coroutineScope = coroutineScope;
        this.configFile = new File(new File(applicationContext.getFilesDir(), ".com.withpersona.sdk2.inquiry"), "ui_step_config");
    }
}
