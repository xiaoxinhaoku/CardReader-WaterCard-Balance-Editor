package com.ppy.nfclib.util;

import android.content.Context;
import android.content.Intent;
import android.nfc.NfcAdapter;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.UByte;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Util.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u001fB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0004J\u001e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nJ\u001e\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\nJ\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001cJ\u0018\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u0004H\u0002¨\u0006 "}, d2 = {"Lcom/ppy/nfclib/util/Util;", "", "()V", "byteArrayToHexString", "", "bytes", "", "hexStringToByteArray", "s", "hexToInt", "", "hex", "startIndex", "len", "hexToIntLittleEndian", "b", "n", "intentToNfcSetting", "", "context", "Landroid/content/Context;", "intentToNfcShare", "isAndroidBeamEnable", "isAndroidBeamExits", "isNfcEnable", "isNfcExits", "toAmountString", "value", "", "toIntent", "action", "MainThreadExecutor", "nfclib_release"}, k = 1, mv = {1, 5, 1}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
public final class Util {
    public static final Util INSTANCE = new Util();

    public final boolean isAndroidBeamExits(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return false;
    }

    private Util() {
    }

    public final String byteArrayToHexString(byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
        char[] cArr2 = new char[bytes.length * 2];
        int length = bytes.length - 1;
        if (length >= 0) {
            int i = 0;
            while (true) {
                int i2 = i + 1;
                byte b = bytes[i];
                int i3 = i * 2;
                cArr2[i3] = cArr[(b & UByte.MAX_VALUE) >>> 4];
                cArr2[i3 + 1] = cArr[b & 15];
                if (i2 > length) {
                    break;
                }
                i = i2;
            }
        }
        return new String(cArr2);
    }

    public final byte[] hexStringToByteArray(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        int length = s.length();
        byte[] bArr = new byte[length / 2];
        for (int i = 0; i < length; i += 2) {
            bArr[i / 2] = (byte) ((Character.digit(s.charAt(i), 16) << 4) + Character.digit(s.charAt(i + 1), 16));
        }
        return bArr;
    }

    public final String toAmountString(long value) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.CHINA, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(value / 100.0f)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(locale, format, *args)");
        return str;
    }

    public final int hexToInt(byte[] hex, int startIndex, int len) {
        Intrinsics.checkNotNullParameter(hex, "hex");
        int i = len + startIndex;
        int i2 = 0;
        if (startIndex < i) {
            while (true) {
                int i3 = startIndex + 1;
                i2 = (i2 << 8) | (hex[startIndex] & UByte.MAX_VALUE);
                if (i3 >= i) {
                    break;
                }
                startIndex = i3;
            }
        }
        return i2;
    }

    public final int hexToIntLittleEndian(byte[] b, int s, int n) {
        Intrinsics.checkNotNullParameter(b, "b");
        int i = 0;
        while (s >= 0 && n > 0) {
            i = (i << 8) | (b[s] & UByte.MAX_VALUE);
            s--;
            n--;
        }
        return i;
    }

    public final boolean isNfcExits(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return NfcAdapter.getDefaultAdapter(context) != null;
    }

    public final boolean isNfcEnable(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        NfcAdapter defaultAdapter = NfcAdapter.getDefaultAdapter(context);
        return defaultAdapter != null && defaultAdapter.isEnabled();
    }

    public final boolean isAndroidBeamEnable(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        NfcAdapter.getDefaultAdapter(context);
        return false;
    }

    public final boolean intentToNfcSetting(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (StringsKt.equals("Smartisan", Build.MANUFACTURER, true) && intentToNfcShare(context)) {
            return true;
        }
        if (isNfcExits(context)) {
            return toIntent(context, "android.settings.NFC_SETTINGS");
        }
        return false;
    }

    public final boolean intentToNfcShare(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (isAndroidBeamExits(context)) {
            return toIntent(context, "android.settings.NFCSHARING_SETTINGS");
        }
        return false;
    }

    private final boolean toIntent(Context context, String action) {
        try {
            context.startActivity(new Intent(action));
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: compiled from: Util.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/ppy/nfclib/util/Util$MainThreadExecutor;", "Ljava/util/concurrent/Executor;", "()V", "handler", "Landroid/os/Handler;", "execute", "", "r", "Ljava/lang/Runnable;", "nfclib_release"}, k = 1, mv = {1, 5, 1}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    public static final class MainThreadExecutor implements Executor {
        private final Handler handler = new Handler(Looper.getMainLooper());

        @Override // java.util.concurrent.Executor
        public void execute(Runnable r) {
            Intrinsics.checkNotNullParameter(r, "r");
            this.handler.post(r);
        }
    }
}
