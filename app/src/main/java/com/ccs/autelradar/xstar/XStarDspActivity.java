package com.ccs.autelradar.xstar;

import com.autel.sdk.dsp.AutelDsp;
import com.autel.sdk.product.BaseProduct;
import com.autel.sdk.product.XStarAircraft;
import com.ccs.autelradar.R;
import com.ccs.autelradar.base.DspActivity;

/**
 * Created by A16343 on 2017/9/12.
 */

public class XStarDspActivity extends DspActivity {
    @Override
    protected AutelDsp initController(BaseProduct product) {
        return ((XStarAircraft) product).getDsp();
    }

    @Override
    protected int getCustomViewResId() {
        return R.layout.activity_xstar_dsp;
    }
}
