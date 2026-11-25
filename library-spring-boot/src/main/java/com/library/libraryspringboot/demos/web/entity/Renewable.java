package com.library.libraryspringboot.demos.web.entity;

import java.time.LocalDate;

/**
 * 可续借能力
 */
public interface Renewable {
    int MAX_RENEW_TIMES = 2;
    /** 每次续借延长的天数 */
    int RENEW_DAYS = 15;

    /**
     * 续借
     */
    boolean renew(LocalDate today);

    /** 已续借次数 */
    int getRenewCount();

    default int getRemainingRenewTimes() { return MAX_RENEW_TIMES - getRenewCount(); }
}
