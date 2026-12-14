package com.amazon.switchyard.mads.sdk.state;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import com.amazon.device.crashmanager.processor.JavaCrashArtifactProcessor$$ExternalSyntheticOutline0;
import com.amazon.identity.auth.device.api.AccountChangeEvent;
import com.amazon.identity.auth.device.api.MAPAccountManager;
import com.amazon.switchyard.mads.sdk.model.AppManifest;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes18.dex */
final class UpdateStateMachineImpl implements UpdateStateMachine, MAPAccountManager.MAPAccountChangeObserver {
    private static final String KEY_MANIFEST = "currentManifest";
    private static final String KEY_STATE = "currentState";
    private static final String KEY_TIME = "timestamp";
    private static final String SUFFIX = "-mads-state";
    private static final String TAG = "UpdateStateMachineImpl";
    private static final long TWELVE_HOURS = 43200000;
    private AppManifest currentManifest;
    private UpdateState currentState;
    private String fileName;
    private SharedPreferences sharedPreferences;
    private long timestamp;

    private void readState() {
        SharedPreferences sharedPreferences = this.sharedPreferences;
        if (sharedPreferences == null) {
            return;
        }
        this.timestamp = sharedPreferences.getLong("timestamp", 0L);
        if (resetIfTimedOut()) {
            return;
        }
        this.currentState = UpdateState.valueOf(this.sharedPreferences.getString(KEY_STATE, UpdateState.CHECK_FOR_UPDATE.name()));
        String string = this.sharedPreferences.getString(KEY_MANIFEST, "");
        if (TextUtils.isEmpty(string)) {
            return;
        }
        try {
            this.currentManifest = AppManifest.buildResponse(new JSONObject(string));
        } catch (JSONException e2) {
            Log.e(TAG, e2.getLocalizedMessage(), e2);
        }
    }

    private boolean resetIfTimedOut() {
        boolean z2 = this.timestamp + 43200000 < System.currentTimeMillis();
        if (z2) {
            reset();
        }
        return z2;
    }

    private void writeState() {
        SharedPreferences sharedPreferences = this.sharedPreferences;
        if (sharedPreferences == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.timestamp = jCurrentTimeMillis;
        editorEdit.putLong("timestamp", jCurrentTimeMillis);
        editorEdit.putString(KEY_STATE, this.currentState.name());
        try {
            editorEdit.putString(KEY_MANIFEST, AppManifest.toJson(this.currentManifest).toString());
        } catch (JSONException e2) {
            Log.e(TAG, e2.getLocalizedMessage(), e2);
        }
        editorEdit.apply();
    }

    @Override // com.amazon.switchyard.mads.sdk.state.UpdateStateMachine
    public AppManifest getCurrentManifest() {
        resetIfTimedOut();
        return this.currentManifest;
    }

    @Override // com.amazon.switchyard.mads.sdk.state.UpdateStateMachine
    public UpdateState getCurrentState() {
        resetIfTimedOut();
        return this.currentState;
    }

    @Override // com.amazon.switchyard.mads.sdk.state.UpdateStateMachine
    public void initCache(Context context, String str) {
        String strM = JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, SUFFIX);
        this.fileName = strM;
        this.sharedPreferences = context.getSharedPreferences(strM, 0);
        readState();
        new MAPAccountManager(context.getApplicationContext()).registerAccountChangeObserver(this);
    }

    @Override // com.amazon.identity.auth.device.api.MAPAccountManager.MAPAccountChangeObserver
    public void onAccountChange(AccountChangeEvent accountChangeEvent) {
        if (accountChangeEvent.getCurrentAccount() == null) {
            reset();
        }
    }

    @Override // com.amazon.switchyard.mads.sdk.state.UpdateStateMachine
    public void reset() {
        this.currentManifest = null;
        this.currentState = UpdateState.CHECK_FOR_UPDATE;
        this.timestamp = System.currentTimeMillis();
        SharedPreferences sharedPreferences = this.sharedPreferences;
        if (sharedPreferences != null) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.clear();
            editorEdit.commit();
        }
    }

    @Override // com.amazon.switchyard.mads.sdk.state.UpdateStateMachine
    public void setCurrentManifest(AppManifest appManifest) {
        this.currentManifest = appManifest;
    }

    @Override // com.amazon.switchyard.mads.sdk.state.UpdateStateMachine
    public boolean toState(UpdateState updateState) {
        UpdateState updateState2 = this.currentState;
        if (updateState2 == null || updateState == null) {
            this.currentState = UpdateState.CHECK_FOR_UPDATE;
            return false;
        }
        Objects.toString(updateState2);
        updateState.toString();
        if (this.currentState.equals(updateState)) {
            return true;
        }
        if (!updateState.equals(UpdateState.CHECK_FOR_UPDATE) && !updateState.getCanTransitionFrom().contains(this.currentState)) {
            return false;
        }
        this.currentState = updateState;
        writeState();
        return true;
    }
}
