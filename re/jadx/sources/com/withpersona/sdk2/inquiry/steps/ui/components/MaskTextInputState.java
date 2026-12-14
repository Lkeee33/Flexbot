package com.withpersona.sdk2.inquiry.steps.ui.components;

import a.G$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.parser.CLElement$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InputMaskedTextComponent.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class MaskTextInputState {
    public final String label;
    public final String mask;
    public final String placeholder;
    public final String prefill;
    public final Boolean secure;

    public MaskTextInputState(String str, Boolean bool, String str2, String str3, String str4) {
        this.prefill = str;
        this.mask = str2;
        this.secure = bool;
        this.label = str3;
        this.placeholder = str4;
    }

    public static MaskTextInputState copy$default(MaskTextInputState maskTextInputState, String str, String str2, Boolean bool, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = maskTextInputState.prefill;
        }
        if ((i2 & 2) != 0) {
            str2 = maskTextInputState.mask;
        }
        if ((i2 & 4) != 0) {
            bool = maskTextInputState.secure;
        }
        if ((i2 & 8) != 0) {
            str3 = maskTextInputState.label;
        }
        if ((i2 & 16) != 0) {
            str4 = maskTextInputState.placeholder;
        }
        String str5 = str4;
        maskTextInputState.getClass();
        String str6 = str3;
        Boolean bool2 = bool;
        return new MaskTextInputState(str, bool2, str2, str6, str5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MaskTextInputState)) {
            return false;
        }
        MaskTextInputState maskTextInputState = (MaskTextInputState) obj;
        return Intrinsics.areEqual(this.prefill, maskTextInputState.prefill) && Intrinsics.areEqual(this.mask, maskTextInputState.mask) && Intrinsics.areEqual(this.secure, maskTextInputState.secure) && Intrinsics.areEqual(this.label, maskTextInputState.label) && Intrinsics.areEqual(this.placeholder, maskTextInputState.placeholder);
    }

    public final int hashCode() {
        String str = this.prefill;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.mask;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.secure;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str3 = this.label;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.placeholder;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("MaskTextInputState(prefill=", this.prefill, ", mask=", this.mask, ", secure=");
        CLElement$$ExternalSyntheticOutline0.m(this.secure, ", label=", this.label, ", placeholder=", sbM);
        return G$$ExternalSyntheticOutline0.m(sbM, this.placeholder, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
