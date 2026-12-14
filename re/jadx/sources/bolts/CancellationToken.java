package bolts;

import androidx.core.provider.FontRequest$$ExternalSyntheticOutline0;
import java.util.Locale;

/* JADX INFO: loaded from: classes22.dex */
public final class CancellationToken {
    public final CancellationTokenSource tokenSource;

    public CancellationToken(CancellationTokenSource cancellationTokenSource) {
        this.tokenSource = cancellationTokenSource;
    }

    public final String toString() {
        Locale locale = Locale.US;
        StringBuilder sbM = FontRequest$$ExternalSyntheticOutline0.m(CancellationToken.class.getName(), "@", Integer.toHexString(hashCode()), "[cancellationRequested=", Boolean.toString(this.tokenSource.isCancellationRequested()));
        sbM.append("]");
        return sbM.toString();
    }
}
