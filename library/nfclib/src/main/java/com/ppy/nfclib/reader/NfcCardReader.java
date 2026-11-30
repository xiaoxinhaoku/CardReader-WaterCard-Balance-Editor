package com.ppy.nfclib.reader;

import android.app.Activity;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.ppy.nfclib.CardReaderInnerCallback;
import com.ppy.nfclib.util.Logger;
import com.ppy.nfclib.util.Util;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NfcCardReader.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\bf\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017J\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\rH&J\u0010\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000bH\u0016J\u0010\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/ppy/nfclib/reader/NfcCardReader;", "", "activity", "Landroid/app/Activity;", "getActivity", "()Landroid/app/Activity;", "mCardReaderInnerCallback", "Lcom/ppy/nfclib/CardReaderInnerCallback;", "getMCardReaderInnerCallback", "()Lcom/ppy/nfclib/CardReaderInnerCallback;", "checkNfc", "", "disableCardReader", "", "enableCardReader", "enablePlatformSound", "enableSound", "setReaderPresenceCheckDelay", "delay", "", "transceive", "", "data", "Factory", "nfclib_release"}, k = 1, mv = {1, 5, 1}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
public interface NfcCardReader {

    /* JADX INFO: renamed from: Factory, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    boolean checkNfc();

    void disableCardReader();

    void enableCardReader();

    void enablePlatformSound(boolean enableSound);

    Activity getActivity();

    CardReaderInnerCallback getMCardReaderInnerCallback();

    void setReaderPresenceCheckDelay(int delay);

    byte[] transceive(byte[] data) throws IOException;

    /* JADX INFO: compiled from: NfcCardReader.kt */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    public static final class DefaultImpls {
        public static void enablePlatformSound(NfcCardReader nfcCardReader, boolean z) {
            Intrinsics.checkNotNullParameter(nfcCardReader, "this");
        }

        public static void setReaderPresenceCheckDelay(NfcCardReader nfcCardReader, int i) {
            Intrinsics.checkNotNullParameter(nfcCardReader, "this");
        }

        public static boolean checkNfc(NfcCardReader nfcCardReader) {
            Intrinsics.checkNotNullParameter(nfcCardReader, "this");
            if (!Util.INSTANCE.isNfcExits(nfcCardReader.getActivity())) {
                CardReaderInnerCallback mCardReaderInnerCallback = nfcCardReader.getMCardReaderInnerCallback();
                if (mCardReaderInnerCallback != null) {
                    mCardReaderInnerCallback.onNfcNotExit();
                }
                return false;
            }
            if (Util.INSTANCE.isNfcEnable(nfcCardReader.getActivity())) {
                return true;
            }
            CardReaderInnerCallback mCardReaderInnerCallback2 = nfcCardReader.getMCardReaderInnerCallback();
            if (mCardReaderInnerCallback2 != null) {
                mCardReaderInnerCallback2.onNfcNotEnable();
            }
            return false;
        }

        public static void disableCardReader(NfcCardReader nfcCardReader) {
            Intrinsics.checkNotNullParameter(nfcCardReader, "this");
            Logger.INSTANCE.get().println("disableCardReader");
        }
    }

    /* JADX INFO: renamed from: com.ppy.nfclib.reader.NfcCardReader$Factory, reason: from kotlin metadata */
    /* JADX INFO: compiled from: NfcCardReader.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0019\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0086\u0002¨\u0006\t"}, d2 = {"Lcom/ppy/nfclib/reader/NfcCardReader$Factory;", "", "()V", "invoke", "Lcom/ppy/nfclib/reader/BaseCardReader;", "activity", "Landroid/app/Activity;", "mCardReaderInnerCallback", "Lcom/ppy/nfclib/CardReaderInnerCallback;", "nfclib_release"}, k = 1, mv = {1, 5, 1}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final BaseCardReader invoke(Activity activity, CardReaderInnerCallback mCardReaderInnerCallback) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(mCardReaderInnerCallback, "mCardReaderInnerCallback");
            return new KikKatCardReader(activity, mCardReaderInnerCallback);
        }
    }
}
