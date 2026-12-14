package com.bugsnag.android;

import androidx.camera.core.impl.utils.Exif$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazonaws.services.s3.model.InstructionFileId;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes27.dex */
public final class NativeStackDeserializer {
    public final Collection<String> projectPackages;

    public NativeStackDeserializer(Collection collection) {
        this.projectPackages = collection;
    }

    public final List<Stackframe> deserialize(Map<String, Object> map) {
        String str;
        List<Map> list = (List) MapUtils.getOrThrow(map, "nativeStack");
        ArrayList arrayList = new ArrayList(list.size());
        for (Map map2 : list) {
            String str2 = (String) MapUtils.getOrNull(map2, "methodName");
            String str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            String str4 = (String) MapUtils.getOrNull(map2, CrashDetailKeys.CLASS_NAME, "class");
            String strM = Exif$$ExternalSyntheticOutline0.m(str4, InstructionFileId.DOT, str2);
            if (str4 == null) {
                str = str2;
            } else {
                str3 = str4;
                str = strM;
            }
            String str5 = (String) MapUtils.getOrNull(map2, "fileName", "file");
            Number number = (Number) MapUtils.getOrNull(map2, "lineNumber");
            Stacktrace.Companion.getClass();
            Stackframe stackframe = new Stackframe(str, str5, number, Stacktrace.Companion.inProject(str3, this.projectPackages), 48);
            stackframe.type = ErrorType.ANDROID;
            arrayList.add(stackframe);
        }
        return new Stacktrace(arrayList).trace;
    }
}
