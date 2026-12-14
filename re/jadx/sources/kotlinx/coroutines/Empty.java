package kotlinx.coroutines;

import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class Empty implements Incomplete {
    public final boolean isActive;

    public Empty(boolean z2) {
        this.isActive = z2;
    }

    @Override // kotlinx.coroutines.Incomplete
    public final NodeList getList() {
        return null;
    }

    @Override // kotlinx.coroutines.Incomplete
    public final boolean isActive() {
        return this.isActive;
    }

    public final String toString() {
        return TwilightCalculator$$ExternalSyntheticOutline0.m(AbstractJsonLexerKt.END_OBJ, this.isActive ? "Active" : "New", new StringBuilder("Empty{"));
    }
}
