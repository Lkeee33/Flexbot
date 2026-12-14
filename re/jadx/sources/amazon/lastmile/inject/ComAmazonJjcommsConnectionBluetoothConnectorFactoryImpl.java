package amazon.lastmile.inject;

import com.amazon.jjcomms.connection.BluetoothConnector;
import com.amazon.jjcomms.connection.BluetoothConnectorFactoryImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ComAmazonJjcommsConnectionBluetoothConnectorFactoryImpl.kt */
/* JADX INFO: loaded from: classes.dex */
public interface ComAmazonJjcommsConnectionBluetoothConnectorFactoryImpl {

    /* JADX INFO: compiled from: ComAmazonJjcommsConnectionBluetoothConnectorFactoryImpl.kt */
    public static final class DefaultImpls {
        public static BluetoothConnector.Factory provideBluetoothConnectorFactoryImplFactory(ComAmazonJjcommsConnectionBluetoothConnectorFactoryImpl comAmazonJjcommsConnectionBluetoothConnectorFactoryImpl, BluetoothConnectorFactoryImpl bluetoothConnectorFactoryImpl) {
            Intrinsics.checkNotNullParameter(bluetoothConnectorFactoryImpl, "bluetoothConnectorFactoryImpl");
            return bluetoothConnectorFactoryImpl;
        }
    }
}
