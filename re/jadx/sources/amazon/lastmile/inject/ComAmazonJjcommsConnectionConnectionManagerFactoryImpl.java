package amazon.lastmile.inject;

import com.amazon.jjcomms.connection.ConnectionManager;
import com.amazon.jjcomms.connection.ConnectionManagerFactoryImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ComAmazonJjcommsConnectionConnectionManagerFactoryImpl.kt */
/* JADX INFO: loaded from: classes.dex */
public interface ComAmazonJjcommsConnectionConnectionManagerFactoryImpl {

    /* JADX INFO: compiled from: ComAmazonJjcommsConnectionConnectionManagerFactoryImpl.kt */
    public static final class DefaultImpls {
        public static ConnectionManager.Factory provideConnectionManagerFactoryImplFactory(ComAmazonJjcommsConnectionConnectionManagerFactoryImpl comAmazonJjcommsConnectionConnectionManagerFactoryImpl, ConnectionManagerFactoryImpl connectionManagerFactoryImpl) {
            Intrinsics.checkNotNullParameter(connectionManagerFactoryImpl, "connectionManagerFactoryImpl");
            return connectionManagerFactoryImpl;
        }
    }
}
