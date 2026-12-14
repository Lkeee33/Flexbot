package com.amazon.rabbit.pickup.data;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.datastore.DataStoreDelegateKt$$ExternalSyntheticOutline0;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.amazon.rabbit.android.data.preferences.RabbitPreferences;
import com.amazon.rabbit.android.data.preferences.Scope;
import com.amazon.rabbit.android.log.RLog;
import com.withpersona.sdk2.commonmark.parser.Parser$Builder$$ExternalSyntheticLambda0;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes16.dex */
@Singleton
public class NodeMetadataStore implements RabbitPreferences {
    private static final String NODE_START_OF_WORK_INFO_FLOW_COMPLETION_TAG = "StartOfWorkInfoStateMachineCompletionFlag";
    private static final String SESSION_ID_PREF_TAG = "NodeMetadataSessionId";
    private static final String TAG = "NodeMetadataStore";
    private final LocalBroadcastManager mLocalBroadcastManager;
    private final SharedPreferences mSharedPreferences;

    @Inject
    public NodeMetadataStore(Context context) {
        this.mSharedPreferences = context.getSharedPreferences(TAG, 0);
        this.mLocalBroadcastManager = LocalBroadcastManager.getInstance(context);
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public void clear() {
        this.mSharedPreferences.edit().clear().commit();
    }

    public boolean getNodeStartOfWorkInfoFlowCompletionFlag() {
        boolean z2 = this.mSharedPreferences.getBoolean(NODE_START_OF_WORK_INFO_FLOW_COMPLETION_TAG, false);
        Boolean boolValueOf = Boolean.valueOf(z2);
        RLog.i(TAG, "[NODE] get StartOfWork Info StateMachine Completion Status: " + boolValueOf);
        return z2;
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public Scope getScope() {
        return Scope.TRANSPORTER;
    }

    public String getStoredSessionId() {
        String string = this.mSharedPreferences.getString(SESSION_ID_PREF_TAG, "");
        DataStoreDelegateKt$$ExternalSyntheticOutline0.m("[NODE] stored session ID: ", string, TAG);
        return string;
    }

    public void setNodeStartOfWorkInfoFlowCompletionFlag(boolean z2) {
        Parser$Builder$$ExternalSyntheticLambda0.m("[NODE] setting Node StartOfWork Info StateMachine Completion Status: ", TAG, z2);
        SharedPreferences.Editor editorEdit = this.mSharedPreferences.edit();
        editorEdit.putBoolean(NODE_START_OF_WORK_INFO_FLOW_COMPLETION_TAG, z2);
        editorEdit.commit();
    }

    public void setStoredSessionId(String str) {
        DataStoreDelegateKt$$ExternalSyntheticOutline0.m("[NODE] setting current session ID: ", str, TAG);
        SharedPreferences.Editor editorEdit = this.mSharedPreferences.edit();
        editorEdit.putString(SESSION_ID_PREF_TAG, str);
        editorEdit.commit();
    }
}
