package com.amazon.rabbit.android.onroad.presentation.feedback.addbusinesshours;

import a.C0742g$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AddBusinessHoursInteractor.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/feedback/addbusinesshours/BusinessHoursText;", "", "title", "", "subheader", "saveButton", "saveEditButton", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getSubheader", "getSaveButton", "getSaveEditButton", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BusinessHoursText {
    private final String saveButton;
    private final String saveEditButton;
    private final String subheader;
    private final String title;

    public BusinessHoursText(String title, String subheader, String saveButton, String saveEditButton) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subheader, "subheader");
        Intrinsics.checkNotNullParameter(saveButton, "saveButton");
        Intrinsics.checkNotNullParameter(saveEditButton, "saveEditButton");
        this.title = title;
        this.subheader = subheader;
        this.saveButton = saveButton;
        this.saveEditButton = saveEditButton;
    }

    public static /* synthetic */ BusinessHoursText copy$default(BusinessHoursText businessHoursText, String str, String str2, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = businessHoursText.title;
        }
        if ((i2 & 2) != 0) {
            str2 = businessHoursText.subheader;
        }
        if ((i2 & 4) != 0) {
            str3 = businessHoursText.saveButton;
        }
        if ((i2 & 8) != 0) {
            str4 = businessHoursText.saveEditButton;
        }
        return businessHoursText.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSubheader() {
        return this.subheader;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSaveButton() {
        return this.saveButton;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSaveEditButton() {
        return this.saveEditButton;
    }

    public final BusinessHoursText copy(String title, String subheader, String saveButton, String saveEditButton) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subheader, "subheader");
        Intrinsics.checkNotNullParameter(saveButton, "saveButton");
        Intrinsics.checkNotNullParameter(saveEditButton, "saveEditButton");
        return new BusinessHoursText(title, subheader, saveButton, saveEditButton);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BusinessHoursText)) {
            return false;
        }
        BusinessHoursText businessHoursText = (BusinessHoursText) other;
        return Intrinsics.areEqual(this.title, businessHoursText.title) && Intrinsics.areEqual(this.subheader, businessHoursText.subheader) && Intrinsics.areEqual(this.saveButton, businessHoursText.saveButton) && Intrinsics.areEqual(this.saveEditButton, businessHoursText.saveEditButton);
    }

    public final String getSaveButton() {
        return this.saveButton;
    }

    public final String getSaveEditButton() {
        return this.saveEditButton;
    }

    public final String getSubheader() {
        return this.subheader;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.saveEditButton.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.title.hashCode() * 31, 31, this.subheader), 31, this.saveButton);
    }

    public String toString() {
        String str = this.title;
        String str2 = this.subheader;
        return C0742g$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("BusinessHoursText(title=", str, ", subheader=", str2, ", saveButton="), this.saveButton, ", saveEditButton=", this.saveEditButton, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
