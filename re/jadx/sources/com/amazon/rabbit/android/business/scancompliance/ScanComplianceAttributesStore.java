package com.amazon.rabbit.android.business.scancompliance;

import android.content.Context;
import android.content.SharedPreferences;
import com.amazon.rabbit.android.data.preferences.RabbitPreferences;
import com.amazon.rabbit.android.data.preferences.Scope;
import com.amazon.rabbit.android.data.ptrs.model.TransportRequest;
import com.amazon.rabbit.itinerarycontract.tr.TransportObjectState;
import com.google.android.gms.internal.clearcut.zzaz$$ExternalSyntheticOutline0;
import com.withpersona.sdk2.commonmark.parser.Parser$Builder$$ExternalSyntheticLambda0;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes28.dex */
@Singleton
public class ScanComplianceAttributesStore implements RabbitPreferences {
    private static final String CUSTOMER_PHONE_NUMBER_USED = "customer_phone_number_used";
    private static final String MASKED_NUMBER_OFFLINE_COUNTER = "masked_number_offline_counter";
    private static final String OFFLINE_MARKED_TRIDS_KEY = "offline_marked_trIds";
    private static final String SHARED_PREF_FILE = "rabbit_telephony_shared_pref_file";
    private static final String TAG = "ScanComplianceAttributesStore";
    private final Context mContext;

    /* JADX INFO: renamed from: com.amazon.rabbit.android.business.scancompliance.ScanComplianceAttributesStore$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$amazon$rabbit$itinerarycontract$tr$TransportObjectState;

        static {
            int[] iArr = new int[TransportObjectState.values().length];
            $SwitchMap$com$amazon$rabbit$itinerarycontract$tr$TransportObjectState = iArr;
            try {
                iArr[TransportObjectState.DELIVERED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$amazon$rabbit$itinerarycontract$tr$TransportObjectState[TransportObjectState.PICKED_UP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$amazon$rabbit$itinerarycontract$tr$TransportObjectState[TransportObjectState.PICKUP_FAILED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$amazon$rabbit$itinerarycontract$tr$TransportObjectState[TransportObjectState.REJECTED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    @Inject
    public ScanComplianceAttributesStore(Context context) {
        this.mContext = context;
    }

    private void clearSharedPreferencesMaskedNumber(String str) {
        if (getSharedPrefs().contains(str + CUSTOMER_PHONE_NUMBER_USED)) {
            SharedPreferences.Editor editorEdit = getSharedPrefs().edit();
            editorEdit.remove(str + MASKED_NUMBER_OFFLINE_COUNTER);
            editorEdit.remove(str + CUSTOMER_PHONE_NUMBER_USED);
            editorEdit.apply();
        }
    }

    private SharedPreferences getSharedPrefs() {
        return this.mContext.getSharedPreferences(SHARED_PREF_FILE, 0);
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public void clear() {
        zzaz$$ExternalSyntheticOutline0.m(getSharedPrefs());
    }

    public void clearSharedPreferencesForMaskedNumber(TransportRequest transportRequest) {
        int i2 = AnonymousClass1.$SwitchMap$com$amazon$rabbit$itinerarycontract$tr$TransportObjectState[transportRequest.getTransportObjectState().ordinal()];
        if (i2 == 1) {
            clearSharedPreferencesMaskedNumber(transportRequest.getDestinationAddress().addressId);
            return;
        }
        if (i2 == 2) {
            clearSharedPreferencesMaskedNumber(transportRequest.getSourceAddress().addressId);
            return;
        }
        if (i2 == 3) {
            clearSharedPreferencesMaskedNumber(transportRequest.getSourceAddress().addressId);
        } else {
            if (i2 != 4) {
                return;
            }
            if (TransportRequest.isTRTypePickUp(transportRequest)) {
                clearSharedPreferencesMaskedNumber(transportRequest.getSourceAddress().addressId);
            } else {
                clearSharedPreferencesMaskedNumber(transportRequest.getDestinationAddress().addressId);
            }
        }
    }

    public boolean getIsFallbackToCustomerPhoneNumberForAddress(String str) {
        boolean z2 = getSharedPrefs().getBoolean(str + CUSTOMER_PHONE_NUMBER_USED, false);
        Parser$Builder$$ExternalSyntheticLambda0.m("is fallback happened to dialer: ", TAG, z2);
        return z2;
    }

    public int getMaskedNumberCounter(String str) {
        return getSharedPrefs().getInt(str + MASKED_NUMBER_OFFLINE_COUNTER, 0);
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public Scope getScope() {
        return Scope.ON_DUTY_SESSION;
    }

    public Set<String> getTRIdSetOfTRsMarkedOffline() {
        return getSharedPrefs().getStringSet(OFFLINE_MARKED_TRIDS_KEY, new HashSet());
    }

    public void removeTRIdFromTRIdsMarkedInOfflineMode(TransportRequest transportRequest) {
        Set<String> tRIdSetOfTRsMarkedOffline = getTRIdSetOfTRsMarkedOffline();
        tRIdSetOfTRsMarkedOffline.remove(transportRequest.getTransportRequestId());
        storeTRIdsMarkedInOfflineMode(tRIdSetOfTRsMarkedOffline);
    }

    public void storeIsFallbackToCustomerPhoneNumberForAddress(boolean z2, String str) {
        SharedPreferences.Editor editorEdit = getSharedPrefs().edit();
        editorEdit.putBoolean(str + CUSTOMER_PHONE_NUMBER_USED, z2);
        editorEdit.apply();
    }

    public void storeMaskedNumberCounter(int i2, String str) {
        SharedPreferences.Editor editorEdit = getSharedPrefs().edit();
        editorEdit.putInt(str + MASKED_NUMBER_OFFLINE_COUNTER, i2);
        editorEdit.apply();
    }

    public void storeTRIdsMarkedInOfflineMode(Collection<String> collection) {
        SharedPreferences.Editor editorEdit = getSharedPrefs().edit();
        Set<String> tRIdSetOfTRsMarkedOffline = getTRIdSetOfTRsMarkedOffline();
        tRIdSetOfTRsMarkedOffline.addAll(collection);
        editorEdit.putStringSet(OFFLINE_MARKED_TRIDS_KEY, tRIdSetOfTRsMarkedOffline);
        editorEdit.apply();
    }
}
