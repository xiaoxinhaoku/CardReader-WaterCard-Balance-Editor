package com.ppy.nfclib;

import android.content.Intent;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.ppy.nfclib.util.Util;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: INfcManagerCompat.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0016J\u0010\u0010\r\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\r\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\tH\u0016¨\u0006\u000e"}, d2 = {"Lcom/ppy/nfclib/INfcManagerCompat;", "", "isCardConnect", "", "onNewIntent", "", "intent", "Landroid/content/Intent;", "sendData", "", "data", "", "hexData", "tranceive", "nfclib_release"}, k = 1, mv = {1, 5, 1}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
public interface INfcManagerCompat {
    boolean isCardConnect();

    void onNewIntent(Intent intent);

    String sendData(String hexData) throws IOException;

    String sendData(byte[] data) throws IOException;

    byte[] tranceive(String hexData) throws IOException;

    byte[] tranceive(byte[] data) throws IOException;

    /* JADX INFO: compiled from: INfcManagerCompat.kt */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    public static final class DefaultImpls {
        public static String sendData(INfcManagerCompat iNfcManagerCompat, String hexData) throws IOException {
            Intrinsics.checkNotNullParameter(iNfcManagerCompat, "this");
            Intrinsics.checkNotNullParameter(hexData, "hexData");
            return iNfcManagerCompat.sendData(Util.INSTANCE.hexStringToByteArray(hexData));
        }

        public static byte[] tranceive(INfcManagerCompat iNfcManagerCompat, String hexData) throws IOException {
            Intrinsics.checkNotNullParameter(iNfcManagerCompat, "this");
            Intrinsics.checkNotNullParameter(hexData, "hexData");
            return iNfcManagerCompat.tranceive(Util.INSTANCE.hexStringToByteArray(hexData));
        }
    }
}
