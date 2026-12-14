package com.amazon.device.crashmanager.utils;

import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.activity.result.ActivityResultRegistry$$ExternalSyntheticOutline0;
import androidx.camera.core.impl.utils.Exif$$ExternalSyntheticOutline0;
import com.amazon.dp.logger.DPLogger;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes23.dex */
public class DropboxCrashDescriptorDedupeUtil implements CrashDescriptorDedupeUtil {
    private static final String KEY_DESCRIPTORS = "CrashDescriptors";
    private static final String KEY_SEPARATOR = "#";
    private static final DPLogger log = new DPLogger("CrashManager1stParty.DedupeUtil");
    private final Map<String, Integer> mDescriptorMap = new HashMap();
    private final SharedPreferences mSharedPreferences;

    public DropboxCrashDescriptorDedupeUtil(SharedPreferences sharedPreferences) {
        this.mSharedPreferences = sharedPreferences;
        loadFromSharedPreference();
    }

    private void loadFromSharedPreference() {
        String string = this.mSharedPreferences.getString(KEY_DESCRIPTORS, null);
        if (!TextUtils.isEmpty(string)) {
            for (String str : string.split(" ")) {
                try {
                    int i2 = this.mSharedPreferences.getInt(str, 0);
                    if (i2 > 0) {
                        this.mDescriptorMap.put(str, Integer.valueOf(i2));
                    }
                } catch (ClassCastException e2) {
                    log.warn("loadFromSharedPreferences", "Error retrieving descriptor.", e2);
                }
            }
        }
        log.debug("loadFromSharedPreference", "finish loading, map size = " + this.mDescriptorMap.size(), new Object[0]);
    }

    @Override // com.amazon.device.crashmanager.utils.CrashDescriptorDedupeUtil
    public void clearAll() {
        this.mSharedPreferences.edit().clear().commit();
    }

    @Override // com.amazon.device.crashmanager.utils.CrashDescriptorDedupeUtil
    public boolean contains(String str, String str2) {
        return getCount(str, str2) > 0;
    }

    @Override // com.amazon.device.crashmanager.utils.CrashDescriptorDedupeUtil
    public int getCount(String str, String str2) {
        return this.mSharedPreferences.getInt(Exif$$ExternalSyntheticOutline0.m(str, "#", str2), 0);
    }

    @Override // com.amazon.device.crashmanager.utils.CrashDescriptorDedupeUtil
    public void increaseCounter(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        String strM = Exif$$ExternalSyntheticOutline0.m(str, "#", str2);
        Map<String, Integer> map = this.mDescriptorMap;
        map.put(strM, Integer.valueOf(map.get(strM) != null ? 1 + this.mDescriptorMap.get(strM).intValue() : 1));
        DPLogger dPLogger = log;
        StringBuilder sbM = ActivityResultRegistry$$ExternalSyntheticOutline0.m("increaseCounter, descriptor=", strM, " counter=");
        sbM.append(this.mDescriptorMap.get(strM));
        dPLogger.debug("increaseCounter", sbM.toString(), new Object[0]);
    }

    @Override // com.amazon.device.crashmanager.utils.CrashDescriptorDedupeUtil
    public void persistCrashDescriptors() {
        SharedPreferences.Editor editorEdit = this.mSharedPreferences.edit();
        editorEdit.clear();
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, Integer> entry : this.mDescriptorMap.entrySet()) {
            log.debug("saveToSharedPreferences", "Save Key =", entry.getKey());
            sb.append(entry.getKey());
            sb.append(" ");
            if (entry.getValue() != null) {
                editorEdit.putInt(entry.getKey(), entry.getValue().intValue());
            }
        }
        editorEdit.putString(KEY_DESCRIPTORS, sb.toString());
        editorEdit.commit();
    }

    @Override // com.amazon.device.crashmanager.utils.CrashDescriptorDedupeUtil
    public void prune(String str, String str2) {
        this.mSharedPreferences.edit().remove(Exif$$ExternalSyntheticOutline0.m(str, "#", str2)).commit();
    }

    @Override // com.amazon.device.crashmanager.utils.CrashDescriptorDedupeUtil
    public void prune(String str, String str2, int i2) {
        prune(str, str2);
    }
}
