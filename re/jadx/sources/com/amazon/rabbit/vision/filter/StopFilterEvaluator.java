package com.amazon.rabbit.vision.filter;

import com.amazon.rabbit.android.data.stops.MagicStopsDaoConstants;
import com.amazon.rabbit.android.data.stops.model.Stop;
import com.amazon.rabbit.vision.model.RecordingTask;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: StopFilterEvaluator.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J6\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00050\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0005H&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/vision/filter/StopFilterEvaluator;", "", "evaluateRecordingTasks", "", "", "", "recordingTasks", "Lcom/amazon/rabbit/vision/model/RecordingTask;", MagicStopsDaoConstants.TABLE_STOPS, "Lcom/amazon/rabbit/android/data/stops/model/Stop;", "RabbitAndroidVision_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface StopFilterEvaluator {
    Map<String, List<String>> evaluateRecordingTasks(List<RecordingTask> recordingTasks, List<? extends Stop> stops);
}
