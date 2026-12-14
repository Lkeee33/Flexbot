package com.reactnativecommunity.netinfo;

import android.net.ConnectivityManager;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.telephony.TelephonyManager;
import androidx.autofill.HintConstants;
import androidx.media3.common.util.Util$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.presentation.cvenrollment.LicensePlateEnrollmentMetrics;
import com.amazon.switchyard.sdk.core.device.DeviceInformationInspector;
import com.amazonaws.services.s3.model.InstructionFileId;
import com.amplifyframework.core.model.ModelIdentifier;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.reactnativecommunity.netinfo.types.CellularGeneration;
import com.reactnativecommunity.netinfo.types.ConnectionType;
import java.math.BigInteger;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.InterfaceAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Enumeration;
import java.util.Locale;

/* JADX INFO: loaded from: classes17.dex */
public abstract class ConnectivityReceiver {
    public final ConnectivityManager mConnectivityManager;
    public Boolean mIsInternetReachableOverride;
    public final ReactApplicationContext mReactContext;
    public final TelephonyManager mTelephonyManager;
    public final WifiManager mWifiManager;
    public boolean hasListener = false;
    public ConnectionType mConnectionType = ConnectionType.UNKNOWN;
    public CellularGeneration mCellularGeneration = null;
    public boolean mIsInternetReachable = false;

    public ConnectivityReceiver(ReactApplicationContext reactApplicationContext) {
        this.mReactContext = reactApplicationContext;
        this.mConnectivityManager = (ConnectivityManager) reactApplicationContext.getSystemService(LicensePlateEnrollmentMetrics.DESCRIPTION_CONNECTIVITY);
        this.mWifiManager = (WifiManager) reactApplicationContext.getApplicationContext().getSystemService("wifi");
        this.mTelephonyManager = (TelephonyManager) reactApplicationContext.getSystemService(HintConstants.AUTOFILL_HINT_PHONE);
    }

    private static String getSubnet(InetAddress inetAddress) throws SocketException {
        short networkPrefixLength;
        for (InterfaceAddress interfaceAddress : NetworkInterface.getByInetAddress(inetAddress).getInterfaceAddresses()) {
            if (interfaceAddress.getAddress().getAddress().length == 4) {
                networkPrefixLength = interfaceAddress.getNetworkPrefixLength();
                int i2 = (-1) << (32 - networkPrefixLength);
                Locale locale = Locale.US;
                StringBuilder sb = new StringBuilder();
                sb.append((i2 >> 24) & 255);
                sb.append(InstructionFileId.DOT);
                sb.append((i2 >> 16) & 255);
                sb.append(InstructionFileId.DOT);
                sb.append((i2 >> 8) & 255);
                return Util$$ExternalSyntheticOutline0.m(InstructionFileId.DOT, i2 & 255, sb);
            }
        }
        networkPrefixLength = 0;
        int i3 = (-1) << (32 - networkPrefixLength);
        Locale locale2 = Locale.US;
        StringBuilder sb2 = new StringBuilder();
        sb2.append((i3 >> 24) & 255);
        sb2.append(InstructionFileId.DOT);
        sb2.append((i3 >> 16) & 255);
        sb2.append(InstructionFileId.DOT);
        sb2.append((i3 >> 8) & 255);
        return Util$$ExternalSyntheticOutline0.m(InstructionFileId.DOT, i3 & 255, sb2);
    }

    public final WritableMap createConnectivityEventMap(String str) {
        WifiInfo connectionInfo;
        WritableMap writableMapCreateMap = Arguments.createMap();
        ReactApplicationContext reactApplicationContext = this.mReactContext;
        boolean zIsAccessWifiStatePermissionGranted = NetInfoUtils.isAccessWifiStatePermissionGranted(reactApplicationContext);
        WifiManager wifiManager = this.mWifiManager;
        if (zIsAccessWifiStatePermissionGranted) {
            writableMapCreateMap.putBoolean("isWifiEnabled", wifiManager != null ? wifiManager.isWifiEnabled() : false);
        }
        writableMapCreateMap.putString("type", str != null ? str : this.mConnectionType.label);
        boolean z2 = (this.mConnectionType.equals(ConnectionType.NONE) || this.mConnectionType.equals(ConnectionType.UNKNOWN)) ? false : true;
        writableMapCreateMap.putBoolean("isConnected", z2);
        writableMapCreateMap.putBoolean("isInternetReachable", this.mIsInternetReachable && (str == null || str.equals(this.mConnectionType.label)));
        if (str == null) {
            str = this.mConnectionType.label;
        }
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        str.getClass();
        switch (str) {
            case "ethernet":
                try {
                    Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
                    while (networkInterfaces.hasMoreElements()) {
                        Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                        while (true) {
                            if (inetAddresses.hasMoreElements()) {
                                InetAddress inetAddressNextElement = inetAddresses.nextElement();
                                if (!inetAddressNextElement.isLoopbackAddress() && (inetAddressNextElement instanceof Inet4Address)) {
                                    writableMapCreateMap2.putString("ipAddress", inetAddressNextElement.getHostAddress());
                                    writableMapCreateMap2.putString("subnet", getSubnet(inetAddressNextElement));
                                    break;
                                }
                            }
                        }
                    }
                    break;
                } catch (Exception e2) {
                    e2.printStackTrace();
                    break;
                }
                break;
            case "cellular":
                CellularGeneration cellularGeneration = this.mCellularGeneration;
                if (cellularGeneration != null) {
                    writableMapCreateMap2.putString("cellularGeneration", cellularGeneration.label);
                }
                String networkOperatorName = this.mTelephonyManager.getNetworkOperatorName();
                if (networkOperatorName != null) {
                    writableMapCreateMap2.putString(DeviceInformationInspector.CARRIER, networkOperatorName);
                    break;
                }
                break;
            case "wifi":
                if (NetInfoUtils.isAccessWifiStatePermissionGranted(reactApplicationContext) && wifiManager != null && (connectionInfo = wifiManager.getConnectionInfo()) != null) {
                    try {
                        String ssid = connectionInfo.getSSID();
                        if (ssid != null && !ssid.contains("<unknown ssid>")) {
                            writableMapCreateMap2.putString("ssid", ssid.replace(ModelIdentifier.Helper.PRIMARY_KEY_ENCAPSULATE_CHAR, ""));
                        }
                        break;
                    } catch (Exception unused) {
                    }
                    try {
                        String bssid = connectionInfo.getBSSID();
                        if (bssid != null) {
                            writableMapCreateMap2.putString("bssid", bssid);
                        }
                        break;
                    } catch (Exception unused2) {
                    }
                    try {
                        writableMapCreateMap2.putInt("strength", WifiManager.calculateSignalLevel(connectionInfo.getRssi(), 100));
                        break;
                    } catch (Exception unused3) {
                    }
                    try {
                        writableMapCreateMap2.putInt("frequency", connectionInfo.getFrequency());
                        break;
                    } catch (Exception unused4) {
                    }
                    try {
                        byte[] byteArray = BigInteger.valueOf(connectionInfo.getIpAddress()).toByteArray();
                        NetInfoUtils.reverseByteArray(byteArray);
                        writableMapCreateMap2.putString("ipAddress", InetAddress.getByAddress(byteArray).getHostAddress());
                        break;
                    } catch (Exception unused5) {
                    }
                    try {
                        byte[] byteArray2 = BigInteger.valueOf(connectionInfo.getIpAddress()).toByteArray();
                        NetInfoUtils.reverseByteArray(byteArray2);
                        writableMapCreateMap2.putString("subnet", getSubnet(InetAddress.getByAddress(byteArray2)));
                        break;
                    } catch (Exception unused6) {
                    }
                    try {
                        writableMapCreateMap2.putInt("linkSpeed", connectionInfo.getLinkSpeed());
                        break;
                    } catch (Exception unused7) {
                    }
                    try {
                        writableMapCreateMap2.putInt("rxLinkSpeed", connectionInfo.getRxLinkSpeedMbps());
                        break;
                    } catch (Exception unused8) {
                    }
                    try {
                        writableMapCreateMap2.putInt("txLinkSpeed", connectionInfo.getTxLinkSpeedMbps());
                    } catch (Exception unused9) {
                    }
                    break;
                }
                break;
        }
        if (z2) {
            ConnectivityManager connectivityManager = this.mConnectivityManager;
            writableMapCreateMap2.putBoolean("isConnectionExpensive", connectivityManager != null ? connectivityManager.isActiveNetworkMetered() : true);
        }
        writableMapCreateMap.putMap("details", writableMapCreateMap2);
        return writableMapCreateMap;
    }

    public final void updateConnectivity(ConnectionType connectionType, CellularGeneration cellularGeneration, boolean z2) {
        Boolean bool = this.mIsInternetReachableOverride;
        if (bool != null) {
            z2 = bool.booleanValue();
        }
        boolean z3 = connectionType != this.mConnectionType;
        boolean z4 = cellularGeneration != this.mCellularGeneration;
        boolean z5 = z2 != this.mIsInternetReachable;
        if (z3 || z4 || z5) {
            this.mConnectionType = connectionType;
            this.mCellularGeneration = cellularGeneration;
            this.mIsInternetReachable = z2;
            if (this.hasListener) {
                ((DeviceEventManagerModule.RCTDeviceEventEmitter) this.mReactContext.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("netInfo.networkStatusDidChange", createConnectivityEventMap(null));
            }
        }
    }
}
