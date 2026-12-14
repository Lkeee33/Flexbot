package com.amazon.rabbit.platform.data;

import androidx.exifinterface.media.ExifInterface;
import com.amazon.rabbit.android.guidance.DriverGuidanceExecutorFragmentKt;
import com.amazon.rabbit.platform.tasks.statemachine.StateMachineDependencyBundle;
import com.amazon.rabbitkirchhoff.locationcadence.LocationCadenceMessageParser;
import java.io.IOException;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: StateMachineDao.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J)\u0010\u0006\u001a\u0002H\u0007\"\u0004\b\u0000\u0010\u00072\u0006\u0010\b\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u00070\nH&¢\u0006\u0002\u0010\u000bJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0003H&J>\u0010\f\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0018\b\u0002\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u0013H&J\u0018\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0005H&J\u0018\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0005H&J\u0018\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0005H&J\u0010\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0019\u001a\u00020\rH&J\u0016\u0010\u001a\u001a\u00020\u001b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH&¨\u0006\u001fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/platform/data/StateMachineDao;", "", "getStateMachine", "Lcom/amazon/rabbit/platform/data/StateMachineBundle;", DriverGuidanceExecutorFragmentKt.STATE_MACHINE_NAME, "", "getAspectFile", ExifInterface.GPS_DIRECTION_TRUE, "aspectFilePath", "clz", "Ljava/lang/Class;", "(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;", "putStateMachine", "", "stateMachineBundle", LocationCadenceMessageParser.KEY_STREAM, "Ljava/io/InputStream;", "aspectsStream", "aspectFilesStream", "", "createSandbox", "uid", "removeSandbox", "getSandboxDataPath", "getSandboxAspectsDirPath", "clearAllStateMachineData", "verifyStateMachineDependencies", "", "dependencyBundles", "", "Lcom/amazon/rabbit/platform/tasks/statemachine/StateMachineDependencyBundle;", "RabbitPlatformInternal-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface StateMachineDao {

    /* JADX INFO: compiled from: StateMachineDao.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void putStateMachine$default(StateMachineDao stateMachineDao, String str, InputStream inputStream, InputStream inputStream2, Map map, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: putStateMachine");
        }
        if ((i2 & 8) != 0) {
            map = null;
        }
        stateMachineDao.putStateMachine(str, inputStream, inputStream2, map);
    }

    void clearAllStateMachineData();

    void createSandbox(String stateMachineName, String uid);

    <T> T getAspectFile(String aspectFilePath, Class<T> clz) throws GeneralSecurityException, IOException;

    String getSandboxAspectsDirPath(String stateMachineName);

    String getSandboxDataPath(String stateMachineName, String uid);

    StateMachineBundle getStateMachine(String stateMachineName);

    void putStateMachine(StateMachineBundle stateMachineBundle);

    void putStateMachine(String stateMachineName, InputStream stream, InputStream aspectsStream, Map<String, ? extends InputStream> aspectFilesStream);

    void removeSandbox(String stateMachineName, String uid);

    boolean verifyStateMachineDependencies(List<StateMachineDependencyBundle> dependencyBundles);
}
