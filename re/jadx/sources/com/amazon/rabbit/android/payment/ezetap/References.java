package com.amazon.rabbit.android.payment.ezetap;

import androidx.fragment.app.FragmentTransaction$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EzetapDataClass.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J%\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/payment/ezetap/References;", "", "reference1", "", "additionalReferences", "", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getReference1", "()Ljava/lang/String;", "getAdditionalReferences", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "MposProvider_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class References {
    private final List<String> additionalReferences;
    private final String reference1;

    public References(String reference1, List<String> list) {
        Intrinsics.checkNotNullParameter(reference1, "reference1");
        this.reference1 = reference1;
        this.additionalReferences = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ References copy$default(References references, String str, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = references.reference1;
        }
        if ((i2 & 2) != 0) {
            list = references.additionalReferences;
        }
        return references.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getReference1() {
        return this.reference1;
    }

    public final List<String> component2() {
        return this.additionalReferences;
    }

    public final References copy(String reference1, List<String> additionalReferences) {
        Intrinsics.checkNotNullParameter(reference1, "reference1");
        return new References(reference1, additionalReferences);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof References)) {
            return false;
        }
        References references = (References) other;
        return Intrinsics.areEqual(this.reference1, references.reference1) && Intrinsics.areEqual(this.additionalReferences, references.additionalReferences);
    }

    public final List<String> getAdditionalReferences() {
        return this.additionalReferences;
    }

    public final String getReference1() {
        return this.reference1;
    }

    public int hashCode() {
        int iHashCode = this.reference1.hashCode() * 31;
        List<String> list = this.additionalReferences;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        return FragmentTransaction$$ExternalSyntheticOutline0.m("References(reference1=", this.reference1, ", additionalReferences=", CrashDetailKeys.CLOSED_PARENTHESIS, this.additionalReferences);
    }
}
