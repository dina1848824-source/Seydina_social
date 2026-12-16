package com.seydinasocial.app;

import android.app.Activity;
import android.content.ClipData;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivity extends Activity {
    private static final int PICK_VIDEO = 101;
    private Uri selectedVideo;
    private TextView videoStatus;
    private EditText caption;
    private TextView history;

    private int dp(float value) {
        return (int) (value * getResources().getDisplayMetrics().density);
    }

    private TextView text(String value, int size, int color) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        return t;
    }

    private Button button(String label) {
        Button b = new Button(this);
        b.setText(label);
        b.setAllCaps(false);
        return b;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setPadding(dp(22), dp(28), dp(22), dp(22));
        page.setBackgroundColor(Color.rgb(246, 248, 255));

        TextView title = text("Seydina Social", 28, Color.rgb(24, 43, 89));
        title.setGravity(Gravity.CENTER);
        title.setTypeface(null, 1);
        page.addView(title);

        TextView subtitle = text("Une vidéo, partout !", 16, Color.rgb(89, 101, 135));
        subtitle.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams subParams = new LinearLayout.LayoutParams(-1, -2);
        subParams.bottomMargin = dp(24);
        page.addView(subtitle, subParams);

        TextView instruction = text("1. Choisis ta vidéo", 18, Color.rgb(25, 38, 69));
        instruction.setTypeface(null, 1);
        page.addView(instruction);

        Button choose = button("＋  Sélectionner une vidéo");
        page.addView(choose, fullWidth());
        videoStatus = text("Aucune vidéo sélectionnée", 14, Color.DKGRAY);
        LinearLayout.LayoutParams statusParams = fullWidth();
        statusParams.topMargin = dp(8);
        statusParams.bottomMargin = dp(22);
        page.addView(videoStatus, statusParams);

        TextView captionTitle = text("2. Prépare ta description", 18, Color.rgb(25, 38, 69));
        captionTitle.setTypeface(null, 1);
        page.addView(captionTitle);

        caption = new EditText(this);
        caption.setHint("Écris ton texte et tes hashtags ici…");
        caption.setTextSize(15);
        caption.setMinLines(4);
        caption.setGravity(Gravity.TOP);
        caption.setPadding(dp(12), dp(12), dp(12), dp(12));
        caption.setBackgroundColor(Color.WHITE);
        LinearLayout.LayoutParams editParams = fullWidth();
        editParams.topMargin = dp(10);
        editParams.bottomMargin = dp(20);
        page.addView(caption, editParams);

        TextView shareTitle = text("3. Partage ta publication", 18, Color.rgb(25, 38, 69));
        shareTitle.setTypeface(null, 1);
        page.addView(shareTitle);

        Button share = button("Partager ma vidéo");
        share.setTextColor(Color.WHITE);
        share.setBackgroundTintList(android.content.res.ColorStateList.valueOf(Color.rgb(45, 91, 210)));
        LinearLayout.LayoutParams shareParams = fullWidth();
        shareParams.topMargin = dp(10);
        page.addView(share, shareParams);

        TextView help = text(
            "Le menu Android te proposera les applications compatibles installées sur ton téléphone. " +
            "Choisis un réseau, puis recommence pour un autre réseau. La publication automatique sera ajoutée " +
            "lorsque les autorisations officielles des plateformes seront configurées.",
            13, Color.rgb(85, 93, 112));
        LinearLayout.LayoutParams helpParams = fullWidth();
        helpParams.topMargin = dp(12);
        page.addView(help, helpParams);

        TextView historyTitle = text("Historique", 18, Color.rgb(25, 38, 69));
        historyTitle.setTypeface(null, 1);
        LinearLayout.LayoutParams histTitleParams = fullWidth();
        histTitleParams.topMargin = dp(24);
        page.addView(historyTitle, histTitleParams);

        history = text("Aucun partage effectué depuis cette ouverture.", 13, Color.DKGRAY);
        page.addView(history, fullWidth());

        TextView footer = text("Seydina Social • Version 1.0", 12, Color.GRAY);
        footer.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams footerParams = fullWidth();
        footerParams.topMargin = dp(24);
        page.addView(footer, footerParams);

        setContentView(page);

        choose.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_GET_CONTENT);
            intent.setType("video/*");
            intent.addCategory(Intent.CATEGORY_OPENABLE);
            startActivityForResult(Intent.createChooser(intent, "Choisir une vidéo"), PICK_VIDEO);
        });

        share.setOnClickListener(v -> shareVideo());
    }

    private LinearLayout.LayoutParams fullWidth() {
        return new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PICK_VIDEO && resultCode == Activity.RESULT_OK && data != null) {
            selectedVideo = data.getData();
            if (selectedVideo != null) {
                videoStatus.setText("Vidéo sélectionnée ✓\n" + selectedVideo.getLastPathSegment());
            }
        }
    }

    private void shareVideo() {
        if (selectedVideo == null) {
            Toast.makeText(this, "Sélectionne d'abord une vidéo.", Toast.LENGTH_LONG).show();
            return;
        }

        Intent send = new Intent(Intent.ACTION_SEND);
        send.setType("video/*");
        send.putExtra(Intent.EXTRA_STREAM, selectedVideo);
        String message = caption.getText().toString().trim();
        if (!message.isEmpty()) send.putExtra(Intent.EXTRA_TEXT, message);
        send.setClipData(ClipData.newUri(getContentResolver(), "Vidéo à partager", selectedVideo));
        send.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);

        try {
            startActivity(Intent.createChooser(send, "Partager avec…"));
            history.setText("Dernier partage lancé : " + java.text.DateFormat.getDateTimeInstance()
                    .format(new java.util.Date()) + "\nTu peux recommencer pour un autre réseau.");
        } catch (Exception e) {
            Toast.makeText(this, "Impossible d'ouvrir le partage sur ce téléphone.", Toast.LENGTH_LONG).show();
        }
    }
}
