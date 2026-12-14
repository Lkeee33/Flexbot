package com.withpersona.sdk2.inquiry.document;

import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.driversafety.enforcement.models.EnforcementSummary$$ExternalSyntheticOutline0;
import com.withpersona.sdk2.inquiry.network.dto.ui.components.UiComponentConfig;
import com.withpersona.sdk2.inquiry.network.dto.ui.styling.StepStyles$UiStepStyle;
import com.withpersona.sdk2.inquiry.steps.ui.NestedUiStep;
import com.withpersona.sdk2.inquiry.steps.ui.components.UiComponent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.pqc.asn1.GMSSPrivateKey$$ExternalSyntheticOutline0;
import org.bouncycastle.pqc.crypto.lms.LMSigParameters$1$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: DocumentPages.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/withpersona/sdk2/inquiry/document/DocumentStartPage;", "Lcom/withpersona/sdk2/inquiry/steps/ui/NestedUiStep;", "Companion", "document_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DocumentStartPage implements NestedUiStep {
    public final List<UiComponentConfig> componentConfigs;
    public final List<UiComponent> components;
    public final String launchUploadOptionsButton;
    public final String selectDocumentButton;
    public final String selectPhotoButton;
    public final StepStyles$UiStepStyle styles;
    public final String takePhotoButton;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    public static final Parcelable.Creator<DocumentStartPage> CREATOR = new Creator();

    /* JADX INFO: compiled from: DocumentPages.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/inquiry/document/DocumentStartPage$Companion;", "", "<init>", "()V", "document_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    /* JADX INFO: compiled from: DocumentPages.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<DocumentStartPage> {
        @Override // android.os.Parcelable.Creator
        public final DocumentStartPage createFromParcel(Parcel parcel) {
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
                    iM2 = LMSigParameters$1$$ExternalSyntheticOutline0.m(DocumentStartPage.class, parcel, arrayList2, iM2, 1);
                }
                arrayList = arrayList2;
            }
            int i3 = parcel.readInt();
            ArrayList arrayList3 = new ArrayList(i3);
            while (iM != i3) {
                iM = LMSigParameters$1$$ExternalSyntheticOutline0.m(DocumentStartPage.class, parcel, arrayList3, iM, 1);
            }
            return new DocumentStartPage(arrayList, arrayList3, (StepStyles$UiStepStyle) parcel.readParcelable(DocumentStartPage.class.getClassLoader()), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final DocumentStartPage[] newArray(int i2) {
            return new DocumentStartPage[i2];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DocumentStartPage(List<? extends UiComponent> list, List<? extends UiComponentConfig> componentConfigs, StepStyles$UiStepStyle stepStyles$UiStepStyle, String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(componentConfigs, "componentConfigs");
        this.components = list;
        this.componentConfigs = componentConfigs;
        this.styles = stepStyles$UiStepStyle;
        this.selectDocumentButton = str;
        this.selectPhotoButton = str2;
        this.takePhotoButton = str3;
        this.launchUploadOptionsButton = str4;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.withpersona.sdk2.inquiry.steps.ui.NestedUiStep
    public final List<UiComponentConfig> getComponentConfigs() {
        return this.componentConfigs;
    }

    @Override // com.withpersona.sdk2.inquiry.steps.ui.NestedUiStep
    public final List<UiComponent> getComponents() {
        return this.components;
    }

    @Override // com.withpersona.sdk2.inquiry.steps.ui.NestedUiStep
    public final StepStyles$UiStepStyle getStyles() {
        return this.styles;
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
        dest.writeString(this.selectDocumentButton);
        dest.writeString(this.selectPhotoButton);
        dest.writeString(this.takePhotoButton);
        dest.writeString(this.launchUploadOptionsButton);
    }
}
