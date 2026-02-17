package com.example.a27100051_emotilog.data;

import com.example.a27100051_emotilog.R;
import com.example.a27100051_emotilog.model.Emoticon;

import java.util.Arrays;
import java.util.List;

// Purpose: centralize the emoji catalog to keep main and summary UI synced
// Single source of truth for button+emoji+label mapping.
public final class EmoticonCatalog {
    private EmoticonCatalog() {
    }

    public static List<Emoticon> getAll() {
        return Arrays.asList(
                new Emoticon(R.id.btnEyebrow, R.string.emoji_eyebrow, R.string.pie_eyebrow),
                new Emoticon(R.id.btnSkull, R.string.emoji_skull, R.string.pie_skull),
                new Emoticon(R.id.btnDuck, R.string.emoji_duck, R.string.pie_duck),
                new Emoticon(R.id.btnSideEyes, R.string.emoji_side_eyes, R.string.pie_side_eyes),
                new Emoticon(R.id.btnHundred, R.string.emoji_hundred, R.string.pie_hundred),
                new Emoticon(R.id.btnIce, R.string.emoji_ice, R.string.pie_ice),
                new Emoticon(R.id.btnSalute, R.string.emoji_salute, R.string.pie_salute),
                new Emoticon(R.id.btnItalianHandGesture, R.string.emoji_italian_hand_gesture, R.string.pie_italian_hand_gesture),
                new Emoticon(R.id.btnMercyPls, R.string.emoji_mercy_pls, R.string.pie_mercy_pls)
        );
    }
}
