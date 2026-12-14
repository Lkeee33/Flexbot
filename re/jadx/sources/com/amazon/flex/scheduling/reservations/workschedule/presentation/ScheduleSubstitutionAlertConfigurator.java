package com.amazon.flex.scheduling.reservations.workschedule.presentation;

import android.view.View;
import androidx.exifinterface.media.ExifInterface;
import com.amazon.flex.scheduling.reservations.workschedule.data.SubstitutionStatusAlert;
import kotlin.Metadata;

/* JADX INFO: compiled from: ScheduleSubstitutionAlertConfigurator.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003J\u001d\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\bH&¢\u0006\u0002\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/reservations/workschedule/presentation/ScheduleSubstitutionAlertConfigurator;", ExifInterface.GPS_DIRECTION_TRUE, "Landroid/view/View;", "", "configureForStatus", "", "view", "statusAlert", "Lcom/amazon/flex/scheduling/reservations/workschedule/data/SubstitutionStatusAlert;", "(Landroid/view/View;Lcom/amazon/flex/scheduling/reservations/workschedule/data/SubstitutionStatusAlert;)V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ScheduleSubstitutionAlertConfigurator<T extends View> {
    void configureForStatus(T view, SubstitutionStatusAlert statusAlert);
}
