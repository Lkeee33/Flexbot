package androidx.compose.material3;

import androidx.annotation.IntRange;
import kotlin.Metadata;

/* JADX INFO: compiled from: TimePicker.kt */
/* JADX INFO: loaded from: classes13.dex */
@ExperimentalMaterial3Api
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001R\u001a\u0010\u0002\u001a\u00020\u00038gX¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\u00038gX¦\u000e¢\u0006\f\u001a\u0004\b\t\u0010\u0005\"\u0004\b\n\u0010\u0007R\u0018\u0010\u000b\u001a\u00020\fX¦\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0010\u001a\u00020\u0011X¦\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u0005\"\u0004\b\u0013\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0014À\u0006\u0001"}, d2 = {"Landroidx/compose/material3/TimePickerState;", "", "minute", "", "getMinute", "()I", "setMinute", "(I)V", "hour", "getHour", "setHour", "is24hour", "", "()Z", "set24hour", "(Z)V", "selection", "Landroidx/compose/material3/TimePickerSelectionMode;", "getSelection-yecRtBI", "setSelection-6_8s6DQ", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface TimePickerState {
    @IntRange(from = 0, to = 23)
    int getHour();

    @IntRange(from = 0, to = 59)
    int getMinute();

    /* JADX INFO: renamed from: getSelection-yecRtBI */
    int mo3053getSelectionyecRtBI();

    boolean is24hour();

    void set24hour(boolean z2);

    void setHour(@IntRange(from = 0, to = 23) int i2);

    void setMinute(@IntRange(from = 0, to = 59) int i2);

    /* JADX INFO: renamed from: setSelection-6_8s6DQ */
    void mo3055setSelection6_8s6DQ(int i2);
}
