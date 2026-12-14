package com.amazon.flex.scheduling.reservations.workschedule.data.repository;

import androidx.annotation.WorkerThread;
import com.amazon.flex.scheduling.data.repository.RepositoryResult;
import com.amazon.flex.scheduling.data.schedule.failures.ReservationFailure;
import com.amazon.omwbuseyservice.ScheduledAssignment;
import com.amazon.rabbit.android.data.commonModels.TimeOfDay;
import com.amazon.rabbit.android.data.gateway.GatewayException;
import com.amazon.rabbit.android.data.gateway.NetworkFailureException;
import com.amazon.rabbit.android.presentation.core.Extras;
import com.amazon.rabbit.android.shared.data.workschedule.model.AvailableRange;
import com.amazon.rabbit.android.shared.data.workschedule.model.DayOfWeek;
import com.withpersona.sdk2.inquiry.network.dto.InquiryField;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlinx.coroutines.flow.StateFlow;
import org.joda.time.DateTime;
import org.joda.time.LocalDate;

/* JADX INFO: compiled from: ScheduleRepository.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\t\bf\u0018\u00002\u00020\u0001J\b\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\u000bH&J\b\u0010\r\u001a\u00020\u000bH'J\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010H'J\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0012\u001a\u00020\u0013H'J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0012\u001a\u00020\u0013H'J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0016\u001a\u00020\u0017H'J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u000f\u001a\u00020\u0010H'J\u0016\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00052\u0006\u0010\u001b\u001a\u00020\u001cH'J\u001e\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00052\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH'J\u0010\u0010\u001f\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020!H'J\n\u0010\"\u001a\u0004\u0018\u00010\u0017H'J\u0010\u0010#\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\u0017H'J\b\u0010%\u001a\u00020\u000bH'J\b\u0010&\u001a\u00020\u000bH'J\n\u0010'\u001a\u0004\u0018\u00010\u0013H'J\u0010\u0010(\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020\u0006H'R*\u0010\u0002\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00070\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006*À\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/reservations/workschedule/data/repository/ScheduleRepository;", "", "data", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/amazon/flex/scheduling/data/repository/RepositoryResult;", "", "Lcom/amazon/omwbuseyservice/ScheduledAssignment;", "Lcom/amazon/flex/scheduling/data/schedule/failures/ReservationFailure;", "getData", "()Lkotlinx/coroutines/flow/StateFlow;", "refresh", "", "refreshForSubstitute", "fetchAndStoreScheduledAssignments", "getScheduleFromCache", InquiryField.DateField.TYPE, "Lorg/joda/time/LocalDate;", "getFutureSchedule", "dateTime", "Lorg/joda/time/DateTime;", "getUnstartedFutureSchedule", "getScheduledAssignmentById", "scheduledAssignmentId", "", "getUpcomingSchedule", "getTimeBlocks", "Lcom/amazon/rabbit/android/shared/data/workschedule/model/AvailableRange;", "dayOfWeek", "Lcom/amazon/rabbit/android/shared/data/workschedule/model/DayOfWeek;", Extras.INSTANT_OFFER_START_TIME, "Lcom/amazon/rabbit/android/data/commonModels/TimeOfDay;", "deleteSchedule", "startTimeInMillis", "", "getVersion", "storeVersion", "version", "clearSchedule", "clearPreferences", "getLastAcknowledgedLateScheduleStartTime", "storeLastAcknowledgedLateSchedule", "scheduledAssignment", "FlexSchedulingShared-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ScheduleRepository {

    /* JADX INFO: compiled from: ScheduleRepository.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ List getScheduleFromCache$default(ScheduleRepository scheduleRepository, LocalDate localDate, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getScheduleFromCache");
        }
        if ((i2 & 1) != 0) {
            localDate = null;
        }
        return scheduleRepository.getScheduleFromCache(localDate);
    }

    @WorkerThread
    void clearPreferences();

    @WorkerThread
    void clearSchedule();

    @WorkerThread
    void deleteSchedule(long startTimeInMillis);

    @Deprecated
    @WorkerThread
    void fetchAndStoreScheduledAssignments() throws NetworkFailureException, GatewayException;

    StateFlow<RepositoryResult<List<ScheduledAssignment>, ReservationFailure>> getData();

    @WorkerThread
    List<ScheduledAssignment> getFutureSchedule(DateTime dateTime);

    @WorkerThread
    DateTime getLastAcknowledgedLateScheduleStartTime();

    @WorkerThread
    List<ScheduledAssignment> getScheduleFromCache(LocalDate date);

    @WorkerThread
    ScheduledAssignment getScheduledAssignmentById(String scheduledAssignmentId);

    @WorkerThread
    List<AvailableRange> getTimeBlocks(DayOfWeek dayOfWeek);

    @WorkerThread
    List<AvailableRange> getTimeBlocks(DayOfWeek dayOfWeek, TimeOfDay startTime);

    @WorkerThread
    List<ScheduledAssignment> getUnstartedFutureSchedule(DateTime dateTime);

    @WorkerThread
    List<ScheduledAssignment> getUpcomingSchedule(LocalDate date);

    @WorkerThread
    String getVersion();

    void refresh();

    void refreshForSubstitute();

    @WorkerThread
    void storeLastAcknowledgedLateSchedule(ScheduledAssignment scheduledAssignment);

    @WorkerThread
    void storeVersion(String version);
}
