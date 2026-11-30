package com.skirky.cardreader;

import android.app.PendingIntent;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.nfc.NfcAdapter;
import android.nfc.Tag;
import android.nfc.tech.MifareClassic;
import android.nfc.tech.NfcA;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.material.color.DynamicColors;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.ppy.nfclib.NfcManagerCompat;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public class MainActivity extends AppCompatActivity {
    private static final int MAX_RETRY_COUNT = 3;
    private NfcManagerCompat mReaderManager;
    public static final byte[] Init_Data = {1, 0, 0, 0, 0, -1, 0, 0, 0, 0, 1, 0, 0, 1, 0, -2};
    public static final byte[] Init_Data_2 = {120, -115, 4, 1, -120, 114, -86, 0, -96, 1, 1, 0, 0, 1, 1, 37};
    public static final byte[] Void_Data = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
    private final boolean IsDebugVersion = false;
    private Tag mTag = null;

    private byte[] parseKey(String str) throws IllegalArgumentException {
        byte[] bArr = new byte[6];
        for (int i = 0; i < 6; i++) {
            int i2 = i * 2;
            bArr[i] = (byte) Integer.parseInt(str.substring(i2, i2 + 2), 16);
        }
        return bArr;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        DynamicColors.applyToActivityIfAvailable(this);
        super.onCreate(bundle);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), new OnApplyWindowInsetsListener() { // from class: com.skirky.cardreader.MainActivity$$ExternalSyntheticLambda5
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return MainActivity.lambda$onCreate$0(view, windowInsetsCompat);
            }
        });
        NfcAdapter defaultAdapter = NfcAdapter.getDefaultAdapter(this);
        if (defaultAdapter == null) {
            new MaterialAlertDialogBuilder(this).setTitle((CharSequence) "提示").setMessage((CharSequence) "此设备不支持NFC").setPositiveButton((CharSequence) "退出", new DialogInterface.OnClickListener() { // from class: com.skirky.cardreader.MainActivity$$ExternalSyntheticLambda6
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    this.f$0.m168lambda$onCreate$1$comskirkycardreaderMainActivity(dialogInterface, i);
                }
            }).show();
        } else if (!defaultAdapter.isEnabled()) {
            new MaterialAlertDialogBuilder(this).setTitle((CharSequence) "提示").setMessage((CharSequence) "NFC未启用").setPositiveButton((CharSequence) "启用", new DialogInterface.OnClickListener() { // from class: com.skirky.cardreader.MainActivity$$ExternalSyntheticLambda7
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    this.f$0.m170lambda$onCreate$2$comskirkycardreaderMainActivity(dialogInterface, i);
                }
            }).setNegativeButton((CharSequence) "忽略", new DialogInterface.OnClickListener() { // from class: com.skirky.cardreader.MainActivity$$ExternalSyntheticLambda8
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                }
            }).show();
        }
        ((Button) findViewById(R.id.WriteCardButton)).setOnClickListener(new View.OnClickListener() { // from class: com.skirky.cardreader.MainActivity$$ExternalSyntheticLambda9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m172lambda$onCreate$5$comskirkycardreaderMainActivity(view);
            }
        });
        ((Button) findViewById(R.id.ReadCardButton)).setOnClickListener(new View.OnClickListener() { // from class: com.skirky.cardreader.MainActivity$$ExternalSyntheticLambda10
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m173lambda$onCreate$7$comskirkycardreaderMainActivity(view);
            }
        });
        final Button button = (Button) findViewById(R.id.FormatCardButton);
        button.setOnClickListener(new View.OnClickListener() { // from class: com.skirky.cardreader.MainActivity$$ExternalSyntheticLambda11
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m174lambda$onCreate$8$comskirkycardreaderMainActivity(button, view);
            }
        });
        final Button button2 = (Button) findViewById(R.id.EraseCardButton);
        button2.setOnClickListener(new View.OnClickListener() { // from class: com.skirky.cardreader.MainActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m169lambda$onCreate$10$comskirkycardreaderMainActivity(button2, view);
            }
        });
    }

    static /* synthetic */ WindowInsetsCompat lambda$onCreate$0(View view, WindowInsetsCompat windowInsetsCompat) {
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars());
        view.setPadding(insets.left, insets.top, insets.right, insets.bottom);
        return windowInsetsCompat;
    }

    /* JADX INFO: renamed from: lambda$onCreate$1$com-skirky-cardreader-MainActivity, reason: not valid java name */
    /* synthetic */ void m168lambda$onCreate$1$comskirkycardreaderMainActivity(DialogInterface dialogInterface, int i) {
        finish();
    }

    /* JADX INFO: renamed from: lambda$onCreate$2$com-skirky-cardreader-MainActivity, reason: not valid java name */
    /* synthetic */ void m170lambda$onCreate$2$comskirkycardreaderMainActivity(DialogInterface dialogInterface, int i) {
        startActivity(new Intent("android.settings.NFC_SETTINGS"));
    }

    /* JADX INFO: renamed from: lambda$onCreate$5$com-skirky-cardreader-MainActivity, reason: not valid java name */
    /* synthetic */ void m172lambda$onCreate$5$comskirkycardreaderMainActivity(View view) {
        if (this.mTag != null) {
            View viewInflate = getLayoutInflater().inflate(R.layout.dialog_input, (ViewGroup) null);
            final EditText editText = (EditText) viewInflate.findViewById(R.id.editText);
            new MaterialAlertDialogBuilder(this).setTitle((CharSequence) "请输入要写入的余额(请先自行备份)").setView(viewInflate).setPositiveButton((CharSequence) "确定", new DialogInterface.OnClickListener() { // from class: com.skirky.cardreader.MainActivity$$ExternalSyntheticLambda0
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    this.f$0.m171lambda$onCreate$4$comskirkycardreaderMainActivity(editText, dialogInterface, i);
                }
            }).setNegativeButton((CharSequence) "取消", (DialogInterface.OnClickListener) null).show();
        }
    }

    /* JADX INFO: renamed from: lambda$onCreate$4$com-skirky-cardreader-MainActivity, reason: not valid java name */
    /* synthetic */ void m171lambda$onCreate$4$comskirkycardreaderMainActivity(EditText editText, DialogInterface dialogInterface, int i) {
        String string = editText.getText().toString();
        if (string.isEmpty()) {
            Toast.makeText(this, "输入为空", 0).show();
            return;
        }
        double dDoubleValue = new BigDecimal(string).setScale(2, RoundingMode.HALF_UP).doubleValue();
        if (dDoubleValue > 50.0d || dDoubleValue > 655.35d) {
            Toast.makeText(this, "超出限制", 0).show();
            return;
        }
        byte[] key = parseKey(PwdGenerator(bytesToHex(this.mTag.getId())));
        try {
            Tag tag = this.mTag;
            modifyCardBalance(this.mTag, readCardData(tag, 10, 0, parseKey(PwdGenerator(bytesToHex(tag.getId())))), (int) (dDoubleValue * 100.0d), key);
            TextView textView = (TextView) findViewById(R.id.textView);
            byte[] key2 = parseKey(PwdGenerator(bytesToHex(this.mTag.getId())));
            textView.setText("卡片uid:" + bytesToHex(this.mTag.getId()) + "\n密码计算值:" + PwdGenerator(bytesToHex(this.mTag.getId())) + "\n" + bytesToHex(readCardData(this.mTag, 10, 0, key2)) + "\n" + bytesToHex(readCardData(this.mTag, 10, 1, key2)) + "\n" + bytesToHex(readCardData(this.mTag, 10, 2, key2)) + "\n" + bytesToHex(readCardData(this.mTag, 10, 3, key2)));
            Log.i("ReadCard", "UID:" + bytesToHex(this.mTag.getId()));
            Log.i("ReadCard", "Passed:" + PwdGenerator(bytesToHex(this.mTag.getId())));
            for (String str : this.mTag.getTechList()) {
                Log.d("CardReader", "Tech: " + str);
            }
        } catch (Exception e) {
            Log.e("NFC", e.getMessage());
        }
    }

    /* JADX INFO: renamed from: lambda$onCreate$7$com-skirky-cardreader-MainActivity, reason: not valid java name */
    /* synthetic */ void m173lambda$onCreate$7$comskirkycardreaderMainActivity(View view) {
        Tag tag = this.mTag;
        if (tag != null) {
            try {
                byte[] cardData = readCardData(tag, 10, 0, parseKey(PwdGenerator(bytesToHex(tag.getId()))));
                String strBytesToHex = bytesToHex(cardData);
                Long.parseLong(strBytesToHex.substring(6, 10), 16);
                new MaterialAlertDialogBuilder(this).setMessage((CharSequence) ("余额:" + BigDecimal.valueOf(HexToInt(Byte2Hex(Byte.valueOf(cardData[3])) + Byte2Hex(Byte.valueOf(cardData[2])))).divide(new BigDecimal(100)).doubleValue() + "\n" + strBytesToHex)).setPositiveButton((CharSequence) "关闭", new DialogInterface.OnClickListener() { // from class: com.skirky.cardreader.MainActivity$$ExternalSyntheticLambda2
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        dialogInterface.dismiss();
                    }
                }).show();
            } catch (Exception e) {
                Log.e("NFC", e.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: lambda$onCreate$8$com-skirky-cardreader-MainActivity, reason: not valid java name */
    /* synthetic */ void m174lambda$onCreate$8$comskirkycardreaderMainActivity(Button button, View view) {
        try {
            Tag tag = this.mTag;
            byte[] bArr = Init_Data;
            writeCardData(tag, 10, 0, bArr, MifareClassic.KEY_DEFAULT);
            writeCardData(this.mTag, 10, 1, Init_Data_2, MifareClassic.KEY_DEFAULT);
            writeCardData(this.mTag, 10, 2, bArr, MifareClassic.KEY_DEFAULT);
            ChangeCardPasswd(this.mTag, 10, MifareClassic.KEY_DEFAULT, MifareClassic.KEY_DEFAULT, parseKey(PwdGenerator(bytesToHex(this.mTag.getId()))), parseKey(PwdGenerator(bytesToHex(this.mTag.getId()))));
        } catch (SecurityException e) {
            if (e.getMessage().contains("Permission Denial")) {
                Toast.makeText(this, "请勿移开卡片", 0).show();
                return;
            }
        }
        button.setVisibility(4);
    }

    /* JADX INFO: renamed from: lambda$onCreate$10$com-skirky-cardreader-MainActivity, reason: not valid java name */
    /* synthetic */ void m169lambda$onCreate$10$comskirkycardreaderMainActivity(final Button button, View view) {
        new MaterialAlertDialogBuilder(this).setTitle((CharSequence) "警告 (高危操作)").setMessage((CharSequence) "目标扇区的所有数据将被清除，此操作无法撤销").setPositiveButton((CharSequence) "确定", new DialogInterface.OnClickListener() { // from class: com.skirky.cardreader.MainActivity$$ExternalSyntheticLambda4
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.m175lambda$onCreate$9$comskirkycardreaderMainActivity(button, dialogInterface, i);
            }
        }).setNegativeButton((CharSequence) "取消", (DialogInterface.OnClickListener) null).show();
    }

    /* JADX INFO: renamed from: lambda$onCreate$9$com-skirky-cardreader-MainActivity, reason: not valid java name */
    /* synthetic */ void m175lambda$onCreate$9$comskirkycardreaderMainActivity(Button button, DialogInterface dialogInterface, int i) {
        try {
            Tag tag = this.mTag;
            byte[] bArr = Void_Data;
            writeCardData(tag, 10, -1, bArr, parseKey(PwdGenerator(bytesToHex(tag.getId()))));
            Tag tag2 = this.mTag;
            writeCardData(tag2, 10, 1, bArr, parseKey(PwdGenerator(bytesToHex(tag2.getId()))));
            Tag tag3 = this.mTag;
            writeCardData(tag3, 10, 2, bArr, parseKey(PwdGenerator(bytesToHex(tag3.getId()))));
            Tag tag4 = this.mTag;
            ChangeCardPasswd(tag4, 10, parseKey(PwdGenerator(bytesToHex(tag4.getId()))), parseKey(PwdGenerator(bytesToHex(this.mTag.getId()))), MifareClassic.KEY_DEFAULT, MifareClassic.KEY_DEFAULT);
        } catch (SecurityException e) {
            if (e.getMessage().contains("Permission Denial")) {
                Toast.makeText(this, "请勿移开卡片", 0).show();
                return;
            }
        }
        button.setVisibility(4);
    }

    private void ChangeCardPasswd(Tag tag, int i, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        MifareClassic mifareClassic = MifareClassic.get(tag);
        try {
            mifareClassic.connect();
            int iSectorToBlock = mifareClassic.sectorToBlock(i);
            if (!mifareClassic.authenticateSectorWithKeyA(i, bArr)) {
                Toast.makeText(this, "认证密钥A失败", 0);
                return;
            }
            if (!mifareClassic.authenticateSectorWithKeyB(i, bArr2)) {
                Toast.makeText(this, "认证密钥B失败", 0);
                return;
            }
            int i2 = iSectorToBlock + 3;
            byte[] block = mifareClassic.readBlock(i2);
            System.arraycopy(bArr3, 0, block, 0, bArr3.length);
            System.arraycopy(bArr4, 0, block, block.length - bArr4.length, bArr4.length);
            mifareClassic.writeBlock(i2, block);
        } catch (IOException e) {
            Toast.makeText(this, e.getMessage(), 0);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        NfcAdapter defaultAdapter = NfcAdapter.getDefaultAdapter(this);
        if (defaultAdapter == null || !defaultAdapter.isEnabled()) {
            return;
        }
        try {
            defaultAdapter.enableForegroundDispatch(this, PendingIntent.getActivity(this, 0, new Intent(this, getClass()).addFlags(536870912), 33554432), null, new String[][]{new String[]{NfcA.class.getName()}});
        } catch (IllegalStateException unused) {
            Log.e("", "Error: Could not enable the NFC foregrounddispatch system. The activity was not in foreground.");
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        NfcAdapter defaultAdapter = NfcAdapter.getDefaultAdapter(this);
        if (defaultAdapter == null || !defaultAdapter.isEnabled()) {
            return;
        }
        try {
            NfcAdapter.getDefaultAdapter(this).disableForegroundDispatch(this);
        } catch (IllegalStateException unused) {
            Log.d("", "Error: Could not disable the NFC foregrounddispatch system. The activity was not in foreground.");
        }
    }

    private void initCardData(Tag tag) {
        this.mTag = tag;
        TextView textView = (TextView) findViewById(R.id.textView);
        byte[] key = parseKey(PwdGenerator(bytesToHex(tag.getId())));
        textView.setText("卡片uid:" + bytesToHex(tag.getId()) + "\n密码计算值:" + PwdGenerator(bytesToHex(tag.getId())) + "\n" + bytesToHex(readCardData(this.mTag, 10, 0, key)) + "\n" + bytesToHex(readCardData(this.mTag, 10, 1, key)) + "\n" + bytesToHex(readCardData(this.mTag, 10, 2, key)) + "\n" + bytesToHex(readCardData(this.mTag, 10, 3, key)));
        Log.i("ReadCard", "UID:" + bytesToHex(tag.getId()));
        Log.i("ReadCard", "Passed:" + PwdGenerator(bytesToHex(tag.getId())));
        for (String str : tag.getTechList()) {
            Log.d("CardReader", "Tech: " + str);
        }
        ((Button) findViewById(R.id.WriteCardButton)).setVisibility(0);
        ((Button) findViewById(R.id.ReadCardButton)).setVisibility(0);
        MifareClassic mifareClassic = MifareClassic.get(tag);
        try {
            mifareClassic.connect();
            if (mifareClassic.authenticateSectorWithKeyA(10, MifareClassic.KEY_DEFAULT)) {
                ((Button) findViewById(R.id.FormatCardButton)).setVisibility(0);
            } else {
                ((Button) findViewById(R.id.EraseCardButton)).setVisibility(0);
            }
            mifareClassic.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        final JSONArray jSONArray;
        super.onNewIntent(intent);
        setIntent(intent);
        final Tag tag = (Tag) intent.getParcelableExtra("android.nfc.extra.TAG");
        if (tag == null) {
            Log.e("ReadCard", "Tag is null. No NFC data received.");
            return;
        }
        View viewInflate = getLayoutInflater().inflate(R.layout.dialog_enter_pwd, (ViewGroup) null);
        final EditText editText = (EditText) viewInflate.findViewById(R.id.editText);
        final SharedPreferences sharedPreferences = getSharedPreferences("NFC_UIDs", 0);
        try {
            jSONArray = new JSONArray(sharedPreferences.getString("uids", "[]"));
        } catch (JSONException unused) {
            Log.e("NFC_Validation", "解析 JSON 失败，使用空数组");
            jSONArray = new JSONArray();
        }
        final String strByteArrToHex = ByteArrToHex(tag.getId());
        if (strByteArrToHex == null) {
            Log.e("ReadCard", "无法获取 NFC 卡片 ID");
            return;
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                if (jSONArray.getString(i).equals(strByteArrToHex)) {
                    Toast.makeText(this, "此卡片已验证成功", 0).show();
                    initCardData(tag);
                    return;
                }
                continue;
            } catch (JSONException e) {
                Log.e("读取Json", "读取数据发生错误", e);
            }
        }
        new MaterialAlertDialogBuilder(this).setTitle((CharSequence) "请输入此卡片的密钥").setMessage((CharSequence) ("提示:" + strByteArrToHex)).setView(viewInflate).setPositiveButton((CharSequence) "确定", new DialogInterface.OnClickListener() { // from class: com.skirky.cardreader.MainActivity$$ExternalSyntheticLambda3
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                this.f$0.m176lambda$onNewIntent$11$comskirkycardreaderMainActivity(editText, strByteArrToHex, jSONArray, sharedPreferences, tag, dialogInterface, i2);
            }
        }).setNegativeButton((CharSequence) "取消", (DialogInterface.OnClickListener) null).show();
    }

    /* JADX INFO: renamed from: lambda$onNewIntent$11$com-skirky-cardreader-MainActivity, reason: not valid java name */
    /* synthetic */ void m176lambda$onNewIntent$11$comskirkycardreaderMainActivity(EditText editText, String str, JSONArray jSONArray, SharedPreferences sharedPreferences, Tag tag, DialogInterface dialogInterface, int i) {
        String strTrim = editText.getText().toString().trim();
        if (strTrim.isEmpty()) {
            Toast.makeText(this, "请输入密钥", 0).show();
            return;
        }
        Log.i("验证密钥", "输入:" + strTrim.toUpperCase() + " 比较:" + PwdGenerator(str));
        if (strTrim.equalsIgnoreCase(PwdGenerator(str))) {
            jSONArray.put(str);
            sharedPreferences.edit().putString("uids", jSONArray.toString()).commit();
            initCardData(tag);
            return;
        }
        Toast.makeText(this, "密钥错误", 0).show();
    }

    public static byte[] mergeByteArrays(byte[]... bArr) {
        int length = 0;
        for (byte[] bArr2 : bArr) {
            length += bArr2.length;
        }
        byte[] bArr3 = new byte[length];
        int length2 = 0;
        for (byte[] bArr4 : bArr) {
            System.arraycopy(bArr4, 0, bArr3, length2, bArr4.length);
            length2 += bArr4.length;
        }
        return bArr3;
    }

    public static String PwdGenerator(String str) {
        return "0A" + invertHexString(str) + "81";
    }

    public static String invertHexString(String str) {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i < str.length()) {
            int i2 = i + 2;
            sb.append(String.format("%02X", Integer.valueOf((~Integer.parseInt(str.substring(i, i2), 16)) & 255)));
            i = i2;
        }
        return sb.toString();
    }

    private String bytesToHex(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            sb.append(String.format("%02X", Byte.valueOf(b)));
        }
        return sb.toString();
    }

    public void modifyCardBalance(Tag tag, byte[] bArr, int i, byte[] bArr2) {
        try {
            String.format(Locale.CHINA, "%02X", Integer.valueOf(Integer.parseInt("10") * 4));
            try {
                byte[] cardData = readCardData(tag, 10, 0, bArr2);
                if (cardData == null || cardData.length != 16) {
                    throw new IllegalArgumentException("无法读取卡片数据");
                }
                String[] strArr = new String[16];
                String formatDataHexStr = getFormatDataHexStr(4, Integer.toHexString(i));
                strArr[0] = "00";
                strArr[2] = formatDataHexStr.substring(2);
                strArr[3] = formatDataHexStr.substring(0, 2);
                strArr[4] = "00";
                byte[] dataWithBlockHexStr = getDataWithBlockHexStr(cardData, strArr);
                boolean zWriteCardData = writeCardData(tag, 10, 0, dataWithBlockHexStr, bArr2);
                if (!writeCardData(tag, 10, 2, dataWithBlockHexStr, bArr2) || !zWriteCardData) {
                    Toast.makeText(this, "余额修改失败", 0).show();
                    Log.e("ModifyBalance", "余额修改失败");
                } else {
                    double d = ((double) i) / 100.0d;
                    Toast.makeText(this, "余额修改成功:" + d, 0).show();
                    Log.i("ModifyBalance", "余额修改成功:" + d);
                }
            } catch (Exception e) {
                Log.e("NFC", e.getMessage());
            }
        } catch (Exception e2) {
            Toast.makeText(this, "修改余额时发生错误：" + e2.getMessage(), 0).show();
            Log.e("ModifyBalance", "修改余额时发生错误：" + e2.getMessage());
        }
    }

    public byte[] getDataWithBlockHexStr(byte[] bArr, String[] strArr) {
        String leiJiaData = getLeiJiaData(strArr[2], strArr[3], strArr[4]);
        strArr[1] = leiJiaData;
        strArr[5] = getInsteadData(leiJiaData);
        for (int i = 0; i < strArr.length; i++) {
            if (strArr[i] == null) {
                strArr[i] = Byte2Hex(Byte.valueOf(bArr[i]));
            }
        }
        String[] strArr2 = new String[14];
        System.arraycopy(strArr, 1, strArr2, 0, 14);
        strArr[15] = getInsteadData(getLeiJiaData(strArr2));
        for (int i2 = 0; i2 < strArr.length; i2++) {
            bArr[i2] = HexToByte(strArr[i2]);
        }
        bArr[0] = getXor(bArr, 15);
        Log.d("TAG", "NEWDATA:" + ByteArrToHex(bArr));
        return bArr;
    }

    private static String getLeiJiaData(String... strArr) {
        int iHexToInt = 0;
        for (String str : strArr) {
            iHexToInt += HexToInt(str);
        }
        if (iHexToInt == 0) {
            return "00";
        }
        String strIntToHex = intToHex(iHexToInt);
        if (strIntToHex.length() > 2) {
            return strIntToHex.substring(strIntToHex.length() - 2);
        }
        return strIntToHex.length() >= 2 ? strIntToHex : "0" + strIntToHex;
    }

    public static int HexToInt(String str) {
        return Integer.parseInt(str, 16);
    }

    public static String intToHex(int i) {
        return String.format("%02x", Integer.valueOf(i)).toUpperCase();
    }

    private static String getInsteadData(String str) {
        String strIntToHex = intToHex(~HexToInt(str));
        if (strIntToHex.length() > 2) {
            return strIntToHex.substring(strIntToHex.length() - 2);
        }
        return strIntToHex.length() >= 2 ? strIntToHex : "0" + strIntToHex;
    }

    public String getFormatDataHexStr(int i, String str) {
        if (str.length() >= i) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < i - str.length(); i2++) {
            sb.append("0");
        }
        return ((Object) sb) + str;
    }

    private byte[] readCardData(Tag tag, int i, int i2, byte[] bArr) {
        StringBuilder sb;
        MifareClassic mifareClassic = MifareClassic.get(tag);
        byte[] block = null;
        if (mifareClassic != null) {
            try {
                try {
                    try {
                        mifareClassic.connect();
                        int iSectorToBlock = mifareClassic.sectorToBlock(i);
                        int i3 = 0;
                        boolean z = false;
                        while (i3 < 3 && !z) {
                            try {
                                boolean zAuthenticateSectorWithKeyA = mifareClassic.authenticateSectorWithKeyA(i, bArr);
                                if (!zAuthenticateSectorWithKeyA) {
                                    zAuthenticateSectorWithKeyA = mifareClassic.authenticateSectorWithKeyA(i, MifareClassic.KEY_DEFAULT);
                                }
                                if (!zAuthenticateSectorWithKeyA) {
                                    throw new IOException("认证失败");
                                }
                                block = mifareClassic.readBlock(iSectorToBlock + i2);
                                z = true;
                            } catch (Exception e) {
                                i3++;
                                Log.d("NFC", "Block " + iSectorToBlock + " 第 " + i3 + " 次重试失败: " + e.getMessage());
                            }
                        }
                        if (!z) {
                            Log.e("NFC", "Block " + iSectorToBlock + " 读取失败");
                        }
                        try {
                            mifareClassic.close();
                        } catch (Exception e2) {
                            e = e2;
                            sb = new StringBuilder("关闭MiflareClassic失败:");
                            Log.w("NFC", sb.append(e.getMessage()).toString());
                        }
                    } catch (Throwable th) {
                        try {
                            mifareClassic.close();
                        } catch (Exception e3) {
                            Log.w("NFC", "关闭MiflareClassic失败:" + e3.getMessage());
                        }
                        throw th;
                    }
                } catch (SecurityException e4) {
                    if (e4.getMessage().contains("Permission Denial")) {
                        Toast.makeText(this, "请勿移开卡片", 0).show();
                        throw e4;
                    }
                    try {
                        mifareClassic.close();
                    } catch (Exception e5) {
                        e = e5;
                        sb = new StringBuilder("关闭MiflareClassic失败:");
                        Log.w("NFC", sb.append(e.getMessage()).toString());
                    }
                }
            } catch (Exception e6) {
                Log.e("NFC", "读取卡片数据失败: " + e6.getMessage());
                try {
                    mifareClassic.close();
                } catch (Exception e7) {
                    e = e7;
                    sb = new StringBuilder("关闭MiflareClassic失败:");
                    Log.w("NFC", sb.append(e.getMessage()).toString());
                }
            }
        } else {
            Log.e("NFC", "不支持的卡片类型");
        }
        return block;
    }

    private boolean writeCardData(Tag tag, int i, int i2, byte[] bArr, byte[] bArr2) {
        MifareClassic mifareClassic = MifareClassic.get(tag);
        try {
            try {
                mifareClassic.connect();
                int iSectorToBlock = mifareClassic.sectorToBlock(i);
                if (!mifareClassic.authenticateSectorWithKeyA(i, bArr2)) {
                    throw new IllegalStateException("认证失败！");
                }
                mifareClassic.writeBlock(iSectorToBlock + i2, bArr);
                if (mifareClassic == null) {
                    return true;
                }
                try {
                    if (!mifareClassic.isConnected()) {
                        return true;
                    }
                    mifareClassic.close();
                    return true;
                } catch (IOException e) {
                    e.printStackTrace();
                    return true;
                }
            } catch (IOException e2) {
                e2.printStackTrace();
                if (mifareClassic == null) {
                    return false;
                }
                try {
                    if (!mifareClassic.isConnected()) {
                        return false;
                    }
                    mifareClassic.close();
                    return false;
                } catch (IOException e3) {
                    e3.printStackTrace();
                    return false;
                }
            }
        } catch (Throwable th) {
            if (mifareClassic != null) {
                try {
                    if (mifareClassic.isConnected()) {
                        mifareClassic.close();
                    }
                } catch (IOException e4) {
                    e4.printStackTrace();
                }
            }
            throw th;
        }
    }

    public static String ByteArrToHex(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            sb.append(Byte2Hex(Byte.valueOf(b)));
        }
        return sb.toString();
    }

    public static String Byte2Hex(Byte b) {
        return String.format("%02x", b).toUpperCase();
    }

    public static byte HexToByte(String str) {
        return (byte) Integer.parseInt(str, 16);
    }

    public static byte getXor(byte[] bArr, int i) {
        byte b = bArr[0];
        for (int i2 = 1; i2 < i; i2++) {
            b = (byte) (b ^ bArr[i2]);
        }
        return b;
    }
}
