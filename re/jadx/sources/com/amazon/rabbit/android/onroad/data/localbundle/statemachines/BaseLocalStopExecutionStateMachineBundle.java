package com.amazon.rabbit.android.onroad.data.localbundle.statemachines;

import androidx.room.RoomMasterTable$$ExternalSyntheticOutline0;
import com.amazon.rabbit.data.synchronizers.LocalStateMachineBundle;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BaseLocalStopExecutionStateMachineBundle.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J\u0015\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0002\b\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0002\b\fJ1\u0010\r\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u000ej\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b`\u000f2\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0002\b\u0010¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/onroad/data/localbundle/statemachines/BaseLocalStopExecutionStateMachineBundle;", "", "<init>", "()V", "getLocalStateMachineBundles", "", "Lcom/amazon/rabbit/data/synchronizers/LocalStateMachineBundle;", "getStateMachinePath", "", "name", "getStateMachinePath$RabbitAndroidOnRoad_release", "getAspectsFilePath", "getAspectsFilePath$RabbitAndroidOnRoad_release", "getAspectFilesMap", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "getAspectFilesMap$RabbitAndroidOnRoad_release", "Companion", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class BaseLocalStopExecutionStateMachineBundle {
    private static final String ASPECTS_FILE = "aspects.json";
    private static final String QUERIES_DIRECTORY = "aspects";
    private static final String QUERIES_FILE = "queries.json";
    private static final String STATE_MACHINE_DIRECTORY = "main";
    private static final String STATE_MACHINE_FILE = "statemachine.json";

    public final HashMap<String, String> getAspectFilesMap$RabbitAndroidOnRoad_release(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        HashMap<String, String> map = new HashMap<>();
        map.put("queries.json", "main/" + name + "/aspects/queries.json");
        return map;
    }

    public final String getAspectsFilePath$RabbitAndroidOnRoad_release(String name) {
        return RoomMasterTable$$ExternalSyntheticOutline0.m(name, "name", "main/", name, "/aspects.json");
    }

    public abstract List<LocalStateMachineBundle> getLocalStateMachineBundles();

    public final String getStateMachinePath$RabbitAndroidOnRoad_release(String name) {
        return RoomMasterTable$$ExternalSyntheticOutline0.m(name, "name", "main/", name, "/statemachine.json");
    }
}
