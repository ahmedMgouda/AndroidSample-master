package com.ccs.autelradar.base.camera.fragment.adapter;

import android.content.Context;

import com.ccs.autelradar.base.adapter.SelectorAdapter;


public class BooleanTypeAdapter extends SelectorAdapter<Boolean> {

    public BooleanTypeAdapter(Context context) {
        super(context);
        elementList.add(Boolean.FALSE);
        elementList.add(Boolean.TRUE);
    }
}
