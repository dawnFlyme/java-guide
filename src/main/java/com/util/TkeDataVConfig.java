package com.util;

import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Data
public class TkeDataVConfig {

    /**
     * tkedatav:
     * prefixUrl: /metabase/index
     * secretKey: NvA5OTg3Mz8Y0Thk
     * expireTime: 1800
     * userName: xiaofei.zhang@beetech.com
     * pwd: rf0kfb7PYH36vn
     */

    private String prefixUrl;

    private String prefixUwUrl;

    private String prefixClUrl;

    private String secretKey;

    private long expireTime;

    private String metaBaseUrl;

    private String userName;

    private String pwd;

}
