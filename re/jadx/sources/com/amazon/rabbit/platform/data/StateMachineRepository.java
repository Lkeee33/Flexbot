package com.amazon.rabbit.platform.data;

import androidx.exifinterface.media.ExifInterface;
import com.amazon.rabbit.android.guidance.DriverGuidanceExecutorFragmentKt;
import com.amazon.rabbit.platform.tasks.statemachine.StateMachineDependencyBundle;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: StateMachineRepository.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005H&J\u0018\u0010\t\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005H&J\u0010\u0010\n\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005H&J\b\u0010\f\u001a\u00020\u0007H&J\u0016\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H&J)\u0010\u0012\u001a\u0002H\u0013\"\u0004\b\u0000\u0010\u00132\u0006\u0010\u0014\u001a\u00020\u00052\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00130\u0016H&¢\u0006\u0002\u0010\u0017¨\u0006\u0018À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/platform/data/StateMachineRepository;", "", "getStateMachine", "Lcom/amazon/rabbit/platform/data/StateMachineBundle;", DriverGuidanceExecutorFragmentKt.STATE_MACHINE_NAME, "", "createSandbox", "", "uid", "getSandboxDataPath", "getSandboxAspectsDirPath", "removeSandbox", "clearAllStateMachineData", "verifyStateMachineDependencies", "", "dependencyBundles", "", "Lcom/amazon/rabbit/platform/tasks/statemachine/StateMachineDependencyBundle;", "getAspectFile", ExifInterface.GPS_DIRECTION_TRUE, "aspectFilePath", "clz", "Ljava/lang/Class;", "(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;", "RabbitPlatformInternal-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface StateMachineRepository {
    void clearAllStateMachineData();

    void createSandbox(String stateMachineName, String uid);

    <T> T getAspectFile(String aspectFilePath, Class<T> clz) throws GeneralSecurityException, IOException;

    String getSandboxAspectsDirPath(String stateMachineName);

    String getSandboxDataPath(String stateMachineName, String uid);

    StateMachineBundle getStateMachine(String stateMachineName);

    void removeSandbox(String stateMachineName, String uid);

    boolean verifyStateMachineDependencies(List<StateMachineDependencyBundle> dependencyBundles);
}
