package aws.smithy.kotlin.runtime;

import a.G$$ExternalSyntheticOutline0;
import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Exceptions.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class ClientErrorContext {
    public final String formatted;
    public final String value;

    public ClientErrorContext(String value) {
        Intrinsics.checkNotNullParameter("Early retry termination", "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.value = value;
        this.formatted = TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Early retry termination: ", value);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ClientErrorContext.class != obj.getClass()) {
            return false;
        }
        return Intrinsics.areEqual("Early retry termination", "Early retry termination") && Intrinsics.areEqual(this.value, ((ClientErrorContext) obj).value);
    }

    public final int hashCode() {
        return this.value.hashCode() - 1056431119;
    }

    public final String toString() {
        return G$$ExternalSyntheticOutline0.m(new StringBuilder("ClientErrorContext(key='Early retry termination', value='"), this.value, "')");
    }
}
