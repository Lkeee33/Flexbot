package com.amazon.geospatial.ui;

import androidx.appcompat.app.AppCompatActivity;
import com.amazon.rabbit.android.presentation.core.BreaksDrawerUtil;
import com.amazon.rabbit.android.presentation.instant.offers.IOHomeScreenFragment;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class MapViewTextWidget$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ MapViewTextWidget$$ExternalSyntheticLambda1(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                MapViewTextWidget.collapse$lambda$0((MapViewTextWidget) obj);
                break;
            case 1:
                BreaksDrawerUtil.C21691.success$lambda$0$0((AppCompatActivity) obj);
                break;
            default:
                ((IOHomeScreenFragment) obj).lambda$onActivityResult$8();
                break;
        }
    }
}
