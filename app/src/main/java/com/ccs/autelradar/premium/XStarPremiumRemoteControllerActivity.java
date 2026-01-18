package com.ccs.autelradar.premium;

import com.autel.sdk.product.BaseProduct;
import com.autel.sdk.remotecontroller.AutelRemoteController;
import com.ccs.autelradar.R;
import com.ccs.autelradar.base.RemoteControllerActivity;


public class XStarPremiumRemoteControllerActivity extends RemoteControllerActivity {

    @Override
    protected AutelRemoteController initController(BaseProduct product) {
        return product.getRemoteController();
    }

    @Override
    protected int getCustomViewResId() {
        return R.layout.activity_rc;
    }
}
