package com.google.android.material.search;

import com.amazon.rabbit.android.presentation.navigation.NavigationActivity;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes12.dex */
public final /* synthetic */ class SearchView$$ExternalSyntheticLambda4 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ SearchView$$ExternalSyntheticLambda4(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((SearchView) obj).show();
                break;
            case 1:
                ((Function0) obj).invoke();
                break;
            default:
                ((NavigationActivity) obj).lambda$showTravelUi$34();
                break;
        }
    }
}
