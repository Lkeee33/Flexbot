package androidx.window.area.reflectionguard;

import android.content.Context;
import android.view.View;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes22.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public interface ExtensionWindowAreaPresentationRequirements {
    Context getPresentationContext();

    void setPresentationView(View view);
}
