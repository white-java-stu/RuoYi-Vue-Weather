package com.ruoyi.system.domain.vo;

import lombok.Data;

@Data
public class WeatherVo {

    /**
     * 城市
     */
    private String city;

    /**
     * 天气
     */
    private String weather;

    /**
     * 温度
     */
    private String temperature;

    /**
     * 风向
     */
    private String windDirection;

    /**
     * 风力
     */
    private String windPower;

    /**
     * 湿度
     */
    private String humidity;

    /**
     * 报告日期
     */
    private String reportTime;
}